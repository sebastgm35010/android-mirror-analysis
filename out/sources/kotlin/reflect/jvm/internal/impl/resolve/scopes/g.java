package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class g implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SubstitutingScope f51845b;

    public g(SubstitutingScope substitutingScope) {
        this.f51845b = substitutingScope;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return SubstitutingScope.h(this.f51845b);
    }
}
