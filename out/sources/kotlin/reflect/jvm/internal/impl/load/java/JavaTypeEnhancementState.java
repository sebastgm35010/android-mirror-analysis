package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
public final class JavaTypeEnhancementState {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f50187d = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final JavaTypeEnhancementState f50188e = new JavaTypeEnhancementState(JavaNullabilityAnnotationSettingsKt.b(null, 1, null), a.f50192b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Jsr305Settings f50189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f50190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f50191c;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JavaTypeEnhancementState a() {
            return JavaTypeEnhancementState.f50188e;
        }

        private Companion() {
        }
    }

    /* synthetic */ class a extends FunctionReference implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f50192b = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ReportLevel invoke(FqName p6) {
            Intrinsics.j(p6, "p0");
            return JavaNullabilityAnnotationSettingsKt.d(p6);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "getDefaultReportLevelForAnnotation";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.d(JavaNullabilityAnnotationSettingsKt.class, "compiler.common.jvm");
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "getDefaultReportLevelForAnnotation(Lorg/jetbrains/kotlin/name/FqName;)Lorg/jetbrains/kotlin/load/java/ReportLevel;";
        }
    }

    public JavaTypeEnhancementState(Jsr305Settings jsr305, Function1 getReportLevelForAnnotation) {
        Intrinsics.j(jsr305, "jsr305");
        Intrinsics.j(getReportLevelForAnnotation, "getReportLevelForAnnotation");
        this.f50189a = jsr305;
        this.f50190b = getReportLevelForAnnotation;
        this.f50191c = jsr305.f() || getReportLevelForAnnotation.invoke(JavaNullabilityAnnotationSettingsKt.e()) == ReportLevel.IGNORE;
    }

    public final boolean b() {
        return this.f50191c;
    }

    public final Function1 c() {
        return this.f50190b;
    }

    public final Jsr305Settings d() {
        return this.f50189a;
    }

    public String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.f50189a + ", getReportLevelForAnnotation=" + this.f50190b + ')';
    }
}
