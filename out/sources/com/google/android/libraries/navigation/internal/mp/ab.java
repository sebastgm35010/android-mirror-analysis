package com.google.android.libraries.navigation.internal.mp;

import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.cw;
import com.google.android.libraries.navigation.internal.mk.cx;
import com.google.android.libraries.navigation.internal.mk.dd;

/* JADX INFO: loaded from: classes4.dex */
final class ab extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final dd f28953f;

    public ab(cw cwVar, ck ckVar, cx cxVar, StackTraceElement[] stackTraceElementArr, dd ddVar) {
        super(cwVar, ckVar, cxVar, stackTraceElementArr);
        this.f28953f = ddVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mp.a
    protected final Object f(cs csVar) {
        return this.f28953f.a(csVar);
    }
}
