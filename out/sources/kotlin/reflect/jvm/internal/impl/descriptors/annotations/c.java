package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
class c implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FqName f49811b;

    public c(FqName fqName) {
        this.f49811b = fqName;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return CompositeAnnotations.d(this.f49811b, (Annotations) obj);
    }
}
