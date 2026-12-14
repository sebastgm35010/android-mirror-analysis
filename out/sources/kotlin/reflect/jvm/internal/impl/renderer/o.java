package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class o implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f51680b = new o();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return DescriptorRendererImpl.H1((ValueParameterDescriptor) obj);
    }
}
