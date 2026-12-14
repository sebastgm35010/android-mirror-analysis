package com.google.android.libraries.navigation.internal.lx;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.kw.aq;
import com.google.android.libraries.navigation.internal.kw.ar;
import com.google.android.libraries.navigation.internal.kw.bb;
import com.google.android.libraries.navigation.internal.kw.bd;
import com.google.android.libraries.navigation.internal.kw.bj;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends com.google.android.libraries.navigation.internal.kv.o implements w {
    @VisibleForTesting(otherwise = 3)
    public n(@NonNull Context context, @NonNull t tVar) {
        super(context, u.f28630a, tVar, com.google.android.libraries.navigation.internal.kv.n.f27923a);
    }

    @Override // com.google.android.libraries.navigation.internal.lx.w
    public final com.google.android.libraries.navigation.internal.lw.o a() {
        bj bjVar = new bj();
        bjVar.f28040a = new bd() { // from class: com.google.android.libraries.navigation.internal.lx.j
            @Override // com.google.android.libraries.navigation.internal.kw.bd
            public final void a(Object obj, Object obj2) throws RemoteException {
                ((com.google.android.libraries.navigation.internal.ly.f) ((com.google.android.libraries.navigation.internal.ly.m) obj).u()).e(new k((com.google.android.libraries.navigation.internal.lw.r) obj2));
            }
        };
        bjVar.f28042c = 4501;
        return e(bjVar.a());
    }

    @Override // com.google.android.libraries.navigation.internal.lx.w
    public final void b(@NonNull v vVar) {
        final aq aqVarB = ar.b(vVar, this.f27933h, v.class.getSimpleName());
        final com.google.android.libraries.navigation.internal.ly.l lVar = ((t) this.f27931f).f28629b;
        bd bdVar = new bd() { // from class: com.google.android.libraries.navigation.internal.lx.h
            @Override // com.google.android.libraries.navigation.internal.kw.bd
            public final void a(Object obj, Object obj2) throws RemoteException {
                com.google.android.libraries.navigation.internal.ly.l lVar2 = new com.google.android.libraries.navigation.internal.ly.l(aqVarB);
                ((com.google.android.libraries.navigation.internal.ly.m) obj).G(lVar, lVar2, new l(this.f28616a, (com.google.android.libraries.navigation.internal.lw.r) obj2, lVar2));
            }
        };
        bd bdVar2 = new bd() { // from class: com.google.android.libraries.navigation.internal.lx.i
            @Override // com.google.android.libraries.navigation.internal.kw.bd
            public final void a(Object obj, Object obj2) throws RemoteException {
                n nVar = this.f28619a;
                ((com.google.android.libraries.navigation.internal.ly.m) obj).G(((t) nVar.f27931f).f28629b, null, new m(nVar, (com.google.android.libraries.navigation.internal.lw.r) obj2));
            }
        };
        bb bbVar = new bb();
        bbVar.f28018a = bdVar;
        bbVar.f28019b = bdVar2;
        bbVar.f28020c = aqVarB;
        bbVar.f28021d = new com.google.android.libraries.navigation.internal.ku.d[]{g.f28611a};
        bbVar.f28023f = 4507;
        f(bbVar.a());
    }
}
