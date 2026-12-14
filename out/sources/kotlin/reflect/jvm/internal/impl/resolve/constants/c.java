package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
class c implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f51754b = new c();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return IntegerLiteralTypeConstructor.p((KotlinType) obj);
    }
}
