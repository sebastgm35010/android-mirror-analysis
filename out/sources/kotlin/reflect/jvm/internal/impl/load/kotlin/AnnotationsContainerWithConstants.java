package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class AnnotationsContainerWithConstants<A, C> extends AbstractBinaryClassAnnotationLoader.AnnotationsContainer<A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f50645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f50646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f50647c;

    public AnnotationsContainerWithConstants(Map memberAnnotations, Map propertyConstants, Map annotationParametersDefaultValues) {
        Intrinsics.j(memberAnnotations, "memberAnnotations");
        Intrinsics.j(propertyConstants, "propertyConstants");
        Intrinsics.j(annotationParametersDefaultValues, "annotationParametersDefaultValues");
        this.f50645a = memberAnnotations;
        this.f50646b = propertyConstants;
        this.f50647c = annotationParametersDefaultValues;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader.AnnotationsContainer
    public Map a() {
        return this.f50645a;
    }

    public final Map b() {
        return this.f50647c;
    }

    public final Map c() {
        return this.f50646b;
    }
}
