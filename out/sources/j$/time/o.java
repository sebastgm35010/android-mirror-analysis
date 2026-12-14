package j$.time;

import j$.time.chrono.AbstractC0885a;
import j$.time.temporal.ChronoUnit;
import org.apache.ftpserver.ftplet.FtpReply;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements j$.time.temporal.m, j$.time.temporal.n {
    public static final o APRIL;
    public static final o AUGUST;
    public static final o DECEMBER;
    public static final o FEBRUARY;
    public static final o JANUARY;
    public static final o JULY;
    public static final o JUNE;
    public static final o MARCH;
    public static final o MAY;
    public static final o NOVEMBER;
    public static final o OCTOBER;
    public static final o SEPTEMBER;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final o[] f48301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ o[] f48302b;

    static {
        o oVar = new o("JANUARY", 0);
        JANUARY = oVar;
        o oVar2 = new o("FEBRUARY", 1);
        FEBRUARY = oVar2;
        o oVar3 = new o("MARCH", 2);
        MARCH = oVar3;
        o oVar4 = new o("APRIL", 3);
        APRIL = oVar4;
        o oVar5 = new o("MAY", 4);
        MAY = oVar5;
        o oVar6 = new o("JUNE", 5);
        JUNE = oVar6;
        o oVar7 = new o("JULY", 6);
        JULY = oVar7;
        o oVar8 = new o("AUGUST", 7);
        AUGUST = oVar8;
        o oVar9 = new o("SEPTEMBER", 8);
        SEPTEMBER = oVar9;
        o oVar10 = new o("OCTOBER", 9);
        OCTOBER = oVar10;
        o oVar11 = new o("NOVEMBER", 10);
        NOVEMBER = oVar11;
        o oVar12 = new o("DECEMBER", 11);
        DECEMBER = oVar12;
        f48302b = new o[]{oVar, oVar2, oVar3, oVar4, oVar5, oVar6, oVar7, oVar8, oVar9, oVar10, oVar11, oVar12};
        f48301a = values();
    }

    public static o J(int i7) {
        if (i7 >= 1 && i7 <= 12) {
            return f48301a[i7 - 1];
        }
        throw new C0884c("Invalid value for MonthOfYear: " + i7);
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f48302b.clone();
    }

    public final int H() {
        int i7 = n.f48300a[ordinal()];
        if (i7 != 1) {
            return (i7 == 2 || i7 == 3 || i7 == 4 || i7 == 5) ? 30 : 31;
        }
        return 29;
    }

    public final o K() {
        return f48301a[((((int) 1) + 12) + ordinal()) % 12];
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.temporal.s sVar) {
        if (sVar == j$.time.temporal.r.a()) {
            return j$.time.chrono.t.f48208d;
        }
        return sVar == j$.time.temporal.r.e() ? ChronoUnit.MONTHS : super.b(sVar);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.l c(j$.time.temporal.l lVar) {
        if (!((AbstractC0885a) j$.time.chrono.m.Q(lVar)).equals(j$.time.chrono.t.f48208d)) {
            throw new C0884c("Adjustment only supported on ISO date-time");
        }
        return lVar.l(n(), j$.time.temporal.a.MONTH_OF_YEAR);
    }

    @Override // j$.time.temporal.m
    public final boolean d(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return pVar == j$.time.temporal.a.MONTH_OF_YEAR;
        }
        return pVar != null && pVar.H(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.u e(j$.time.temporal.p pVar) {
        return pVar == j$.time.temporal.a.MONTH_OF_YEAR ? pVar.v() : super.e(pVar);
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.a.MONTH_OF_YEAR) {
            return n();
        }
        if (pVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.t(AbstractC0896d.a("Unsupported field: ", pVar));
        }
        return pVar.K(this);
    }

    @Override // j$.time.temporal.m
    public final int h(j$.time.temporal.p pVar) {
        return pVar == j$.time.temporal.a.MONTH_OF_YEAR ? n() : super.h(pVar);
    }

    public final int n() {
        return ordinal() + 1;
    }

    public final int v(boolean z6) {
        switch (n.f48300a[ordinal()]) {
            case 1:
                return 32;
            case 2:
                return (z6 ? 1 : 0) + 91;
            case 3:
                return (z6 ? 1 : 0) + 152;
            case 4:
                return (z6 ? 1 : 0) + 244;
            case 5:
                return (z6 ? 1 : 0) + 305;
            case 6:
                return 1;
            case 7:
                return (z6 ? 1 : 0) + 60;
            case 8:
                return (z6 ? 1 : 0) + 121;
            case 9:
                return (z6 ? 1 : 0) + 182;
            case 10:
                return (z6 ? 1 : 0) + FtpReply.REPLY_213_FILE_STATUS;
            case 11:
                return (z6 ? 1 : 0) + 274;
            default:
                return (z6 ? 1 : 0) + 335;
        }
    }

    public final int x(boolean z6) {
        int i7 = n.f48300a[ordinal()];
        if (i7 != 1) {
            return (i7 == 2 || i7 == 3 || i7 == 4 || i7 == 5) ? 30 : 31;
        }
        return z6 ? 29 : 28;
    }
}
