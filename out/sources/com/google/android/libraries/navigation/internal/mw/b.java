package com.google.android.libraries.navigation.internal.mw;

import java.util.TimeZone;
import org.joda.time.DateTimeZone;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends DateTimeZone {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    a f29109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeZone f29110b;

    public b(TimeZone timeZone) {
        super(timeZone.getID());
        this.f29109a = new a(Long.MIN_VALUE, Long.MIN_VALUE);
        this.f29110b = timeZone;
    }

    private final long c(long j7, boolean z6, boolean z7) {
        for (int i7 = 1; i7 < 5; i7++) {
            long j8 = (((long) ((true != z7 ? -1 : 1) * i7)) * 7776000000L) + j7;
            if (d(j8) != z6) {
                return j8;
            }
        }
        return j7;
    }

    private final boolean d(long j7) {
        TimeZone timeZone = this.f29110b;
        return timeZone.getOffset(j7) != timeZone.getRawOffset();
    }

    final long a(long j7, long j8, boolean z6) {
        if (j8 <= j7) {
            throw new AssertionError("upperBound must be greater than instant");
        }
        if (z6 == d(j8)) {
            throw new AssertionError("instant and upperBound must have different time zone offsets");
        }
        long j9 = j7 / 1000;
        long j10 = j8 / 1000;
        do {
            long j11 = (j10 + j9) / 2;
            boolean zD = d(j11 * 1000);
            if (zD != z6) {
                j10 = j11;
            }
            if (zD == z6) {
                j9 = j11;
            }
        } while (j10 - j9 > 1);
        long j12 = j9 * 1000;
        return d(j12) == z6 ? j10 * 1000 : j12;
    }

    final a b(long j7) {
        boolean zD = d(j7);
        long jC = c(j7, zD, true);
        if (jC == j7) {
            return null;
        }
        long jC2 = c(j7, zD, false);
        if (jC2 != j7) {
            return new a(a(jC2, j7, !zD), a(j7, jC, zD));
        }
        return null;
    }

    @Override // org.joda.time.DateTimeZone
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            return this.f29110b.equals(((b) obj).f29110b);
        }
        return false;
    }

    @Override // org.joda.time.DateTimeZone
    public final String getNameKey(long j7) {
        return this.f29110b.getID();
    }

    @Override // org.joda.time.DateTimeZone
    public final int getOffset(long j7) {
        return this.f29110b.getOffset(j7);
    }

    @Override // org.joda.time.DateTimeZone
    public final int getStandardOffset(long j7) {
        return this.f29110b.getRawOffset();
    }

    @Override // org.joda.time.DateTimeZone
    public final int hashCode() {
        return this.f29110b.hashCode();
    }

    @Override // org.joda.time.DateTimeZone
    public final boolean isFixed() {
        return false;
    }

    @Override // org.joda.time.DateTimeZone
    public final long nextTransition(long j7) {
        a aVar = this.f29109a;
        if (aVar.a(j7)) {
            return aVar.f29108b;
        }
        a aVarB = b(j7);
        if (aVarB == null) {
            return j7;
        }
        this.f29109a = aVarB;
        return aVarB.f29108b;
    }

    @Override // org.joda.time.DateTimeZone
    public final long previousTransition(long j7) {
        long j8;
        a aVar = this.f29109a;
        if (aVar.a(j7)) {
            j8 = aVar.f29107a;
        } else {
            a aVarB = b(j7);
            if (aVarB == null) {
                return j7;
            }
            this.f29109a = aVarB;
            j8 = aVarB.f29107a;
        }
        return j8 - 1;
    }
}
