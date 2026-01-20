package ru.egeapp2020.egeapp2020;

import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.support.annotation.NonNull;
import android.util.Log;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.concurrent.TimeUnit;

import io.realm.Realm;
import ru.egeapp2020.egeapp2020.model.db.Group;
import ru.egeapp2020.egeapp2020.model.db.Question;
import ru.egeapp2020.egeapp2020.model.db.Section;

public class Utility {

    public static boolean subscribe = true; // true - отключает проверку подписки

    public static class UpdateQuestions extends AsyncTask<Void, Void, Void> {

        FirebaseFirestore db = FirebaseFirestore.getInstance();
        Realm realm = Realm.getDefaultInstance();


        @Override
        protected Void doInBackground(Void... voids) {

            db.collection("groups").orderBy("forOrder").get()
                    .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                        @Override
                        public void onComplete(@NonNull Task<QuerySnapshot> task) {
                            if (task.isSuccessful()) {
                                for (QueryDocumentSnapshot document : task.getResult()) {
                                    Group group = document.toObject(Group.class);
                                    group.setId(document.getId());

                                    Group first = realm.where(Group.class).equalTo("forOrder", group.getForOrder()).findFirst();
                                    if (first!=null) {
                                        if (!first.getTitle().trim().equals(group.getTitle().trim())) {
                                            realm.beginTransaction();
                                            realm.insertOrUpdate(group);
                                            realm.commitTransaction();
                                        }
                                    } else {
                                        realm.beginTransaction();
                                        realm.insertOrUpdate(group);
                                        realm.commitTransaction();
                                    }

                                }
                                System.out.println("group");
                            } else {
                                System.out.println(task.getException());
                            }
//                        getSections();
                        }
                    });

            db.collection("sections").get()
                    .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                        @Override
                        public void onComplete(@NonNull Task<QuerySnapshot> task) {
                            if (task.isSuccessful()) {
                                for (QueryDocumentSnapshot document : task.getResult()) {
                                    Section section = document.toObject(Section.class);
                                    section.setId(document.getId());

                                    Section first = realm.where(Section.class).equalTo("group", section.getGroup()).and()
                                            .equalTo("task", section.getTask()).findFirst();
                                    if (first == null) {
                                        realm.beginTransaction();
                                        realm.insertOrUpdate(section);
                                        realm.commitTransaction();
                                    } else if (!first.getSection().trim().equals(section.getSection().trim())) {
                                        section.setId(first.getId());
                                        realm.beginTransaction();
                                        realm.insertOrUpdate(section);
                                        realm.commitTransaction();
                                    }

                                }
                                System.out.println("sections");
                            } else {
                                System.out.println(task.getException());
                            }
//                        initDBAssets();
                        }
                    });

            db.collection("tasks") .whereEqualTo("group", 0).get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {

                            for (QueryDocumentSnapshot document : task.getResult()) {
                                realm.beginTransaction();
                                long ver = (long) document.getData().get(Question.VERSION);
                                Question question = realm.where(Question.class)
                                        .equalTo("group", (long) document.getData().get(Question.GROUP))
                                        .equalTo("task", (long) document.getData().get(Question.TASK))
                                        .equalTo("number", (long) document.getData().get(Question.NUMBER)).findFirst();

                                if (ver==2){
                                    System.out.println(question);
                                }
                                System.out.println(ver);
                                if (question == null) {
                                    question = new Question();
                                    question.setAnswer((String) document.getData().get(Question.ANSWER));
                                    question.setLink((String) document.getData().get(Question.LINK));
                                    question.setText((String) document.getData().get(Question.TEXT));
                                    question.setGroup((long) document.getData().get(Question.GROUP));
                                    question.setTask((long) document.getData().get(Question.TASK));
                                    question.setNumber((long) document.getData().get(Question.NUMBER));
                                    question.setVersion((long) document.getData().get(Question.VERSION));
                                    question.setAnswer0((String) document.getData().get(Question.ANSWER0));
                                    question.setAnswer1((String) document.getData().get(Question.ANSWER1));
                                    question.setAnswer2((String) document.getData().get(Question.ANSWER2));
                                    question.setAnswer3((String) document.getData().get(Question.ANSWER3));
                                    question.setAnswer4((String) document.getData().get(Question.ANSWER4));
                                    question.setAnswer5((String) document.getData().get(Question.ANSWER5));
                                    question.setAnswer6((String) document.getData().get(Question.ANSWER6));
                                    question.setAnswer7((String) document.getData().get(Question.ANSWER7));
                                    question.setAnswer8((String) document.getData().get(Question.ANSWER8));

                                    realm.insertOrUpdate(question);
                                    realm.commitTransaction();
                                }  else if (question.getVersion() < ver) {
                                    Log.d("xml", "UPDATE FOR " + document.getData().get(Question.NUMBER) + "/" + String.valueOf(ver));
                                    question.setAnswer((String) document.getData().get(Question.ANSWER));
                                    question.setLink((String) document.getData().get(Question.LINK));
                                    question.setText((String) document.getData().get(Question.TEXT));
                                    question.setGroup((long) document.getData().get(Question.GROUP));
                                    question.setTask((long) document.getData().get(Question.TASK));
                                    question.setNumber((long) document.getData().get(Question.NUMBER));
                                    question.setVersion((long) document.getData().get(Question.VERSION));
                                    question.setAnswer0((String) document.getData().get(Question.ANSWER0));
                                    question.setAnswer1((String) document.getData().get(Question.ANSWER1));
                                    question.setAnswer2((String) document.getData().get(Question.ANSWER2));
                                    question.setAnswer3((String) document.getData().get(Question.ANSWER3));
                                    question.setAnswer4((String) document.getData().get(Question.ANSWER4));
                                    question.setAnswer5((String) document.getData().get(Question.ANSWER5));
                                    question.setAnswer6((String) document.getData().get(Question.ANSWER6));
                                    question.setAnswer7((String) document.getData().get(Question.ANSWER7));
                                    question.setAnswer8((String) document.getData().get(Question.ANSWER8));

                                    realm.insertOrUpdate(question);
                                    realm.commitTransaction();
                                } else {
                                    realm.cancelTransaction();
                                }

//                                Question question = new Question();
////                                question.setId(document.getId());
//                                question.setAnswer((String) document.getData().get(Question.ANSWER));
//                                question.setLink((String) document.getData().get(Question.LINK));
//                                question.setText((String) document.getData().get(Question.TEXT));
//                                question.setGroup((long) document.getData().get(Question.GROUP));
//                                question.setTask((long) document.getData().get(Question.TASK));
//                                question.setNumber((long) document.getData().get(Question.NUMBER));
//                                realm.beginTransaction();
//                                realm.insertOrUpdate(question);
//                                realm.commitTransaction();


                            }

                        } else {
                            Log.d("xml", task.getException().toString());
                        }
                        Log.d("xml", "QUESTIONS COMPLETED");

                    }
                });
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);

        }

    }

    public static Bitmap scaleDown(Bitmap realImage, float maxImageSize,
                                   boolean filter) {
        if (realImage != null) {
            float ratio = Math.min(
                    (float) maxImageSize / realImage.getWidth(),
                    (float) maxImageSize / realImage.getHeight());
            int width = Math.round((float) ratio * realImage.getWidth());
            int height = Math.round((float) ratio * realImage.getHeight());

            realImage = Bitmap.createScaledBitmap(realImage, width,
                    height, filter);
        } else {
            System.out.println("empty!");
        }
        return realImage;
    }

}
