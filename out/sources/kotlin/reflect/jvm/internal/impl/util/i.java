package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class i implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeRegistry f52496b;

    public i(TypeRegistry typeRegistry) {
        this.f52496b = typeRegistry;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Integer.valueOf(TypeRegistry.f(this.f52496b, (String) obj));
    }
}
