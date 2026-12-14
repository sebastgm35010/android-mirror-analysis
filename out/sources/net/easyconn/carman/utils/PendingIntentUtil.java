package net.easyconn.carman.utils;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes8.dex */
public class PendingIntentUtil {
    private static int checkFlags(int i7) {
        if (i7 == 0) {
            return 67108864;
        }
        return i7 | 67108864;
    }

    public static PendingIntent getActivity(Context context, int i7, Intent intent) {
        return getActivity(context, i7, intent, 0);
    }

    public static PendingIntent getBroadcast(Context context, int i7, Intent intent) {
        return getBroadcast(context, i7, intent, 0);
    }

    public static PendingIntent getService(Context context, int i7, Intent intent) {
        return getService(context, i7, intent, 0);
    }

    public static PendingIntent getActivity(Context context, int i7, Intent intent, int i8) {
        return PendingIntent.getActivity(context, i7, intent, checkFlags(i8));
    }

    public static PendingIntent getBroadcast(Context context, int i7, Intent intent, int i8) {
        return PendingIntent.getBroadcast(context, i7, intent, checkFlags(i8));
    }

    public static PendingIntent getService(Context context, int i7, Intent intent, int i8) {
        return PendingIntent.getService(context, i7, intent, checkFlags(i8));
    }
}
