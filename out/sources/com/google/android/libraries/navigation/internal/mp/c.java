package com.google.android.libraries.navigation.internal.mp;

import android.content.Context;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.libraries.navigation.internal.mk.al;
import com.google.android.libraries.navigation.internal.mk.bw;
import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.cw;
import com.google.android.libraries.navigation.internal.mk.cx;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.cb;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c implements bw {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cw f28956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final cx f28957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ck f28958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f28959e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final StackTraceElement[] f28960f;

    public c(cw cwVar, ck ckVar, cx cxVar, StackTraceElement[] stackTraceElementArr) {
        this.f28956b = cwVar;
        this.f28958d = ckVar;
        this.f28957c = cxVar;
        this.f28960f = stackTraceElementArr;
    }

    private final boolean f(cx cxVar) {
        return cxVar.b(this.f28956b, this.f28958d);
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bw
    public void a() {
        this.f28959e = true;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bw
    public final void b(cx cxVar, cs csVar, boolean z6) {
        Context context = this.f28958d.f28817c.getContext();
        ThreadLocal threadLocal = al.f28730a;
        threadLocal.set(context);
        g(cxVar, csVar, z6);
        threadLocal.remove();
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bw
    public final boolean c() {
        return this.f28959e;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bw
    public void d(cx cxVar) {
        if (cxVar != null && !f(cxVar)) {
            f(this.f28957c);
        }
        a();
    }

    public abstract ak e(ak akVar);

    protected abstract void g(cx cxVar, cs csVar, boolean z6);

    protected final void h() {
        cw cwVar = this.f28956b;
        if ((cwVar instanceof com.google.android.libraries.navigation.internal.mk.e) && ((com.google.android.libraries.navigation.internal.mk.e) cwVar).a()) {
            return;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Property declaration");
        illegalArgumentException.setStackTrace(this.f28960f);
        throw new cb("ViewPropertyBinder was unable to apply property after trying all possible appliers. This probably means you are trying to apply a property to a kind of view that doesn't support it.\n ".concat(toString()), illegalArgumentException);
    }

    public final String toString() {
        ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("propertyType", this.f28956b);
        akVarB.g(TtmlNode.TAG_LAYOUT, this.f28958d.f28820f);
        akVarB.g("view", this.f28958d.f28817c);
        return e(akVarB).toString();
    }
}
