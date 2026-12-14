package com.google.android.libraries.navigation.internal.mp;

import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.cw;
import com.google.android.libraries.navigation.internal.mk.cx;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.am;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object f28951f;

    protected a(cw cwVar, ck ckVar, cx cxVar, StackTraceElement[] stackTraceElementArr) {
        super(cwVar, ckVar, cxVar, stackTraceElementArr);
    }

    @Override // com.google.android.libraries.navigation.internal.mp.c, com.google.android.libraries.navigation.internal.mk.bw
    public final void a() {
        super.a();
        this.f28951f = null;
    }

    @Override // com.google.android.libraries.navigation.internal.mp.c
    public final ak e(ak akVar) {
        akVar.g("propertyValue", this.f28951f);
        return akVar;
    }

    protected abstract Object f(cs csVar);

    @Override // com.google.android.libraries.navigation.internal.mp.c
    protected final void g(cx cxVar, cs csVar, boolean z6) {
        boolean z7 = true;
        if (!this.f28959e && !z6) {
            z7 = false;
        }
        Object objF = f(csVar);
        if (!z7 && am.a(objF, this.f28951f)) {
            return;
        }
        this.f28951f = objF;
        if (!cxVar.a(this.f28956b, this.f28951f, this.f28958d) && !this.f28957c.a(this.f28956b, this.f28951f, this.f28958d)) {
            h();
        }
        this.f28959e = false;
    }
}
