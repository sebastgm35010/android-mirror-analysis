package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class c implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f52338b;

    public c(List list) {
        this.f52338b = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return NewCapturedTypeConstructor.p(this.f52338b);
    }
}
