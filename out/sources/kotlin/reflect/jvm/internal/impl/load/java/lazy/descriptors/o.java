package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;

/* JADX INFO: loaded from: classes7.dex */
class o implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f50496b = new o();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Boolean.valueOf(LazyJavaClassMemberScope.z0((JavaMember) obj));
    }
}
