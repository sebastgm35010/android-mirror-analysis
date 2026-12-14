package com.google.android.libraries.navigation.internal.gq;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.hi.d;
import com.google.android.libraries.navigation.internal.hi.y;
import com.google.android.libraries.navigation.internal.hp.q;
import com.google.android.libraries.navigation.internal.ya.aa;
import com.google.android.libraries.navigation.internal.yc.da;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.nj;
import com.google.android.libraries.navigation.internal.yu.bg;
import com.google.android.libraries.navigation.internal.yu.dd;
import com.google.android.libraries.navigation.internal.yu.de;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public de f25111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final de f25112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f25113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f25114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q f25115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f25116f = new AtomicBoolean(false);

    public b(com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.aei.a aVar2, q qVar) {
        this.f25113c = aVar;
        this.f25114d = aVar2;
        this.f25115e = qVar;
        de deVar = qVar.d() ? (de) ((d) aVar.a()).f(y.P, (dg) de.f41241a.H(7), null) : null;
        de deVar2 = qVar.d() ? (de) ((d) aVar.a()).f(y.Q, (dg) de.f41241a.H(7), null) : null;
        if (deVar == null || deVar2 == null) {
            this.f25112b = deVar == null ? deVar2 : deVar;
        } else {
            this.f25112b = c(deVar, deVar2);
        }
        this.f25111a = deVar2 == null ? de.f41241a : deVar2;
    }

    private static ez b(de deVar) {
        return da.c(deVar.f41243b).f(new aa() { // from class: com.google.android.libraries.navigation.internal.gq.a
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return Integer.valueOf(((bg) obj).f41063b);
            }
        });
    }

    private static de c(de deVar, de deVar2) {
        ez ezVarB = b(deVar);
        ez ezVarB2 = b(deVar2);
        dd ddVar = (dd) de.f41241a.q();
        nj njVarListIterator = ezVarB.entrySet().listIterator();
        while (njVarListIterator.hasNext()) {
            Map.Entry entry = (Map.Entry) njVarListIterator.next();
            if (ezVarB2.containsKey(entry.getKey())) {
                bg bgVar = (bg) ezVarB2.get(entry.getKey());
                if (bgVar.f41064c >= ((bg) entry.getValue()).f41064c) {
                    ddVar.a(bgVar);
                } else {
                    ddVar.a((bg) entry.getValue());
                }
            } else {
                ddVar.a((bg) entry.getValue());
            }
        }
        nj njVarListIterator2 = ezVarB2.entrySet().listIterator();
        while (njVarListIterator2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) njVarListIterator2.next();
            if (!ezVarB.containsKey(entry2.getKey())) {
                ddVar.a((bg) entry2.getValue());
            }
        }
        return (de) ddVar.v();
    }

    public final synchronized void a(de deVar) {
        try {
            this.f25111a = c(this.f25111a, deVar);
            if (this.f25115e.d() && (!((com.google.android.libraries.navigation.internal.abd.dd) this.f25114d.a()).f10171e || this.f25116f.get())) {
                ((d) this.f25113c.a()).r(y.P, this.f25111a);
            }
            if (this.f25115e.d()) {
                dd ddVar = (dd) de.f41241a.q();
                for (bg bgVar : this.f25111a.f41243b) {
                    if (bgVar.f41065d) {
                        ddVar.a(bgVar);
                    }
                }
                ((d) this.f25113c.a()).r(y.Q, ((de) ddVar.f15117b).f41243b.size() == 0 ? null : ddVar.v());
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
