package com.carbit.base.utils;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class CrashReport {
    protected static CrashReport mInstance;

    public static void onReceiveUpgradePatch(Context context, String str) {
        CrashReport crashReport = mInstance;
        if (crashReport != null) {
            crashReport.onReceiveUpgradePatchImp(context, str);
        }
    }

    public static void postCatchedException(Throwable th) {
        CrashReport crashReport = mInstance;
        if (crashReport != null) {
            crashReport.postCatchedExceptionImp(th);
        }
    }

    public abstract void onReceiveUpgradePatchImp(Context context, String str);

    public abstract void postCatchedExceptionImp(Throwable th);
}
