package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class j implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f51848b = new j();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return TypeIntersectionScope.n((CallableDescriptor) obj);
    }
}
