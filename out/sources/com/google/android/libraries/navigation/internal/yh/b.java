package com.google.android.libraries.navigation.internal.yh;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f40384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.yg.h f40385b;

    public b() {
        com.google.android.libraries.navigation.internal.yg.i iVar = com.google.android.libraries.navigation.internal.yg.i.NO_OP;
        this.f40384a = "";
        this.f40385b = iVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yh.c
    public final com.google.android.libraries.navigation.internal.yg.j a(String str) {
        return new l(str, this.f40385b, Level.ALL, true, m.f40413a, m.f40414b);
    }
}
