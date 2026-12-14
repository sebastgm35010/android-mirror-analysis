package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class b implements Function2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f51719b = new b();

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        return Boolean.valueOf(DescriptorEquivalenceForOverrides.p((DeclarationDescriptor) obj, (DeclarationDescriptor) obj2));
    }
}
