package net.easyconn.carman.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Glide;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.utils.AppIconCacheContainer;

/* JADX INFO: loaded from: classes8.dex */
public class ThirdAppCard extends AppBaseCard {
    private View card;
    private ImageView mIvApp;
    private TextView mTvAppName;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            ThirdAppCard.this.clickApp();
        }
    }

    public ThirdAppCard(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickApp() {
        AppInfo appInfo = this.appInfo;
        if (appInfo == null || appInfo.getPackage_name() == null) {
            return;
        }
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO instanceof BaseActivity) {
            k5.f.o((BaseActivity) activityO, this.appInfo.getPackage_name());
        }
    }

    private void initListener() {
        this.card.setOnClickListener(new a());
    }

    private void initView() {
        this.mIvApp = (ImageView) findViewById(R.id.iv_icon);
        this.mTvAppName = (TextView) findViewById(R.id.tv_app_name);
        this.card = findViewById(R.id.view_card_bg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setData$0() {
        setPic();
        setAppName();
    }

    private void setAppName() {
        this.mTvAppName.setText(this.appInfo.getName());
    }

    private void setPic() {
        Glide.with(getContext().getApplicationContext()).load(AppIconCacheContainer.getInstance().getAppIconBitmap(getContext(), this.appInfo.getPackage_name())).into(this.mIvApp);
    }

    @Override // net.easyconn.carman.view.AppBaseCard, u3.c
    public void onDestroy() {
    }

    @Override // net.easyconn.carman.view.AppBaseCard
    public void onRefresh() {
    }

    @Override // net.easyconn.carman.view.AppBaseCard
    public void setData(AppInfo appInfo) {
        super.setData(appInfo);
        Context context = getContext();
        if (context instanceof BaseActivity) {
            ((BaseActivity) context).runOnUiThread(new Runnable() { // from class: net.easyconn.carman.view.r1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58375b.lambda$setData$0();
                }
            });
        }
    }

    public ThirdAppCard(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ThirdAppCard(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.card_third_app, this);
        initView();
        initListener();
    }
}
