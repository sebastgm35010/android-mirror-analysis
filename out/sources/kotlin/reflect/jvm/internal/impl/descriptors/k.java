package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class k implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f50051b = new k();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return TypeParameterUtilsKt.j((DeclarationDescriptor) obj);
    }
}
