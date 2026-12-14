package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;

/* JADX INFO: loaded from: classes7.dex */
class d implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LazyJavaPackageFragmentProvider f50370b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final JavaPackage f50371f0;

    public d(LazyJavaPackageFragmentProvider lazyJavaPackageFragmentProvider, JavaPackage javaPackage) {
        this.f50370b = lazyJavaPackageFragmentProvider;
        this.f50371f0 = javaPackage;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return LazyJavaPackageFragmentProvider.f(this.f50370b, this.f50371f0);
    }
}
