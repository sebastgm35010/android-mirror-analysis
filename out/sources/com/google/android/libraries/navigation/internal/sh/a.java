package com.google.android.libraries.navigation.internal.sh;

import android.app.PendingIntent;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.libraries.navigation.internal.kw.bd;
import com.google.android.libraries.navigation.internal.kw.bj;
import com.google.android.libraries.navigation.internal.kz.ba;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements com.google.android.libraries.navigation.internal.ru.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f35400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.d f35401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PendingIntent f35402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.lm.a f35403d;

    public a(Context context, com.google.android.libraries.navigation.internal.gk.d dVar) {
        this.f35400a = context;
        this.f35401b = dVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void a(com.google.android.libraries.navigation.internal.ru.c cVar) {
        this.f35401b.b();
        com.google.android.libraries.navigation.internal.gd.b.a();
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void b(boolean z6) {
        Object obj = this.f35403d;
        if (obj == null) {
            return;
        }
        this.f35403d = null;
        ar.q(this.f35402c);
        final PendingIntent pendingIntent = this.f35402c;
        bj bjVar = new bj();
        bjVar.f28040a = new bd() { // from class: com.google.android.libraries.navigation.internal.ln.m
            @Override // com.google.android.libraries.navigation.internal.kw.bd
            public final void a(Object obj2, Object obj3) throws RemoteException {
                PendingIntent pendingIntent2 = pendingIntent;
                ba.j(pendingIntent2);
                ((l) ((a) obj2).u()).f(pendingIntent2);
                ((com.google.android.libraries.navigation.internal.lw.r) obj3).b(null);
            }
        };
        bjVar.f28042c = 2402;
        ((com.google.android.libraries.navigation.internal.kv.o) obj).h(bjVar.a());
    }
}
