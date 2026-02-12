package com.haldia.db.audits;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

@Service
public class HistoryService {

    @Autowired
    private MongoTemplate mongoTemplate;

    public void saveData(String collectionName, Document document) {
        mongoTemplate.save(document, collectionName);
    }
}
