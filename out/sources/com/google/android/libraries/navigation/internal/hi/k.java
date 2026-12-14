package com.google.android.libraries.navigation.internal.hi;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes4.dex */
final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f25869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f25870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences.Editor f25871c;

    public k(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2) {
        this.f25869a = sharedPreferences;
        this.f25870b = sharedPreferences2;
        this.f25871c = sharedPreferences2.edit();
    }
}
