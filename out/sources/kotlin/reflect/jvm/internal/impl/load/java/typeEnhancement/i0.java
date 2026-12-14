package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class i0 implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ValueParameterDescriptor f50600b;

    public i0(ValueParameterDescriptor valueParameterDescriptor) {
        this.f50600b = valueParameterDescriptor;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return SignatureEnhancement.n(this.f50600b, (CallableMemberDescriptor) obj);
    }
}
