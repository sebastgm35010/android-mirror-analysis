package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class d implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StaticScopeForKotlinEnum f51842b;

    public d(StaticScopeForKotlinEnum staticScopeForKotlinEnum) {
        this.f51842b = staticScopeForKotlinEnum;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return StaticScopeForKotlinEnum.j(this.f51842b);
    }
}
