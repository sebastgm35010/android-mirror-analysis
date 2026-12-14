package com.google.android.libraries.navigation.internal.lz;

import android.content.ContentResolver;
import android.net.Uri;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f28646a = Uri.parse("content://com.google.settings/partner");

    public static String b(ContentResolver contentResolver, String str) {
        return a.a(contentResolver, f28646a, str);
    }

    public static String c(ContentResolver contentResolver, String str, String str2) {
        String strB = b(contentResolver, str);
        return strB == null ? str2 : strB;
    }
}
