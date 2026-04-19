package com.management.db;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class MongoDBConnection {
    private static MongoClient mongoClient;
    private static MongoDatabase database;

    // 🔁 REPLACE WITH YOUR ATLAS CONNECTION STRING
    private static final String CONNECTION_STRING = "mongodb+srv://GauravSingh:12Rana@cluster0.lvqbhlb.mongodb.net/";
    private static final String DB_NAME = "studentdb";

    public static MongoDatabase getDatabase() {
        if (mongoClient == null) {
            mongoClient = MongoClients.create(CONNECTION_STRING);
            database = mongoClient.getDatabase(DB_NAME);
        }
        return database;
    }

    public static void close() {
        if (mongoClient != null) mongoClient.close();
    }
}