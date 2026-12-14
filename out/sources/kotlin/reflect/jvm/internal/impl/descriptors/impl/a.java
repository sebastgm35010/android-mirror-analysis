package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class a implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractTypeAliasDescriptor f50035b;

    public a(AbstractTypeAliasDescriptor abstractTypeAliasDescriptor) {
        this.f50035b = abstractTypeAliasDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return AbstractTypeAliasDescriptor.J0(this.f50035b);
    }
}
