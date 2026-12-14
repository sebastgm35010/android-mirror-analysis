package com.google.android.libraries.navigation.internal.lb;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.libraries.navigation.internal.kv.j;
import com.google.android.libraries.navigation.internal.kv.k;
import com.google.android.libraries.navigation.internal.kv.n;
import com.google.android.libraries.navigation.internal.kv.o;
import com.google.android.libraries.navigation.internal.kw.bd;
import com.google.android.libraries.navigation.internal.kw.bj;
import com.google.android.libraries.navigation.internal.kz.bi;
import com.google.android.libraries.navigation.internal.kz.bk;
import com.google.android.libraries.navigation.internal.kz.bl;
import com.google.android.libraries.navigation.internal.lw.r;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends o implements bk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j f28253a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.kv.a f28254l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final k f28255m;

    static {
        j jVar = new j();
        f28253a = jVar;
        d dVar = new d();
        f28254l = dVar;
        f28255m = new k("ClientTelemetry.API", dVar, jVar);
    }

    public e(Context context, bl blVar) {
        super(context, f28255m, blVar, n.f27923a);
    }

    @Override // com.google.android.libraries.navigation.internal.kz.bk
    public final void a(final bi biVar) {
        bj bjVar = new bj();
        bjVar.f28041b = new com.google.android.libraries.navigation.internal.ku.d[]{com.google.android.libraries.navigation.internal.kt.a.f27839a};
        bjVar.b();
        bjVar.f28040a = new bd() { // from class: com.google.android.libraries.navigation.internal.lb.c
            @Override // com.google.android.libraries.navigation.internal.kw.bd
            public final void a(Object obj, Object obj2) throws RemoteException {
                ((b) ((f) obj).u()).e(biVar);
                ((r) obj2).b(null);
            }
        };
        d(bjVar.a());
    }
}
