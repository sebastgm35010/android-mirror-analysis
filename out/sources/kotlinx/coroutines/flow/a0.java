package kotlinx.coroutines.flow;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlinx.coroutines.internal.z f52846a = new kotlinx.coroutines.internal.z("NO_VALUE");

    public static final e c(y yVar, CoroutineContext coroutineContext, int i7, c1.e eVar) {
        return ((i7 == 0 || i7 == -3) && eVar == c1.e.SUSPEND) ? yVar : new d1.h(yVar, coroutineContext, i7, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Object[] objArr, long j7) {
        return objArr[((int) j7) & (objArr.length - 1)];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(Object[] objArr, long j7, Object obj) {
        objArr[((int) j7) & (objArr.length - 1)] = obj;
    }
}
