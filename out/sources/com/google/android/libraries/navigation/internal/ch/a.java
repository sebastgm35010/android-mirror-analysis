package com.google.android.libraries.navigation.internal.ch;

import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a implements com.google.android.libraries.navigation.internal.cg.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final er f21565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f21566b;

    private a(er erVar, Runnable runnable) {
        this.f21565a = erVar;
        this.f21566b = runnable;
    }

    public static a c(com.google.android.libraries.navigation.internal.cg.c cVar, Runnable runnable) {
        return new a(er.q(cVar), runnable);
    }

    @Override // com.google.android.libraries.navigation.internal.cg.b
    public cs.a a() {
        this.f21566b.run();
        return cs.a.f28838a;
    }

    @Override // com.google.android.libraries.navigation.internal.cg.b
    public List<com.google.android.libraries.navigation.internal.cg.c> b() {
        return this.f21565a;
    }
}
