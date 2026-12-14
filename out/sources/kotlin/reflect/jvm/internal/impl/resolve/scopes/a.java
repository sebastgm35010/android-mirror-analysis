package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class a implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final GivenFunctionsMemberScope f51839b;

    public a(GivenFunctionsMemberScope givenFunctionsMemberScope) {
        this.f51839b = givenFunctionsMemberScope;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return GivenFunctionsMemberScope.i(this.f51839b);
    }
}
