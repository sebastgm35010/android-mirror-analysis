package com.google.android.libraries.navigation.internal.hy;

import com.google.android.libraries.navigation.internal.aef.n;
import com.google.android.libraries.navigation.internal.ya.an;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Long f26131a = 101L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Long f26132b = 999999999L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final an f26133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f26134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hz.b f26135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Long f26136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f26137g;

    public b(int i7, an anVar, String str, com.google.android.libraries.navigation.internal.hz.b bVar, Long l6) {
        this.f26137g = i7;
        this.f26133c = anVar;
        this.f26134d = str;
        this.f26135e = bVar;
        this.f26136f = l6;
    }

    public final com.google.android.libraries.navigation.internal.hz.b a() {
        return this.f26135e;
    }

    public final an b() {
        return this.f26133c;
    }

    public final Long c() {
        return this.f26136f;
    }

    public final String d() {
        int i7 = this.f26137g;
        return (i7 == n.f17634k || i7 == n.f17635l || i7 == n.f17629f || i7 == n.f17627d) ? this.f26135e.toString() : this.f26134d;
    }

    public final int e() {
        return this.f26137g;
    }
}
