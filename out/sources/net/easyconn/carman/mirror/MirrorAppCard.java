package net.easyconn.carman.mirror;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.view.IMirrorCard;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.utils.AppIconCacheContainer;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OpenAndSafeDriveAppState;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.ScreenBrightnessUtils;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorAppCard extends IMirrorCard {
    private static final String TAG = "MirrorAppCard";
    protected AppInfo appInfo;
    private ImageView ivAppIcon;
    private TextView tvAppName;
    private ImageView vShadow;

    public MirrorAppCard(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        if (!view.isSelected()) {
            net.easyconn.carman.common.base.mirror.v.e(R.string.cannot_use_driving);
        } else if (this.appInfo != null) {
            openApp(getContext(), this.appInfo);
            L.d(TAG, String.format("third app:%s click", this.appInfo.getPackage_name()));
            uploadStats(this.appInfo.getPackage_name());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$openAppByCar$1(AppInfo appInfo) {
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO instanceof BaseActivity) {
            k5.f.o((BaseActivity) activityO, appInfo.getPackage_name());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$openAppByCar$2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$openAppByCar$3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$openAppByPhone$4(BaseActivity baseActivity, AppInfo appInfo) {
        k5.f.o(baseActivity, appInfo.getPackage_name());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$openAppByPhone$5() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$openAppByPhone$6() {
    }

    public static void openApp(Context context, AppInfo appInfo) {
        if (context instanceof Activity) {
            openAppByPhone(appInfo);
        } else {
            openAppByCar(appInfo);
        }
    }

    private static void openAppByCar(final AppInfo appInfo) {
        if (appInfo == null || appInfo.getPackage_name() == null) {
            L.e(TAG, "openAppByPhone() appInfo null");
            return;
        }
        if (ScreenBrightnessUtils.isScreenOffOrLocked()) {
            net.easyconn.carman.common.base.mirror.v.e(R.string.not_support_operation_unlock_screen);
            return;
        }
        Runnable runnable = new Runnable() { // from class: net.easyconn.carman.mirror.h
            @Override // java.lang.Runnable
            public final void run() {
                MirrorAppCard.lambda$openAppByCar$1(appInfo);
            }
        };
        OpenAndSafeDriveAppState.getInstance().openSafe(net.easyconn.carman.b.n().o(), new Runnable() { // from class: net.easyconn.carman.mirror.i
            @Override // java.lang.Runnable
            public final void run() {
                MirrorAppCard.lambda$openAppByCar$2();
            }
        }, runnable, new Runnable() { // from class: net.easyconn.carman.mirror.j
            @Override // java.lang.Runnable
            public final void run() {
                MirrorAppCard.lambda$openAppByCar$3();
            }
        });
    }

    private static void openAppByPhone(final AppInfo appInfo) {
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
        Runnable runnable = new Runnable() { // from class: net.easyconn.carman.mirror.l
            @Override // java.lang.Runnable
            public final void run() {
                MirrorAppCard.lambda$openAppByPhone$4(baseActivity, appInfo);
            }
        };
        OpenAndSafeDriveAppState.getInstance().openSafe(baseActivity, new Runnable() { // from class: net.easyconn.carman.mirror.m
            @Override // java.lang.Runnable
            public final void run() {
                MirrorAppCard.lambda$openAppByPhone$5();
            }
        }, runnable, new Runnable() { // from class: net.easyconn.carman.mirror.n
            @Override // java.lang.Runnable
            public final void run() {
                MirrorAppCard.lambda$openAppByPhone$6();
            }
        });
    }

    @Override // net.easyconn.carman.common.view.IMirrorCard
    public i2.c getCardType() {
        return i2.c.APP;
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
            View.inflate(getContext(), net.easyconn.carman.ec.R.layout.mirror_full_fill_card_land, this);
        } else {
            View.inflate(getContext(), net.easyconn.carman.ec.R.layout.mirror_full_fill_card_port, this);
        }
        ImageView imageView = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_icon);
        this.ivAppIcon = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.mirror.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f55918b.lambda$onCreate$0(view);
            }
        });
        this.tvAppName = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_title);
        this.vShadow = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_shadow);
        checkDrivingMode();
    }

    public void setAppInfo(@NonNull AppInfo appInfo) {
        this.appInfo = appInfo;
        TextView textView = this.tvAppName;
        if (textView != null) {
            textView.setText(appInfo.getName());
        }
        if (this.ivAppIcon != null) {
            Bitmap appIconBitmap = AppIconCacheContainer.getInstance().getAppIconBitmap(getContext(), appInfo.getPackage_name());
            StateListDrawable stateListDrawable = new StateListDrawable();
            BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), appIconBitmap);
            BitmapDrawable bitmapDrawable2 = new BitmapDrawable(getResources(), appIconBitmap);
            int color = getResources().getColor(net.easyconn.carman.theme.dark.R.color.ripple_material);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            bitmapDrawable2.setColorFilter(color, mode);
            BitmapDrawable bitmapDrawable3 = new BitmapDrawable(getResources(), appIconBitmap);
            bitmapDrawable3.setColorFilter(getResources().getColor(net.easyconn.carman.theme.dark.R.color.black_0_6), mode);
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed, android.R.attr.state_selected}, bitmapDrawable2);
            stateListDrawable.addState(new int[]{-16842913}, bitmapDrawable3);
            stateListDrawable.addState(new int[0], bitmapDrawable);
            this.ivAppIcon.setImageDrawable(stateListDrawable);
            checkDrivingMode();
            L.d(TAG, "card isSelected = " + this.ivAppIcon.isSelected());
        }
    }

    @Override // net.easyconn.carman.common.view.IMirrorCard
    protected void setCardClickable(boolean z6) {
        ImageView imageView = this.ivAppIcon;
        if (imageView != null) {
            imageView.setSelected(z6);
        }
    }

    @Override // android.view.View
    public String toString() {
        return "MirrorAppCard{appInfo=" + this.appInfo + '}';
    }
}
