package kotlin.reflect.jvm.internal;

import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class g implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f49472b = new g();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return JvmFunctionSignature.FakeJavaAnnotationConstructor.c((Method) obj);
    }
}
