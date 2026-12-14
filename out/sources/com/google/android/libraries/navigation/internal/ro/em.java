package com.google.android.libraries.navigation.internal.ro;

/* JADX INFO: loaded from: classes4.dex */
final class em implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f34556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ en f34557b;

    public em(en enVar, a aVar) {
        this.f34556a = aVar;
        this.f34557b = enVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.a
    public final void a(c cVar) {
        en enVar = this.f34557b;
        enVar.f34558a = null;
        this.f34556a.a(enVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ro.a
    public final void b(c cVar) {
        this.f34556a.b(this.f34557b);
    }
}
