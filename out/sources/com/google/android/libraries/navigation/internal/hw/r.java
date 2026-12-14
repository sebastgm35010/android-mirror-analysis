package com.google.android.libraries.navigation.internal.hw;

import android.content.Context;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f26116a;

    private r(CharSequence charSequence) {
        this.f26116a = charSequence;
    }

    public static r a(Context context, long j7, TimeZone timeZone, String str) {
        TimeZone timeZone2 = TimeZone.getDefault();
        long jG = org.joda.time.f.b(j7).G();
        boolean z6 = timeZone == null || timeZone2.getOffset(jG) == timeZone.getOffset(jG);
        if (true == z6) {
            timeZone = timeZone2;
        }
        String strB = t.b(context, j7, timeZone);
        if (!z6) {
            strB = context.getString(com.google.android.libraries.navigation.internal.hx.a.f26123b, strB, str);
        }
        return new r(strB);
    }
}
