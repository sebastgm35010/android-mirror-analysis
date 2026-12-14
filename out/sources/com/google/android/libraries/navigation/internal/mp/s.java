package com.google.android.libraries.navigation.internal.mp;

import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.cw;
import com.google.android.libraries.navigation.internal.mk.cx;
import com.google.android.libraries.navigation.internal.ya.ak;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Object f28986f;

    public s(cw cwVar, ck ckVar, cx cxVar, StackTraceElement[] stackTraceElementArr, Object obj) {
        super(cwVar, ckVar, cxVar, stackTraceElementArr);
        this.f28986f = obj;
    }

    @Override // com.google.android.libraries.navigation.internal.mp.c
    public final ak e(ak akVar) {
        akVar.g("propertyValue", this.f28986f);
        return akVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mp.c
    protected final void g(cx cxVar, cs csVar, boolean z6) {
        if (this.f28959e || z6) {
            if (!cxVar.a(this.f28956b, this.f28986f, this.f28958d) && !this.f28957c.a(this.f28956b, this.f28986f, this.f28958d)) {
                h();
            }
            this.f28959e = false;
        }
    }
}
