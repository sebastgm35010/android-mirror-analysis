package j$.time;

import j$.time.temporal.ChronoUnit;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: j$.time.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC0897e implements j$.time.temporal.m, j$.time.temporal.n {
    public static final EnumC0897e FRIDAY;
    public static final EnumC0897e MONDAY;
    public static final EnumC0897e SATURDAY;
    public static final EnumC0897e SUNDAY;
    public static final EnumC0897e THURSDAY;
    public static final EnumC0897e TUESDAY;
    public static final EnumC0897e WEDNESDAY;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final EnumC0897e[] f48222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ EnumC0897e[] f48223b;

    static {
        EnumC0897e enumC0897e = new EnumC0897e("MONDAY", 0);
        MONDAY = enumC0897e;
        EnumC0897e enumC0897e2 = new EnumC0897e("TUESDAY", 1);
        TUESDAY = enumC0897e2;
        EnumC0897e enumC0897e3 = new EnumC0897e("WEDNESDAY", 2);
        WEDNESDAY = enumC0897e3;
        EnumC0897e enumC0897e4 = new EnumC0897e("THURSDAY", 3);
        THURSDAY = enumC0897e4;
        EnumC0897e enumC0897e5 = new EnumC0897e("FRIDAY", 4);
        FRIDAY = enumC0897e5;
        EnumC0897e enumC0897e6 = new EnumC0897e("SATURDAY", 5);
        SATURDAY = enumC0897e6;
        EnumC0897e enumC0897e7 = new EnumC0897e("SUNDAY", 6);
        SUNDAY = enumC0897e7;
        f48223b = new EnumC0897e[]{enumC0897e, enumC0897e2, enumC0897e3, enumC0897e4, enumC0897e5, enumC0897e6, enumC0897e7};
        f48222a = values();
    }

    public static EnumC0897e v(int i7) {
        if (i7 >= 1 && i7 <= 7) {
            return f48222a[i7 - 1];
        }
        throw new C0884c("Invalid value for DayOfWeek: " + i7);
    }

    public static EnumC0897e valueOf(String str) {
        return (EnumC0897e) Enum.valueOf(EnumC0897e.class, str);
    }

    public static EnumC0897e[] values() {
        return (EnumC0897e[]) f48223b.clone();
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.temporal.s sVar) {
        return sVar == j$.time.temporal.r.e() ? ChronoUnit.DAYS : super.b(sVar);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.l c(j$.time.temporal.l lVar) {
        return lVar.l(n(), j$.time.temporal.a.DAY_OF_WEEK);
    }

    @Override // j$.time.temporal.m
    public final boolean d(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return pVar == j$.time.temporal.a.DAY_OF_WEEK;
        }
        return pVar != null && pVar.H(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.u e(j$.time.temporal.p pVar) {
        return pVar == j$.time.temporal.a.DAY_OF_WEEK ? pVar.v() : super.e(pVar);
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.a.DAY_OF_WEEK) {
            return n();
        }
        if (pVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.t(AbstractC0896d.a("Unsupported field: ", pVar));
        }
        return pVar.K(this);
    }

    @Override // j$.time.temporal.m
    public final int h(j$.time.temporal.p pVar) {
        return pVar == j$.time.temporal.a.DAY_OF_WEEK ? n() : super.h(pVar);
    }

    public final int n() {
        return ordinal() + 1;
    }
}
