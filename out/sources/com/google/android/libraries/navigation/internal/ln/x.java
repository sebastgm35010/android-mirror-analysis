package com.google.android.libraries.navigation.internal.ln;

import android.content.Context;
import android.os.Looper;
import com.google.android.libraries.navigation.internal.kw.ao;
import com.google.android.libraries.navigation.internal.kw.aq;
import com.google.android.libraries.navigation.internal.kw.ar;
import com.google.android.libraries.navigation.internal.kw.bb;
import com.google.android.libraries.navigation.internal.kw.bd;
import com.google.android.libraries.navigation.internal.kz.ba;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends com.google.android.libraries.navigation.internal.kv.o implements com.google.android.libraries.navigation.internal.lm.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.kv.j f28450a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.kv.k f28451l;

    static {
        com.google.android.libraries.navigation.internal.kv.j jVar = new com.google.android.libraries.navigation.internal.kv.j();
        f28450a = jVar;
        f28451l = new com.google.android.libraries.navigation.internal.kv.k("LocationServices.API", new u(), jVar);
    }

    public x(Context context) {
        super(context, f28451l, com.google.android.libraries.navigation.internal.kv.g.f27916a, com.google.android.libraries.navigation.internal.kv.n.f27923a);
    }

    @Override // com.google.android.libraries.navigation.internal.lm.m
    public final void a(com.google.android.libraries.navigation.internal.lm.x xVar) {
        g(ar.a(xVar, com.google.android.libraries.navigation.internal.lm.x.class.getSimpleName()), 2418).a(new r(), new com.google.android.libraries.navigation.internal.lw.a() { // from class: com.google.android.libraries.navigation.internal.ln.n
            @Override // com.google.android.libraries.navigation.internal.lw.a
            public final Object a(com.google.android.libraries.navigation.internal.lw.o oVar) {
                return null;
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.lm.m
    public final void b(final com.google.android.libraries.navigation.internal.lm.z zVar, com.google.android.libraries.navigation.internal.lm.x xVar, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            ba.k(looper, "invalid null looper");
        }
        aq aqVarB = ar.b(xVar, looper, com.google.android.libraries.navigation.internal.lm.x.class.getSimpleName());
        final w wVar = new w(this, aqVarB, new v() { // from class: com.google.android.libraries.navigation.internal.ln.s
            @Override // com.google.android.libraries.navigation.internal.ln.v
            public final void a(ah ahVar, ao aoVar, boolean z6, com.google.android.libraries.navigation.internal.lw.r rVar) {
                synchronized (ahVar.f28417t) {
                    try {
                        ag agVar = (ag) ahVar.f28417t.remove(aoVar);
                        if (agVar == null) {
                            rVar.b(Boolean.FALSE);
                            return;
                        }
                        agVar.f28416a.b().a();
                        if (!z6) {
                            rVar.b(Boolean.TRUE);
                        } else if (ahVar.G(com.google.android.libraries.navigation.internal.lm.l.f28369j)) {
                            ((l) ahVar.u()).g(ai.a(null, agVar, "ILocationCallback@" + System.identityHashCode(agVar.asBinder())), new z(Boolean.TRUE, rVar));
                        } else {
                            ((l) ahVar.u()).i(new am(2, null, null, agVar.asBinder(), null, new aa(Boolean.TRUE, rVar), null));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
        bd bdVar = new bd() { // from class: com.google.android.libraries.navigation.internal.ln.t
            @Override // com.google.android.libraries.navigation.internal.kw.bd
            public final void a(Object obj, Object obj2) {
                ag agVar;
                w wVar2 = wVar;
                ah ahVar = (ah) obj;
                aq aqVarB2 = wVar2.b();
                ao aoVar = aqVarB2.f27994b;
                Objects.requireNonNull(aoVar);
                boolean zG = ahVar.G(com.google.android.libraries.navigation.internal.lm.l.f28369j);
                synchronized (ahVar.f28417t) {
                    try {
                        ag agVar2 = (ag) ahVar.f28417t.get(aoVar);
                        if (agVar2 == null || zG) {
                            agVar = new ag(wVar2);
                            ahVar.f28417t.put(aoVar, agVar);
                        } else {
                            agVar2.f28416a.c(aqVarB2);
                            agVar = agVar2;
                            agVar2 = null;
                        }
                        com.google.android.libraries.navigation.internal.lm.z zVar2 = zVar;
                        if (zG) {
                            ((l) ahVar.u()).e(ai.a(agVar2, agVar, aoVar.a()), zVar2, new z(null, (com.google.android.libraries.navigation.internal.lw.r) obj2));
                        } else {
                            ((l) ahVar.u()).i(new am(1, new ak(zVar2, null, false, false, false, false, Long.MAX_VALUE), null, agVar.asBinder(), null, new y((com.google.android.libraries.navigation.internal.lw.r) obj2, agVar), aoVar.a()));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
        bb bbVar = new bb();
        bbVar.f28018a = bdVar;
        bbVar.f28019b = wVar;
        bbVar.f28020c = aqVarB;
        bbVar.f28023f = 2436;
        f(bbVar.a());
    }
}
