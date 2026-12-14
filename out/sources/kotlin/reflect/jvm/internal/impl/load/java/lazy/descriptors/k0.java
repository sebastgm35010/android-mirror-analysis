package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;

/* JADX INFO: loaded from: classes7.dex */
class k0 implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k0 f50487b = new k0();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Boolean.valueOf(LazyJavaStaticClassScope.m0((JavaMember) obj));
    }
}
