package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.ParameterizedType;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class a implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f50126b = new a();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return ReflectClassUtilKt.a((ParameterizedType) obj);
    }
}
