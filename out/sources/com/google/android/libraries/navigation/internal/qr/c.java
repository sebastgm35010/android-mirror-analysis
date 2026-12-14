package com.google.android.libraries.navigation.internal.qr;

import com.google.android.libraries.navigation.internal.ace.Cdo;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.qs.w;

/* JADX INFO: loaded from: classes4.dex */
public class c implements com.google.android.libraries.navigation.internal.oc.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dw f33826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f33827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final d f33828c;

    public c(dw dwVar, w wVar, d dVar) {
        this.f33826a = dwVar;
        this.f33827b = wVar;
        this.f33828c = dVar;
    }

    @Override // com.google.android.libraries.navigation.internal.oc.d
    public final Cdo a(com.google.android.libraries.navigation.internal.nx.d dVar) {
        return this.f33827b.a(dVar).a();
    }

    @Override // com.google.android.libraries.navigation.internal.oc.d
    public final Object b() {
        ed edVar = (ed) this.f33826a.v();
        w wVar = this.f33827b;
        return this.f33828c.a(edVar, wVar.f33877b ? wVar.f33876a : null);
    }
}
