package com.carbit.carboxcore.app;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.IL1Iii;
import com.carbit.carboxcore.R;
import net.easyconn.carman.common.view.BaseCoverLayout;

/* JADX INFO: loaded from: classes.dex */
public class LauncherActivity extends Activity {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public boolean f934O8oO888 = false;

    public static void launch(Intent intent, int i7) {
        Intent intent2 = new Intent();
        intent2.setClass(IL1Iii.m79800oOOo(), LauncherActivity.class);
        intent2.addFlags(268435456);
        intent2.putExtra("launch_intent", intent);
        intent2.putExtra("launch_pkg", intent.getPackage());
        intent2.putExtra("launch_user_id", i7);
        IL1Iii.m79800oOOo().startActivity(intent2);
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        LlLLL.m697Ooo("LauncherActivity", BaseCoverLayout.ADD_COVER_FROM_ON_CREATE);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        final Intent intent2 = (Intent) intent.getParcelableExtra("launch_intent");
        String stringExtra = intent.getStringExtra("launch_pkg");
        final int intExtra = intent.getIntExtra("launch_user_id", 0);
        PackageInfo packageInfoM567Ooo = IL1Iii.m805o0O0O().m567Ooo(stringExtra, 0, intExtra);
        if (packageInfoM567Ooo == null) {
            LlLLL.m697Ooo("LauncherActivity", stringExtra + " not installed!");
            finish();
            return;
        }
        Drawable drawableLoadIcon = packageInfoM567Ooo.applicationInfo.loadIcon(IL1Iii.m802O8O00oo());
        setContentView(R.layout.activity_launcher);
        findViewById(R.id.iv_icon).setBackground(drawableLoadIcon);
        final int displayId = getDisplay().getDisplayId();
        new Thread(new Runnable() { // from class: k.b
            @Override // java.lang.Runnable
            public final void run() {
                IL1Iii.Oo0().m415O8oO888(intent2, intExtra, displayId);
            }
        }).start();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        LlLLL.m695O8("LauncherActivity", "FAN:VS:[createVirtualDisplay:LauncherActivity:onDestroy][001]");
        LlLLL.m697Ooo("LauncherActivity", "onDestroy");
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        LlLLL.m697Ooo("LauncherActivity", "onPause");
        this.f934O8oO888 = true;
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        LlLLL.m695O8("LauncherActivity", "FAN:VS:[createVirtualDisplay:LauncherActivity:onResume][001]");
        LlLLL.m697Ooo("LauncherActivity", "onResume() isRunning: " + this.f934O8oO888);
        if (this.f934O8oO888) {
            finish();
        }
    }
}
