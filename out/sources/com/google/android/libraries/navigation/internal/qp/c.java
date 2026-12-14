package com.google.android.libraries.navigation.internal.qp;

import com.google.android.libraries.navigation.internal.ace.be;
import com.google.android.libraries.navigation.internal.ya.an;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.np.g f33815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final an f33816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f33817c;

    public c(com.google.android.libraries.navigation.internal.np.g gVar, an anVar, e eVar) {
        this.f33815a = gVar;
        this.f33816b = anVar;
        this.f33817c = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.oa.b a(be beVar, com.google.android.libraries.navigation.internal.qs.d dVar) {
        return new b(beVar, this.f33815a, this.f33816b, dVar, new com.google.android.libraries.navigation.internal.oa.a(this.f33817c.f33822a.getAndIncrement()));
    }
}
