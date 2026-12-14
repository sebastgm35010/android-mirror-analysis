package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class d implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f51767b;

    public d(boolean z6) {
        this.f51767b = z6;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return DescriptorUtilsKt.A(this.f51767b, (CallableMemberDescriptor) obj);
    }
}
