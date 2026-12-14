package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class b implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SimpleFunctionDescriptor f50272b;

    public b(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        this.f50272b = simpleFunctionDescriptor;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Boolean.valueOf(BuiltinMethodsWithDifferentJvmName.l(this.f50272b, (CallableMemberDescriptor) obj));
    }
}
