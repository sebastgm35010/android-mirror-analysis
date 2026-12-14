package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
class f implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FqName f49821b;

    public f(FqName fqName) {
        this.f49821b = fqName;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Boolean.valueOf(PackageFragmentProviderImpl.g(this.f49821b, (FqName) obj));
    }
}
