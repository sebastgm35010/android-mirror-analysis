package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class g implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f52343b;

    public g(Set set) {
        this.f52343b = set;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return TypeIntersector.f(this.f52343b);
    }
}
