package kotlin.reflect.jvm.internal.impl.load.java.components;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class b implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f50309b = new b();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return JavaAnnotationTargetMapper.e((ModuleDescriptor) obj);
    }
}
