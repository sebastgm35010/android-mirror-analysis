package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
class p implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SimpleFunctionDescriptor f50498b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final LazyJavaClassMemberScope f50499f0;

    public p(SimpleFunctionDescriptor simpleFunctionDescriptor, LazyJavaClassMemberScope lazyJavaClassMemberScope) {
        this.f50498b = simpleFunctionDescriptor;
        this.f50499f0 = lazyJavaClassMemberScope;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return LazyJavaClassMemberScope.g1(this.f50498b, this.f50499f0, (Name) obj);
    }
}
