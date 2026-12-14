package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
class b implements Function2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f50745b = new b();

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        return AbstractBinaryClassAnnotationAndConstantLoader.G((AnnotationsContainerWithConstants) obj, (MemberSignature) obj2);
    }
}
