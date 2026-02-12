package com.haldia.common.utils;

import java.util.Collection;
import java.util.StringJoiner;
import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.util.Strings;
import org.springframework.util.CollectionUtils;

@Slf4j
public class AppUtils {

    public static boolean isNotEmpty(Collection<?> collection) {
        return !CollectionUtils.isEmpty(collection);
    }

    public static boolean isNot(Boolean obj) {
        return  !obj;
    }
    public static String getName(String firstName, String middleName, String lastName) {
        StringJoiner nameJoiner=new StringJoiner(" ");
        nameJoiner.add(firstName);
        if(Strings.isNotEmpty(middleName)) {
            nameJoiner.add(middleName);
        }
        if(Strings.isNotEmpty(lastName)) {
            nameJoiner.add(lastName);
        }
        return nameJoiner.toString();
    }


}
