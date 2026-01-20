package ru.egeapp2020.egeapp2020.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.support.annotation.NonNull;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentStatePagerAdapter;
import android.support.v4.content.ContextCompat;
import android.support.v4.view.PagerAdapter;
import android.support.v4.view.ViewPager;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.CardView;
import android.support.v7.widget.Toolbar;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.OrientationEventListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.request.RequestOptions;
import com.google.android.exoplayer2.ui.PlayerView;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import at.huber.youtubeExtractor.VideoMeta;
import at.huber.youtubeExtractor.YouTubeExtractor;
import at.huber.youtubeExtractor.YtFile;
import butterknife.BindView;
import butterknife.ButterKnife;
import io.realm.Realm;
import io.realm.RealmResults;
import ru.egeapp2020.egeapp2020.R;
import ru.egeapp2020.egeapp2020.Utility;
import ru.egeapp2020.egeapp2020.activity.exoplayer.ExoPlayerManager;
import ru.egeapp2020.egeapp2020.activity.fragment.PageFragment;
import ru.egeapp2020.egeapp2020.model.SectionItem;
import ru.egeapp2020.egeapp2020.model.StatisticsItem;
import ru.egeapp2020.egeapp2020.model.db.Question;

public class TaskActivity extends AppCompatActivity {

    private static String url = "";

    @BindView(R.id.toolbar)
    Toolbar toolbar;
    @BindView(R.id.tvPager)
    TextView tvPager;
    @BindView(R.id.pager)
    ViewPager pager;
    @BindView(R.id.sliderDots)
    LinearLayout sliderDots;
    @BindView(R.id.rlFull)
    RelativeLayout rlFull;
    @BindView(R.id.ivTask)
    ImageView ivTask;
    @BindView(R.id.svAnswer)
    ScrollView svAnswer;
    @BindView(R.id.ivAnswer1)
    ImageView ivAnswer1;
    @BindView(R.id.ivAnswer2)
    ImageView ivAnswer2;
    @BindView(R.id.ivAnswer3)
    ImageView ivAnswer3;
    @BindView(R.id.ivAnswer4)
    ImageView ivAnswer4;
    @BindView(R.id.ivAnswer5)
    ImageView ivAnswer5;
    @BindView(R.id.ivAnswer6)
    ImageView ivAnswer6;
    @BindView(R.id.ivAnswer7)
    ImageView ivAnswer7;
    @BindView(R.id.ivAnswer8)
    ImageView ivAnswer8;
    @BindView(R.id.rlVideo)
    RelativeLayout rlVideo;

    PagerAdapter pagerAdapter;

    Realm realm = Realm.getDefaultInstance();

    static int PAGE_COUNT;
    static ArrayList<StatisticsItem> tasks;
    static Date start, end;
    private static RealmResults<Question> questions = null;

    private FragmentManager fm;

    private int dotscount;
    private ImageView[] dots;
    private SectionItem item;

    static boolean videoMode;

    private static boolean prevPortrait = true;
    private static boolean closeVideo = false;

    private SharedPreferences sharedPreferences;

//    public ArrayList<Bitmap> bitmaps = new ArrayList<>();
//    public ArrayList<Bitmap> bitmapsAnswers = new ArrayList<>();
//    public ArrayList<ImageView> imageViews = new ArrayList<>();
//    private ArrayList<BitmapDrawable> bitmapDrawables = new ArrayList<>();

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putSerializable("item", item);
        outState.putString(STATE_RESUME_URL, url);
        outState.putLong(STATE_RESUME_POSITION, mResumePosition);
//        outState.putBoolean(STATE_PLAYER_FULLSCREEN, mExoPlayerFullscreen);
        super.onSaveInstanceState(outState);
    }


    private void extractYoutubeUrl(String id, int flag) {
        if (mPlayerView != null) {
            mPlayerView.hideController();
        }
        mPlayerView.setFastForwardIncrementMs(10000);
        mPlayerView.setRewindIncrementMs(10000);
        String BASE_URL = "https://www.youtube.com";
        String mYoutubeLink = BASE_URL + "/watch?v=" + id;

        @SuppressLint("StaticFieldLeak") YouTubeExtractor mExtractor = new YouTubeExtractor(this) {
            @Override
            protected void onExtractionComplete(SparseArray<YtFile> sparseArray, VideoMeta videoMeta) {

                if (sparseArray != null) {
//                    if (sparseArray.get(18) != null) {
//                        url = sparseArray.get(18).getUrl();
//                        playVideo(url); //18
//                    } else {
//                        url = sparseArray.get(22).getUrl();
//                        playVideo(url);
//                    }
                    url = sparseArray.get(flag).getUrl();
                    playVideo(url);
                }

            }
        };

        mExtractor.extract(mYoutubeLink, true, true);
    }

    @BindView(R.id.mPlayerView)
    PlayerView mPlayerView;

    private void playVideo(String downloadUrl) {
//        String rel = "https://r4---sn-5fo-iqte.googlevideo.com/videoplayback?expire=1570026465&ei=gV-UXcbnNZT8owPvkLf4AQ&ip=184.22.77.94&id=o-AIFMDp589pWBeakpYb1F4nTXHPWx6CkJPnjpKj13vce-&itag=22&source=youtube&requiressl=yes&mm=31%2C29&mn=sn-5fo-iqte%2Csn-5fo-c33ed&ms=au%2Crdu&mv=m&mvi=3&pl=22&initcwndbps=1230000&mime=video%2Fmp4&ratebypass=yes&dur=85.031&lmt=1563211005675341&mt=1570004749&fvip=4&fexp=23842630&c=WEB&txp=6211222&sparams=expire%2Cei%2Cip%2Cid%2Citag%2Csource%2Crequiressl%2Cmime%2Cratebypass%2Cdur%2Clmt&sig=ALgxI2wwRQIhALGAwhs7FhJBwO3qxvo0atE7CdiJVy7Uf7SjFjrvTyT6AiANYJvssijD389uqMvx5L50Yz7aPoiQAhHgD0dgCWo3zw%3D%3D&lsparams=mm%2Cmn%2Cms%2Cmv%2Cmvi%2Cpl%2Cinitcwndbps&lsig=AHylml4wRQIhAJQoOFXTaAsJVJK5Eivs-ctJEG6kRVLco1c896pFKWAXAiAEMGiNRui2P3qj1C2-2vabkc91S0wnJ68Y1XeY0LDmOw%3D%3D";
//        hideKeyboard();
        mPlayerView.setPlayer(ExoPlayerManager.getSharedInstance(TaskActivity.this).getPlayerView().getPlayer());
        ExoPlayerManager.getSharedInstance(TaskActivity.this).playStream(downloadUrl);

        if (mResumePosition > 0) {
            mPlayerView.getPlayer().seekTo(mResumePosition);
        }

    }

//    private void playVideoSource() {
//
//        ExoPlayerManager.getSharedInstance(TaskActivity.this).playVideoSiurce();
//
//        if (mResumePosition > 0) {
//            mPlayerView.getPlayer().seekTo(mResumePosition);
//        }
//        Log.d("video1", "" + mResumePosition);
//    }

    private final String STATE_RESUME_URL = "resumeURL";
    private final String STATE_RESUME_POSITION = "resumePosition";
    private final String STATE_PLAYER_FULLSCREEN = "playerFullscreen";

    public Dialog mFullScreenDialog;

    private void openFullscreenDialog() {

        Log.d("dd", "openFullscreenDialog");
        mFullScreenDialog = new Dialog(this, android.R.style.Theme_Black_NoTitleBar_Fullscreen) {
            public void onBackPressed() {
                closeVideo = true;
                setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
                super.onBackPressed();
            }
        };

        ((ViewGroup) mPlayerView.getParent()).removeView(mPlayerView);
        mFullScreenDialog.addContentView(mPlayerView, new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        mFullScreenDialog.show();
//        rlVideo.setVisibility(View.VISIBLE);
//
//        playVideoSource();
//        extractYoutubeUrl(url);
        int flag = 22;
        if (tasks.get(pager.getCurrentItem()).getGroup() != 0) {
            flag = 18;
        }
        if (url.isEmpty()) {
            extractYoutubeUrl(tasks.get(pager.getCurrentItem()).getUrl().replace("https://youtu.be/", ""), flag);
        } else {
            playVideo(url);
        }

    }

    //
//
    private void closeFullscreenDialog() {
        Log.d("dd", "closeFullscreenDialog");
//        mExoPlayerFullscreen = false;
//        if (getRequestedOrientation() == ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE) {
//            prevPortrait = true;
//            closeVideo = true;
//            if (mPlayerView != null && mPlayerView.getPlayer() != null) {
//                mResumePosition = mPlayerView.getPlayer().getCurrentPosition();
//            } else {
//                mResumePosition = 0;
//            }
//            orientationListener.disable();
//            Log.d("dd", "orientationListener.disable()");
//            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
////        }
//        } else {
//            ((ViewGroup) mPlayerView.getParent()).removeView(mPlayerView);
//            rlVideo.addView(mPlayerView);
//            showVideo();
//        }
        ((ViewGroup) mPlayerView.getParent()).removeView(mPlayerView);
        rlVideo.addView(mPlayerView);

        showVideo();
    }

    @BindView(R.id.ib_close)
    ImageButton ibClose;


    private void initButtonPlayer() {
        ibClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mExoPlayerFullscreen) {
                    closeVideo = true;
                    setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
                } else {
                    closeVideo();
                }
            }
        });

    }



    @Override
    protected void onResume() {
        Log.d("dd", "onResume");
        super.onResume();
//        hideKeyboard();
        if (videoMode) {
            if (tasks.get(pager.getCurrentItem()).getGroup() != 0) {
                orientationListener.enable();
                Log.d("dd", "orientationListener.enable()");
            }
            playVideo(url);
        }


    }

    @Override
    protected void onPause() {
        Log.d("dd", "onPause");

        super.onPause();
        Log.d("dd", "orientationListener.disable()");
        orientationListener.disable();
        if (videoMode && mPlayerView != null && mPlayerView.getPlayer() != null) {
            mResumePosition = mPlayerView.getPlayer().getCurrentPosition();
            mPlayerView.getPlayer().stop();
        }

    }

    @Override
    protected void onDestroy() {
        if (!realm.isClosed()) {
            realm.close();
        }
        clearBitmaps();
        super.onDestroy();
    }

    protected void clearBitmaps(){

//        Glide.get(this).clearMemory();
////        Glide.get(this).clearDiskCache();
//        BitmapPool bitmapPool = Glide.get(this).getBitmapPool();
//        Log.d("log", String.valueOf(bitmapPool.getMaxSize()));
//        bitmapPool.clearMemory();
//        Log.d("log", String.valueOf(bitmapPool.getMaxSize()));
//        int i = 0;
//        for (Bitmap bitmap : bitmaps) {
//            if (bitmap != null && !bitmap.isRecycled()) {
//                Log.d("log", "d "+String.valueOf(bitmap)+" / "+i);
//                i++;
//                bitmap.recycle();
//                bitmap = null;
//            }
//        }
//        bitmaps.clear();
//
//        for (ImageView imageView : imageViews) {
//            if (imageView != null){
//                imageView.setImageBitmap(null);
//                imageView = null;
//            }
//        }
//        imageViews.clear();
//        pager.removeAllViews();

        //pager = null; //TODO !!!!! почему тут обнуляется pager?

        System.gc();

    }

    OrientationEventListener orientationListener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        getWindow().setFlags(WindowManager.LayoutParams.FLAG_SECURE,
//                WindowManager.LayoutParams.FLAG_SECURE);
        Log.d("dd", "onCreate");
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_task);

        ButterKnife.bind(this);
        sharedPreferences = getSharedPreferences("eggapp2020", Context.MODE_PRIVATE);

        Intent intent = getIntent();
        item = (SectionItem) intent.getSerializableExtra("item");

        if (item == null) {
            intent = new Intent();
            setResult(RESULT_CANCELED, intent);
            finish();
            return;
        }


        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);


        fm = getSupportFragmentManager();


        tasks = new ArrayList<StatisticsItem>();

//        Arrays.fill(tasks, 0, PAGE_COUNT, val--);
        if (item.getType() == 0) {
            questions = realm.where(Question.class)
                    .equalTo("group", item.getGroup())
                    .and()
                    .equalTo("number", (item.getTask() + 1))
                    .sort("task").findAll();

        } else if (item.getType() == 1) {
            questions = realm.where(Question.class)
                    .equalTo("group", item.getGroup())
                    .and()
                    .equalTo("task", item.getTask())
                    .sort("number").findAll();
        } else if (item.getType() == 2) {
            questions = realm.where(Question.class).equalTo("group", item.getGroup())
                    .equalTo("favorited", true).findAll();
            sliderDots.setVisibility(View.GONE);

        } else if (item.getType() == 3) {
            questions = realm.where(Question.class).equalTo("group", item.getGroup())
                    .equalTo("error", true).findAll();
            sliderDots.setVisibility(View.GONE);
        }

        if (questions == null || questions.size() == 0) {
            intent = new Intent();
            setResult(RESULT_CANCELED, intent);
            finish();
            return;
        }

        for (Question question : questions) {
            Log.v("QUESTION", ""+question.getGroup());
//                StatisticsItem item = new StatisticsItem(question.getNumber(), 0, 0d, 0d, "");
            StatisticsItem item = new StatisticsItem();
            item.setNumber(question.getNumber());
            item.setUrl(question.getLink());
            item.setIndex(questions.indexOf(question));
            item.setFavorited(question.isFavorited());
            item.setCorrectAnswer(question.getAnswer().split(";"));
            item.setCorrectAnswerString(question.getAnswer().replace(",", "."));
            item.setImg(question.getText());
            item.setTask(question.getTask());
            item.setAnswer0(question.getAnswer0());
            item.setAnswer1(question.getAnswer1());
            item.setAnswer2(question.getAnswer2());
            item.setAnswer3(question.getAnswer3());
            item.setAnswer4(question.getAnswer4());
            item.setAnswer5(question.getAnswer5());
            item.setAnswer6(question.getAnswer6());
            item.setAnswer7(question.getAnswer7());
            item.setAnswer8(question.getAnswer8());
            item.setGroup(question.getGroup());
            tasks.add(item);
        }

        PAGE_COUNT = questions.size();


        tvPager.setText(new String(tasks.get(0).getIndex() + 1 + " / " + PAGE_COUNT));
        initToolbar();
        pagerAdapter = new MyFragmentPagerAdapter(getSupportFragmentManager());
        pager.setAdapter(pagerAdapter); //assuming mStackAdapter contains your initialized adapter
        pager.setOffscreenPageLimit(2);

        pager.setOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int i, float v, int i1) {

//                ScrollView sv = (ScrollView) pager.findViewById(R.id.scrollView);
//                sv.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
//                    @Override
//                    public void onGlobalLayout() {
//                        // Ready, move up
//                        sv.fullScroll(View.FOCUS_UP);
//                    }
//                });
            }

            @Override
            public void onPageSelected(int i) {

                //если ошибки или избранные то ограничение на показывания только 10
                if ((item.getType() == 2 || item.getType() == 3) && i >= 10 && !Utility.subscribe) {
                    pager.setCurrentItem(9);
                    showSubscribeActivity();
                } else {
                    tvPager.setText(new String(tasks.get(i).getIndex() + 1 + " / " + PAGE_COUNT));
                    toolbar.setTitle(getResources().getString(R.string.title_task) + " " + String.valueOf(tasks.get(i).getIndex() + 1) + " / " + PAGE_COUNT);

                    for (int j = 0; j < dotscount; j++) {
                        dots[j].setImageDrawable(ContextCompat.getDrawable(TaskActivity.this, R.drawable.non_active_dot));
                    }

                    dots[i].setImageDrawable(ContextCompat.getDrawable(TaskActivity.this, R.drawable.active_dot));
                    needFavorited(tasks.get(i).isFavorited());
                    needZoom(tasks.get(i).isZoomed());

                    InputMethodManager imm = (InputMethodManager) getSystemService(getApplicationContext().INPUT_METHOD_SERVICE);
                    if (getWindow().getCurrentFocus() != null) {
                        imm.hideSoftInputFromWindow(getWindow().getCurrentFocus().getWindowToken(), 0);
                    }
                }

                // based on the current position you can then cast the page to the correct
                // class and call the method:
//                if (ViewPager.getCurrentItem() == 0 && page != null) {
//                    ((FragmentClass1)page).updateList("new item");
//                }

            }

            @Override
            public void onPageScrollStateChanged(int i) {

            }
        });

        rlVideo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finishTask();
            }
        });


        initSliderDots();
        initDialogClose();
        initDialogAnswer();
        start = new Date();

        hideKeyboard();

        orientationListener = new OrientationEventListener(this, SensorManager.SENSOR_DELAY_NORMAL) {
            public void onOrientationChanged(int orientation) {

                if (mPlayerView != null && mPlayerView.getPlayer() != null) {
                    if (orientation == -1) return;
                    if (videoMode && !prevPortrait && (orientation >= (360 - 30) || orientation <= 30)) {
                        prevPortrait = true;
                        mExoPlayerFullscreen = false;

                        Log.d("dd", "SCREEN_ORIENTATION_PORTRAIT");
                        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
                        mResumePosition = mPlayerView.getPlayer().getCurrentPosition();
                        if (mFullScreenDialog != null) {
                            mFullScreenDialog.dismiss();

                        }

                    } else if (videoMode && prevPortrait && (orientation <= (360 - 80) && orientation >= 80)) {
                        prevPortrait = false;
                        mExoPlayerFullscreen = true;

                        mResumePosition = mPlayerView.getPlayer().getCurrentPosition();
                        Log.d("dd", "SCREEN_ORIENTATION_SENSOR_LANDSCAPE");
                        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE);
//                        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE);


                    }
                }

            }
        };

        orientationListener.disable();

        Log.d("dd", "orientationListener.disable()");

        Log.d("dd", "onCreate - savedInstanceState");
        if (savedInstanceState != null) {
            Log.d("dd", "savedInstanceState");
            url = savedInstanceState.getString(STATE_RESUME_URL);
            mResumePosition = savedInstanceState.getLong(STATE_RESUME_POSITION);
//            mExoPlayerFullscreen = savedInstanceState.getBoolean(STATE_PLAYER_FULLSCREEN);
            Log.d("profile1", "" + mExoPlayerFullscreen);
            item = (SectionItem) savedInstanceState.get("item");

            if (closeVideo) {
                closeVideo = false;


                Log.d("dd", "savedInstanceState - closeVideo");
                finishTask();
//                rlVideo.setVisibility(View.VISIBLE);
//                finishTask();
            } else if (mExoPlayerFullscreen && videoMode) {
                Log.d("dd", "savedInstanceState - openFullscreenDialog");
                openFullscreenDialog();


            } else if (!mExoPlayerFullscreen && videoMode) {
                Log.d("dd", "savedInstanceState - closeFullScreenDialog");
                closeFullscreenDialog();
            } else {
//                rlVideo.setVisibility(View.GONE);
            }

        } else {

        }
//        mPlayerView.setPlayer(ExoPlayerManager.getSharedInstance(TaskActivity.this).getPlayerView().getPlayer());
//        mPlayerView.hideController();
        initButtonPlayer();

//        pager.setCurrentItem(tasks.size() - 1);

    }

    private long mResumePosition;
    public static boolean mExoPlayerFullscreen = false;

    public void action(View v) {
        if (v != null) {
            StatisticsItem item = tasks.get(pager.getCurrentItem());
            int answers = sharedPreferences.getInt("answers", 0);
            if (v.getId() == R.id.btnAnswer1 || v.getId() == R.id.btnAnswer2 || v.getId() == R.id.btnAnswer3) {
//                Intent intent = new Intent(TaskActivity.this, SubscribeActivity.class);
//                startActivityForResult(intent, REQUEST_CODE_SUBSCRIBE);
                //ОГРАНИЧЕВАЕМ КОЛ-ВО ПРОСМОТРА ОВТЕТОВ

                if (answers > 10 && !Utility.subscribe) {
                    showSubscribeActivity();
                } else {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.putInt("answers", ++answers);
                    edit.apply();
                    if (item.getAnswer0() != null && !item.getAnswer0().isEmpty()) {
                        loadImage(item.getAnswer0(), ivAnswer);
                        tvAnswer.setVisibility(View.GONE);
                        ivAnswer.setVisibility(View.VISIBLE);
                    } else {
                        tvAnswer.setText(item.getCorrectAnswerString().toString());
                        tvAnswer.setVisibility(View.VISIBLE);
                        ivAnswer.setVisibility(View.GONE);
                    }
                    dialogAnswer.show();

                }

            } else if (v.getId() == R.id.btnVideo1 || v.getId() == R.id.btnVideo2 || v.getId() == R.id.btnVideo3) {

                if (answers > 10 && !Utility.subscribe) {
                    showSubscribeActivity();
                } else {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.putInt("answers", ++answers);
                    edit.apply();
                    if (item.getAnswer1() != null && !item.getAnswer1().isEmpty()) {
                        zoom(true);
                    } else {
                        mResumePosition = 0;
                        showVideo();
                    }

                }

            } else if (v.getId() == R.id.btnCheck1 || v.getId() == R.id.btnCheck2) {


            } else {

            }
        }
    }



    private void loadImage(String str, ImageView iv) {
        String png = str.replace("data:image/png;base64,", "");
        png = png.replace("data:image/jpeg;base64,", "");
        png = png.replace("data:image/jpg;base64,", "");
        byte[] decodedString = Base64.decode(png, Base64.NO_WRAP);
        png = "";
        if (decodedString != null && decodedString.length != 0) {
//
//            final BitmapFactory.Options options = new BitmapFactory.Options();
//            options.inPreferredConfig = Bitmap.Config.RGB_565;
//            options.inJustDecodeBounds = false;
//            Bitmap bm = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
//            bm = Utility.scaleDown(bm, 2500, true);
//            bitmapsAnswers.add(bm);
//            Log.d("log", String.format("Required size = %s, bitmap size = %sx%s, byteCount = %s",
//                    0, bm.getWidth(), bm.getHeight(), bm.getByteCount()));
//            iv.setImageBitmap(bm);

                        Glide.with(this)
                    .asBitmap()
                    .load(decodedString)
                    .apply(new RequestOptions().override(2500))
                    .into(iv);
        }
    }

    public void showZoom(boolean show, int pos) {
        MenuItem item = toolbar.getMenu().findItem(R.id.zoom);
        if (pager.getCurrentItem() == pos) {
            if (show) {
                item.setVisible(true);
            } else {
                item.setVisible(false);
            }
        }
    }

    public void needZoom(boolean need) {

        MenuItem item = toolbar.getMenu().findItem(R.id.zoom);
        if (need) {
            item.setVisible(true);
        } else {
            item.setVisible(false);
        }
    }

    public void needFavorited(boolean need) {

        MenuItem item = toolbar.getMenu().findItem(R.id.favorite);
        if (need) {
            item.setIcon(getResources().getDrawable(R.drawable.icon_favorite_fill));
        } else {
            item.setIcon(getResources().getDrawable(R.drawable.icon_favorite));
        }
    }


    public void checkTask() {
        if (pager.getCurrentItem() == (PAGE_COUNT - 1)) {
            clearBitmaps();
            Intent intent = new Intent(TaskActivity.this, StatisticsActivity.class);
            intent.putExtra("item", item);
            end = new Date();
            startActivity(intent);
            finish();
        }
    }

    private void initSliderDots() {


        dotscount = pagerAdapter.getCount();
        dots = new ImageView[dotscount];

        for (int i = 0; i < dotscount; i++) {

            dots[i] = new ImageView(TaskActivity.this);
            dots[i].setImageDrawable(ContextCompat.getDrawable(TaskActivity.this, R.drawable.non_active_dot));

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);

            params.setMargins(8, 0, 8, 0);

            sliderDots.addView(dots[i], params);
            dots[0].setImageDrawable(ContextCompat.getDrawable(TaskActivity.this, R.drawable.active_dot));

        }
    }

    private class MyFragmentPagerAdapter extends FragmentStatePagerAdapter {

        public MyFragmentPagerAdapter(FragmentManager fm) {
            super(fm);
        }

        @Override
        public Fragment getItem(int position) {
            return PageFragment.newInstance(position, tasks.get(position), item);
        }

        @Override
        public int getCount() {
            return PAGE_COUNT;
        }


        @Override
        public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
//            ((PageFragment) object).bitmap.recycle();
//            ((PageFragment) object).bitmap = null;
            Log.d("log", "destr "+position);
//           ((PageFragment) object).src.getBitmap().recycle();
//            ((PageFragment) object).src = null;

            //TODO заменил этот варинат на нижеследующий
            //((PageFragment) object).ivTask.setImageBitmap(null);
            //pager.removeView(((PageFragment) object).getView());

            View view = ((PageFragment) object).getView();
            container.removeView(view);
            view = null;

//            ((PageFragment) object).
//            container.removeView((View) object);
//            pager.removeView(((PageFragment) object).getView());
////            pager.removeView((View) object);
////            pa.del
            super.destroyItem(container, position, object);
        }
    }

    private void finishTask() {
        if (dialogAnswer.isShowing()) {
            dialogAnswer.dismiss();
            return;
        } else if (rlFull.getVisibility() == View.VISIBLE) {
            zoom(false);
        } else if (!videoMode && item.getType() == 0) {
            dialogClose.show();
        } else if (videoMode) {
            closeVideo();
        } else {
            url = "";
            mExoPlayerFullscreen = false;
            Intent intent = new Intent();
            setResult(RESULT_CANCELED, intent);
            finish();
        }
    }
//    private void finishTask() {
//        if (dialogAnswer.isShowing()) {
//            dialogAnswer.dismiss();
//            return;
//        } else if (rlFull.getVisibility() == View.VISIBLE) {
//            rlFull.setVisibility(View.GONE);
//            ivTask.setImageDrawable(null);
//            needZoom(tasks.get(pager.getCurrentItem()).isZoomed());
//        } else if (rlVideo.getVisibility() == View.VISIBLE && !mExoPlayerFullscreen) {
//
//            showVideo();
//        } else if (mExoPlayerFullscreen) {
//            closeFullscreenDialog();
//        }else if (item.getType() == 0) {
//            dialogClose.show();
//        } else {
//            url = "";
//            mExoPlayerFullscreen = false;
//            Intent intent = new Intent();
//            setResult(RESULT_CANCELED, intent);
//            finish();
//        }
//    }

    @Override
    public void onBackPressed() {

        finishTask();

    }

    private void initToolbar() {
        toolbar.inflateMenu(R.menu.section_menu);
//        setSupportActionBar(toolbar);
//        toolbar.setTitle(getResources().getString(R.string.title_task) + " " + String.valueOf(tasks.get(0).getNumber()) + " / " + PAGE_COUNT);
        toolbar.setTitle(getResources().getString(R.string.title_task) + " 1 / " + PAGE_COUNT);
        toolbar.setNavigationIcon(getResources().getDrawable(R.drawable.icon_chevron_left));
        needFavorited(tasks.get(pager.getCurrentItem()).isFavorited());
        needZoom(tasks.get(pager.getCurrentItem()).isZoomed());
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finishTask();
            }
        });

        toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                Intent intent;
                switch (item.getItemId()) {
                    case R.id.favorite:

                        if (!tasks.get(pager.getCurrentItem()).isFavorited()) {

                            tasks.get(pager.getCurrentItem()).setFavorited(true);
                            updateFavoritedQuestion(true);
                            needFavorited(true);
                        } else {
                            tasks.get(pager.getCurrentItem()).setFavorited(false);
                            updateFavoritedQuestion(false);
                            needFavorited(false);
                        }

                        break;
                    case R.id.zoom:
                        zoom(false);
                        break;

                    default:
                        break;
                }
                return false;
            }
        });
    }

    private void updateFavoritedQuestion(boolean favorited) {
        Question question = questions.get(pager.getCurrentItem());
        realm.beginTransaction();
        question.setFavorited(favorited);
        realm.insertOrUpdate(question);
        realm.commitTransaction();
    }

    public void closeVideo() {
        orientationListener.disable();
        Log.d("dd", "orientationListener.disable()");
        rlVideo.setVisibility(View.GONE);
        videoMode = false;
        mExoPlayerFullscreen = false;
        prevPortrait = true;

        if (mPlayerView != null && mPlayerView.getPlayer() != null) {
            mPlayerView.getPlayer().stop();
//                mPlayerView.getPlayer().release();
        }
        url = "";


    }


    public void showVideo() {
//        youTubePlayer.pause();
        hideKeyboard();
        videoMode = true;
        int flag = 22;
        if (tasks.get(pager.getCurrentItem()).getGroup() != 0) {
            orientationListener.enable();
            flag = 18;
            Log.d("dd", "orientationListener.enable()");
        }
        if (url.isEmpty()) {
            extractYoutubeUrl(tasks.get(pager.getCurrentItem()).getUrl().replace("https://youtu.be/", ""), flag);
        } else {
            playVideo(url);
        }
        rlVideo.setVisibility(View.VISIBLE);


    }


    public void zoom(boolean answer) {
        hideKeyboard();
        StatisticsItem item = tasks.get(pager.getCurrentItem());
        if (answer) {
            if (rlFull.getVisibility() == View.VISIBLE) {
                needZoom(item.isZoomed());
            } else {
                svAnswer.setVisibility(View.VISIBLE);

                MenuItem zoom = toolbar.getMenu().findItem(R.id.zoom);
                zoom.setVisible(false);
                ivAnswer1.setVisibility(View.GONE);
                ivAnswer2.setVisibility(View.GONE);
                ivAnswer3.setVisibility(View.GONE);
                ivAnswer4.setVisibility(View.GONE);
                ivAnswer5.setVisibility(View.GONE);
                ivAnswer6.setVisibility(View.GONE);
                ivAnswer7.setVisibility(View.GONE);
                ivAnswer8.setVisibility(View.GONE);

                if (item.getAnswer1() != null && !item.getAnswer1().isEmpty()) {
                    loadImage(item.getAnswer1(), ivAnswer1);
                    ivAnswer1.setVisibility(View.VISIBLE);
                }
                if (item.getAnswer2() != null && !item.getAnswer2().isEmpty()) {
                    loadImage(item.getAnswer2(), ivAnswer2);
                    ivAnswer2.setVisibility(View.VISIBLE);
                }
                if (item.getAnswer3() != null && !item.getAnswer3().isEmpty()) {
                    loadImage(item.getAnswer3(), ivAnswer3);
                    ivAnswer3.setVisibility(View.VISIBLE);
                }
                if (item.getAnswer4() != null && !item.getAnswer4().isEmpty()) {
                    loadImage(item.getAnswer4(), ivAnswer4);
                    ivAnswer4.setVisibility(View.VISIBLE);
                }
                if (item.getAnswer5() != null && !item.getAnswer5().isEmpty()) {
                    loadImage(item.getAnswer5(), ivAnswer5);
                    ivAnswer5.setVisibility(View.VISIBLE);
                }
                if (item.getAnswer6() != null && !item.getAnswer6().isEmpty()) {
                    loadImage(item.getAnswer6(), ivAnswer6);
                    ivAnswer6.setVisibility(View.VISIBLE);
                }
                if (item.getAnswer7() != null && !item.getAnswer7().isEmpty()) {
                    loadImage(item.getAnswer7(), ivAnswer7);
                    ivAnswer7.setVisibility(View.VISIBLE);
                }
                if (item.getAnswer8() != null && !item.getAnswer8().isEmpty()) {
                    loadImage(item.getAnswer8(), ivAnswer8);
                    ivAnswer8.setVisibility(View.VISIBLE);
                }
                svAnswer.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                    @Override
                    public void onGlobalLayout() {
                        // Ready, move up
                        svAnswer.fullScroll(View.FOCUS_UP);
                    }
                });
                ivTask.setVisibility(View.GONE);
                rlFull.setVisibility(View.VISIBLE);
            }
        } else {

            if (rlFull.getVisibility() == View.VISIBLE) {
                rlFull.setVisibility(View.GONE);
                svAnswer.setVisibility(View.GONE);
                ivTask.setImageDrawable(null);
                svAnswer.setVisibility(View.GONE);
                rlFull.setVisibility(View.GONE);
                ivAnswer1.setVisibility(View.GONE);
                ivAnswer2.setVisibility(View.GONE);
                ivAnswer3.setVisibility(View.GONE);
                ivAnswer4.setVisibility(View.GONE);
                ivAnswer5.setVisibility(View.GONE);
                ivAnswer6.setVisibility(View.GONE);
                ivAnswer7.setVisibility(View.GONE);
                ivAnswer8.setVisibility(View.GONE);
                ivAnswer1.setImageBitmap(null);
                ivAnswer2.setImageBitmap(null);
                ivAnswer3.setImageBitmap(null);
                ivAnswer4.setImageBitmap(null);
                ivAnswer5.setImageBitmap(null);
                ivAnswer6.setImageBitmap(null);
                ivAnswer7.setImageBitmap(null);
                ivAnswer8.setImageBitmap(null);
//                for (Bitmap bitmap : bitmapsAnswers) {
//                    if (bitmap != null && !bitmap.isRecycled()) {
//                        bitmap.recycle();
//                        bitmap = null;
//                    }
//                }
//                bitmapsAnswers.clear();
                needZoom(item.isZoomed());

            } else {
                svAnswer.setVisibility(View.GONE);
                ivTask.setVisibility(View.VISIBLE);
                loadImage(item.getImg(), ivTask);
                MenuItem zoom = toolbar.getMenu().findItem(R.id.zoom);
                zoom.setVisible(false);
                rlFull.setVisibility(View.VISIBLE);
            }
        }
    }

    private Dialog dialogClose;

    public void initDialogClose() {
        dialogClose = new Dialog(TaskActivity.this);
        dialogClose.getWindow().requestFeature(Window.FEATURE_NO_TITLE);
        dialogClose.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        dialogClose.setContentView(R.layout.custom_dialog_close);
        dialogClose.setCancelable(false);
        dialogClose.setCanceledOnTouchOutside(false);
        dialogClose.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

        Button btnCancel = (Button) dialogClose.findViewById(R.id.btnCancel);
        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                dialogClose.dismiss();

            }
        });

        Button btnClose = (Button) dialogClose.findViewById(R.id.btnClose);
        btnClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                url = "";
                dialogClose.dismiss();
                Intent intent = new Intent();
                setResult(RESULT_CANCELED, intent);
                finish();

            }
        });
    }

    private Dialog dialogAnswer;
    ImageView ivAnswer;
    TextView tvAnswer;

    public void initDialogAnswer() {
        dialogAnswer = new Dialog(TaskActivity.this);
        dialogAnswer.getWindow().requestFeature(Window.FEATURE_NO_TITLE);
        dialogAnswer.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        dialogAnswer.setContentView(R.layout.custom_dialog_answer);
        dialogAnswer.setCancelable(true);
        dialogAnswer.setCanceledOnTouchOutside(false);
        dialogAnswer.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

        Button btnCloseConditions = (Button) dialogAnswer.findViewById(R.id.btnCloseConditions);
        btnCloseConditions.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                dialogAnswer.dismiss();
            }
        });

        ivAnswer = (ImageView) dialogAnswer.findViewById(R.id.ivAnswer);
        tvAnswer = (TextView) dialogAnswer.findViewById(R.id.tvAnswer);
    }

    public void hideKeyboard() {
        InputMethodManager imm = (InputMethodManager) getSystemService(Activity.INPUT_METHOD_SERVICE);
        //Find the currently focused view, so we can grab the correct window token from it.
        View view = getCurrentFocus();
        //If no view currently has focus, create a new one, just so we can grab a window token from it
        if (view == null) {
            view = new View(this);
        }
        imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static final int REQUEST_CODE_SUBSCRIBE = 303;

    private void showSubscribeActivity() {
        Intent intent = new Intent(TaskActivity.this, SubscribeActivity.class);
        startActivityForResult(intent, REQUEST_CODE_SUBSCRIBE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
//        callbackManager.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {

        }
    }

    public static int calculateInSampleSize(BitmapFactory.Options options,
                                            int reqWidth, int reqHeight) {
        // Реальные размеры изображения
        final int height = options.outHeight;
        final int width = options.outWidth;
        int inSampleSize = 1;

        if (height > reqHeight || width > reqWidth) {

            final int halfHeight = height / 2;
            final int halfWidth = width / 2;

            // Вычисляем наибольший inSampleSize, который будет кратным двум
            // и оставит полученные размеры больше, чем требуемые
            while ((halfHeight / inSampleSize) > reqHeight
                    && (halfWidth / inSampleSize) > reqWidth) {
                inSampleSize *= 2;
            }
        }

        return inSampleSize;
    }
}
