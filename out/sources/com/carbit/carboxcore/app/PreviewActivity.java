package com.carbit.carboxcore.app;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.carbit.carbox.CBCore.x.I11L;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.IL1Iii;

/* JADX INFO: loaded from: classes.dex */
public class PreviewActivity extends PreviewBaseActivity {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public long f935O8oO888;

    public static void start(ActivityInfo activityInfo, int i7) {
        LlLLL.m693O8oO888("PreviewActivity", "start: " + activityInfo);
        Context contextM79800oOOo = IL1Iii.m79800oOOo();
        Intent intent = new Intent(contextM79800oOOo, (Class<?>) PreviewActivity.class);
        intent.putExtra("_cAr_b_oX_|activity_info", activityInfo);
        intent.addFlags(268500992);
        contextM79800oOOo.startActivity(intent, ActivityOptions.makeBasic().setLaunchDisplayId(i7).toBundle());
    }

    @Override // com.carbit.carboxcore.app.PreviewBaseActivity
    public String TAG() {
        return "PreviewActivity";
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (System.currentTimeMillis() - this.f935O8oO888 > 5000) {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        this.f935O8oO888 = System.currentTimeMillis();
        overridePendingTransition(0, 0);
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        ActivityInfo activityInfo = (ActivityInfo) intent.getParcelableExtra("_cAr_b_oX_|activity_info");
        if (activityInfo == null) {
            finish();
            return;
        }
        I11L.IL1Iii iL1IiiM658O8oO888 = I11L.m658O8oO888(getApplicationContext(), activityInfo);
        if (iL1IiiM658O8oO888 == null) {
            finish();
        } else {
            showPreview(iL1IiiM658O8oO888);
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        finish();
    }
}
