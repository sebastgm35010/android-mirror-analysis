package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

/* JADX INFO: loaded from: classes7.dex */
class j implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Name f49715b;

    public j(Name name) {
        this.f49715b = name;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return JvmBuiltInsCustomizer.x(this.f49715b, (MemberScope) obj);
    }
}
