package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class z1 implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z1 f52587b = new z1();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return RuntimeTypeMapperKt.a((Class) obj);
    }
}
