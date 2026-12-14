package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class p0 implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p0 f52551b = new p0();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return KDeclarationContainerImpl.A((PropertyDescriptor) obj);
    }
}
