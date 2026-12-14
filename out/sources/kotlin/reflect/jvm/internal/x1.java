package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class x1 implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x1 f52581b = new x1();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return ReflectionObjectRenderer.g((ValueParameterDescriptor) obj);
    }
}
