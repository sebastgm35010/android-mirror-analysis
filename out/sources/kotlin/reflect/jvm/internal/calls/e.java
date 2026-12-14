package kotlin.reflect.jvm.internal.calls;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class e implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f49459b = new e();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Boolean.valueOf(ValueClassAwareCaller.d((ClassDescriptor) obj));
    }
}
