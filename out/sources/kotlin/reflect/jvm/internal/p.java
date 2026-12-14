package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class p implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReceiverParameterDescriptor f52550b;

    public p(ReceiverParameterDescriptor receiverParameterDescriptor) {
        this.f52550b = receiverParameterDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KCallableImpl.o(this.f52550b);
    }
}
