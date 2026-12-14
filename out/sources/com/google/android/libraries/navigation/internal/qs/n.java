package com.google.android.libraries.navigation.internal.qs;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.bn;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33848a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public er f33849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public er f33850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ou.a f33851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final er f33852e;

    public n(er erVar, com.google.android.libraries.navigation.internal.ou.a aVar) {
        this.f33852e = erVar;
        this.f33851d = aVar;
    }

    final synchronized l a() {
        er erVar;
        try {
            if (this.f33848a == 0) {
                final q qVar = new q(this.f33851d);
                this.f33850c = (er) this.f33852e.stream().map(new Function() { // from class: com.google.android.libraries.navigation.internal.qs.m
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((k) obj).a(qVar);
                    }
                }).collect(bn.f39750a);
                this.f33849b = er.o(qVar.f33862a);
            }
            this.f33848a++;
            erVar = this.f33850c;
            ar.q(erVar);
        } catch (Throwable th) {
            throw th;
        }
        return new l(erVar, this);
    }
}
