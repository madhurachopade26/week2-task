package com.welntern.jdbc.main;

import com.welntern.jdbc.dao.StudentDao;

public class JdbcDemoApp {
    public static void main(String[] args) {
        StudentDao dao = new StudentDao();
        dao.createTable();

        int id = dao.insertRecord("Ananya Kulkarni", "ananya@example.com", 8.95);
        System.out.println("Inserted ID: " + id);

        System.out.println("All records after INSERT:");
        dao.getAllRecords().forEach(System.out::println);

        boolean updated = dao.updateRecord(id, 9.15);
        System.out.println("Updated: " + updated);

        System.out.println("All records after UPDATE:");
        dao.getAllRecords().forEach(System.out::println);

        boolean deleted = dao.deleteRecord(id);
        System.out.println("Deleted: " + deleted);
    }
}