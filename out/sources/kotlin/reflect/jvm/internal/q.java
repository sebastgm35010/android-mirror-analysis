package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class q implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CallableMemberDescriptor f52553b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final int f52554f0;

    public q(CallableMemberDescriptor callableMemberDescriptor, int i7) {
        this.f52553b = callableMemberDescriptor;
        this.f52554f0 = i7;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KCallableImpl.p(this.f52553b, this.f52554f0);
    }
}
