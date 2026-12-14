package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;

/* JADX INFO: loaded from: classes7.dex */
class n0 implements Function2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n0 f52545b = new n0();

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        return Integer.valueOf(KDeclarationContainerImpl.y((DescriptorVisibility) obj, (DescriptorVisibility) obj2));
    }
}
