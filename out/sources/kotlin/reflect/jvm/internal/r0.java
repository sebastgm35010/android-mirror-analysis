package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class r0 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KDeclarationContainerImpl f52558b;

    public r0(KDeclarationContainerImpl kDeclarationContainerImpl) {
        this.f52558b = kDeclarationContainerImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KDeclarationContainerImpl.Data.c(this.f52558b);
    }
}
