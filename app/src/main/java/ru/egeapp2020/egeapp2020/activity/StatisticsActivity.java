package ru.egeapp2020.egeapp2020.activity;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.hardware.SensorManager;
import android.support.annotation.NonNull;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.CardView;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.OrientationEventListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.google.android.exoplayer2.ui.PlayerView;


import java.util.ArrayList;
import java.util.Arrays;

import at.huber.youtubeExtractor.VideoMeta;
import at.huber.youtubeExtractor.YouTubeExtractor;
import at.huber.youtubeExtractor.YtFile;
import butterknife.BindView;
import butterknife.ButterKnife;
import io.realm.Realm;
import ru.egeapp2020.egeapp2020.R;
import ru.egeapp2020.egeapp2020.Utility;
import ru.egeapp2020.egeapp2020.activity.exoplayer.ExoPlayerManager;
import ru.egeapp2020.egeapp2020.activity.fragment.PageFragment;
import ru.egeapp2020.egeapp2020.adapter.StatisticsListAdapter;
import ru.egeapp2020.egeapp2020.model.Item;
import ru.egeapp2020.egeapp2020.model.SectionItem;
import ru.egeapp2020.egeapp2020.model.StatisticsHeaderItem;
import ru.egeapp2020.egeapp2020.model.StatisticsItem;
import ru.egeapp2020.egeapp2020.model.db.Question;

public class StatisticsActivity extends AppCompatActivity implements StatisticsListAdapter.OnItemClick {

    Realm realm = Realm.getDefaultInstance();

    @BindView(R.id.rlVideo)
    RelativeLayout rlVideo;

    private static String url = "";
    private static int currentTime = 0;

    static boolean videoMode;
//    @BindView(R.id.ivCloseVideo)
//    ImageView ivCloseVideo;

    @BindView(R.id.rv)
    RecyclerView rv;

    @BindView(R.id.toolbar)
    Toolbar toolbar;

    @BindView(R.id.rlFull)
    RelativeLayout rlFull;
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

    private static ArrayList<Item> list;
    private SectionItem item;
    private static StatisticsItem currentItem;
//    public ArrayList<Bitmap> bitmaps = new ArrayList<>();
//    public ArrayList<ImageView> imageViews = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//            getWindow().setFlags(WindowManager.LayoutParams.FLAG_SECURE,
//                WindowManager.LayoutParams.FLAG_SECURE);
        requestWindowFeature(Window.FEATURE_NO_TITLE);

        setContentView(R.layout.activity_statistics);
        ButterKnife.bind(this);
//        initializeYoutubePlayer();
        Intent intent = getIntent();
        item = (SectionItem) intent.getSerializableExtra("item");

        if (item == null || TaskActivity.tasks == null || TaskActivity.tasks.size() == 0
                || TaskActivity.start == null || TaskActivity.end == null) {
            intent = new Intent();
            setResult(RESULT_CANCELED, intent);
            url = "";
            currentTime = 0;
            finish();
            return;
        }

        initToolbar();
        getStatistcsList();

        sharedPreferences = getSharedPreferences("eggapp2020", Context.MODE_PRIVATE);
        orientationListener = new OrientationEventListener(this, SensorManager.SENSOR_DELAY_NORMAL) {
            public void onOrientationChanged(int orientation) {
                if (orientation == -1) return;
                if (mPlayerView != null && mPlayerView.getPlayer() != null) {
                    if (rlVideo.getVisibility() == View.VISIBLE && !prevPortrait && (orientation >= (360 - 30) || orientation <= 30)) {
                        prevPortrait = true;
                        mExoPlayerFullscreen = false;
                        mResumePosition = mPlayerView.getPlayer().getCurrentPosition();
                        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
                    } else if (videoMode && prevPortrait && (orientation <= (360 - 80) && orientation >= 80)) {
                        prevPortrait = false;
                        mExoPlayerFullscreen = true;
                        mResumePosition = mPlayerView.getPlayer().getCurrentPosition();
                        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE);

                    }
                }

            }
        };
        orientationListener.disable();

//        ivCloseVideo.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                showAnswer(null);
//            }
//        });

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(StatisticsActivity.this);
        rv.setLayoutManager(linearLayoutManager);
        rv.setHasFixedSize(true);
        StatisticsListAdapter customAdapter = new StatisticsListAdapter(list, this, this);
//        rv.addItemDecoration(new DividerItemDecoration(rv.getContext(), DividerItemDecoration.VERTICAL));
        rv.setAdapter(customAdapter);


        rlVideo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (rlVideo.getVisibility() == View.VISIBLE) {
                    rlVideo.setVisibility(View.GONE);
//                    youTubePlayer.pause();
                }
            }
        });


        if (savedInstanceState != null) {
            url = savedInstanceState.getString(STATE_RESUME_URL);
            mResumePosition = savedInstanceState.getLong(STATE_RESUME_POSITION);
            mExoPlayerFullscreen = savedInstanceState.getBoolean(STATE_PLAYER_FULLSCREEN);
            item = (SectionItem) savedInstanceState.get("item");

            if (closeVideo) {
                closeVideo = false;
                rlVideo.setVisibility(View.VISIBLE);
                finishTask();
            } else if (mExoPlayerFullscreen && videoMode) {
                rlVideo.setVisibility(View.VISIBLE);
                openFullscreenDialog();
            } else if (!mExoPlayerFullscreen && videoMode) {
                closeFullscreenDialog();
            } else {
                rlVideo.setVisibility(View.GONE);
            }

        } else {

        }
        mPlayerView.setPlayer(ExoPlayerManager.getSharedInstance(StatisticsActivity.this).getPlayerView().getPlayer());
        mPlayerView.hideController();
        initButtonPlayer();
    }


//    public void showVideo(boolean landscape, StatisticsItem item) {
//        youTubePlayer.pause();
//        if (rlVideo.getVisibility() == View.VISIBLE) {
//            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
//            rlVideo.setVisibility(View.GONE);
//            videoMode = false;
//        } else {
//            videoMode = true;
//            String urlFull = ((StatisticsItem) item).getUrl();
//            url = urlFull.replace("https://youtu.be/", "");
//            youTubePlayer.loadVideo(url);
//            youTubePlayer.play();
//            rlVideo.setVisibility(View.VISIBLE);
//            if (landscape) {
//                setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
//                ivRotate.setImageDrawable(getResources().getDrawable(R.drawable.icon_youtube_min_screen_w));
//            }
//
//        }
//    }

    private void getStatistcsList() {
        list = null;
        list = new ArrayList<Item>();
        long diff = TaskActivity.end.getTime() - TaskActivity.start.getTime();
        long diffSeconds = diff / 1000 % 60;
        long diffMinutes = diff / (60 * 1000) % 60;

        int correctAnswerCounter = 0;
        String strMinutes = String.valueOf(diffMinutes);
        String strSeconds = String.valueOf(diffSeconds);
        if (strSeconds.length() == 1) {
            strSeconds = "0" + strSeconds;
        }
        ArrayList<String> strings = new ArrayList<>();

        list.add(new StatisticsHeaderItem("ЗАДАНИЯ", strMinutes + "." + strSeconds + " мин", "5 зад."));
        for (StatisticsItem task : TaskActivity.tasks) {
            task.setStatus(2);
//            String correctAnswer = "";
//            if(task.getCorrectAnswer().length == 1){
//                correctAnswer = task.getCorrectAnswer()[0];
//            } else {
//                for (String s : task.getCorrectAnswer()) {
//                    correctAnswer = TextUtils.join(", ", task.getCorrectAnswer());
//                }
//            }
            if (task.getGroup() == 0 && task.getTask() >= 12) {

            } else if (task.getYourAnswer() != null && !task.getYourAnswer().isEmpty()) {
//                task.setYourAnswer("001");
                double value = Double.parseDouble(task.getYourAnswer().replace(',', '.'));
                task.setStatus(1);
                for (String s : task.getCorrectAnswer()) {
//                    task.setYourAnswer("002");
                    if (task.getGroup() == 1 && (task.getTask() == 8 || task.getTask() == 13 || task.getTask() == 16)) {
                        char[] answers = task.getYourAnswer().toCharArray();
                        char[] correctAnswers = s.toCharArray();
                        if (answers.length == 4 && correctAnswers.length == 4) {
                            boolean correct = true;
                            for (int i = 0; i < answers.length; i++) {
                                if (Double.parseDouble(String.valueOf(answers[i])) != Double.parseDouble(String.valueOf(correctAnswers[i]))) {
                                    correct = false;
                                }
                            }
                            if (correct) {
                                task.setStatus(0);
                                correctAnswerCounter++;
                            }
                        }
//                        for (char answer : task.getYourAnswer().toCharArray()) {
//                            if(Double.parseDouble(String.valueOf(answer))== s.toCharArray( )
//                        }

                    } else {
                        if (value == Double.parseDouble(s.replace(",", "."))) {
                            task.setStatus(0);
//                            task.setCorrectAnswer();
                            correctAnswerCounter++;
                        }
                    }
                }

//            } else if (task.getIndex() >= 12) {
//                task.setStatus(2);
            } else {
//                task.setYourAnswer("003");
                task.setStatus(1);
            }

            Question question = realm.where(Question.class).equalTo("task", task.getTask()).equalTo("group", item.getGroup())
                    .equalTo("number", task.getNumber()).findFirst();


            realm.beginTransaction();
            if (task.getStatus() == 0) {
                question.setError(false);
                question.setCorrect(true);
            } else if (task.getStatus() == 1) {
                question.setError(true);
                question.setCorrect(false);
            } else {
                question.setError(false);
                question.setCorrect(false);
            }

            realm.insertOrUpdate(question);
            realm.commitTransaction();

            StatisticsItem statics = new StatisticsItem(task.getIndex(), task.getStatus(), task.getYourAnswer(), task.getCorrectAnswer(), task.getUrl());
            statics.setAnswer0(task.getAnswer0());
            statics.setAnswer1(task.getAnswer1());
            statics.setAnswer2(task.getAnswer2());
            statics.setAnswer3(task.getAnswer3());
            statics.setAnswer4(task.getAnswer4());
            statics.setAnswer5(task.getAnswer5());
            statics.setAnswer6(task.getAnswer6());
            statics.setAnswer7(task.getAnswer7());
            statics.setAnswer8(task.getAnswer8());
            statics.setGroup(task.getGroup());
            list.add(statics);
            strings.add(task.getYourAnswer());
        }
        ((StatisticsHeaderItem) list.get(0)).setCorrectAnswer(String.valueOf(correctAnswerCounter) + " зад.");


//        AlertDialog.Builder builder = new AlertDialog.Builder(StatisticsActivity.this);
//        builder.setTitle("Ответы")
//                .setMessage(strings.toString())
//
//                .setCancelable(false)
//                .setNegativeButton("ОК",
//                        new DialogInterface.OnClickListener() {
//                            public void onClick(DialogInterface dialog, int id) {
//                                dialog.cancel();
//                            }
//                        });
//        AlertDialog alert = builder.create();
//        alert.show();

    }


    private void initToolbar() {
//        toolbar.inflateMenu(R.menu.section_menu);
        toolbar.setTitle(R.string.title_statistics);
        toolbar.setNavigationIcon(getResources().getDrawable(R.drawable.icon_chevron_left));
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (rlVideo.getVisibility() == View.VISIBLE) {
                    showVideo();
                } else if (rlFull.getVisibility() == View.VISIBLE) {
                    rlFull.setVisibility(View.GONE);
                } else {
                    onBackPressed();
                    //TODO убрал дублирование onBackPressed()
                    /*Intent intent = new Intent(StatisticsActivity.this, MainActivity.class);
                    startActivity(intent);
                    url = "";
                    currentTime = 0;
                    finish();*/
                }
            }
        });

//        toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() {
//            @Override
//            public boolean onMenuItemClick(MenuItem item) {
//                Intent intent;
//                switch (item.getItemId()) {
//                    case R.id.favorite:
//
//
//                        break;
//                    case R.id.zoom:
//                        hideAnswer();
//                        MenuItem zoom = toolbar.getMenu().findItem(R.id.zoom);
//                        item.setVisible(false);
//                        break;
//
//                    default:
//                        break;
//                }
//                return false;
//            }
//        });

//        MenuItem item = toolbar.getMenu().findItem(R.id.favorite);
//        item.setVisible(false);
//        MenuItem zoom = toolbar.getMenu().findItem(R.id.zoom);
//        zoom.setVisible(false);
    }

//    public void hideAnswer() {
//
//        if (rlVideo.getVisibility() == View.VISIBLE) {
//            showVideo();
//        } else if (rlFull.getVisibility() == View.VISIBLE) {
//            rlFull.setVisibility(View.GONE);
//        }
//    }


    @Override
    public void onBackPressed() {
        if (rlVideo.getVisibility() == View.VISIBLE) {
            showVideo();
        } else if (rlFull.getVisibility() == View.VISIBLE) {
            rlFull.setVisibility(View.GONE);
            ivAnswer1.setImageBitmap(null);
            ivAnswer2.setImageBitmap(null);
            ivAnswer3.setImageBitmap(null);
            ivAnswer4.setImageBitmap(null);
            ivAnswer5.setImageBitmap(null);
            ivAnswer6.setImageBitmap(null);
            ivAnswer7.setImageBitmap(null);
            ivAnswer8.setImageBitmap(null);
//            for (Bitmap bitmap : bitmapsAnswers) {
//                if (bitmap != null && !bitmap.isRecycled()) {
//                    bitmap.recycle();
//                    bitmap = null;
//                }
//            }
//            bitmapsAnswers.clear();
//            System.gc();
        } else {
            //TODO оставил просто finish()
            /*Intent intent = new Intent(StatisticsActivity.this, MainActivity.class);
            startActivity(intent);
            url = "";
            currentTime = 0;*/
            finish();
        }
    }

    @Override
    public void onItemClick(@NonNull Item item) {
        if (!item.isHeader()) {
            int answers = sharedPreferences.getInt("answers", 0);
            if (answers > 10 && !Utility.subscribe) {
                showSubscribeActivity();
            } else {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("answers", ++answers);
                edit.apply();
                currentItem = (StatisticsItem) item;
                showAnswer();
            }
//            MenuItem zoom = toolbar.getMenu().findItem(R.id.zoom);
//            zoom.setVisible(true);
        }

    }

    public void showAnswer() {

        if (currentItem.getAnswer1() != null && !currentItem.getAnswer1().isEmpty()) {
            loadImage(currentItem.getAnswer1(), ivAnswer1);
            ivAnswer1.setVisibility(View.VISIBLE);
            ivAnswer2.setVisibility(View.GONE);
            ivAnswer3.setVisibility(View.GONE);
            ivAnswer4.setVisibility(View.GONE);
            ivAnswer5.setVisibility(View.GONE);
            ivAnswer6.setVisibility(View.GONE);
            ivAnswer7.setVisibility(View.GONE);
            ivAnswer8.setVisibility(View.GONE);
            if (currentItem.getAnswer2() != null && !currentItem.getAnswer2().isEmpty()) {
                loadImage(currentItem.getAnswer2(), ivAnswer2);
                ivAnswer2.setVisibility(View.VISIBLE);
            }
            if (currentItem.getAnswer3() != null && !currentItem.getAnswer3().isEmpty()) {
                loadImage(currentItem.getAnswer3(), ivAnswer3);
                ivAnswer3.setVisibility(View.VISIBLE);
            }
            if (currentItem.getAnswer4() != null && !currentItem.getAnswer4().isEmpty()) {
                loadImage(currentItem.getAnswer4(), ivAnswer4);
                ivAnswer4.setVisibility(View.VISIBLE);
            }
            if (currentItem.getAnswer5() != null && !currentItem.getAnswer5().isEmpty()) {
                loadImage(currentItem.getAnswer5(), ivAnswer5);
                ivAnswer5.setVisibility(View.VISIBLE);
            }
            if (currentItem.getAnswer6() != null && !currentItem.getAnswer6().isEmpty()) {
                loadImage(currentItem.getAnswer6(), ivAnswer6);
                ivAnswer6.setVisibility(View.VISIBLE);
            }
            if (currentItem.getAnswer7() != null && !currentItem.getAnswer7().isEmpty()) {
                loadImage(currentItem.getAnswer7(), ivAnswer7);
                ivAnswer7.setVisibility(View.VISIBLE);
            }
            if (currentItem.getAnswer8() != null && !currentItem.getAnswer8().isEmpty()) {
                loadImage(currentItem.getAnswer8(), ivAnswer8);
                ivAnswer8.setVisibility(View.VISIBLE);
            }
            svAnswer.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    // Ready, move up
                    svAnswer.fullScroll(View.FOCUS_UP);
                }
            });
            rlFull.setVisibility(View.VISIBLE);
        } else {
            mResumePosition = 0;
//        (StatisticsItem) item
            showVideo();
        }
    }

    //    Bitmap bm1;
    public ArrayList<Bitmap> bitmapsAnswers = new ArrayList<>();

    private void loadImage(String str, ImageView iv) {
        String png = str.replace("data:image/png;base64,", "");
        png = png.replace("data:image/jpeg;base64,", "");
        png = png.replace("data:image/jpg;base64,", "");
        byte[] decodedString = Base64.decode(png, Base64.NO_WRAP);
        if (decodedString != null && decodedString.length != 0) {

//            final BitmapFactory.Options options = new BitmapFactory.Options();
//
//            options.inPreferredConfig = Bitmap.Config.RGB_565;
//            options.inJustDecodeBounds = false;
//            Bitmap bm = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
//            bm = Utility.scaleDown(bm, 2500, true);
//            bitmapsAnswers.add(bm);
//
//            Log.d("log", String.format("Required size = %s, bitmap size = %sx%s, byteCount = %s",
//                    0, bm.getWidth(), bm.getHeight(), bm.getByteCount()));
//
//            iv.setImageBitmap(bm);

            //TODO здесь поменял

            Glide.with(this)
                    .asDrawable()
                    .load(decodedString)
                    //.apply(new RequestOptions().override(2500))
                    .into(iv);
        }
    }

    @Override
    protected void onDestroy() {

//        if (bm1 != null && !bm1.isRecycled()) {
//            bm1.recycle();
//            bm1 = null;
//
//
//
//        }

//        int i = 0;
//        for (Bitmap bitmap : bitmaps) {
//            if (bitmap != null && !bitmap.isRecycled()) {
//                Log.d("log", "st "+String.valueOf(bitmap)+" / "+i);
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
        System.gc();

        System.out.println("clear");

        super.onDestroy();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putSerializable("item", item);
        outState.putString(STATE_RESUME_URL, url);
        outState.putLong(STATE_RESUME_POSITION, mResumePosition);
        outState.putBoolean(STATE_PLAYER_FULLSCREEN, mExoPlayerFullscreen);
        super.onSaveInstanceState(outState);
    }


    public void showVideo() {
//        youTubePlayer.pause();

        if (rlVideo.getVisibility() == View.VISIBLE) {
            rlVideo.setVisibility(View.GONE);
            videoMode = false;
            prevPortrait = true;
            orientationListener.disable();
            if (mPlayerView != null && mPlayerView.getPlayer() != null) {
                mPlayerView.getPlayer().stop();
//                mPlayerView.getPlayer().release();
            }
            url = "";

        } else {
            videoMode = true;
//            url = currentItem.getUrl().replace("https://youtu.be/", "");
            int flag = 22;
            if (currentItem.getGroup() != 0) {
                orientationListener.enable();
                flag = 18;
            }
            if (url.isEmpty()) {
                extractYoutubeUrl(currentItem.getUrl().replace("https://youtu.be/", ""), flag);
            } else {
                playVideo(url);
            }

            rlVideo.setVisibility(View.VISIBLE);
        }
    }


    private static boolean prevPortrait = true;
    private static boolean closeVideo = false;
    private long mResumePosition;
    private boolean mExoPlayerFullscreen = false;

    private SharedPreferences sharedPreferences;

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
                    url = sparseArray.get(flag).getUrl();
                    playVideo(url);
//                    if (sparseArray.get(22) != null) {
//                        playVideo(sparseArray.get(22).getUrl()); //18
//                    } else {
//                        playVideo(sparseArray.get(18).getUrl());
//                    }
                }

            }
        };
        mExtractor.extract(mYoutubeLink, true, true);
    }

    @BindView(R.id.mPlayerView)
    PlayerView mPlayerView;

    private void playVideo(String downloadUrl) {
        mPlayerView.setPlayer(ExoPlayerManager.getSharedInstance(StatisticsActivity.this).getPlayerView().getPlayer());
        ExoPlayerManager.getSharedInstance(StatisticsActivity.this).playStream(downloadUrl);
        if (mResumePosition > 0) {
            mPlayerView.getPlayer().seekTo(mResumePosition);
        }
        Log.d("video1", "" + mResumePosition);
    }

    private final String STATE_RESUME_URL = "resumeURL";
    private final String STATE_RESUME_POSITION = "resumePosition";
    private final String STATE_PLAYER_FULLSCREEN = "playerFullscreen";

    private Dialog mFullScreenDialog;

    private void openFullscreenDialog() {


        mFullScreenDialog = new Dialog(this, android.R.style.Theme_Black_NoTitleBar_Fullscreen) {
            public void onBackPressed() {
                if (mExoPlayerFullscreen)
                    closeFullscreenDialog();
                super.onBackPressed();
            }
        };

        ((ViewGroup) mPlayerView.getParent()).removeView(mPlayerView);
        mFullScreenDialog.addContentView(mPlayerView, new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        mFullScreenDialog.show();
        rlVideo.setVisibility(View.VISIBLE);
//
        int flag = 22;
        if (currentItem.getGroup() != 0) {
            orientationListener.enable();
            flag = 18;
        }
        extractYoutubeUrl(url, flag);

    }

    //
//
    private void closeFullscreenDialog() {
        if (getRequestedOrientation() == ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE) {
            prevPortrait = true;
            mExoPlayerFullscreen = false;
            closeVideo = true;
            mResumePosition = mPlayerView.getPlayer().getCurrentPosition();
            orientationListener.disable();
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        } else {
            ((ViewGroup) mPlayerView.getParent()).removeView(mPlayerView);
            rlVideo.addView(mPlayerView);
            showVideo();
        }

    }

    @BindView(R.id.ib_close)
    ImageButton ibClose;


    private void initButtonPlayer() {


        ibClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mExoPlayerFullscreen) {
                    closeFullscreenDialog();
                } else {
                    finishTask();
                }
            }
        });
    }

    //
    @Override
    protected void onResume() {

        super.onResume();
        if (videoMode) {
            if (currentItem.getGroup() != 0) {
                orientationListener.enable();
                Log.d("dd", "orientationListener.enable()");
            }
            playVideo(url);
        }

    }

    @Override
    protected void onPause() {

        super.onPause();
        orientationListener.disable();
        if (videoMode && mPlayerView != null && mPlayerView.getPlayer() != null) {
            mResumePosition = mPlayerView.getPlayer().getCurrentPosition();
            mPlayerView.getPlayer().stop();
        }
    }

    OrientationEventListener orientationListener;

    private void finishTask() {
        showVideo();
//        if (dialogAnswer.isShowing()) {
//            dialogAnswer.dismiss();
//            return;
//        } else if (rlFull.getVisibility() == View.VISIBLE) {
//            rlFull.setVisibility(View.GONE);
//            ivTask.setImageDrawable(null);
//            needZoom(tasks.get(pager.getCurrentItem()).isZoomed());
//        } else if (rlVideo.getVisibility() == View.VISIBLE) {
//            showVideo();
//        } else if (item.getType() == 0) {
//            dialogClose.show();
//        } else {
//            url = "";
//            Intent intent = new Intent();
//            setResult(RESULT_CANCELED, intent);
//            finish();
//        }
    }

    public static final int REQUEST_CODE_SUBSCRIBE = 304;

    private void showSubscribeActivity() {
        Intent intent = new Intent(StatisticsActivity.this, SubscribeActivity.class);
        startActivityForResult(intent, REQUEST_CODE_SUBSCRIBE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
//        callbackManager.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {

        }
    }
}
