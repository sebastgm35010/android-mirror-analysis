package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

/* JADX INFO: loaded from: classes7.dex */
class b implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f49813b = new b();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Integer.valueOf(FindClassInModuleKt.e((ClassId) obj));
    }
}
