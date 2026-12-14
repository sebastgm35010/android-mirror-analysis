package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;

/* JADX INFO: loaded from: classes7.dex */
class c implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LazyJavaAnnotations f50369b;

    public c(LazyJavaAnnotations lazyJavaAnnotations) {
        this.f50369b = lazyJavaAnnotations;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return LazyJavaAnnotations.c(this.f50369b, (JavaAnnotation) obj);
    }
}
