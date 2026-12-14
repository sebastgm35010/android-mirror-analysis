package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class j implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ValueParameterDescriptorImpl.WithDestructuringDeclaration f50045b;

    public j(ValueParameterDescriptorImpl.WithDestructuringDeclaration withDestructuringDeclaration) {
        this.f50045b = withDestructuringDeclaration;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return ValueParameterDescriptorImpl.WithDestructuringDeclaration.K0(this.f50045b);
    }
}
