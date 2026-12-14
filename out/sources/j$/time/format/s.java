package j$.time.format;

import j$.time.A;
import j$.time.B;
import j$.time.C0884c;
import j$.time.Instant;
import j$.time.chrono.InterfaceC0886b;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j$.time.temporal.m f48266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f48267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f48268c;

    /* JADX WARN: Code duplicated, block: B:48:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:58:0x0106  */
    /* JADX WARN: Code duplicated, block: B:60:0x010e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0131 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:56:0x00fe, please report this as an issue */
    s(j$.time.temporal.m mVar, b bVar) {
        int i7;
        A aD;
        Instant instantOfEpochSecond;
        j$.time.chrono.m mVarB = bVar.b();
        A aE = bVar.e();
        if (mVarB != null || aE != null) {
            j$.time.chrono.m mVar2 = (j$.time.chrono.m) mVar.b(j$.time.temporal.r.a());
            A a7 = (A) mVar.b(j$.time.temporal.r.g());
            InterfaceC0886b interfaceC0886bO = null;
            mVarB = Objects.equals(mVarB, mVar2) ? null : mVarB;
            aE = Objects.equals(aE, a7) ? null : aE;
            if (mVarB != null || aE != null) {
                j$.time.chrono.m mVar3 = mVarB != null ? mVarB : mVar2;
                if (aE != null) {
                    j$.time.temporal.a aVar = j$.time.temporal.a.INSTANT_SECONDS;
                    if (mVar.d(aVar)) {
                        j$.time.chrono.t tVar = j$.time.chrono.t.f48208d;
                        if (mVar3 == null) {
                            Objects.requireNonNull(tVar, "defaultObj");
                            mVar3 = tVar;
                        }
                        Instant instant = Instant.f48155c;
                        if (mVar instanceof Instant) {
                            instantOfEpochSecond = (Instant) mVar;
                        } else {
                            try {
                                instantOfEpochSecond = Instant.ofEpochSecond(mVar.f(aVar), mVar.h(j$.time.temporal.a.NANO_OF_SECOND));
                            } catch (C0884c e7) {
                                throw new C0884c("Unable to obtain Instant from TemporalAccessor: " + mVar + " of type " + mVar.getClass().getName(), e7);
                            }
                        }
                        mVar = mVar3.t(instantOfEpochSecond, aE);
                    } else {
                        try {
                            j$.time.zone.f fVarV = aE.v();
                            aD = fVarV.h() ? fVarV.d(Instant.f48155c) : aE;
                        } catch (j$.time.zone.g unused) {
                        }
                        if (aD instanceof B) {
                            j$.time.temporal.a aVar2 = j$.time.temporal.a.OFFSET_SECONDS;
                            if (mVar.d(aVar2) && mVar.h(aVar2) != aE.v().d(Instant.f48155c).Y()) {
                                throw new C0884c("Unable to apply override zone '" + aE + "' because the temporal object being formatted has a different offset but does not represent an instant: " + mVar);
                            }
                        }
                        a7 = aE != null ? aE : a7;
                        if (mVarB != null) {
                            if (mVar.d(j$.time.temporal.a.EPOCH_DAY)) {
                                interfaceC0886bO = mVar3.o(mVar);
                            } else if (mVarB == j$.time.chrono.t.f48208d || mVar2 != null) {
                                for (j$.time.temporal.a aVar3 : j$.time.temporal.a.values()) {
                                    if (!aVar3.n() && mVar.d(aVar3)) {
                                        throw new C0884c("Unable to apply override chronology '" + mVarB + "' because the temporal object being formatted contains date fields but does not represent a whole date: " + mVar);
                                    }
                                }
                            }
                        }
                        mVar = new r(interfaceC0886bO, mVar, mVar3, a7);
                    }
                } else {
                    if (aE != null) {
                    }
                    if (mVarB != null) {
                        if (mVar.d(j$.time.temporal.a.EPOCH_DAY)) {
                            interfaceC0886bO = mVar3.o(mVar);
                        } else if (mVarB == j$.time.chrono.t.f48208d) {
                            while (i7 < r2) {
                                if (!aVar3.n()) {
                                }
                            }
                        } else {
                            while (i7 < r2) {
                                if (!aVar3.n()) {
                                }
                            }
                        }
                    }
                    mVar = new r(interfaceC0886bO, mVar, mVar3, a7);
                }
            }
        }
        this.f48266a = mVar;
        this.f48267b = bVar;
    }

    final void a() {
        this.f48268c--;
    }

    final v b() {
        return this.f48267b.c();
    }

    final Locale c() {
        return this.f48267b.d();
    }

    final j$.time.temporal.m d() {
        return this.f48266a;
    }

    final Long e(j$.time.temporal.p pVar) {
        int i7 = this.f48268c;
        j$.time.temporal.m mVar = this.f48266a;
        if (i7 <= 0 || mVar.d(pVar)) {
            return Long.valueOf(mVar.f(pVar));
        }
        return null;
    }

    final Object f(j$.time.temporal.s sVar) {
        j$.time.temporal.m mVar = this.f48266a;
        Object objB = mVar.b(sVar);
        if (objB != null || this.f48268c != 0) {
            return objB;
        }
        throw new C0884c("Unable to extract " + sVar + " from temporal " + mVar);
    }

    final void g() {
        this.f48268c++;
    }

    public final String toString() {
        return this.f48266a.toString();
    }
}
