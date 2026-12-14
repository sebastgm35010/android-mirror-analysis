package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
class h implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NullabilityAnnotationStatesImpl f50317b;

    public h(NullabilityAnnotationStatesImpl nullabilityAnnotationStatesImpl) {
        this.f50317b = nullabilityAnnotationStatesImpl;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return NullabilityAnnotationStatesImpl.c(this.f50317b, (FqName) obj);
    }
}
