package kotlin.time;

import com.mapbox.search.result.SearchAddress;
import com.umeng.analytics.pro.bc;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.9")
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u00002\u00020\u0001:\u0001\u0003B\u000f\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H$¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\u00020\t8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0010\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004¨\u0006\u0013"}, d2 = {"Lkotlin/time/AbstractLongTimeSource;", "Lkotlin/time/TimeSource$WithComparableMarks;", "", bc.aB, "()J", "e", "Lkotlin/time/ComparableTimeMark;", "d", "()Lkotlin/time/ComparableTimeMark;", "Lkotlin/time/DurationUnit;", "Lkotlin/time/DurationUnit;", "b", "()Lkotlin/time/DurationUnit;", "unit", "Lkotlin/Lazy;", bc.aL, "zero", "<init>", "(Lkotlin/time/DurationUnit;)V", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
@WasExperimental(markerClass = {ExperimentalTime.class})
public abstract class AbstractLongTimeSource implements TimeSource.WithComparableMarks {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final DurationUnit unit;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Lazy zero;

    private static final class a implements ComparableTimeMark {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f52784b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final AbstractLongTimeSource f52785f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final long f52786g0;

        public /* synthetic */ a(long j7, AbstractLongTimeSource abstractLongTimeSource, long j8, DefaultConstructorMarker defaultConstructorMarker) {
            this(j7, abstractLongTimeSource, j8);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(ComparableTimeMark comparableTimeMark) {
            return ComparableTimeMark.DefaultImpls.a(this, comparableTimeMark);
        }

        @Override // kotlin.time.ComparableTimeMark
        public long c(ComparableTimeMark other) {
            Intrinsics.j(other, "other");
            if (other instanceof a) {
                a aVar = (a) other;
                if (Intrinsics.e(this.f52785f0, aVar.f52785f0)) {
                    return Duration.K(LongSaturatedMathKt.c(this.f52784b, aVar.f52784b, this.f52785f0.getUnit()), Duration.J(this.f52786g0, aVar.f52786g0));
                }
            }
            throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + this + " and " + other);
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && Intrinsics.e(this.f52785f0, ((a) obj).f52785f0) && Duration.o(c((ComparableTimeMark) obj), Duration.INSTANCE.c());
        }

        public int hashCode() {
            return (Duration.C(this.f52786g0) * 37) + Long.hashCode(this.f52784b);
        }

        public String toString() {
            return "LongTimeMark(" + this.f52784b + DurationUnitKt__DurationUnitKt.c(this.f52785f0.getUnit()) + " + " + ((Object) Duration.M(this.f52786g0)) + SearchAddress.SEPARATOR + this.f52785f0 + ')';
        }

        private a(long j7, AbstractLongTimeSource timeSource, long j8) {
            Intrinsics.j(timeSource, "timeSource");
            this.f52784b = j7;
            this.f52785f0 = timeSource;
            this.f52786g0 = j8;
        }
    }

    static final class b extends Lambda implements Function0 {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(AbstractLongTimeSource.this.e());
        }
    }

    public AbstractLongTimeSource(DurationUnit unit) {
        Intrinsics.j(unit, "unit");
        this.unit = unit;
        this.zero = LazyKt__LazyJVMKt.b(new b());
    }

    private final long a() {
        return e() - c();
    }

    private final long c() {
        return ((Number) this.zero.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String()).longValue();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    protected final DurationUnit getUnit() {
        return this.unit;
    }

    public ComparableTimeMark d() {
        return new a(a(), this, Duration.INSTANCE.c(), null);
    }

    protected abstract long e();
}
