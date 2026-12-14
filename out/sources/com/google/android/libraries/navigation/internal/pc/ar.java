package com.google.android.libraries.navigation.internal.pc;

import com.google.android.libraries.navigation.internal.aef.ls;
import com.google.android.libraries.navigation.internal.aef.mf;
import com.google.android.libraries.navigation.internal.ig.cs;
import com.google.android.libraries.navigation.internal.qd.bi;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ze.bl;

/* JADX INFO: loaded from: classes4.dex */
public final class ar implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31095g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31096h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31097i;

    public ar(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4, com.google.android.libraries.navigation.internal.aff.a aVar5, com.google.android.libraries.navigation.internal.aff.a aVar6, com.google.android.libraries.navigation.internal.aff.a aVar7, com.google.android.libraries.navigation.internal.aff.a aVar8, com.google.android.libraries.navigation.internal.aff.a aVar9) {
        this.f31089a = aVar;
        this.f31090b = aVar2;
        this.f31091c = aVar3;
        this.f31092d = aVar4;
        this.f31093e = aVar5;
        this.f31094f = aVar6;
        this.f31095g = aVar7;
        this.f31096h = aVar8;
        this.f31097i = aVar9;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        com.google.android.libraries.navigation.internal.mb.b bVar = (com.google.android.libraries.navigation.internal.mb.b) this.f31089a.a();
        com.google.android.libraries.navigation.internal.aei.a aVarC = com.google.android.libraries.navigation.internal.ael.e.c(this.f31091c);
        com.google.android.libraries.navigation.internal.aei.a aVarC2 = com.google.android.libraries.navigation.internal.ael.e.c(this.f31092d);
        com.google.android.libraries.navigation.internal.aei.a aVarC3 = com.google.android.libraries.navigation.internal.ael.e.c(this.f31093e);
        bl blVarA = ((com.google.android.libraries.navigation.internal.ip.ac) this.f31094f).a();
        bl blVarA2 = ((com.google.android.libraries.navigation.internal.mz.b) this.f31095g).a();
        com.google.android.libraries.navigation.internal.aei.a aVarC4 = com.google.android.libraries.navigation.internal.ael.e.c(this.f31096h);
        final mf mfVarA = ((cs) this.f31097i).a();
        ls lsVar = mfVarA.f17585l;
        if (lsVar == null) {
            lsVar = ls.f17544a;
        }
        return new bi(bVar, aVarC, aVarC2, aVarC3, blVarA, blVarA2, aVarC4, lsVar, new br() { // from class: com.google.android.libraries.navigation.internal.pc.al
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Integer.valueOf(mfVarA.f17598y);
            }
        });
    }
}
