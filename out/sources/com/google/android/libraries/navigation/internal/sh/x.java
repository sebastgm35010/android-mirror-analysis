package com.google.android.libraries.navigation.internal.sh;

import com.google.android.libraries.navigation.internal.abd.cq;
import com.google.android.libraries.navigation.internal.aef.hx;
import com.google.android.libraries.navigation.internal.io.ap;

/* JADX INFO: loaded from: classes4.dex */
public final class x implements com.google.android.libraries.navigation.internal.ru.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.p003if.h f35626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f35627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q f35628c;

    public x(com.google.android.libraries.navigation.internal.p003if.h hVar, i iVar, q qVar) {
        this.f35626a = hVar;
        this.f35627b = iVar;
        this.f35628c = qVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void a(com.google.android.libraries.navigation.internal.ru.c cVar) {
        if (((cq) this.f35626a.b()).f10109c || ((cq) this.f35626a.b()).f10114h) {
            this.f35628c.a(cVar);
        } else {
            this.f35627b.a(cVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void b(boolean z6) {
        if (((cq) this.f35626a.b()).f10109c || ((cq) this.f35626a.b()).f10114h) {
            this.f35628c.b(z6);
        } else {
            this.f35627b.b(z6);
        }
    }

    public final hx c(boolean z6) {
        if (!((cq) this.f35626a.b()).f10109c && !((cq) this.f35626a.b()).f10114h) {
            i iVar = this.f35627b;
            ap.NAVIGATION_INTERNAL.f();
            com.google.android.libraries.navigation.internal.sm.p pVar = iVar.f35479e;
            if (pVar == null) {
                return null;
            }
            return pVar.c(z6);
        }
        q qVar = this.f35628c;
        ap.NAVIGATION_INTERNAL.f();
        com.google.android.libraries.navigation.internal.sm.p pVar2 = qVar.f35537a;
        if (pVar2 == null || !pVar2.h()) {
            return null;
        }
        return pVar2.c(z6);
    }
}
