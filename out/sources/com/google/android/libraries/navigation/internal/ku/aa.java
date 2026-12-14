package com.google.android.libraries.navigation.internal.ku;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aa f27846a = new aa(true, null, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f27847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f27848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Throwable f27849d;

    public aa(boolean z6, String str, Throwable th) {
        this.f27847b = z6;
        this.f27848c = str;
        this.f27849d = th;
    }

    static aa b(@NonNull String str) {
        return new aa(false, str, null);
    }

    static aa c(@NonNull String str, @NonNull Throwable th) {
        return new aa(false, str, th);
    }

    public void a() {
    }
}
