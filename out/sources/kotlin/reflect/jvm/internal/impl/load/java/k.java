package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class k implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f50320b = new k();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Boolean.valueOf(SpecialBuiltinMembers.k((CallableMemberDescriptor) obj));
    }
}
