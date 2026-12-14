package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class j implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f50046b = new j();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Boolean.valueOf(TypeParameterUtilsKt.i((DeclarationDescriptor) obj));
    }
}
