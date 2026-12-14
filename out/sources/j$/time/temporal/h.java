package j$.time.temporal;

import j$.time.Duration;

/* JADX INFO: loaded from: classes2.dex */
enum h implements TemporalUnit {
    WEEK_BASED_YEARS("WeekBasedYears", Duration.ofSeconds(31556952)),
    QUARTER_YEARS("QuarterYears", Duration.ofSeconds(7889238));


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f48323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Duration f48324b;

    h(String str, Duration duration) {
        this.f48323a = str;
        this.f48324b = duration;
    }

    @Override // j$.time.temporal.TemporalUnit
    public final Duration H() {
        return this.f48324b;
    }

    @Override // j$.time.temporal.TemporalUnit
    public final boolean n() {
        return true;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f48323a;
    }

    @Override // j$.time.temporal.TemporalUnit
    public final boolean v() {
        return true;
    }

    @Override // j$.time.temporal.TemporalUnit
    public final l x(l lVar, long j7) {
        int i7 = b.f48319a[ordinal()];
        if (i7 == 1) {
            p pVar = i.f48327c;
            return lVar.l(Math.addExact(lVar.h(pVar), j7), pVar);
        }
        if (i7 == 2) {
            return lVar.m(j7 / 4, ChronoUnit.YEARS).m((j7 % 4) * 3, ChronoUnit.MONTHS);
        }
        throw new IllegalStateException("Unreachable");
    }
}
