package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
class o0 implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o0 f50497b = new o0();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return LazyJavaStaticClassScope.r0((KotlinType) obj);
    }
}
