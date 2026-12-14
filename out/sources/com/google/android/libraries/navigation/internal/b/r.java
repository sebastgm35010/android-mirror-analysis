package com.google.android.libraries.navigation.internal.b;

/* JADX INFO: loaded from: classes4.dex */
final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f20416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f20417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ t f20418c;

    public r(t tVar, String str, long j7) {
        this.f20416a = str;
        this.f20417b = j7;
        this.f20418c = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f20418c.f20419a.a(this.f20416a, this.f20417b);
        t tVar = this.f20418c;
        tVar.f20419a.b(tVar.toString());
    }
}
