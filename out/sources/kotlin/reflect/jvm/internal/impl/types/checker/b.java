package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class b implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f52337b;

    public b(List list) {
        this.f52337b = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return NewCapturedTypeConstructor.f(this.f52337b);
    }
}
