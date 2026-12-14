package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes7.dex */
class n implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeConstructor f52385b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final List f52386f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final TypeAttributes f52387g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final boolean f52388h0;

    public n(TypeConstructor typeConstructor, List list, TypeAttributes typeAttributes, boolean z6) {
        this.f52385b = typeConstructor;
        this.f52386f0 = list;
        this.f52387g0 = typeAttributes;
        this.f52388h0 = z6;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return KotlinTypeFactory.l(this.f52385b, this.f52386f0, this.f52387g0, this.f52388h0, (KotlinTypeRefiner) obj);
    }
}
