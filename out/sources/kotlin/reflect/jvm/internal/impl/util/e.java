package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class e implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f52492b = new e();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return OperatorChecks.i((FunctionDescriptor) obj);
    }
}
