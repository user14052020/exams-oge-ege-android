package ru.egeapp2020.egeapp2020.activity;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.util.SparseArray;

import com.google.android.exoplayer2.ui.PlayerView;

import at.huber.youtubeExtractor.VideoMeta;
import at.huber.youtubeExtractor.YouTubeExtractor;
import at.huber.youtubeExtractor.YtFile;
import ru.egeapp2020.egeapp2020.R;
import ru.egeapp2020.egeapp2020.activity.exoplayer.ExoPlayerManager;


public class ExoActivity extends AppCompatActivity {

    // Replace video id with your video Id
    private String YOUTUBE_VIDEO_ID = "qIiqWzuk6Ss";
    private String BASE_URL = "https://www.youtube.com";
    private String mYoutubeLink = BASE_URL + "/watch?v=" + YOUTUBE_VIDEO_ID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exo);

        extractYoutubeUrl();
    }

    private void extractYoutubeUrl() {
        @SuppressLint("StaticFieldLeak") YouTubeExtractor mExtractor = new YouTubeExtractor(this) {
            @Override
            protected void onExtractionComplete(SparseArray<YtFile> sparseArray, VideoMeta videoMeta) {

                if (sparseArray != null) {
                    playVideo(sparseArray.get(18).getUrl());
                }
            }
        };
        mExtractor.extract(mYoutubeLink, true, true);
    }

    private void playVideo(String downloadUrl) {
        PlayerView mPlayerView = findViewById(R.id.mPlayerView);
        mPlayerView.setShutterBackgroundColor(Color.TRANSPARENT);
        mPlayerView.setKeepScreenOn(true);
        mPlayerView.setPlayer(ExoPlayerManager.getSharedInstance(ExoActivity.this).getPlayerView().getPlayer());
        ExoPlayerManager.getSharedInstance(ExoActivity.this).playStream(downloadUrl);
    }
}
