package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class b implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function0 f51840b;

    public b(Function0 function0) {
        this.f51840b = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return LazyScopeAdapter.k(this.f51840b);
    }
}
