package com.google.android.libraries.navigation.internal.kz;

import android.net.Uri;

/* JADX INFO: loaded from: classes4.dex */
public final class ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Uri f28122a;

    static {
        Uri uri = Uri.parse("https://plus.google.com/");
        f28122a = uri;
        uri.buildUpon().appendPath("circles").appendPath("find").build();
    }
}
