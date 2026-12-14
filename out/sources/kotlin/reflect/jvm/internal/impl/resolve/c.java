package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class c implements Function2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f51720b = new c();

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        return Boolean.valueOf(DescriptorEquivalenceForOverrides.g((DeclarationDescriptor) obj, (DeclarationDescriptor) obj2));
    }
}
