package com.carbit.carbox.CBCore.w;

import android.content.Intent;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class ILil {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Intent f829O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final int f830Ooo;

    public ILil(Intent intent, int i7) {
        this.f829O8oO888 = intent;
        this.f830Ooo = i7;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static ILil m654O8oO888(Intent intent) {
        return new ILil((Intent) intent.getParcelableExtra("_cAr_b_oX_|_target_"), intent.getIntExtra("_cAr_b_oX_|_user_id_", 0));
    }

    @NonNull
    public String toString() {
        return "ProxyBroadcastRecord{mIntent=" + this.f829O8oO888 + ", mUserId=" + this.f830Ooo + '}';
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m655O8oO888(Intent intent, Intent intent2, int i7) {
        intent.putExtra("_cAr_b_oX_|_target_", new Intent(intent2));
        intent.putExtra("_cAr_b_oX_|_user_id_", i7);
    }
}
