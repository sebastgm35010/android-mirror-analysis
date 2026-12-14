package kotlin.reflect.jvm.internal.impl.load.java.components;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes7.dex */
public final class JavaAnnotationMapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JavaAnnotationMapper f50284a = new JavaAnnotationMapper();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Name f50285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Name f50286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Name f50287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f50288e;

    static {
        Name nameM = Name.m(CrashHianalyticsData.MESSAGE);
        Intrinsics.i(nameM, "identifier(...)");
        f50285b = nameM;
        Name nameM2 = Name.m("allowedTargets");
        Intrinsics.i(nameM2, "identifier(...)");
        f50286c = nameM2;
        Name nameM3 = Name.m(EasyDriveProp.VALUE);
        Intrinsics.i(nameM3, "identifier(...)");
        f50287d = nameM3;
        f50288e = t.l(TuplesKt.a(StandardNames.FqNames.H, JvmAnnotationNames.f50207d), TuplesKt.a(StandardNames.FqNames.L, JvmAnnotationNames.f50209f), TuplesKt.a(StandardNames.FqNames.P, JvmAnnotationNames.f50212i));
    }

    private JavaAnnotationMapper() {
    }

    public static /* synthetic */ AnnotationDescriptor f(JavaAnnotationMapper javaAnnotationMapper, JavaAnnotation javaAnnotation, LazyJavaResolverContext lazyJavaResolverContext, boolean z6, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            z6 = false;
        }
        return javaAnnotationMapper.e(javaAnnotation, lazyJavaResolverContext, z6);
    }

    public final AnnotationDescriptor a(FqName kotlinName, JavaAnnotationOwner annotationOwner, LazyJavaResolverContext c7) {
        JavaAnnotation javaAnnotationA;
        Intrinsics.j(kotlinName, "kotlinName");
        Intrinsics.j(annotationOwner, "annotationOwner");
        Intrinsics.j(c7, "c");
        if (Intrinsics.e(kotlinName, StandardNames.FqNames.f49594y)) {
            FqName DEPRECATED_ANNOTATION = JvmAnnotationNames.f50211h;
            Intrinsics.i(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
            JavaAnnotation javaAnnotationA2 = annotationOwner.a(DEPRECATED_ANNOTATION);
            if (javaAnnotationA2 != null || annotationOwner.t()) {
                return new JavaDeprecatedAnnotationDescriptor(javaAnnotationA2, c7);
            }
        }
        FqName fqName = (FqName) f50288e.get(kotlinName);
        if (fqName == null || (javaAnnotationA = annotationOwner.a(fqName)) == null) {
            return null;
        }
        return f(f50284a, javaAnnotationA, c7, false, 4, null);
    }

    public final Name b() {
        return f50285b;
    }

    public final Name c() {
        return f50287d;
    }

    public final Name d() {
        return f50286c;
    }

    public final AnnotationDescriptor e(JavaAnnotation annotation, LazyJavaResolverContext c7, boolean z6) {
        Intrinsics.j(annotation, "annotation");
        Intrinsics.j(c7, "c");
        ClassId classIdB = annotation.b();
        ClassId.Companion companion = ClassId.f51393d;
        FqName TARGET_ANNOTATION = JvmAnnotationNames.f50207d;
        Intrinsics.i(TARGET_ANNOTATION, "TARGET_ANNOTATION");
        if (Intrinsics.e(classIdB, companion.c(TARGET_ANNOTATION))) {
            return new JavaTargetAnnotationDescriptor(annotation, c7);
        }
        FqName RETENTION_ANNOTATION = JvmAnnotationNames.f50209f;
        Intrinsics.i(RETENTION_ANNOTATION, "RETENTION_ANNOTATION");
        if (Intrinsics.e(classIdB, companion.c(RETENTION_ANNOTATION))) {
            return new JavaRetentionAnnotationDescriptor(annotation, c7);
        }
        FqName DOCUMENTED_ANNOTATION = JvmAnnotationNames.f50212i;
        Intrinsics.i(DOCUMENTED_ANNOTATION, "DOCUMENTED_ANNOTATION");
        if (Intrinsics.e(classIdB, companion.c(DOCUMENTED_ANNOTATION))) {
            return new JavaAnnotationDescriptor(c7, annotation, StandardNames.FqNames.P);
        }
        FqName DEPRECATED_ANNOTATION = JvmAnnotationNames.f50211h;
        Intrinsics.i(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
        if (Intrinsics.e(classIdB, companion.c(DEPRECATED_ANNOTATION))) {
            return null;
        }
        return new LazyJavaAnnotationDescriptor(c7, annotation, z6);
    }
}
