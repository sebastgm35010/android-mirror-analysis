package com.google.android.libraries.navigation.internal.ic;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f26148a;

    static {
        Intrinsics.i(com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ic.c"), "forInjectedClassName(...)");
    }

    public final synchronized b a() {
        int i7;
        i7 = this.f26148a;
        this.f26148a = i7 + 1;
        return new b(String.valueOf(i7));
    }
}
