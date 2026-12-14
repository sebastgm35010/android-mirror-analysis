package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class j implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f50319b = new j();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Boolean.valueOf(SpecialBuiltinMembers.i((CallableMemberDescriptor) obj));
    }
}
