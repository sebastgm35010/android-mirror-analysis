package kotlin.reflect.jvm.internal.calls;

import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class b implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f49451b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final Map f49452f0;

    public b(Class cls, Map map) {
        this.f49451b = cls;
        this.f49452f0 = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return AnnotationConstructorCallerKt.l(this.f49451b, this.f49452f0);
    }
}
