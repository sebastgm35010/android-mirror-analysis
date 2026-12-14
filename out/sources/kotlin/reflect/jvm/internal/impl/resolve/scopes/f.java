package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

/* JADX INFO: loaded from: classes7.dex */
class f implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeSubstitutor f51844b;

    public f(TypeSubstitutor typeSubstitutor) {
        this.f51844b = typeSubstitutor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return SubstitutingScope.n(this.f51844b);
    }
}
