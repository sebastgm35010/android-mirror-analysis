package com.carbit.carbox.CBCore.w;

import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.y.lLi1LL;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.w.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class IL {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Intent f831O8oO888;
    public final boolean Oo0;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final IBinder f832O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final ServiceInfo f833Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final int f834o0o0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public final int f835oO;

    public IL(Intent intent, ServiceInfo serviceInfo, IBinder iBinder, int i7, int i8, boolean z6) {
        this.f831O8oO888 = intent;
        this.f833Ooo = serviceInfo;
        this.f834o0o0 = i7;
        this.f835oO = i8;
        this.f832O8 = iBinder;
        this.Oo0 = z6;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static IL m656O8oO888(Intent intent) {
        LlLLL.m693O8oO888("ProxyServiceRecord", "create: " + intent);
        if (intent == null) {
            return null;
        }
        return new IL((Intent) intent.getParcelableExtra("_cAr_b_oX_|_target_"), (ServiceInfo) intent.getParcelableExtra("_cAr_b_oX_|_service_info_"), lLi1LL.m785O8oO888(intent, "_cAr_b_oX_|_token_"), intent.getIntExtra("_cAr_b_oX_|_user_id_", 0), intent.getIntExtra("_cAr_b_oX_|_start_id_", 0), intent.getBooleanExtra("_cAr_b_oX_|_foreground_", false));
    }

    public String toString() {
        return "ProxyServiceRecord{mServiceIntent=" + this.f831O8oO888 + ", mServiceInfo=" + this.f833Ooo + ", mToken=" + this.f832O8 + ", mUserId=" + this.f834o0o0 + ", mStartId=" + this.f835oO + ", mRequireForeground=" + this.Oo0 + '}';
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m657O8oO888(Intent intent, Intent intent2, ServiceInfo serviceInfo, IBinder iBinder, int i7, int i8, boolean z6) {
        intent.putExtra("_cAr_b_oX_|_target_", new Intent(intent2));
        intent.putExtra("_cAr_b_oX_|_service_info_", serviceInfo);
        intent.putExtra("_cAr_b_oX_|_user_id_", i7);
        intent.putExtra("_cAr_b_oX_|_start_id_", i8);
        intent.putExtra("_cAr_b_oX_|_foreground_", z6);
        lLi1LL.m787O8oO888(intent, "_cAr_b_oX_|_token_", iBinder);
    }
}
