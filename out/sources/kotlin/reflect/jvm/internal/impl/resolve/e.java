package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class e implements Function2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CallableDescriptor f51768b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final CallableDescriptor f51769f0;

    public e(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        this.f51768b = callableDescriptor;
        this.f51769f0 = callableDescriptor2;
    }

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        return Boolean.valueOf(DescriptorEquivalenceForOverrides.i(this.f51768b, this.f51769f0, (DeclarationDescriptor) obj, (DeclarationDescriptor) obj2));
    }
}
