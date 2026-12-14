package com.huawei.hianalytics.mn.no.b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class no {
    public static boolean mn(Context context) {
        return System.currentTimeMillis() - com.huawei.hianalytics.mn.no.uv.mn.no(context, "Privacy_MY", "flashKeyTime", -1L) > 43200000;
    }

    public static boolean mn(Context context, String str) {
        if (context == null) {
            return true;
        }
        if (context.checkSelfPermission(str) == 0) {
            return false;
        }
        com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "not have read phone permission!");
        return true;
    }

    @SuppressLint({"DefaultLocale"})
    public static boolean mn(Context context, String str, int i7) {
        long length = new File(context.getFilesDir(), "../shared_prefs/".concat(String.valueOf(com.huawei.hianalytics.mn.no.uv.mn.mn(context, str) + ".xml"))).length();
        if (length <= i7) {
            return false;
        }
        com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", String.format("reach local file limited size - file len: %d limitedSize: %d", Long.valueOf(length), Integer.valueOf(i7)));
        return true;
    }

    public static boolean mn(String str, long j7, long j8) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            return j7 - Long.parseLong(str) > j8;
        } catch (NumberFormatException unused) {
            com.huawei.hianalytics.mn.no.qr.mn.op("TaskAssistant", "isTimeExpired(): Data type conversion error : number format !");
            return true;
        }
    }
}
