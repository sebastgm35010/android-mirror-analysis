package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class o implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReceiverParameterDescriptor f52547b;

    public o(ReceiverParameterDescriptor receiverParameterDescriptor) {
        this.f52547b = receiverParameterDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KCallableImpl.e(this.f52547b);
    }
}
