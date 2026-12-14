package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;

/* JADX INFO: loaded from: classes7.dex */
class e implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LazyJavaTypeParameterResolver f50514b;

    public e(LazyJavaTypeParameterResolver lazyJavaTypeParameterResolver) {
        this.f50514b = lazyJavaTypeParameterResolver;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return LazyJavaTypeParameterResolver.c(this.f50514b, (JavaTypeParameter) obj);
    }
}
