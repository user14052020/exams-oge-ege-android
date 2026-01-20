package ru.egeapp2020.egeapp2020.model;

public class StatisticsHeaderItem implements Item {

    private String title;
    private String time;
    private String correctAnswer;

    public StatisticsHeaderItem(String title, String time, String correctAnswer) {
        this.title = title;
        this.time = time;
        this.correctAnswer = correctAnswer;
    }

    @Override
    public boolean isHeader() {
        return true;
    }

    public String getTitle() {
        return title;
    }

    public String getTime() {
        return time;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }
}
