package com.google.android.libraries.navigation.internal.hw;

import android.content.Context;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class n {
    public static final Locale a(Context context) {
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        Intrinsics.i(locale, "get(...)");
        return locale;
    }
}
