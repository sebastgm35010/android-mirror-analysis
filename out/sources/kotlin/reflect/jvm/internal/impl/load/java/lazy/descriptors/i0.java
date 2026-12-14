package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
class i0 implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LazyJavaScope f50482b;

    public i0(LazyJavaScope lazyJavaScope) {
        this.f50482b = lazyJavaScope;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return LazyJavaScope.W(this.f50482b, (Name) obj);
    }
}
