package com.google.android.libraries.navigation.internal.wn;

/* JADX INFO: loaded from: classes4.dex */
enum w {
    PROD("navigationsdkusage.googleapis.com"),
    STAGING("staging-navigationsdkusage.sandbox.googleapis.com"),
    AUTOPUSH("autopush-navigationsdkusage.sandbox.googleapis.com"),
    EMPTY("");


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final String f38780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final String f38781f;

    w(String str) {
        this.f38780e = str;
        this.f38781f = !str.isEmpty() ? com.google.android.libraries.navigation.internal.b.b.g(str, "https://", "/v1:reportUsage") : "";
    }
}
