package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class e implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StaticScopeForKotlinEnum f51843b;

    public e(StaticScopeForKotlinEnum staticScopeForKotlinEnum) {
        this.f51843b = staticScopeForKotlinEnum;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return StaticScopeForKotlinEnum.p(this.f51843b);
    }
}
