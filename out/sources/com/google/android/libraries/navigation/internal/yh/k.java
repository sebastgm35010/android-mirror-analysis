package com.google.android.libraries.navigation.internal.yh;

import com.google.android.libraries.navigation.internal.yg.u;
import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f40402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.yg.h f40403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f40404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f40405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Level f40406e;

    public k(com.google.android.libraries.navigation.internal.yg.h hVar, Level level, Set set, u uVar) {
        this.f40402a = "";
        this.f40403b = hVar;
        this.f40406e = level;
        this.f40404c = set;
        this.f40405d = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yh.c
    public final com.google.android.libraries.navigation.internal.yg.j a(String str) {
        return new m(str, this.f40403b, this.f40406e, this.f40404c, this.f40405d);
    }

    private k() {
        this(com.google.android.libraries.navigation.internal.yg.i.NO_OP, Level.ALL, m.f40413a, m.f40414b);
    }
}
