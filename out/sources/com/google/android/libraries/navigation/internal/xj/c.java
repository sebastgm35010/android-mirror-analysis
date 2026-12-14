package com.google.android.libraries.navigation.internal.xj;

import android.net.Uri;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static Uri a(Uri uri, String str) {
        return uri.buildUpon().path(String.valueOf(uri.getPath()).concat(str)).build();
    }
}
