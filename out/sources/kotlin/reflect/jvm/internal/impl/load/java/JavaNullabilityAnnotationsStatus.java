package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.KotlinVersion;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class JavaNullabilityAnnotationsStatus {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f50182d = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final JavaNullabilityAnnotationsStatus f50183e = new JavaNullabilityAnnotationsStatus(ReportLevel.STRICT, null, null, 6, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReportLevel f50184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KotlinVersion f50185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ReportLevel f50186c;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JavaNullabilityAnnotationsStatus a() {
            return JavaNullabilityAnnotationsStatus.f50183e;
        }

        private Companion() {
        }
    }

    public JavaNullabilityAnnotationsStatus(ReportLevel reportLevelBefore, KotlinVersion kotlinVersion, ReportLevel reportLevelAfter) {
        Intrinsics.j(reportLevelBefore, "reportLevelBefore");
        Intrinsics.j(reportLevelAfter, "reportLevelAfter");
        this.f50184a = reportLevelBefore;
        this.f50185b = kotlinVersion;
        this.f50186c = reportLevelAfter;
    }

    public final ReportLevel b() {
        return this.f50186c;
    }

    public final ReportLevel c() {
        return this.f50184a;
    }

    public final KotlinVersion d() {
        return this.f50185b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JavaNullabilityAnnotationsStatus)) {
            return false;
        }
        JavaNullabilityAnnotationsStatus javaNullabilityAnnotationsStatus = (JavaNullabilityAnnotationsStatus) obj;
        return this.f50184a == javaNullabilityAnnotationsStatus.f50184a && Intrinsics.e(this.f50185b, javaNullabilityAnnotationsStatus.f50185b) && this.f50186c == javaNullabilityAnnotationsStatus.f50186c;
    }

    public int hashCode() {
        int iHashCode = this.f50184a.hashCode() * 31;
        KotlinVersion kotlinVersion = this.f50185b;
        return ((iHashCode + (kotlinVersion == null ? 0 : kotlinVersion.getCom.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData.UNION_VERSION java.lang.String())) * 31) + this.f50186c.hashCode();
    }

    public String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f50184a + ", sinceVersion=" + this.f50185b + ", reportLevelAfter=" + this.f50186c + ')';
    }

    public /* synthetic */ JavaNullabilityAnnotationsStatus(ReportLevel reportLevel, KotlinVersion kotlinVersion, ReportLevel reportLevel2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(reportLevel, (i7 & 2) != 0 ? new KotlinVersion(1, 0) : kotlinVersion, (i7 & 4) != 0 ? reportLevel : reportLevel2);
    }
}
