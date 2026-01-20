package ru.egeapp2020.egeapp2020.model;

public class SectionHeaderItem implements Item {

    private String title;

    public SectionHeaderItem(String title) {
        this.title = title;
    }

    @Override
    public boolean isHeader() {
        return true;
    }

    public String getTitle() {
        return title;
    }
}
