package com.google.android.libraries.navigation.internal.ael;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f18187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f18188b;

    public o(int i7, int i8) {
        this.f18187a = c.c(i7);
        this.f18188b = c.c(i8);
    }

    public final p a() {
        return new p(this.f18187a, this.f18188b);
    }

    public final void b(k kVar) {
        this.f18188b.add(kVar);
    }

    public final void c(k kVar) {
        this.f18187a.add(kVar);
    }
}
