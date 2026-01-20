package ru.egeapp2020.egeapp2020.model.db;

import io.realm.RealmObject;
import io.realm.annotations.PrimaryKey;

public class Versions extends RealmObject {

    @PrimaryKey
    private String id;
    private String title;
    private long version;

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

    public long getVersion() {
        return version;
    }

    public void setVersion(long version) {
        this.version = version;
    }
}
