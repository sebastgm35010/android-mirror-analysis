package com.google.android.libraries.navigation.internal.gl;

import android.app.Application;
import android.content.IntentFilter;
import com.google.android.libraries.navigation.internal.ael.g;
import com.google.android.libraries.navigation.internal.hi.y;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f25049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f25050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f25051c;

    public f(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3) {
        this.f25049a = aVar;
        this.f25050b = aVar2;
        this.f25051c = aVar3;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        e eVar = new e((Application) ((g) this.f25049a).f18183a, (com.google.android.libraries.navigation.internal.hi.d) this.f25050b.a(), (com.google.android.libraries.navigation.internal.ir.e) this.f25051c.a());
        if (eVar.f25044b.x(y.aB, false)) {
            if (!eVar.f25047e) {
                synchronized (eVar) {
                    try {
                        if (eVar.f25046d == null) {
                            d dVar = new d(eVar);
                            eVar.f25046d = dVar;
                            eVar.f25043a.registerReceiver(dVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                eVar.f25045c.a(new com.google.android.libraries.navigation.internal.gn.b());
                eVar.f25047e = true;
                if (eVar.d()) {
                    eVar.c();
                } else {
                    eVar.b();
                }
            }
        } else if (eVar.f25047e) {
            synchronized (eVar) {
                try {
                    d dVar2 = eVar.f25046d;
                    if (dVar2 != null) {
                        eVar.f25043a.unregisterReceiver(dVar2);
                        eVar.f25046d = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            eVar.f25045c.a(new com.google.android.libraries.navigation.internal.gn.b());
            eVar.f25047e = false;
            if (eVar.f25048f) {
                eVar.c();
            }
        }
        return eVar;
    }
}
