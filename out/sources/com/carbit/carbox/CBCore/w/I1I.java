package com.carbit.carbox.CBCore.w;

import android.content.Intent;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class I1I {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int f823O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final Intent f824Ooo;

    public I1I(Intent intent, int i7) {
        this.f823O8oO888 = i7;
        this.f824Ooo = intent;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static I1I m650O8oO888(Intent intent) {
        return new I1I((Intent) intent.getParcelableExtra("_cAr_b_oX_|_P_target_"), intent.getIntExtra("_cAr_b_oX_|_P_user_id_", 0));
    }

    @NonNull
    public String toString() {
        return "ProxyPendingActivityRecord{mUserId=" + this.f823O8oO888 + ", mTarget=" + this.f824Ooo + '}';
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m651O8oO888(Intent intent, Intent intent2, int i7) {
        intent.putExtra("_cAr_b_oX_|_P_user_id_", i7);
        intent.putExtra("_cAr_b_oX_|_P_target_", intent2);
    }
}
