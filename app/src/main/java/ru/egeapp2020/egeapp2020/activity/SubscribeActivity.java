package ru.egeapp2020.egeapp2020.activity;

import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.anjlab.android.iab.v3.BillingProcessor;
import com.anjlab.android.iab.v3.TransactionDetails;

import butterknife.BindView;
import butterknife.ButterKnife;
import ru.egeapp2020.egeapp2020.R;

public class SubscribeActivity extends AppCompatActivity implements BillingProcessor.IBillingHandler {


    private BillingProcessor bp;

    @BindView(R.id.toolbar)
    Toolbar toolbar;

    @BindView(R.id.rlConditions)
    RelativeLayout rlConditions;
    @BindView(R.id.btnCloseConditions)
    Button btnCloseConditions;

    @BindView(R.id.tvConditions)
    TextView tvConditions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subscribe);

        ButterKnife.bind(this);
        rlConditions.setVisibility(View.GONE);
        initToolbar();

        tvConditions.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rlConditions.setVisibility(View.VISIBLE);
            }
        });

        btnCloseConditions.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rlConditions.setVisibility(View.GONE);
            }
        });
    }

    private void initToolbar() {
        toolbar.setTitle(R.string.title_get_subscribe);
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
    public void onProductPurchased(@NonNull String productId, @Nullable TransactionDetails details) {

    }

    @Override
    public void onPurchaseHistoryRestored() {

    }

    @Override
    public void onBillingError(int errorCode, @Nullable Throwable error) {

    }

    @Override
    public void onBillingInitialized() {

    }
}
