package com.google.android.libraries.navigation.internal.ro;

/* JADX INFO: loaded from: classes4.dex */
final class ce implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cf f34405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f34406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f34407c;

    public ce(cf cfVar, a aVar) {
        this.f34405a = cfVar;
        this.f34406b = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.a
    public final void a(c cVar) {
        if (c()) {
            return;
        }
        this.f34406b.a(this.f34405a);
    }

    @Override // com.google.android.libraries.navigation.internal.ro.a
    public final void b(c cVar) {
        cf cfVar = this.f34405a;
        if (cVar == cfVar.f34408a[0]) {
            this.f34406b.b(cfVar);
        }
    }

    public final boolean c() {
        c[] cVarArr = this.f34405a.f34408a;
        int i7 = this.f34407c;
        if (i7 >= cVarArr.length) {
            return false;
        }
        c cVar = cVarArr[i7];
        this.f34407c = i7 + 1;
        cVar.c(this);
        return true;
    }
}
