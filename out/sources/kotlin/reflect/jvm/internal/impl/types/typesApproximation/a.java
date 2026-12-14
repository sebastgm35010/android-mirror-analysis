package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;

/* JADX INFO: loaded from: classes7.dex */
class a implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f52408b = new a();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return CapturedTypeApproximationKt.e((UnwrappedType) obj);
    }
}
