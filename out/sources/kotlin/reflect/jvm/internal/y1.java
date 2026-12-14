package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class y1 implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y1 f52584b = new y1();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return ReflectionObjectRenderer.i((ValueParameterDescriptor) obj);
    }
}
