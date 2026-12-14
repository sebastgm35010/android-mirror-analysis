package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class f implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f50315b = new f();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return ErasedOverridabilityCondition.d((ValueParameterDescriptor) obj);
    }
}
