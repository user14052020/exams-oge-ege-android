package ru.egeapp2020.egeapp2020.model.db;

import io.realm.RealmObject;
import io.realm.annotations.PrimaryKey;

public class Group extends RealmObject {
    @PrimaryKey
    private String id;
    private String title;
    private long tasks;
    private long forOrder;

//    private int favorits;
//    private int errors;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public long getTasks() {
        return tasks;
    }

    public void setTasks(long tasks) {
        this.tasks = tasks;
    }

    public long getForOrder() {
        return forOrder;
    }

    public void setForOrder(long forOrder) {
        this.forOrder = forOrder;
    }

//    public int getFavorits() {
//        return favorits;
//    }
//
//    public void setFavorits(int favorits) {
//        this.favorits = favorits;
//    }
//
//    public int getErrors() {
//        return errors;
//    }
//
//    public void setErrors(int errors) {
//        this.errors = errors;
//    }
}
