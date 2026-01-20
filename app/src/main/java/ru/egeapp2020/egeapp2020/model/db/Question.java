package ru.egeapp2020.egeapp2020.model.db;

import io.realm.RealmObject;
import io.realm.annotations.Ignore;
import io.realm.annotations.PrimaryKey;

public class Question extends RealmObject {
//    @PrimaryKey
//    private String id;
    private String answer;
    private String link;
    private String text;
    private String answer0; //скрин ответа
    private String answer1; //скрины решений вместо видеорешений
    private String answer2;
    private String answer3;
    private String answer4;
    private String answer5;
    private String answer6;
    private String answer7;
    private String answer8;

    private long group;
    private long task;
    private long number;
    private long version = 1l;

    private boolean favorited;
    private boolean error;
    private boolean correct;

    @Ignore
    public static final String ANSWER = "question_answer";
    public static final String LINK = "question_link";
    public static final String NUMBER = "question_number";
    public static final String TEXT = "question_text";
    public static final String GROUP = "group";
    public static final String TASK = "task";
    public static final String ANSWER0 = "question_answer_0";
    public static final String ANSWER1 = "question_answer_1";
    public static final String ANSWER2 = "question_answer_2";
    public static final String ANSWER3 = "question_answer_3";
    public static final String ANSWER4 = "question_answer_4";
    public static final String ANSWER5 = "question_answer_5";
    public static final String ANSWER6 = "question_answer_6";
    public static final String ANSWER7 = "question_answer_7";
    public static final String ANSWER8 = "question_answer_8";
    public static final String VERSION = "version";

//    public String getId() {
//        return id;
//    }
//
//    public void setId(String id) {
//        this.id = id;
//    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public long getGroup() {
        return group;
    }

    public void setGroup(long group) {
        this.group = group;
    }

    public long getTask() {
        return task;
    }

    public void setTask(long task) {
        this.task = task;
    }

    public long getNumber() {
        return number;
    }

    public void setNumber(long number) {
        this.number = number;
    }

    public boolean isFavorited() {
        return favorited;
    }

    public void setFavorited(boolean favorited) {
        this.favorited = favorited;
    }

    public boolean isError() {
        return error;
    }

    public void setError(boolean error) {
        this.error = error;
    }

    public boolean isCorrect() {
        return correct;
    }

    public void setCorrect(boolean correct) {
        this.correct = correct;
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

    public String getAnswer0() {
        return answer0;
    }

    public void setAnswer0(String answer0) {
        this.answer0 = answer0;
    }

    public void setAnswer4(String answer4) {
        this.answer4 = answer4;
    }

    public long getVersion() {
        return version;
    }

    public void setVersion(long version) {
        this.version = version;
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
