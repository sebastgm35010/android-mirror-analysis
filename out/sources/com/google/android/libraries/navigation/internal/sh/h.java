package com.google.android.libraries.navigation.internal.sh;

import com.google.android.libraries.navigation.internal.yv.es;
import com.google.android.libraries.navigation.internal.yv.ex;

/* JADX INFO: loaded from: classes4.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f35469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f35470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f35471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Long f35472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final es f35473e;

    public h(int i7, es esVar, String str, String str2, Long l6) {
        this.f35469a = i7;
        this.f35473e = esVar;
        this.f35470b = str;
        this.f35471c = str2;
        this.f35472d = l6;
    }

    final synchronized ex a() {
        return (ex) this.f35473e.v();
    }

    final synchronized boolean b() {
        return ((ex) this.f35473e.f15117b).f41819d;
    }

    final synchronized boolean c() {
        return ((ex) this.f35473e.f15117b).f41820e;
    }
}
