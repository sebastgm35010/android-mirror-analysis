package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes7.dex */
class c implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractTypeAliasDescriptor f50037b;

    public c(AbstractTypeAliasDescriptor abstractTypeAliasDescriptor) {
        this.f50037b = abstractTypeAliasDescriptor;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractTypeAliasDescriptor.I0(this.f50037b, (KotlinTypeRefiner) obj);
    }
}
