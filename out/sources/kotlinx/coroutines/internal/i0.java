package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.y2;

/* JADX INFO: loaded from: classes7.dex */
final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineContext f53092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f53093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y2[] f53094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f53095d;

    public i0(CoroutineContext coroutineContext, int i7) {
        this.f53092a = coroutineContext;
        this.f53093b = new Object[i7];
        this.f53094c = new y2[i7];
    }

    public final void a(y2 y2Var, Object obj) {
        Object[] objArr = this.f53093b;
        int i7 = this.f53095d;
        objArr[i7] = obj;
        y2[] y2VarArr = this.f53094c;
        this.f53095d = i7 + 1;
        y2VarArr[i7] = y2Var;
    }

    public final void b(CoroutineContext coroutineContext) {
        int length = this.f53094c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i7 = length - 1;
            y2 y2Var = this.f53094c[length];
            Intrinsics.g(y2Var);
            y2Var.i(coroutineContext, this.f53093b[length]);
            if (i7 < 0) {
                return;
            } else {
                length = i7;
            }
        }
    }
}
