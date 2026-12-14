package j$.time.temporal;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import j$.time.C0884c;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'JULIAN_DAY' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
final class j implements p {
    public static final j JULIAN_DAY;
    public static final j MODIFIED_JULIAN_DAY;
    public static final j RATA_DIE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ j[] f48328f;
    private static final long serialVersionUID = -7501623920830201812L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient String f48329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient TemporalUnit f48330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient TemporalUnit f48331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient u f48332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient long f48333e;

    static {
        ChronoUnit chronoUnit = ChronoUnit.DAYS;
        ChronoUnit chronoUnit2 = ChronoUnit.FOREVER;
        j jVar = new j("JULIAN_DAY", 0, "JulianDay", chronoUnit, chronoUnit2, 2440588L);
        JULIAN_DAY = jVar;
        j jVar2 = new j("MODIFIED_JULIAN_DAY", 1, "ModifiedJulianDay", chronoUnit, chronoUnit2, 40587L);
        MODIFIED_JULIAN_DAY = jVar2;
        j jVar3 = new j("RATA_DIE", 2, "RataDie", chronoUnit, chronoUnit2, 719163L);
        RATA_DIE = jVar3;
        f48328f = new j[]{jVar, jVar2, jVar3};
    }

    private j(String str, int i7, String str2, ChronoUnit chronoUnit, ChronoUnit chronoUnit2, long j7) {
        super(str, i7);
        this.f48329a = str2;
        this.f48332d = u.j((-365243219162L) + j7, 365241780471L + j7);
        this.f48333e = j7;
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f48328f.clone();
    }

    @Override // j$.time.temporal.p
    public final boolean H(m mVar) {
        return mVar.d(a.EPOCH_DAY);
    }

    @Override // j$.time.temporal.p
    public final l J(l lVar, long j7) {
        if (this.f48332d.i(j7)) {
            return lVar.l(Math.subtractExact(j7, this.f48333e), a.EPOCH_DAY);
        }
        throw new C0884c("Invalid value: " + this.f48329a + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + j7);
    }

    @Override // j$.time.temporal.p
    public final long K(m mVar) {
        return mVar.f(a.EPOCH_DAY) + this.f48333e;
    }

    @Override // j$.time.temporal.p
    public final u R(m mVar) {
        if (mVar.d(a.EPOCH_DAY)) {
            return this.f48332d;
        }
        throw new C0884c("Unsupported field: " + this);
    }

    @Override // j$.time.temporal.p
    public final boolean n() {
        return true;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f48329a;
    }

    @Override // j$.time.temporal.p
    public final u v() {
        return this.f48332d;
    }

    @Override // j$.time.temporal.p
    public final boolean x() {
        return false;
    }
}
