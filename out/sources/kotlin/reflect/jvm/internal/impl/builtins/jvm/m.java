package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class m implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JvmBuiltInsCustomizer f49719b;

    public m(JvmBuiltInsCustomizer jvmBuiltInsCustomizer) {
        this.f49719b = jvmBuiltInsCustomizer;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return JvmBuiltInsCustomizer.G(this.f49719b, (CallableMemberDescriptor) obj);
    }
}
