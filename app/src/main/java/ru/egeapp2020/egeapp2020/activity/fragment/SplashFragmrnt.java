package ru.egeapp2020.egeapp2020.activity.fragment;


import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.support.v4.app.ActivityCompat;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.firebase.firestore.FirebaseFirestore;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;

import io.realm.Realm;
import ru.egeapp2020.egeapp2020.R;
import ru.egeapp2020.egeapp2020.Utility;
import ru.egeapp2020.egeapp2020.activity.MainActivity;
import ru.egeapp2020.egeapp2020.activity.StartActivity;
import ru.egeapp2020.egeapp2020.model.db.Question;

/**
 * A simple {@link Fragment} subclass.
 */
public class SplashFragmrnt extends Fragment {


    FirebaseFirestore db;
    Realm realm = Realm.getDefaultInstance();



    public SplashFragmrnt() {
        db = FirebaseFirestore.getInstance();
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        new SplashTask().execute();
        return inflater.inflate(R.layout.fragment_splash_fragmrnt, container, false);
    }

    class SplashTask extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                TimeUnit.SECONDS.sleep(2);
                while (getActivity() == null) {
                    TimeUnit.SECONDS.sleep(1);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }



            return null;
        }
        @Override
        protected void onPostExecute(Void aVoid) {

            if (realm.isClosed()) realm = Realm.getDefaultInstance();
            if (realm.where(Question.class).count() < 780) { // total 780
               restore();
            } else {
                start();
            }

            super.onPostExecute(aVoid);

        }
    }

    public void start() {
        realm.close();
        new Utility.UpdateQuestions().execute();

        if (getActivity() != null) {
            Intent intent = new Intent(getActivity(), MainActivity.class);
            startActivity(intent);
        }

        getActivity().getSupportFragmentManager().popBackStack();
    }

    private String IMPORT_REALM_FILE_NAME = "default.realm";

    public void restore() {

        copyBundledRealmFile( IMPORT_REALM_FILE_NAME);

        Log.d("REALM", "Data restore is done");
        start();
    }

    private String copyBundledRealmFile(String outFileName) {
        try {
//            InputStream open = getAssets().open("db.realm");
            File file = new File(getActivity().getApplicationContext().getFilesDir(), outFileName);

            FileOutputStream outputStream = new FileOutputStream(file);

//            FileInputStream inputStream = new FileInputStream(new File(oldFilePath));
            InputStream inputStream = getActivity().getAssets().open("db.realm");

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
