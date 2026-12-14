package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;

/* JADX INFO: loaded from: classes7.dex */
class z implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LazyJavaScope f50511b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final JavaField f50512f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final Ref.ObjectRef f50513g0;

    public z(LazyJavaScope lazyJavaScope, JavaField javaField, Ref.ObjectRef objectRef) {
        this.f50511b = lazyJavaScope;
        this.f50512f0 = javaField;
        this.f50513g0 = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return LazyJavaScope.b0(this.f50511b, this.f50512f0, this.f50513g0);
    }
}
