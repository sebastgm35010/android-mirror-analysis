package com.google.android.libraries.navigation.internal.nh;

import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ya.br;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f29299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference f29300b;

    public p() {
        this.f29300b = new AtomicReference(null);
        this.f29299a = new o();
    }

    private final Object d(Object obj) {
        o oVar = this.f29299a;
        Object andSet = this.f29300b.getAndSet(obj);
        if (!oVar.i()) {
            this.f29299a.n(this);
        }
        return andSet;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.br
    public final Object a() {
        return this.f29300b.get();
    }

    public final synchronized void b(Object obj) {
        d(obj);
        this.f29299a.j();
    }

    public final synchronized void c(Object obj) {
        if (am.a(d(obj), obj)) {
            return;
        }
        this.f29299a.j();
    }

    public p(Object obj) {
        this.f29300b = new AtomicReference(obj);
        this.f29299a = new o(this);
    }
}
