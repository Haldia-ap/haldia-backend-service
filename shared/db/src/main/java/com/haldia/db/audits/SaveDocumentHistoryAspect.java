package com.haldia.db.audits;


import com.haldia.db.contracts.entities.base.BaseEntity;

import java.time.LocalDateTime;
import java.util.Date;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

@Aspect
@Slf4j
@Component
public class SaveDocumentHistoryAspect {

    @Value("${spring.application.name}")
    private String serviceName;
    private static Set<Class<? extends BaseEntity>> historyCollections = new HashSet<>();

    @Autowired
    private HistoryService historyService;
    @Autowired
    private MongoTemplate mongoTemplate;

    @Pointcut("execution(* org.springframework.data.repository.*.save*(..)) || " +
            "execution(* org.springframework.data.repository.*.update*(..)) || " +
            "execution(* org.springframework.data.repository.*.insert*(..))")
    private void saveUpdateInsertPointcut() {
    }

    @Pointcut("execution(* org.springframework.data.repository.*.delete*(..))")
    private void deletePointcut() {
    }

    @Pointcut("execution(* org.springframework.data.mongodb.core.*.findAndModify(..))")
    private void saveUpdateInsertByMongoTemplatePointcut() {
    }

    @Pointcut("execution(* org.springframework.data.mongodb.repository.*.save*(..)) || " +
            "execution(* org.springframework.data.mongodb.repository.*.update*(..)) || " +
            "execution(* org.springframework.data.mongodb.repository.*.insert*(..))")
    private void saveUpdateInsertMongoPointcut() {
    }

    @Before("saveUpdateInsertPointcut() || saveUpdateInsertMongoPointcut() || deletePointcut()")
    public void saveHistory(JoinPoint joinPoint) throws Throwable {
        try {

        Object obj = joinPoint.getArgs()[0];

        Object id = obj.getClass()
                       .getMethod("getId")
                       .invoke(joinPoint.getArgs()[0]);
        if (id != null) {
            Query query = new Query();
            query.addCriteria(Criteria.where("id")
                                      .is(id));
            BaseEntity entity = (BaseEntity) mongoTemplate.findOne(query, obj.getClass());
                    entity.setCreatedDate(LocalDateTime.now());
                     entity.setUpdatedDate(LocalDateTime.now());
            historyService.saveData(obj.getClass()
                                       .getSimpleName()
                                       .toLowerCase() + "_history", new Document("entity", entity));

        }}catch (Exception ex){
            log.error("Exception occurred during save history");
        }
    }

    @Before("saveUpdateInsertByMongoTemplatePointcut()")
    public void saveHistoryByMongoTemplate(JoinPoint joinPoint) throws Throwable {
        try {
            Class cObj = null;
            Query qObj = null;
            for (Object obj : joinPoint.getArgs()) {
                if (obj instanceof Class)
                    cObj = (Class) obj;
                else if (obj instanceof Query)
                    qObj = (Query) obj;
            }
            if (cObj != null && qObj != null) {
                Object entity = mongoTemplate.findOne(qObj, cObj);
                historyService.saveData(cObj.getClass()
                                            .getSimpleName()
                                            .toLowerCase() + "_history", new Document("entity", entity));
            }
        }catch (Exception ex){
            log.error("Exception occurred during save history");
        }
    }

}
