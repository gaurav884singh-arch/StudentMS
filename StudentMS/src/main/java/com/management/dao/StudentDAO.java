package com.management.dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.management.db.MongoDBConnection;
import com.management.model.Student;
import org.bson.Document;
import com.mongodb.client.model.Filters;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    private MongoCollection<Document> collection;

    public StudentDAO() {
        MongoDatabase db = MongoDBConnection.getDatabase();
        this.collection = db.getCollection("students");
    }

    public void addStudent(Student student) {
        Document doc = new Document("rollNo", student.getRollNo())
                .append("name", student.getName())
                .append("email", student.getEmail())
                .append("course", student.getCourse());
        collection.insertOne(doc);
    }

    public void deleteStudentByRollNo(String rollNo) {
        collection.deleteOne(Filters.eq("rollNo", rollNo));
    }

    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        for (Document doc : collection.find()) {
            Student s = new Student(
                doc.getString("rollNo"),
                doc.getString("name"),
                doc.getString("email"),
                doc.getString("course")
            );
            s.setId(doc.getObjectId("_id"));
            students.add(s);
        }
        return students;
    }
}