package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes7.dex */
class c implements InvocationHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f49453b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final Map f49454f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final Lazy f49455g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final Lazy f49456h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final List f49457i0;

    public c(Class cls, Map map, Lazy lazy, Lazy lazy2, List list) {
        this.f49453b = cls;
        this.f49454f0 = map;
        this.f49455g0 = lazy;
        this.f49456h0 = lazy2;
        this.f49457i0 = list;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        return AnnotationConstructorCallerKt.o(this.f49453b, this.f49454f0, this.f49455g0, this.f49456h0, this.f49457i0, obj, method, objArr);
    }
}
