package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

/* JADX INFO: loaded from: classes7.dex */
class m0 implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Name f50492b;

    public m0(Name name) {
        this.f50492b = name;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return LazyJavaStaticClassScope.n0(this.f50492b, (MemberScope) obj);
    }
}
