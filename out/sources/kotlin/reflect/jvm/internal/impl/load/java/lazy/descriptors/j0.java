package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class j0 implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j0 f50485b = new j0();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return LazyJavaScope.f0((SimpleFunctionDescriptor) obj);
    }
}
