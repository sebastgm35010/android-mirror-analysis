package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes7.dex */
class p implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KotlinTypeRefiner f52394b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final LazyWrappedType f52395f0;

    public p(KotlinTypeRefiner kotlinTypeRefiner, LazyWrappedType lazyWrappedType) {
        this.f52394b = kotlinTypeRefiner;
        this.f52395f0 = lazyWrappedType;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return LazyWrappedType.P0(this.f52394b, this.f52395f0);
    }
}
