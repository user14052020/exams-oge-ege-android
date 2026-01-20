package ru.egeapp2020.egeapp2020.activity;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.support.annotation.NonNull;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.DividerItemDecoration;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.Toast;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import io.realm.Realm;
import io.realm.RealmResults;
import ru.egeapp2020.egeapp2020.R;
import ru.egeapp2020.egeapp2020.model.Item;
import ru.egeapp2020.egeapp2020.adapter.SectionListAdapter;
import ru.egeapp2020.egeapp2020.model.SectionHeaderItem;
import ru.egeapp2020.egeapp2020.model.SectionItem;
import ru.egeapp2020.egeapp2020.model.db.Group;
import ru.egeapp2020.egeapp2020.model.db.Question;

public class MainActivity extends AppCompatActivity implements SectionListAdapter.OnItemClick {

    Realm realm = Realm.getDefaultInstance();
    SectionListAdapter customAdapter;

    @BindView(R.id.rv)
    RecyclerView rv;

    @BindView(R.id.toolbar)
    Toolbar toolbar;


    //TODO непонятно, зачем тут "отключать" действие кнопки "назад"... ???

    /*@Override
    public void onBackPressed() {

    }
    */

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ButterKnife.bind(this);

        RealmResults<Group> groups = realm.where(Group.class).sort("forOrder").findAll();

        initToolbar();

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(MainActivity.this);
        rv.setLayoutManager(linearLayoutManager);
        rv.setHasFixedSize(true);
        customAdapter = new SectionListAdapter(getDataSource(), getApplicationContext(), this);
        rv.addItemDecoration(new DividerItemDecoration(rv.getContext(), DividerItemDecoration.VERTICAL));
        rv.setAdapter(customAdapter);

    }

    private List<Item> getDataSource(){
        List<Item> data = new ArrayList<Item>();
        RealmResults<Group> groups = realm.where(Group.class).sort("forOrder").findAll();

        for (Group group : groups) {
            long favorites = realm.where(Question.class).equalTo("group", Integer.parseInt(group.getId()))
                    .equalTo("favorited", true).count();
            long errors = realm.where(Question.class).equalTo("group", Integer.parseInt(group.getId()))
                    .equalTo("error", true).count();
            data.add(new SectionHeaderItem(group.getTitle().toUpperCase()));
            data.add(new SectionItem(Integer.valueOf(group.getId()), 0,"Варианты ФИПИ", 0, 0, false));
            data.add(new SectionItem(Integer.valueOf(group.getId()), 0,"По заданиям", 0, 1, false));
            data.add(new SectionItem(Integer.valueOf(group.getId()), 0,"Избранное", favorites, 2, true));
            data.add(new SectionItem(Integer.valueOf(group.getId()), 0,"Ошибки", errors, 3, true));
            data.add(new SectionItem(Integer.valueOf(group.getId()), 0,"Репетитор по Skype", 0, 4, false));
//            data.add(new SectionItem(Integer.valueOf(group.getId()), 0,"Варианты прошлых лет", 0, 4, false));
//            data.add(new SectionItem(Integer.valueOf(group.getId()), 0,"Демоверсия 2020 года", 0, 5, false));
        }
//        data.add(new SectionHeaderItem(""));
        return data;
    }

    private void initToolbar() {
        toolbar.setTitle(getResources().getString(R.string.title_menu));
    }
    private Dialog dialogtelegram;
    Context context;

    @Override
    public void onItemClick(@NonNull Item item) {
        if (!item.isHeader()) {
            SectionItem sectionItem = (SectionItem) item;
            if (sectionItem.getType() == 0 || sectionItem.getType() == 1) {
                Intent intent = new Intent(MainActivity.this, SectionActivity.class);
                intent.putExtra("item", item);
                startActivityForResult(intent, REQUEST_CODE_MAIN);
            } else if (sectionItem.getType() == 2) {
                Intent intent = new Intent(MainActivity.this, TaskActivity.class);
                intent.putExtra("item", item);
                startActivityForResult(intent, REQUEST_CODE_FAVORITE);
            } else if (sectionItem.getType() == 3) {
                Intent intent = new Intent(MainActivity.this, TaskActivity.class);
                intent.putExtra("item", item);
                startActivityForResult(intent, REQUEST_CODE_MAIN);
            } else if (sectionItem.getType() == 4) {
                ///////////////////////////////////////////
                dialogt();
                //////////////////////////////////////////
            }
        }
    }


        public void dialogt () {
            dialogtelegram = new Dialog(MainActivity.this);
            dialogtelegram.getWindow().requestFeature(Window.FEATURE_NO_TITLE);
            dialogtelegram.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
            dialogtelegram.setContentView(R.layout.custom_dialog_telegram);
            dialogtelegram.setCancelable(true);
            dialogtelegram.setCanceledOnTouchOutside(true);
            dialogtelegram.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialogtelegram.show();
            Button btnone = (Button) dialogtelegram.findViewById(R.id.btn1);
            btnone.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent sendIntent = new Intent();
                    sendIntent.setAction(Intent.ACTION_VIEW);
                    String url = "https://api.whatsapp.com/send?phone=" + "79771340531" + "&text=Здравствуйте! Я хочу записаться на занятие!";
                    sendIntent.setData(Uri.parse(url));
                    startActivity(sendIntent);
                }
            });

            Button btntwo = (Button) dialogtelegram.findViewById(R.id.btn2);
            btntwo.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse("http://telegram.me/matesha2020"));
                    String str = "org.telegram.messenger";
                    if (MainActivity.isAppAvailable2(MainActivity.this.getApplicationContext(), str)) {
                        intent.setPackage(str);
                    }
                    MainActivity.this.startActivity(intent);
                }
            });
        }

    @SuppressLint("WrongConstant")
    public static boolean isAppAvailable2(Context context11, String str) {
        try {
            context11.getPackageManager().getPackageInfo(str, 1);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static final int REQUEST_CODE_MAIN = 100;
        public static final int REQUEST_CODE_FAVORITE = 103;
        @Override
        protected void onActivityResult ( int requestCode, int resultCode, Intent data){
            super.onActivityResult(requestCode, resultCode, data);
//        callbackManager.onActivityResult(requestCode, resultCode, data);
            customAdapter.changeDataSet(getDataSource());
//        if(requestCode == REQUEST_CODE_FAVORITE){
//            customAdapter.changeDataSet(getDataSource());
//        }
//        else if (resultCode == RESULT_OK) {
//            customAdapter.changeDataSet(getDataSource());
//        }
        }

    }

