package net.easyconn.carman.mirror;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.view.IMirrorCard;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.thirdapp.receiver.InstallAppBroadcastReceiver;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OpenAndSafeDriveAppState;
import net.easyconn.carman.utils.OrientationManager;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorGoogleCard extends IMirrorCard implements f5.d {
    public static final String PACKAGE_NAME = "com.google.android.apps.maps";
    private static final String TAG = "MirrorAppCard";
    private static boolean mIsDrivingDisable = false;
    protected AppInfo appInfo;
    private ImageView ivIcon;
    private TextView tvAppName;
    private ImageView vShadow;

    public MirrorGoogleCard(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        if (k5.f.h(this.appInfo.getPackage_name(), getContext())) {
            openApp(getContext(), this.appInfo);
            L.d(TAG, String.format("third app:%s click", this.appInfo.getPackage_name()));
        } else if (getContext() instanceof Activity) {
            net.easyconn.carman.common.base.mirror.v.e(R.string.please_install_google_map_first);
        } else {
            net.easyconn.carman.common.base.mirror.v.e(R.string.please_install_google_map_phone);
        }
        uploadStats(this.appInfo.getPackage_name());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$openAppByPhone$1(BaseActivity baseActivity, AppInfo appInfo) {
        k5.f.p(baseActivity, appInfo.getPackage_name(), appInfo.getUri(), appInfo.getAction());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$openAppByPhone$2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$openAppByPhone$3() {
    }

    public static void openApp(Context context, AppInfo appInfo) {
        if (mIsDrivingDisable && net.easyconn.carman.sdk_communication.h0.k(context).m().n()) {
            net.easyconn.carman.common.base.mirror.v.e(R.string.cannot_use_driving);
        } else {
            openAppByPhone(context, appInfo);
        }
    }

    private static void openAppByPhone(Context context, final AppInfo appInfo) {
        if (appInfo == null || appInfo.getPackage_name() == null) {
            L.e(TAG, "openAppByPhone() appInfo null");
            return;
        }
        Activity activityO = net.easyconn.carman.b.n().o();
        if (!(activityO instanceof BaseActivity)) {
            L.e(TAG, String.format("openAppByPhone() topActivity:%s not BaseActivity", activityO));
            return;
        }
        final BaseActivity baseActivity = (BaseActivity) activityO;
        Runnable runnable = new Runnable() { // from class: net.easyconn.carman.mirror.o
            @Override // java.lang.Runnable
            public final void run() {
                MirrorGoogleCard.lambda$openAppByPhone$1(baseActivity, appInfo);
            }
        };
        OpenAndSafeDriveAppState.getInstance().openSafe(baseActivity, new Runnable() { // from class: net.easyconn.carman.mirror.p
            @Override // java.lang.Runnable
            public final void run() {
                MirrorGoogleCard.lambda$openAppByPhone$2();
            }
        }, runnable, new Runnable() { // from class: net.easyconn.carman.mirror.q
            @Override // java.lang.Runnable
            public final void run() {
                MirrorGoogleCard.lambda$openAppByPhone$3();
            }
        });
    }

    @Override // net.easyconn.carman.common.view.IMirrorCard
    public boolean equals(@Nullable Object obj) {
        Context context;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MirrorGoogleCard) || (context = ((MirrorGoogleCard) obj).getContext()) == null || getContext() == null) {
            return false;
        }
        return context.getClass().getName().equals(getContext().getClass().getName());
    }

    @Override // net.easyconn.carman.common.view.IMirrorCard
    public i2.c getCardType() {
        return i2.c.GOOGLE_MAP;
    }

    @Override // f5.d
    public int getInstallActionOrder() {
        return 0;
    }

    @Override // net.easyconn.carman.common.view.IMirrorCard
    public String getRecordedString() {
        AppInfo appInfo = this.appInfo;
        return appInfo != null ? appInfo.getPackage_name() : "blank";
    }

    @Override // net.easyconn.carman.common.view.IMirrorCard
    public void onCreate() {
        super.onCreate();
        if (OrientationManager.get().isLand(getContext())) {
            View.inflate(getContext(), net.easyconn.carman.ec.R.layout.mirror_google_map_card_land, this);
        } else {
            View.inflate(getContext(), net.easyconn.carman.ec.R.layout.mirror_google_map_card_port, this);
        }
        ImageView imageView = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_icon);
        this.ivIcon = imageView;
        imageView.setBackgroundResource(net.easyconn.carman.theme.dark.R.drawable.theme_bg_home_mirror_card);
        this.ivIcon.setSelected(true);
        this.ivIcon.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.mirror.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f55999b.lambda$onCreate$0(view);
            }
        });
        this.tvAppName = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_title);
        InstallAppBroadcastReceiver.h(this);
        this.vShadow = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_shadow);
        checkDrivingMode();
    }

    @Override // net.easyconn.carman.common.view.IMirrorCard
    public void onDestroy() {
        super.onDestroy();
        InstallAppBroadcastReceiver.j(this);
    }

    @Override // f5.d
    public void onPackageAdd(AppInfo appInfo) {
        if (this.appInfo.equals(appInfo)) {
            setAppInfo(appInfo);
        }
    }

    @Override // f5.d
    public void onPackageRemove(AppInfo appInfo) {
        ImageView imageView;
        if (!this.appInfo.equals(appInfo) || (imageView = this.ivIcon) == null) {
            return;
        }
        imageView.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_google_map_not);
    }

    public void setAppInfo(@NonNull AppInfo appInfo) {
        boolean z6;
        this.appInfo = appInfo;
        PackageManager packageManager = getContext().getPackageManager();
        try {
            appInfo.setName(packageManager.getApplicationLabel(packageManager.getApplicationInfo(appInfo.getPackage_name(), 128)).toString());
            z6 = true;
        } catch (PackageManager.NameNotFoundException unused) {
            L.d(TAG, "google map not exit");
            z6 = false;
        }
        TextView textView = this.tvAppName;
        if (textView != null) {
            textView.setText(appInfo.getName());
        }
        ImageView imageView = this.ivIcon;
        if (imageView == null || !z6) {
            if (imageView != null) {
                imageView.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_google_map_not);
                return;
            }
            return;
        }
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getContext().getResources(), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_google_map);
        StateListDrawable stateListDrawable = new StateListDrawable();
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), bitmapDecodeResource);
        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(getResources(), bitmapDecodeResource);
        int color = getResources().getColor(net.easyconn.carman.theme.dark.R.color.ripple_material);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        bitmapDrawable2.setColorFilter(color, mode);
        BitmapDrawable bitmapDrawable3 = new BitmapDrawable(getResources(), bitmapDecodeResource);
        bitmapDrawable3.setColorFilter(getResources().getColor(net.easyconn.carman.theme.dark.R.color.black_0_6), mode);
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed, android.R.attr.state_selected}, bitmapDrawable2);
        stateListDrawable.addState(new int[]{-16842913}, bitmapDrawable3);
        stateListDrawable.addState(new int[0], bitmapDrawable);
        this.ivIcon.setImageDrawable(stateListDrawable);
    }

    @Override // net.easyconn.carman.common.view.IMirrorCard
    protected void setCardClickable(boolean z6) {
        mIsDrivingDisable = !z6;
        ImageView imageView = this.ivIcon;
        if (imageView != null) {
            imageView.setSelected(z6);
        }
    }
}
