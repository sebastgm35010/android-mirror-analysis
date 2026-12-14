package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

/* JADX INFO: loaded from: classes7.dex */
class f implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SmartSet f51770b;

    public f(SmartSet smartSet) {
        this.f51770b = smartSet;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return OverridingUtilsKt.c(this.f51770b, obj);
    }
}
