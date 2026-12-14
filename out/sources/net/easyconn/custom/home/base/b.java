package net.easyconn.custom.home.base;

import android.content.Context;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {
    public static int a(Context context, int i7) {
        return (int) TypedValue.applyDimension(1, i7, context.getResources().getDisplayMetrics());
    }
}
