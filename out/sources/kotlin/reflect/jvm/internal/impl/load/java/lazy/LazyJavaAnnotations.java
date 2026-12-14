package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationMapper;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.sequences.SequencesKt___SequencesKt;

/* JADX INFO: loaded from: classes7.dex */
public final class LazyJavaAnnotations implements Annotations {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LazyJavaResolverContext f50347b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final JavaAnnotationOwner f50348f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final boolean f50349g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final MemoizedFunctionToNullable f50350h0;

    public LazyJavaAnnotations(LazyJavaResolverContext c7, JavaAnnotationOwner annotationOwner, boolean z6) {
        Intrinsics.j(c7, "c");
        Intrinsics.j(annotationOwner, "annotationOwner");
        this.f50347b = c7;
        this.f50348f0 = annotationOwner;
        this.f50349g0 = z6;
        this.f50350h0 = c7.a().u().c(new c(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AnnotationDescriptor c(LazyJavaAnnotations this$0, JavaAnnotation annotation) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(annotation, "annotation");
        return JavaAnnotationMapper.f50284a.e(annotation, this$0.f50347b, this$0.f50349g0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public AnnotationDescriptor a(FqName fqName) {
        AnnotationDescriptor annotationDescriptor;
        Intrinsics.j(fqName, "fqName");
        JavaAnnotation javaAnnotationA = this.f50348f0.a(fqName);
        return (javaAnnotationA == null || (annotationDescriptor = (AnnotationDescriptor) this.f50350h0.invoke(javaAnnotationA)) == null) ? JavaAnnotationMapper.f50284a.a(fqName, this.f50348f0, this.f50347b) : annotationDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean isEmpty() {
        return this.f50348f0.getAnnotations().isEmpty() && !this.f50348f0.t();
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        return SequencesKt___SequencesKt.q(SequencesKt___SequencesKt.D(SequencesKt___SequencesKt.z(CollectionsKt___CollectionsKt.W(this.f50348f0.getAnnotations()), this.f50350h0), JavaAnnotationMapper.f50284a.a(StandardNames.FqNames.f49594y, this.f50348f0, this.f50347b))).getF52632a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean j(FqName fqName) {
        return Annotations.DefaultImpls.b(this, fqName);
    }

    public /* synthetic */ LazyJavaAnnotations(LazyJavaResolverContext lazyJavaResolverContext, JavaAnnotationOwner javaAnnotationOwner, boolean z6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(lazyJavaResolverContext, javaAnnotationOwner, (i7 & 4) != 0 ? false : z6);
    }
}
