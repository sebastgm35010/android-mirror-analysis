package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class d implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f50129b = new d();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return ReflectJavaClass.N((Class) obj);
    }
}
