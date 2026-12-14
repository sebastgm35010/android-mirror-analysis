package com.google.android.libraries.navigation.internal.bu;

import android.content.res.Resources;
import com.google.android.libraries.navigation.internal.ya.aq;

/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f21277a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.bu.t");

    public static String a(Resources resources, String str, String str2, String str3) {
        if (str3 == null) {
            ((com.google.android.libraries.navigation.internal.ye.h) f21277a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F('c')).p("Cannot get transfer description for null head sign");
            str3 = "";
        }
        return aq.c(str2) ? resources.getString(com.google.android.libraries.navigation.internal.qa.e.f33235w, str, str3) : resources.getString(com.google.android.libraries.navigation.internal.qa.e.f33236x, str, str2, str3);
    }
}
