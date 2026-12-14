package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class h0 implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h0 f50597b = new h0();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return SignatureEnhancement.m((CallableMemberDescriptor) obj);
    }
}
