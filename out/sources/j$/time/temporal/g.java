package j$.time.temporal;

import j$.time.EnumC0897e;
import j$.time.chrono.AbstractC0885a;

/* JADX WARN: Enum visitor error
java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
	at jadx.core.dex.visitors.EnumVisitor.searchEnumSuperCtrInsn(EnumVisitor.java:495)
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:473)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
abstract class g implements p {
    public static final g DAY_OF_QUARTER;
    public static final g QUARTER_OF_YEAR;
    public static final g WEEK_BASED_YEAR;
    public static final g WEEK_OF_WEEK_BASED_YEAR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f48320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ g[] f48321b;

    static {
        g gVar = new g() { // from class: j$.time.temporal.c
            @Override // j$.time.temporal.p
            public final boolean H(m mVar) {
                if (mVar.d(a.DAY_OF_YEAR) && mVar.d(a.MONTH_OF_YEAR) && mVar.d(a.YEAR)) {
                    p pVar = i.f48325a;
                    if (((AbstractC0885a) j$.time.chrono.m.Q(mVar)).equals(j$.time.chrono.t.f48208d)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // j$.time.temporal.p
            public final l J(l lVar, long j7) {
                long jK = K(lVar);
                v().b(j7, this);
                a aVar = a.DAY_OF_YEAR;
                return lVar.l((j7 - jK) + lVar.f(aVar), aVar);
            }

            @Override // j$.time.temporal.p
            public final long K(m mVar) {
                if (!H(mVar)) {
                    throw new t("Unsupported field: DayOfQuarter");
                }
                int iH = mVar.h(a.DAY_OF_YEAR);
                int iH2 = mVar.h(a.MONTH_OF_YEAR);
                long jF = mVar.f(a.YEAR);
                int[] iArr = g.f48320a;
                int i7 = (iH2 - 1) / 3;
                j$.time.chrono.t.f48208d.getClass();
                return iH - iArr[i7 + (j$.time.chrono.t.x(jF) ? 4 : 0)];
            }

            @Override // j$.time.temporal.p
            public final u R(m mVar) {
                if (!H(mVar)) {
                    throw new t("Unsupported field: DayOfQuarter");
                }
                long jF = mVar.f(g.QUARTER_OF_YEAR);
                if (jF == 1) {
                    long jF2 = mVar.f(a.YEAR);
                    j$.time.chrono.t.f48208d.getClass();
                    return j$.time.chrono.t.x(jF2) ? u.j(1L, 91L) : u.j(1L, 90L);
                }
                if (jF == 2) {
                    return u.j(1L, 91L);
                }
                return (jF == 3 || jF == 4) ? u.j(1L, 92L) : v();
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "DayOfQuarter";
            }

            @Override // j$.time.temporal.p
            public final u v() {
                return u.k(90L, 92L);
            }
        };
        DAY_OF_QUARTER = gVar;
        g gVar2 = new g() { // from class: j$.time.temporal.d
            @Override // j$.time.temporal.p
            public final boolean H(m mVar) {
                if (mVar.d(a.MONTH_OF_YEAR)) {
                    p pVar = i.f48325a;
                    if (((AbstractC0885a) j$.time.chrono.m.Q(mVar)).equals(j$.time.chrono.t.f48208d)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // j$.time.temporal.p
            public final l J(l lVar, long j7) {
                long jK = K(lVar);
                v().b(j7, this);
                a aVar = a.MONTH_OF_YEAR;
                return lVar.l(((j7 - jK) * 3) + lVar.f(aVar), aVar);
            }

            @Override // j$.time.temporal.p
            public final long K(m mVar) {
                if (H(mVar)) {
                    return (mVar.f(a.MONTH_OF_YEAR) + 2) / 3;
                }
                throw new t("Unsupported field: QuarterOfYear");
            }

            @Override // j$.time.temporal.p
            public final u R(m mVar) {
                if (H(mVar)) {
                    return v();
                }
                throw new t("Unsupported field: QuarterOfYear");
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "QuarterOfYear";
            }

            @Override // j$.time.temporal.p
            public final u v() {
                return u.j(1L, 4L);
            }
        };
        QUARTER_OF_YEAR = gVar2;
        g gVar3 = new g() { // from class: j$.time.temporal.e
            @Override // j$.time.temporal.p
            public final boolean H(m mVar) {
                if (mVar.d(a.EPOCH_DAY)) {
                    p pVar = i.f48325a;
                    if (((AbstractC0885a) j$.time.chrono.m.Q(mVar)).equals(j$.time.chrono.t.f48208d)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // j$.time.temporal.p
            public final l J(l lVar, long j7) {
                v().b(j7, this);
                return lVar.m(Math.subtractExact(j7, K(lVar)), ChronoUnit.WEEKS);
            }

            @Override // j$.time.temporal.p
            public final long K(m mVar) {
                if (H(mVar)) {
                    return g.Z(j$.time.i.H(mVar));
                }
                throw new t("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // j$.time.temporal.p
            public final u R(m mVar) {
                if (H(mVar)) {
                    return g.c0(j$.time.i.H(mVar));
                }
                throw new t("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekOfWeekBasedYear";
            }

            @Override // j$.time.temporal.p
            public final u v() {
                return u.k(52L, 53L);
            }
        };
        WEEK_OF_WEEK_BASED_YEAR = gVar3;
        g gVar4 = new g() { // from class: j$.time.temporal.f
            @Override // j$.time.temporal.p
            public final boolean H(m mVar) {
                if (mVar.d(a.EPOCH_DAY)) {
                    p pVar = i.f48325a;
                    if (((AbstractC0885a) j$.time.chrono.m.Q(mVar)).equals(j$.time.chrono.t.f48208d)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // j$.time.temporal.p
            public final l J(l lVar, long j7) {
                if (!H(lVar)) {
                    throw new t("Unsupported field: WeekBasedYear");
                }
                int iA = a.YEAR.v().a(j7, g.WEEK_BASED_YEAR);
                j$.time.i iVarH = j$.time.i.H(lVar);
                a aVar = a.DAY_OF_WEEK;
                int iH = iVarH.h(aVar);
                int iZ = g.Z(iVarH);
                if (iZ == 53 && g.e0(iA) == 52) {
                    iZ = 52;
                }
                j$.time.i iVarE0 = j$.time.i.e0(iA, 1, 4);
                return lVar.i(iVarE0.i0(((iZ - 1) * 7) + (iH - iVarE0.h(aVar))));
            }

            @Override // j$.time.temporal.p
            public final long K(m mVar) {
                if (H(mVar)) {
                    return g.d0(j$.time.i.H(mVar));
                }
                throw new t("Unsupported field: WeekBasedYear");
            }

            @Override // j$.time.temporal.p
            public final u R(m mVar) {
                if (H(mVar)) {
                    return v();
                }
                throw new t("Unsupported field: WeekBasedYear");
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekBasedYear";
            }

            @Override // j$.time.temporal.p
            public final u v() {
                return a.YEAR.v();
            }
        };
        WEEK_BASED_YEAR = gVar4;
        f48321b = new g[]{gVar, gVar2, gVar3, gVar4};
        f48320a = new int[]{0, 90, 181, com.umeng.commonsdk.stateless.b.f46918a, 0, 91, 182, 274};
    }

    static int Z(j$.time.i iVar) {
        int iOrdinal = iVar.R().ordinal();
        int i7 = 1;
        int iY = iVar.Y() - 1;
        int i8 = (3 - iOrdinal) + iY;
        int i9 = i8 - ((i8 / 7) * 7);
        int i10 = i9 - 3;
        if (i10 < -3) {
            i10 = i9 + 4;
        }
        if (iY < i10) {
            return (int) u.j(1L, e0(d0(iVar.o0(180).k0(-1L)))).d();
        }
        int i11 = ((iY - i10) / 7) + 1;
        if (i11 != 53 || i10 == -3 || (i10 == -2 && iVar.c0())) {
            i7 = i11;
        }
        return i7;
    }

    static u c0(j$.time.i iVar) {
        return u.j(1L, e0(d0(iVar)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d0(j$.time.i iVar) {
        int iA0 = iVar.a0();
        int iY = iVar.Y();
        if (iY <= 3) {
            return iY - iVar.R().ordinal() < -2 ? iA0 - 1 : iA0;
        }
        if (iY >= 363) {
            return ((iY - 363) - (iVar.c0() ? 1 : 0)) - iVar.R().ordinal() >= 0 ? iA0 + 1 : iA0;
        }
        return iA0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int e0(int i7) {
        j$.time.i iVarE0 = j$.time.i.e0(i7, 1, 1);
        if (iVarE0.R() != EnumC0897e.THURSDAY) {
            return (iVarE0.R() == EnumC0897e.WEDNESDAY && iVarE0.c0()) ? 53 : 52;
        }
        return 53;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f48321b.clone();
    }

    @Override // j$.time.temporal.p
    public final boolean n() {
        return true;
    }

    @Override // j$.time.temporal.p
    public final boolean x() {
        return false;
    }
}
