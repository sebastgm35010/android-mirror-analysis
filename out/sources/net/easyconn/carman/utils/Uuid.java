package net.easyconn.carman.utils;

import android.content.Context;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes8.dex */
public class Uuid {
    public static String getUuid(Context context) {
        return ContextCompat.checkSelfPermission(context, "android.permission.READ_PHONE_STATE") != 0 ? "" : f2.a.g(context);
    }
}
