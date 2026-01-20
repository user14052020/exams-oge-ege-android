package ru.egeapp2020.egeapp2020.activity;

import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.DividerItemDecoration;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.view.View;

import com.google.android.gms.tasks.Task;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import io.realm.Realm;
import io.realm.RealmResults;
import ru.egeapp2020.egeapp2020.R;
import ru.egeapp2020.egeapp2020.adapter.SectionListAdapter;
import ru.egeapp2020.egeapp2020.model.Item;
import ru.egeapp2020.egeapp2020.model.SectionHeaderItem;
import ru.egeapp2020.egeapp2020.model.SectionItem;
import ru.egeapp2020.egeapp2020.model.db.Group;
import ru.egeapp2020.egeapp2020.model.db.Question;
import ru.egeapp2020.egeapp2020.model.db.Section;

public class SectionActivity extends AppCompatActivity implements SectionListAdapter.OnItemClick {

    Realm realm = Realm.getDefaultInstance();

    @BindView(R.id.rv)
    RecyclerView rv;

    @BindView(R.id.toolbar)
    Toolbar toolbar;

    private SectionItem item;
    private SectionListAdapter customAdapter;
    private List<Item> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_section);

        ButterKnife.bind(this);
        Intent intent = getIntent();
        item = (SectionItem) intent.getSerializableExtra("item");

        if (item == null){
            intent = new Intent();
            setResult(RESULT_CANCELED, intent);
            finish();
        }

        initToolbar();



        updateList();

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(SectionActivity.this);
        rv.setLayoutManager(linearLayoutManager);
        rv.setHasFixedSize(true);
        customAdapter = new SectionListAdapter(list, getApplicationContext(), this);
        rv.addItemDecoration(new DividerItemDecoration(rv.getContext(), DividerItemDecoration.VERTICAL));
        rv.setAdapter(customAdapter);
    }

    //получаем смешанные варианты
    private List<Item> getDataSource1(){
        List<Item> data = new ArrayList<Item>();
        data.add(new SectionHeaderItem(""));
        for (int i = 0; i < 20; i++) {
            long count = realm.where(Question.class).equalTo("group", item.getGroup())
                    .equalTo("number", (i+1))
                    .equalTo("correct", true).count();
            data.add(new SectionItem(item.getGroup(), i,"Вариант "+(i+1), count, 0, true));
        }

        return data;
    }

    //получаем по заданиям
    private List<Item> getDataSource2(){
        List<Item> data = new ArrayList<Item>();
        RealmResults<Section> sections = realm.where(Section.class).equalTo("group", item.getGroup()).sort("task").findAll();

        data.add(new SectionHeaderItem(""));
        for (Section section : sections) {

            long count = realm.where(Question.class).equalTo("group", item.getGroup())
                    .equalTo("task", section.getTask())
                    .equalTo("correct", true).count();
            data.add(new SectionItem(section.getGroup(), section.getTask(),  section.getSection(), count, 1, false));
        }



        return data;
    }

    private void updateList(){
        if(item.getType() == 0) {
            list = getDataSource1();

        } else if(item.getType() == 1) {
            list = getDataSource2();
        } else {
            finish();
        }
    }

    private void initToolbar() {
        toolbar.setTitle(item.getTitle());
        toolbar.setNavigationIcon(getResources().getDrawable(R.drawable.icon_chevron_left));
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent();
                setResult(RESULT_OK, intent);
                finish();
            }
        });
    }

    @Override
    public void onItemClick(@NonNull Item item) {
        if (!item.isHeader()) {
            TaskActivity.videoMode = false;
            TaskActivity.mExoPlayerFullscreen = false;
            Intent intent = new Intent(SectionActivity.this, TaskActivity.class);
            intent.putExtra("item", item);
            startActivityForResult(intent, REQUEST_CODE_SECTION);
        }
    }

    public static final int REQUEST_CODE_SECTION = 101;

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
//        callbackManager.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            updateList();
            customAdapter.changeDataSet(list);
        }
    }
}
