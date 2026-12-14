package j$.time.format;

import j$.time.A;

/* JADX INFO: loaded from: classes2.dex */
final class p implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j$.time.temporal.s f48254a;

    p(a aVar) {
        this.f48254a = aVar;
    }

    @Override // j$.time.format.h
    public final boolean n(s sVar, StringBuilder sb) {
        A a7 = (A) sVar.f(this.f48254a);
        if (a7 == null) {
            return false;
        }
        sb.append(a7.L());
        return true;
    }

    public final String toString() {
        return "ZoneRegionId()";
    }
}
