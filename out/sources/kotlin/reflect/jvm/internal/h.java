package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class h implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f49475b = new h();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return JvmFunctionSignature.JavaConstructor.c((Class) obj);
    }
}
