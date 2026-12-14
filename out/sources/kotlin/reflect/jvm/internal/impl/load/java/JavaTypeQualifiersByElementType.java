package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.EnumMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class JavaTypeQualifiersByElementType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumMap f50193a;

    public JavaTypeQualifiersByElementType(EnumMap defaultQualifiers) {
        Intrinsics.j(defaultQualifiers, "defaultQualifiers");
        this.f50193a = defaultQualifiers;
    }

    public final JavaDefaultQualifiers a(AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType) {
        return (JavaDefaultQualifiers) this.f50193a.get(annotationQualifierApplicabilityType);
    }

    public final EnumMap b() {
        return this.f50193a;
    }
}
