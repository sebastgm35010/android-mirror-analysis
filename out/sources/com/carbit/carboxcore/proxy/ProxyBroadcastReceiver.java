package com.carbit.carboxcore.proxy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.carbit.carbox.CBCore.w.ILil;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.IL1Iii;
import com.carbit.carboxcore.core.system.pm.BPackage;
import com.carbit.carboxcore.entity.am.PendingResultData;

/* JADX INFO: loaded from: classes.dex */
public class ProxyBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final BPackage.ILil f1298O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final BPackage.ActivityIntentInfo f1299Ooo;

    public ProxyBroadcastReceiver() {
        this.f1298O8oO888 = null;
        this.f1299Ooo = null;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int m1345O8oO888() {
        int iM807O8oO888 = IL1Iii.m801O8().m807O8oO888();
        if (iM807O8oO888 == 0) {
            LlLLL.m697Ooo("ProxyBroadcastReceiver", "checkSysEnv: Process.killProcess: " + Process.myPid());
            Process.killProcess(Process.myPid());
        }
        return iM807O8oO888;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        LlLLL.m692O8oO888("ProxyBroadcastReceiver", intent);
        if (m1345O8oO888() == 0) {
            return;
        }
        intent.setExtrasClassLoader(context.getClassLoader());
        ILil iLilM654O8oO888 = ILil.m654O8oO888(intent);
        if (iLilM654O8oO888.f829O8oO888 == null) {
            return;
        }
        BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        try {
            IL1Iii.Oo0().m416O8oO888(iLilM654O8oO888.f829O8oO888, new PendingResultData(pendingResultGoAsync), iLilM654O8oO888.f830Ooo);
        } catch (RemoteException unused) {
            pendingResultGoAsync.finish();
        }
    }

    public ProxyBroadcastReceiver(@NonNull BPackage.ILil iLil, BPackage.ActivityIntentInfo activityIntentInfo) {
        this.f1298O8oO888 = iLil;
        this.f1299Ooo = activityIntentInfo;
    }
}
