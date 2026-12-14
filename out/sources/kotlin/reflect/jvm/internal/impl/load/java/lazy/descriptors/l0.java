package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

/* JADX INFO: loaded from: classes7.dex */
class l0 implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l0 f50490b = new l0();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return LazyJavaStaticClassScope.o0((MemberScope) obj);
    }
}
