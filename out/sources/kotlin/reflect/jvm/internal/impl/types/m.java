package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes7.dex */
class m implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IntersectionTypeConstructor f52383b;

    public m(IntersectionTypeConstructor intersectionTypeConstructor) {
        this.f52383b = intersectionTypeConstructor;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return IntersectionTypeConstructor.k(this.f52383b, (KotlinTypeRefiner) obj);
    }
}
