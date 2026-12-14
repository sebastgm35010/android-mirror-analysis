package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;

/* JADX INFO: loaded from: classes7.dex */
class a0 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LazyJavaScope f50464b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final JavaField f50465f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final Ref.ObjectRef f50466g0;

    public a0(LazyJavaScope lazyJavaScope, JavaField javaField, Ref.ObjectRef objectRef) {
        this.f50464b = lazyJavaScope;
        this.f50465f0 = javaField;
        this.f50466g0 = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return LazyJavaScope.c0(this.f50464b, this.f50465f0, this.f50466g0);
    }
}
