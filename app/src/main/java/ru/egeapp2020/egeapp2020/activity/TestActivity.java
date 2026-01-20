package ru.egeapp2020.egeapp2020.activity;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ScrollView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;

import butterknife.BindView;
import butterknife.ButterKnife;
import io.realm.Realm;
import ru.egeapp2020.egeapp2020.R;
import ru.egeapp2020.egeapp2020.Utility;
import ru.egeapp2020.egeapp2020.model.db.Question;

public class TestActivity extends AppCompatActivity {

    @BindView(R.id.btnTest)
    Button btnTest;

    @BindView(R.id.ivTask)
    ImageView ivTask;

    Realm realm = Realm.getDefaultInstance();
    ScrollView scrollView;

    @Override
    protected void onDestroy() {
//        if (bm1 != null && !bm1.isRecycled()) {
//            bm1.recycle();
//            bm1 = null;
//        }


//        ivTask.setImageBitmap(null);
//        Glide.get(this).clearMemory();
////        Glide.get(this).clearDiskCache();
//        BitmapPool bitmapPool = Glide.get(this).getBitmapPool();
//        Log.d("log", String.valueOf(bitmapPool.getMaxSize()));
//        bitmapPool.clearMemory();
//        System.gc();
        super.onDestroy();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_test);
        ButterKnife.bind(this);
        scrollView = (ScrollView) findViewById(R.id.scrollView);
        btnTest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

        scrollView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                // Ready, move up
                scrollView.fullScroll(View.FOCUS_UP);
            }
        });

        Question first = realm.where(Question.class)
                .equalTo("group", 0)
                .and()
                .equalTo("task", 13)
                .and()
                .equalTo("number", 15)
                .findFirst();

        loadImage(first.getText(), ivTask);


    }

    Bitmap bm1;

    private void loadImage(String str, ImageView iv) {
        String png = str.replace("data:image/png;base64,", "");
        png = png.replace("data:image/jpeg;base64,", "");
        png = png.replace("data:image/jpg;base64,", "");
        byte[] decodedString = Base64.decode(png, Base64.NO_WRAP);
        png = "";
        if (decodedString != null && decodedString.length != 0) {

//            Glide.with(this)
//                    .asBitmap()
//                    .load(decodedString)
//                    .into(ivTask);

            final BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.RGB_565;
            options.inBitmap = bm1;
            options.inJustDecodeBounds = false;
            Bitmap bm1 = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
            bm1 = Utility.scaleDown(bm1, 2500, true);
//            bitmapsAnswers.add(bm1);
//            Bitmap decodeBitmap = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
//            Bitmap bitmap = scaleDown(decodeBitmap, 2500, true); //2500
//            BitmapDrawable src = new BitmapDrawable(getResources(), bitmap);
//            Log.d("log", String.format("Required size = %s, bitmap size = %sx%s, byteCount = %s",
//                    0, bm1.getWidth(), bm1.getHeight(), bm1.getByteCount()));
            iv.setImageBitmap(bm1);
//            Bitmap decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
//            Bitmap bitmap = PageFragment.scaleDown(decodedByte, 2000, true);
//            BitmapDrawable src = new BitmapDrawable(getResources(), bitmap);
//            bitmaps.add(bitmap);
//            bitmaps.add(decodedByte);
//            bitmaps.add(src.getBitmap());
//            iv.setImageDrawable(src);
//            decodedString = null;
        }
    }
}
