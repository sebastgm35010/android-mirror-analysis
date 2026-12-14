package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
class m implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f51678b = new m();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return DescriptorRendererImpl.r2((KotlinType) obj);
    }
}
