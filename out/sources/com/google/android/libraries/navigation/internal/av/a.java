package com.google.android.libraries.navigation.internal.av;

import com.google.android.libraries.navigation.internal.ax.d;
import com.google.android.libraries.navigation.internal.nh.m;
import com.google.android.libraries.navigation.internal.nh.o;
import com.google.android.libraries.navigation.internal.nh.p;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.k0;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f20350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f20351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p f20352c;

    public a(d transitionLogger) {
        Intrinsics.j(transitionLogger, "transitionLogger");
        this.f20350a = transitionLogger;
        Boolean bool = Boolean.FALSE;
        this.f20351b = new p(bool);
        new p(bool);
        new p(bool);
        new p(bool);
        p pVar = new p(new com.google.android.libraries.navigation.internal.au.a());
        this.f20352c = pVar;
        k0.a(bool);
        k0.a(bool);
        k0.a(bool);
        k0.a(bool);
        Object objC = pVar.f29299a.c();
        if (objC == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        transitionLogger.a(objC);
    }

    public final m a() {
        o oVar = this.f20351b.f29299a;
        Intrinsics.i(oVar, "getObservableState(...)");
        return oVar;
    }
}
