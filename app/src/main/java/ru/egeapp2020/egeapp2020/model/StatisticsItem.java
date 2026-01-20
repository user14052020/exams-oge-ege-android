package ru.egeapp2020.egeapp2020.model;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.List;

public class StatisticsItem implements Item {

    private long number;
    private int status; //0 - correct, 1 - incorrect, 2 - neutral
    private boolean favorited;
    private boolean zoomed;
    private String yourAnswer;
    private String[] correctAnswer;
    private String correctAnswerString;
    private String url;
    private String img;
    private long task;
    private String answer0, answer1, answer2, answer3, answer4, answer5, answer6, answer7, answer8;
    private long group;

    private int index;

    public StatisticsItem() {
    }

    public StatisticsItem(long number, int status, String yourAnswer, String[] correctAnswer, String url) {
        this.number = number;
        this.status = status;
        this.yourAnswer = yourAnswer;
        this.correctAnswer = correctAnswer;
        this.url = url;
    }

    @Override
    public boolean isHeader() {
        return false;
    }

    public long getNumber() {
        return number;
    }

    public int getStatus() {
        return status;
    }

    public String getYourAnswer() {
        return yourAnswer;
    }


    public String getUrl() {
        return url;
    }

    public void setNumber(long number) {
        this.number = number;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setYourAnswer(String yourAnswer) {
        this.yourAnswer = yourAnswer;
    }

    public String[] getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(String[] correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public boolean isFavorited() {
        return favorited;
    }

    public void setFavorited(boolean favorited) {
        this.favorited = favorited;
    }

    public boolean isZoomed() {
        return zoomed;
    }

    public void setZoomed(boolean zoomed) {
        this.zoomed = zoomed;
    }

    public long getTask() {
        return task;
    }

    public void setTask(long task) {
        this.task = task;
    }

    public String getAnswer0() {
        return answer0;
    }

    public void setAnswer0(String answer0) {
        this.answer0 = answer0;
    }

    public String getAnswer1() {
        return answer1;
    }

    public void setAnswer1(String answer1) {
        this.answer1 = answer1;
    }

    public String getAnswer2() {
        return answer2;
    }

    public void setAnswer2(String answer2) {
        this.answer2 = answer2;
    }

    public String getAnswer3() {
        return answer3;
    }

    public void setAnswer3(String answer3) {
        this.answer3 = answer3;
    }

    public String getAnswer4() {
        return answer4;
    }

    public void setAnswer4(String answer4) {
        this.answer4 = answer4;
    }

    public String getCorrectAnswerString() {
        return correctAnswerString;
    }

    public void setCorrectAnswerString(String correctAnswerString) {
        this.correctAnswerString = correctAnswerString;
    }

    public long getGroup() {
        return group;
    }

    public void setGroup(long group) {
        this.group = group;
    }

    public String getAnswer5() {
        return answer5;
    }

    public void setAnswer5(String answer5) {
        this.answer5 = answer5;
    }

    public String getAnswer6() {
        return answer6;
    }

    public void setAnswer6(String answer6) {
        this.answer6 = answer6;
    }

    public String getAnswer7() {
        return answer7;
    }

    public void setAnswer7(String answer7) {
        this.answer7 = answer7;
    }

    public String getAnswer8() {
        return answer8;
    }

    public void setAnswer8(String answer8) {
        this.answer8 = answer8;
    }
}
