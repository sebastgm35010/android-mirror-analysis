package com.google.android.libraries.navigation.internal.mp;

import com.google.android.libraries.navigation.internal.mk.bw;
import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.cw;
import com.google.android.libraries.navigation.internal.mk.cx;
import com.google.android.libraries.navigation.internal.mk.dd;
import com.google.android.libraries.navigation.internal.ya.ak;

/* JADX INFO: loaded from: classes4.dex */
final class q extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final dd f28977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final w f28978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w f28979h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private bw f28980i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private bw f28981j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private bw f28982k;

    public q(cw cwVar, ck ckVar, StackTraceElement[] stackTraceElementArr, dd ddVar, w wVar, w wVar2) {
        super(cwVar, ckVar, com.google.android.libraries.navigation.internal.mk.a.f28708e, stackTraceElementArr);
        this.f28977f = ddVar;
        this.f28978g = wVar;
        this.f28979h = wVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.mp.c, com.google.android.libraries.navigation.internal.mk.bw
    public final void a() {
        super.a();
        bw bwVar = this.f28982k;
        if (bwVar != null) {
            bwVar.a();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.mp.c, com.google.android.libraries.navigation.internal.mk.bw
    public final void d(cx cxVar) {
        super.d(cxVar);
        bw bwVar = this.f28980i;
        if (bwVar != null) {
            bwVar.d(cxVar);
        }
        bw bwVar2 = this.f28981j;
        if (bwVar2 != null) {
            bwVar2.d(cxVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.mp.c
    public final ak e(ak akVar) {
        bw bwVar = this.f28982k;
        if (bwVar != null) {
            akVar.e("expressionValue", bwVar == this.f28980i);
        } else {
            akVar.g("expressionValue", "<not evaluated>");
        }
        akVar.g("thenBinding", this.f28980i);
        akVar.g("elseBinding", this.f28981j);
        return akVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mp.c
    protected final void g(cx cxVar, cs csVar, boolean z6) {
        bw bwVar;
        this.f28958d.f28817c.getContext();
        if (((Boolean) this.f28977f.a(csVar)).booleanValue()) {
            if (this.f28980i == null) {
                this.f28980i = this.f28978g.d(this.f28958d);
            }
            bwVar = this.f28980i;
        } else {
            if (this.f28981j == null) {
                this.f28981j = this.f28979h.d(this.f28958d);
            }
            bwVar = this.f28981j;
        }
        if (bwVar != this.f28982k) {
            this.f28982k = bwVar;
            bwVar.a();
        }
        this.f28982k.b(cxVar, csVar, z6);
        this.f28959e = false;
    }
}
