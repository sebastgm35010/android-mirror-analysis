package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
class c implements Function2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f50746b = new c();

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        return AbstractBinaryClassAnnotationAndConstantLoader.K((AnnotationsContainerWithConstants) obj, (MemberSignature) obj2);
    }
}
