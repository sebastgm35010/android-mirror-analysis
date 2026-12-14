package com.google.android.libraries.navigation.internal.mp;

import com.google.android.libraries.navigation.internal.mk.by;
import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.cw;
import com.google.android.libraries.navigation.internal.mk.cx;

/* JADX INFO: loaded from: classes4.dex */
final class u extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final by f28990f;

    public u(cw cwVar, ck ckVar, cx cxVar, StackTraceElement[] stackTraceElementArr, by byVar) {
        super(cwVar, ckVar, cxVar, stackTraceElementArr);
        this.f28990f = byVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mp.a
    protected final Object f(cs csVar) {
        return this.f28990f.a(csVar, this.f28958d.f28817c.getContext());
    }
}
