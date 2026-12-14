package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
class a implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractDeserializedPackageFragmentProvider f51989b;

    public a(AbstractDeserializedPackageFragmentProvider abstractDeserializedPackageFragmentProvider) {
        this.f51989b = abstractDeserializedPackageFragmentProvider;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractDeserializedPackageFragmentProvider.f(this.f51989b, (FqName) obj);
    }
}
