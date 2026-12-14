package com.google.android.libraries.navigation.internal.kz;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
final class c extends com.google.android.libraries.navigation.internal.ll.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ k f28168a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(k kVar, Looper looper) {
        super(looper);
        this.f28168a = kVar;
    }

    private static final void a(Message message) {
        d dVar = (d) message.obj;
        dVar.b();
        dVar.f();
    }

    private static final boolean b(Message message) {
        int i7 = message.what;
        return i7 == 2 || i7 == 1 || i7 == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Object obj;
        if (this.f28168a.f28196p.get() != message.arg1) {
            if (b(message)) {
                a(message);
                return;
            }
            return;
        }
        int i7 = message.what;
        if ((i7 == 1 || i7 == 7 || i7 == 4 || i7 == 5) && !this.f28168a.m()) {
            a(message);
            return;
        }
        int i8 = message.what;
        if (i8 == 4) {
            this.f28168a.f28193m = new com.google.android.libraries.navigation.internal.ku.a(message.arg2);
            k kVar = this.f28168a;
            if (!kVar.f28194n && !TextUtils.isEmpty(kVar.c()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(kVar.c());
                    k kVar2 = this.f28168a;
                    if (!kVar2.f28194n) {
                        kVar2.H(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            com.google.android.libraries.navigation.internal.ku.a aVar = this.f28168a.f28193m;
            if (aVar == null) {
                aVar = new com.google.android.libraries.navigation.internal.ku.a(8);
            }
            this.f28168a.f28187g.a(aVar);
            return;
        }
        if (i8 == 5) {
            com.google.android.libraries.navigation.internal.ku.a aVar2 = this.f28168a.f28193m;
            if (aVar2 == null) {
                aVar2 = new com.google.android.libraries.navigation.internal.ku.a(8);
            }
            this.f28168a.f28187g.a(aVar2);
            return;
        }
        if (i8 == 3) {
            Object obj2 = message.obj;
            this.f28168a.f28187g.a(new com.google.android.libraries.navigation.internal.ku.a(message.arg2, obj2 instanceof PendingIntent ? (PendingIntent) obj2 : null));
            return;
        }
        if (i8 == 6) {
            this.f28168a.H(5, null);
            z zVar = this.f28168a.f28197q;
            if (zVar != null) {
                zVar.f28250a.a(message.arg2);
            }
            this.f28168a.E();
            this.f28168a.x(5, 1, null);
            return;
        }
        if (i8 == 2 && !this.f28168a.l()) {
            a(message);
            return;
        }
        if (!b(message)) {
            new Exception();
            return;
        }
        d dVar = (d) message.obj;
        synchronized (dVar) {
            obj = dVar.f28169d;
        }
        if (obj != null) {
            dVar.d();
        }
        synchronized (dVar) {
            dVar.f28170e = true;
        }
        dVar.f();
    }
}
