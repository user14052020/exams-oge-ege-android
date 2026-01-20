package ru.egeapp2020.egeapp2020.activity;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.os.Environment;
import android.support.annotation.NonNull;
import android.support.design.widget.CoordinatorLayout;
import android.support.v4.app.ActivityCompat;
import android.support.v4.app.FragmentManager;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Random;

import butterknife.BindView;
import butterknife.ButterKnife;
import io.realm.Realm;
import io.realm.RealmResults;
import ru.egeapp2020.egeapp2020.R;
import ru.egeapp2020.egeapp2020.Utility;
import ru.egeapp2020.egeapp2020.activity.fragment.SplashFragmrnt;
import ru.egeapp2020.egeapp2020.model.db.Group;
import ru.egeapp2020.egeapp2020.model.db.Question;
import ru.egeapp2020.egeapp2020.model.db.Section;
import ru.egeapp2020.egeapp2020.model.db.Versions;

public class StartActivity extends AppCompatActivity {

    @BindView(R.id.tvStartTitle2)
    TextView tvStartTitle2;
    @BindView(R.id.tvStartTitle3)
    TextView tvStartTitle3;

    @BindView(R.id.clStart)
    CoordinatorLayout clStart;
    Realm realm;
//    Realm realm = Realm.getDefaultInstance();

    FragmentManager fragmentManager;
    Versions versions;
    Versions first;


    // Storage Permissions
    private static final int REQUEST_EXTERNAL_STORAGE = 1;
    private static String[] PERMISSIONS_STORAGE = {
            Manifest.permission.READ_EXTERNAL_STORAGE,
            Manifest.permission.WRITE_EXTERNAL_STORAGE
    };

    private void checkStoragePermissions(Activity activity) {
//         Check if we have write permission
        int permission = ActivityCompat.checkSelfPermission(activity, Manifest.permission.WRITE_EXTERNAL_STORAGE);

        if (permission != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(
                    activity,
                    PERMISSIONS_STORAGE,
                    REQUEST_EXTERNAL_STORAGE
            );
        }
    }




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_start);

        fragmentManager = getSupportFragmentManager();

        runSplash();
//        -- init db
//        checkStoragePermissions(this);
//        checkGroup();
//        checkSection();
//        initDBAssets();
//        -- save to db.realm
//        backup();

        ButterKnife.bind(this);



//            Intent intent = new Intent(StartActivity.this, TestActivity.class);
//            startActivity(intent);



//
//        Random r = new Random();
//        if (r.nextInt(2) == 1) {
//            tvStartTitle2.setText(getResources().getString(R.string.title_start_2));
//        } else {
//            tvStartTitle2.setText(getResources().getString(R.string.title_start_3));
//        }

//        backup();

//        if (realm.where(Question.class).count() < 780) { // total 780
//            initDBAssets();
//        } else {
//            start();
//        }





    }


    public void runSplash() {
        SplashFragmrnt splashFragmrnt = new SplashFragmrnt();
        fragmentManager.beginTransaction().replace(R.id.clStart, splashFragmrnt)
                .addToBackStack(null).commit();
    }

//    public class InitApp extends AsyncTask<Void, Void, Void> {
//
//        Activity activity;
//
//        public InitApp(Activity activity) {
//            this.activity = activity;
//        }
//
//        @Override
//        protected Void doInBackground(Void... a) {
//
////            try {
////                Thread.sleep(100);
//
////                runOnUiThread(new Runnable() {
////
////                    @Override
////                    public void run() {
////                        checkStoragePermissions(activity);
////                        if (realm.where(Question.class).count() < 780) { // total 780
////                            initDBAssets();
////                        } else {
////                            start();
////                        }
////                    }
////                });
//
////            } catch (InterruptedException e) {
////                e.printStackTrace();
////            }
//            return null;
//        }
//
//        @Override
//        protected void onPostExecute(Void aVoid) {
//            checkStoragePermissions(activity);
//            if (realm.isClosed()) realm = Realm.getDefaultInstance();
//            if (realm.where(Question.class).count() < 780) { // total 780
//                initDBAssets();
//            } else {
//                start();
//            }
//            super.onPostExecute(aVoid);
//
//        }
//    }

    public void init() {



//        db.collection("versions").get()
//                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
//                    @Override
//                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
//                        if (task.isSuccessful()) {
//                            for (QueryDocumentSnapshot document : task.getResult()) {
//                                versions = document.toObject(Versions.class);
//                                versions.setId(document.getId());
//                                first = realm.where(Versions.class).findFirst();
//
//                                //Обновляем заголовок всегда
//                                if (first != null && versions != null) {
//                                    realm.beginTransaction();
//                                    first.setTitle(versions.getTitle());
//                                    realm.insertOrUpdate(first);
//                                    realm.commitTransaction();
//                                }
//
////                                checkGroup();
////                                checkSection();
//
//
////                                if (realm.where(Question.class).count() < 780) { // total 780
////                                    initDBAssets();
////                                } else {
////                                    start();
////                                }
//
//
////                                long count = realm.where(Question.class).count();
//////                                  RealmResults<Question> all = realm.where(Question.class).findAll();
////                                if (count == 0) { // total 780
////                                    getGroups();
////                                } else {
////                                    start();
////                                }
////                                if (first == null) {
////                                    tvStartTitle3.setText(getString(R.string.title_firsttime));
////                                } else {
////                                    tvStartTitle3.setText(first.getTitle());
////                                }
////
////
////                                if (first == null || first.getVersion() < versions.getVersion()){
////                                    tvStartTitle3.setText(getResources().getString(R.string.title_load_new));
////                                    getGroups();
////                                } else {
////                                    start();
////                                }
//
//                            }
//                        } else {
//                            System.out.println(task.getException());
//                            start();
//                        }
//                        System.out.println("VERSION COMPLETED");
//
//                    }
//                });


    }

    private void checkGroup() {

        if (realm.where(Group.class).count() == 0) {
            Group group = new Group();
            group.setId("0");
            group.setTasks(20);
            group.setForOrder(0);
            group.setTitle("Профиль");
            realm.beginTransaction();
            realm.insertOrUpdate(group);
            realm.commitTransaction();
            group = new Group();
            group.setId("1");
            group.setTasks(20);
            group.setForOrder(1);
            group.setTitle("База");
            realm.beginTransaction();
            realm.insertOrUpdate(group);
            realm.commitTransaction();
        }


    }
//
    private void checkSection() {

        if (realm.where(Section.class).count() == 0) {
            String[] group0 = {"Простейшие текстовые задачи", "Чтение графиков и диаграмм", "Квадратная решётка, координатная плоскость"
                    , "Начала теории вероятностей", "Простейшие уравнения", "Планиметрия", "Производная и первообразная"
                    , "Стереометрия", "Вычисления и преобразования", "Задачи с прикладным содержанием", "Текстовые задачи"
                    , "Наибольшее и наименьшее значение функций", "Уравнения", "Стереометрическая задача", "Неравенства"
                    , "Планиметрическая задача", "Финансовая математика", "Задача с параметром", "Числа и их свойства"};

            for (int i = 0; i < 19; i++) {
                Section section = new Section();
                section.setGroup(0);
                section.setId("0_" + i);
                section.setSection(group0[i]);
                section.setTask(i);
                realm.beginTransaction();
                realm.insertOrUpdate(section);
                realm.commitTransaction();
            }

            String[] group1 = {"Вычисления", "Вычисления", "Простейшие текстовые задачи"
                    , "Преобразования выражений", "Вычисления и преобразования", "Простейшие текстовые задачи"
                    , "Простейшие уравнения", "Прикладная геометрия", "Размеры и единицы измерения"
                    , "Начала теории вероятностей", "Чтение графиков и диаграмм", "Выбор оптимального варианта"
                    , "Стереометрия", "Анализ графиков и диаграмм", "Планиметрия", "Задачи по стереометрии"
                    , "Неравенства", "Анализ утверждений", "Числа и их свойства", "Задачи на смекалку"};


            for (int i = 0; i < 20; i++) {
                Section section = new Section();
                section.setGroup(1);
                section.setId("1_" + i);
                section.setSection(group1[i]);
                section.setTask(i);
                realm.beginTransaction();
                realm.insertOrUpdate(section);
                realm.commitTransaction();
            }


        }

    }

//    private void getGroups() {
//
//    }
//
//    private void getSections() {
//
//    }

    private void getQuestions() {
        System.out.println("here");


//        db.collection("tasks").get()
//                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
//                    @Override
//                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
//                        if (task.isSuccessful()) {
//                            float add = 100f / task.getResult().size();
//                            int i = 2;
//                            for (QueryDocumentSnapshot document : task.getResult()) {
//                                Question question = new Question();
//                                question.setId(document.getId());
//                                question.setAnswer((String) document.getData().get(Question.ANSWER));
//                                question.setLink((String) document.getData().get(Question.LINK));
//                                question.setText((String) document.getData().get(Question.TEXT));
//                                question.setGroup((long) document.getData().get(Question.GROUP));
//                                question.setTask((long) document.getData().get(Question.TASK));
//                                question.setNumber((long) document.getData().get(Question.NUMBER));
//                                realm.beginTransaction();
//                                realm.insertOrUpdate(question);
//                                realm.commitTransaction();
//
//                            }
//                            realm.beginTransaction();
//                            realm.insertOrUpdate(versions);
//                            realm.commitTransaction();
//                        } else {
//                            System.out.println(task.getException());
//                        }
//                        System.out.println("QUESTIONS COMPLETED");
//                        start();
//                    }
//                });
    }

//    public void start() {
//        realm.close();
//        new Utility.UpdateQuestions().execute();
//        Intent intent = new Intent(StartActivity.this, MainActivity.class);
//        startActivity(intent);
//    }


    public void initDBAssets() {

//        realm.beginTransaction();
//        realm.delete(Question.class);
//        realm.commitTransaction();

//        restore();


        BufferedReader reader = null;


        try {
            for (int i = 0; i <= 1; i++) {
                reader = new BufferedReader(
                        new InputStreamReader(getAssets().open("init" + i + ".db")));

                // do reading, usually loop until end of file reading
                String mLine;
                int counter = 0;
                Question question = null;
                while ((mLine = reader.readLine()) != null) {
//                System.out.println(mLine);
                    switch (counter) {
                        case 0:
                            question = new Question();
                            question.setGroup(Long.valueOf(mLine));
                            break;
                        case 1:
                            question.setTask(Long.valueOf(mLine));
                            break;
                        case 2:
                            question.setNumber(Long.valueOf(mLine));
                            break;
                        case 3:
                            question.setText(mLine);
                            break;
                        case 4:
                            question.setLink(mLine);
                            break;
                        case 5:
                            question.setAnswer(mLine);
                            break;
                        case 6:
                            if (!mLine.isEmpty()) {
                                question.setAnswer0(mLine);
                            }
                            break;
                        case 7:
                            if (!mLine.isEmpty()) {
                                question.setAnswer1(mLine);
                            }
                            break;
                        case 8:
                            if (!mLine.isEmpty()) {
                                question.setAnswer2(mLine);
                            }
                            break;
                        case 9:
                            if (!mLine.isEmpty()) {
                                question.setAnswer3(mLine);
                            }
                            break;
                        case 10:
                            if (!mLine.isEmpty()) {
                                question.setAnswer4(mLine);
                            }
                            break;
                        case 11:
                            if (!mLine.isEmpty()) {
                                question.setAnswer5(mLine);
                            }
                            break;
                        case 12:
                            if (!mLine.isEmpty()) {
                                question.setAnswer6(mLine);
                            }
                            break;
                        case 13:
                            if (!mLine.isEmpty()) {
                                question.setAnswer7(mLine);
                            }
                            break;
                        case 14:
                            if (!mLine.isEmpty()) {
                                question.setAnswer8(mLine);
                            }
                            break;
                    }
                    counter++;
                    if (counter == 15) {
                        realm.beginTransaction();
                        realm.insertOrUpdate(question);
                        realm.commitTransaction();
                        counter = 0;
                    }


                }
            }

        } catch (IOException e) {
            //log the exception
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    //log the exception
                }
            }
        }
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }

    public void backup() {

        try {
            // create a backup file
            File exportRealmFile;
            exportRealmFile = new File(EXPORT_REALM_PATH, EXPORT_REALM_FILE_NAME);

            // if backup file already exists, delete it
            exportRealmFile.delete();

            // copy current realm to backup file
            realm.writeCopyTo(exportRealmFile);

        } catch (Exception e) {
            e.printStackTrace();
        }
        realm.close();
    }

    private File EXPORT_REALM_PATH = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
    private String EXPORT_REALM_FILE_NAME = "db.realm";
    private String IMPORT_REALM_FILE_NAME = "default.realm";

    public void restore() {
        String restoreFilePath = EXPORT_REALM_PATH + "/" + EXPORT_REALM_FILE_NAME;

        copyBundledRealmFile(restoreFilePath, IMPORT_REALM_FILE_NAME);

        Log.d("REALM", "Data restore is done");
    }

    private String copyBundledRealmFile(String oldFilePath, String outFileName) {
        try {
//            InputStream open = getAssets().open("db.realm");
            File file = new File(this.getApplicationContext().getFilesDir(), outFileName);

            FileOutputStream outputStream = new FileOutputStream(file);

//            FileInputStream inputStream = new FileInputStream(new File(oldFilePath));
            InputStream inputStream = getAssets().open("db.realm");

            byte[] buf = new byte[1024];
            int bytesRead;
            while ((bytesRead = inputStream.read(buf)) > 0) {
                outputStream.write(buf, 0, bytesRead);
            }
            outputStream.close();
            return file.getAbsolutePath();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

}
