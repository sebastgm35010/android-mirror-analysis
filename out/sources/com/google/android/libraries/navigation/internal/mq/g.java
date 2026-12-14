package com.google.android.libraries.navigation.internal.mq;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.AnyRes;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class g {
    public static String a(@AnyRes int i7, Context context) {
        try {
            return String.format(Locale.US, "R.%s.%s", context.getResources().getResourceTypeName(i7), context.getResources().getResourceEntryName(i7));
        } catch (Resources.NotFoundException unused) {
            return com.google.android.libraries.navigation.internal.b.b.j(i7, "Unknown Android resource (", ")");
        }
    }
}
