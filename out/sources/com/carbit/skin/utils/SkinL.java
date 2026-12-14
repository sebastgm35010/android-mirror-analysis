package com.carbit.skin.utils;

import android.util.Log;
import com.carbit.skin.SkinConfig;

/* JADX INFO: loaded from: classes3.dex */
public class SkinL {
    private static final boolean DEBUG = SkinConfig.isDebug();

    public static void e(String str, String str2) {
        if (DEBUG) {
            Log.e(str, str2);
        }
    }

    public static void i(String str, String str2) {
        if (DEBUG) {
            Log.i(str, str2);
        }
    }

    public static void w(String str, String str2) {
        if (DEBUG) {
            Log.w(str, str2);
        }
    }
}
