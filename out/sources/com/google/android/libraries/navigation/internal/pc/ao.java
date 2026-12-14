package com.google.android.libraries.navigation.internal.pc;

import android.content.Context;
import com.google.android.libraries.navigation.internal.aef.ls;
import com.google.android.libraries.navigation.internal.aef.mf;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;

/* JADX INFO: loaded from: classes4.dex */
public final class ao implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31080e;

    public ao(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4, com.google.android.libraries.navigation.internal.aff.a aVar5) {
        this.f31076a = aVar;
        this.f31077b = aVar2;
        this.f31078c = aVar3;
        this.f31079d = aVar4;
        this.f31080e = aVar5;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        com.google.android.libraries.navigation.internal.gb.f fVar = (com.google.android.libraries.navigation.internal.gb.f) this.f31076a.a();
        com.google.android.libraries.navigation.internal.mb.b bVar = (com.google.android.libraries.navigation.internal.mb.b) this.f31077b.a();
        final Context context = (Context) this.f31078c.a();
        com.google.android.libraries.navigation.internal.aff.a aVar = this.f31080e;
        final com.google.android.libraries.navigation.internal.aei.a aVarC = com.google.android.libraries.navigation.internal.ael.e.c(this.f31079d);
        final com.google.android.libraries.navigation.internal.aei.a aVarC2 = com.google.android.libraries.navigation.internal.ael.e.c(aVar);
        return new com.google.android.libraries.navigation.internal.pn.d(fVar, bVar, bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.pc.ah
            /* JADX WARN: Code duplicated, block: B:12:0x002c  */
            /* JADX WARN: Code duplicated, block: B:9:0x001d  */
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                com.google.android.libraries.navigation.internal.gc.k kVar = com.google.android.libraries.navigation.internal.gc.l.f24765a;
                boolean z6 = true;
                if (com.google.android.libraries.navigation.internal.gc.k.a(context)) {
                    ls lsVar = ((mf) aVarC.a()).f17585l;
                    if (lsVar == null) {
                        lsVar = ls.f17544a;
                    }
                    if (!lsVar.f17546b) {
                        if (!((com.google.android.libraries.navigation.internal.gk.q) aVarC2.a()).G()) {
                            z6 = false;
                        }
                    }
                } else if (!((com.google.android.libraries.navigation.internal.gk.q) aVarC2.a()).G()) {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            }
        }));
    }
}
