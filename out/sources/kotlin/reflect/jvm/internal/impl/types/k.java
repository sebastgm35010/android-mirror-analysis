package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class k implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f52381b;

    public k(Function1 function1) {
        this.f52381b = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return IntersectionTypeConstructor.q(this.f52381b, (KotlinType) obj);
    }
}
