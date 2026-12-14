package j$.time.temporal;

import j$.time.A;
import j$.time.B;

/* JADX INFO: loaded from: classes2.dex */
final class q implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48337a;

    public /* synthetic */ q(int i7) {
        this.f48337a = i7;
    }

    @Override // j$.time.temporal.s
    public final Object a(m mVar) {
        s sVar = r.f48341d;
        s sVar2 = r.f48338a;
        int i7 = this.f48337a;
        switch (i7) {
            case 0:
                switch (i7) {
                    case 0:
                        return (A) mVar.b(sVar2);
                    default:
                        A a7 = (A) mVar.b(sVar2);
                        return a7 != null ? a7 : (A) mVar.b(sVar);
                }
            case 1:
                return (j$.time.chrono.m) mVar.b(r.f48339b);
            case 2:
                return (TemporalUnit) mVar.b(r.f48340c);
            case 3:
                a aVar = a.OFFSET_SECONDS;
                if (mVar.d(aVar)) {
                    return B.b0(mVar.h(aVar));
                }
                return null;
            case 4:
                switch (i7) {
                    case 0:
                        return (A) mVar.b(sVar2);
                    default:
                        A a8 = (A) mVar.b(sVar2);
                        return a8 != null ? a8 : (A) mVar.b(sVar);
                }
            case 5:
                a aVar2 = a.EPOCH_DAY;
                if (mVar.d(aVar2)) {
                    return j$.time.i.g0(mVar.f(aVar2));
                }
                return null;
            default:
                a aVar3 = a.NANO_OF_DAY;
                if (mVar.d(aVar3)) {
                    return j$.time.m.b0(mVar.f(aVar3));
                }
                return null;
        }
    }

    public final String toString() {
        switch (this.f48337a) {
            case 0:
                return "ZoneId";
            case 1:
                return "Chronology";
            case 2:
                return "Precision";
            case 3:
                return "ZoneOffset";
            case 4:
                return "Zone";
            case 5:
                return "LocalDate";
            default:
                return "LocalTime";
        }
    }
}
