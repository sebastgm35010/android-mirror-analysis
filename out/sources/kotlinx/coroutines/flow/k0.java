package kotlinx.coroutines.flow;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes7.dex */
public abstract class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final kotlinx.coroutines.internal.z f52905a = new kotlinx.coroutines.internal.z("NONE");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final kotlinx.coroutines.internal.z f52906b = new kotlinx.coroutines.internal.z("PENDING");

    public static final v a(Object obj) {
        if (obj == null) {
            obj = d1.t.f47314a;
        }
        return new j0(obj);
    }

    public static final e d(i0 i0Var, CoroutineContext coroutineContext, int i7, c1.e eVar) {
        return (((i7 < 0 || i7 >= 2) && i7 != -2) || eVar != c1.e.DROP_OLDEST) ? a0.c(i0Var, coroutineContext, i7, eVar) : i0Var;
    }
}
