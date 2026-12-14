package com.google.android.libraries.navigation.internal.ro;

/* JADX INFO: loaded from: classes4.dex */
final class dn implements com.google.android.libraries.navigation.internal.ze.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.rp.g f34490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ dv f34491b;

    public dn(dv dvVar, com.google.android.libraries.navigation.internal.rp.g gVar) {
        this.f34490a = gVar;
        this.f34491b = dvVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.t
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.ze.bh a(Object obj) throws Exception {
        c cVar = (c) obj;
        return (cVar == null || cVar.e() == b.f34306d) ? com.google.android.libraries.navigation.internal.ze.ax.g(new du(false, null)) : com.google.android.libraries.navigation.internal.ze.j.h(com.google.android.libraries.navigation.internal.ze.ax.j(new com.google.android.libraries.navigation.internal.ze.s() { // from class: com.google.android.libraries.navigation.internal.ro.dl
            @Override // com.google.android.libraries.navigation.internal.ze.s
            public final com.google.android.libraries.navigation.internal.ze.bh a() {
                dn dnVar = this.f34488a;
                return dnVar.f34491b.f34504e.a(dnVar.f34490a);
            }
        }, this.f34491b.f34500a), new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.ro.dm

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ boolean f34489a = true;

            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj2) {
                return new du(true, (am) obj2);
            }
        }, this.f34491b.f34501b);
    }
}
