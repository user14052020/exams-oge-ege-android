package ru.egeapp2020.egeapp2020.model;

public class SectionItem implements Item {

    private String title;
    private long counter;
    private int type;
    private long task;
    private long group;

    private boolean showCounter;

    public SectionItem(long group,  long task, String title, long counter, int type, boolean showCounter) {
        this.task = task;
        this.title = title;
        this.counter = counter;
        this.type = type;
        this.group = group;
        this.showCounter = showCounter;
    }

    @Override
    public boolean isHeader() {
        return false;
    }

    public String getTitle() {
        return title;
    }

    public long getCounter() {
        return counter;
    }

    public int getType() {
        return type;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setCounter(long counter) {
        this.counter = counter;
    }

    public void setType(int type) {
        this.type = type;
    }

    public long getTask() {
        return task;
    }

    public void setTask(long task) {
        this.task = task;
    }

    public long getGroup() {
        return group;
    }

    public void setGroup(long group) {
        this.group = group;
    }

    public boolean isShowCounter() {
        return showCounter;
    }

    public void setShowCounter(boolean showCounter) {
        this.showCounter = showCounter;
    }
}
