package com.carbit.carbox.CBCore.w;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import com.carbit.carbox.CBCore.x.LlLLL;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int f825O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final Intent f826O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final ActivityInfo f827Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final String f828o0o0;

    public IL1Iii(int i7, ActivityInfo activityInfo, Intent intent, String str) {
        LlLLL.m693O8oO888("ProxyActivityRecord", "constructor: userId = " + i7 + " activityInfo = " + activityInfo + " target = " + intent + " activityToken = " + str);
        this.f825O8oO888 = i7;
        this.f827Ooo = activityInfo;
        this.f826O8 = intent;
        this.f828o0o0 = str;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static IL1Iii m652O8oO888(Intent intent) {
        int intExtra = intent.getIntExtra("_cAr_b_oX_|_user_id_", 0);
        ActivityInfo activityInfo = (ActivityInfo) intent.getParcelableExtra("_cAr_b_oX_|_activity_info_");
        Intent intent2 = (Intent) intent.getParcelableExtra("_cAr_b_oX_|_target_");
        String stringExtra = intent.getStringExtra("_cAr_b_oX_|_activity_token_v_");
        LlLLL.m693O8oO888("ProxyActivityRecord", "create: intent = " + intent + " ,userId = " + intExtra + " ,activityToken = " + stringExtra + " ,activityInfo = " + activityInfo + " ,target = " + intent2);
        return new IL1Iii(intExtra, activityInfo, intent2, stringExtra);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m653O8oO888(Intent intent, Intent intent2, ActivityInfo activityInfo, String str, int i7) {
        intent.putExtra("_cAr_b_oX_|_user_id_", i7);
        intent.putExtra("_cAr_b_oX_|_activity_info_", activityInfo);
        intent.putExtra("_cAr_b_oX_|_target_", intent2 != null ? new Intent(intent2) : null);
        intent.putExtra("_cAr_b_oX_|_activity_token_v_", str);
        LlLLL.m693O8oO888("ProxyActivityRecord", "saveStub: userId = " + i7 + " activityToken = " + str + " activityInfo = " + activityInfo + " target = " + intent2 + " ,shadow =" + intent);
    }
}
