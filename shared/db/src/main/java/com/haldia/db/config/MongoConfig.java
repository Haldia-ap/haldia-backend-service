package com.haldia.db.config;


import io.mongock.runner.springboot.EnableMongock;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@Configuration
@EnableMongock
@EnableMongoAuditing
public class MongoConfig {

}
