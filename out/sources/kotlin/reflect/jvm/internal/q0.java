package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class q0 implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q0 f52555b = new q0();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return KDeclarationContainerImpl.v((FunctionDescriptor) obj);
    }
}
