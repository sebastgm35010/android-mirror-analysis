package com.google.android.libraries.navigation.internal.ks;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.kq.am;
import com.google.android.libraries.navigation.internal.kv.ac;
import com.google.android.libraries.navigation.internal.kw.ai;
import com.google.android.libraries.navigation.internal.kw.av;
import com.google.android.libraries.navigation.internal.kw.bd;
import com.google.android.libraries.navigation.internal.kw.bj;
import com.google.android.libraries.navigation.internal.ya.br;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends com.google.android.libraries.navigation.internal.kv.o implements com.google.android.libraries.navigation.internal.kq.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final br f27811a;

    static {
        new AtomicBoolean(false);
    }

    @VisibleForTesting
    public h(Context context, br brVar) {
        com.google.android.libraries.navigation.internal.kv.k kVar = com.google.android.libraries.navigation.internal.kq.e.f27755d;
        com.google.android.libraries.navigation.internal.kv.f fVar = com.google.android.libraries.navigation.internal.kv.g.f27916a;
        com.google.android.libraries.navigation.internal.kv.m mVar = new com.google.android.libraries.navigation.internal.kv.m();
        mVar.f27921a = new com.google.android.libraries.navigation.internal.kw.h();
        super(context, kVar, fVar, mVar.a());
        this.f27811a = brVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kq.l
    public final com.google.android.libraries.navigation.internal.kv.t a(com.google.android.libraries.navigation.internal.kq.j jVar) {
        g gVar = new g(this, jVar, this.f27935j);
        boolean z6 = true;
        if (!gVar.f28070g && !((Boolean) com.google.android.libraries.navigation.internal.kw.q.f28064b.get()).booleanValue()) {
            z6 = false;
        }
        gVar.f28070g = z6;
        ai aiVar = this.f27936k;
        aiVar.f27983p.sendMessage(aiVar.f27983p.obtainMessage(4, new av(new com.google.android.libraries.navigation.internal.kw.c(gVar), aiVar.f27979l.get(), this)));
        return gVar;
    }

    public final void b(final a aVar) {
        if (aVar.f27804a.isEmpty()) {
            com.google.android.libraries.navigation.internal.lw.x.a(ac.f27907a);
            return;
        }
        bj bjVar = new bj();
        bjVar.f28040a = new bd() { // from class: com.google.android.libraries.navigation.internal.ks.d
            @Override // com.google.android.libraries.navigation.internal.kw.bd
            public final void a(Object obj, Object obj2) throws RemoteException {
                ((q) ((i) obj).u()).e(new e((com.google.android.libraries.navigation.internal.lw.r) obj2), aVar);
            }
        };
        bjVar.f28041b = new com.google.android.libraries.navigation.internal.ku.d[]{am.f27720a};
        bjVar.b();
        d(bjVar.a());
    }
}
