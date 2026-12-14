package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.KotlinVersion;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nJavaNullabilityAnnotationSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaNullabilityAnnotationSettings.kt\norg/jetbrains/kotlin/load/java/JavaNullabilityAnnotationSettingsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,119:1\n1#2:120\n*E\n"})
public final class JavaNullabilityAnnotationSettingsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final FqName f50174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final FqName f50175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final FqName f50176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final FqName f50177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f50178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final FqName[] f50179f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final NullabilityAnnotationStates f50180g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final JavaNullabilityAnnotationsStatus f50181h;

    static {
        FqName fqName = new FqName("org.jspecify.nullness");
        f50174a = fqName;
        FqName fqName2 = new FqName("org.jspecify.annotations");
        f50175b = fqName2;
        FqName fqName3 = new FqName("io.reactivex.rxjava3.annotations");
        f50176c = fqName3;
        FqName fqName4 = new FqName("org.checkerframework.checker.nullness.compatqual");
        f50177d = fqName4;
        String strB = fqName3.b();
        Intrinsics.i(strB, "asString(...)");
        f50178e = strB;
        f50179f = new FqName[]{new FqName(strB + ".Nullable"), new FqName(strB + ".NonNull")};
        FqName fqName5 = new FqName("org.jetbrains.annotations");
        JavaNullabilityAnnotationsStatus.Companion companion = JavaNullabilityAnnotationsStatus.f50182d;
        Pair pairA = TuplesKt.a(fqName5, companion.a());
        Pair pairA2 = TuplesKt.a(new FqName("androidx.annotation"), companion.a());
        Pair pairA3 = TuplesKt.a(new FqName("android.support.annotation"), companion.a());
        Pair pairA4 = TuplesKt.a(new FqName("android.annotation"), companion.a());
        Pair pairA5 = TuplesKt.a(new FqName("com.android.annotations"), companion.a());
        Pair pairA6 = TuplesKt.a(new FqName("org.eclipse.jdt.annotation"), companion.a());
        Pair pairA7 = TuplesKt.a(new FqName("org.checkerframework.checker.nullness.qual"), companion.a());
        Pair pairA8 = TuplesKt.a(fqName4, companion.a());
        Pair pairA9 = TuplesKt.a(new FqName("javax.annotation"), companion.a());
        Pair pairA10 = TuplesKt.a(new FqName("edu.umd.cs.findbugs.annotations"), companion.a());
        Pair pairA11 = TuplesKt.a(new FqName("io.reactivex.annotations"), companion.a());
        FqName fqName6 = new FqName("androidx.annotation.RecentlyNullable");
        ReportLevel reportLevel = ReportLevel.WARN;
        Pair pairA12 = TuplesKt.a(fqName6, new JavaNullabilityAnnotationsStatus(reportLevel, null, null, 4, null));
        Pair pairA13 = TuplesKt.a(new FqName("androidx.annotation.RecentlyNonNull"), new JavaNullabilityAnnotationsStatus(reportLevel, null, null, 4, null));
        Pair pairA14 = TuplesKt.a(new FqName("lombok"), companion.a());
        KotlinVersion kotlinVersion = new KotlinVersion(2, 1);
        ReportLevel reportLevel2 = ReportLevel.STRICT;
        f50180g = new NullabilityAnnotationStatesImpl(t.l(pairA, pairA2, pairA3, pairA4, pairA5, pairA6, pairA7, pairA8, pairA9, pairA10, pairA11, pairA12, pairA13, pairA14, TuplesKt.a(fqName, new JavaNullabilityAnnotationsStatus(reportLevel, kotlinVersion, reportLevel2)), TuplesKt.a(fqName2, new JavaNullabilityAnnotationsStatus(reportLevel, new KotlinVersion(2, 1), reportLevel2)), TuplesKt.a(fqName3, new JavaNullabilityAnnotationsStatus(reportLevel, new KotlinVersion(1, 8), reportLevel2))));
        f50181h = new JavaNullabilityAnnotationsStatus(reportLevel, null, null, 4, null);
    }

    public static final Jsr305Settings a(KotlinVersion configuredKotlinVersion) {
        Intrinsics.j(configuredKotlinVersion, "configuredKotlinVersion");
        JavaNullabilityAnnotationsStatus javaNullabilityAnnotationsStatus = f50181h;
        ReportLevel reportLevelC = (javaNullabilityAnnotationsStatus.d() == null || javaNullabilityAnnotationsStatus.d().compareTo(configuredKotlinVersion) > 0) ? javaNullabilityAnnotationsStatus.c() : javaNullabilityAnnotationsStatus.b();
        return new Jsr305Settings(reportLevelC, c(reportLevelC), null, 4, null);
    }

    public static /* synthetic */ Jsr305Settings b(KotlinVersion kotlinVersion, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            kotlinVersion = KotlinVersion.f48731j0;
        }
        return a(kotlinVersion);
    }

    public static final ReportLevel c(ReportLevel globalReportLevel) {
        Intrinsics.j(globalReportLevel, "globalReportLevel");
        if (globalReportLevel == ReportLevel.WARN) {
            return null;
        }
        return globalReportLevel;
    }

    public static final ReportLevel d(FqName annotationFqName) {
        Intrinsics.j(annotationFqName, "annotationFqName");
        return h(annotationFqName, NullabilityAnnotationStates.f50246a.a(), null, 4, null);
    }

    public static final FqName e() {
        return f50175b;
    }

    public static final FqName[] f() {
        return f50179f;
    }

    public static final ReportLevel g(FqName annotation, NullabilityAnnotationStates configuredReportLevels, KotlinVersion configuredKotlinVersion) {
        Intrinsics.j(annotation, "annotation");
        Intrinsics.j(configuredReportLevels, "configuredReportLevels");
        Intrinsics.j(configuredKotlinVersion, "configuredKotlinVersion");
        ReportLevel reportLevel = (ReportLevel) configuredReportLevels.a(annotation);
        if (reportLevel != null) {
            return reportLevel;
        }
        JavaNullabilityAnnotationsStatus javaNullabilityAnnotationsStatus = (JavaNullabilityAnnotationsStatus) f50180g.a(annotation);
        if (javaNullabilityAnnotationsStatus == null) {
            return ReportLevel.IGNORE;
        }
        return (javaNullabilityAnnotationsStatus.d() == null || javaNullabilityAnnotationsStatus.d().compareTo(configuredKotlinVersion) > 0) ? javaNullabilityAnnotationsStatus.c() : javaNullabilityAnnotationsStatus.b();
    }

    public static /* synthetic */ ReportLevel h(FqName fqName, NullabilityAnnotationStates nullabilityAnnotationStates, KotlinVersion kotlinVersion, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            kotlinVersion = new KotlinVersion(1, 7, 20);
        }
        return g(fqName, nullabilityAnnotationStates, kotlinVersion);
    }
}
