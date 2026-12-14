package j$.time.format;

import j$.time.A;
import j$.time.chrono.InterfaceC0886b;

/* JADX INFO: loaded from: classes2.dex */
final class r implements j$.time.temporal.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ InterfaceC0886b f48262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ j$.time.temporal.m f48263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ j$.time.chrono.m f48264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ A f48265d;

    r(InterfaceC0886b interfaceC0886b, j$.time.temporal.m mVar, j$.time.chrono.m mVar2, A a7) {
        this.f48262a = interfaceC0886b;
        this.f48263b = mVar;
        this.f48264c = mVar2;
        this.f48265d = a7;
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.temporal.s sVar) {
        if (sVar == j$.time.temporal.r.a()) {
            return this.f48264c;
        }
        if (sVar == j$.time.temporal.r.g()) {
            return this.f48265d;
        }
        return sVar == j$.time.temporal.r.e() ? this.f48263b.b(sVar) : sVar.a(this);
    }

    @Override // j$.time.temporal.m
    public final boolean d(j$.time.temporal.p pVar) {
        InterfaceC0886b interfaceC0886b = this.f48262a;
        return (interfaceC0886b == null || !pVar.n()) ? this.f48263b.d(pVar) : interfaceC0886b.d(pVar);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.u e(j$.time.temporal.p pVar) {
        InterfaceC0886b interfaceC0886b = this.f48262a;
        return (interfaceC0886b == null || !pVar.n()) ? this.f48263b.e(pVar) : interfaceC0886b.e(pVar);
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        InterfaceC0886b interfaceC0886b = this.f48262a;
        return (interfaceC0886b == null || !pVar.n()) ? this.f48263b.f(pVar) : interfaceC0886b.f(pVar);
    }

    public final String toString() {
        String str;
        String str2 = "";
        j$.time.chrono.m mVar = this.f48264c;
        if (mVar != null) {
            str = " with chronology " + mVar;
        } else {
            str = "";
        }
        A a7 = this.f48265d;
        if (a7 != null) {
            str2 = " with zone " + a7;
        }
        return this.f48263b + str + str2;
    }
}
