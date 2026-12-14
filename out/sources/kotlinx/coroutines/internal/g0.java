package kotlinx.coroutines.internal;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class g0 {

    @NotNull
    private volatile /* synthetic */ int _size = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h0[] f53086a;

    private final h0[] f() {
        h0[] h0VarArr = this.f53086a;
        if (h0VarArr == null) {
            h0[] h0VarArr2 = new h0[4];
            this.f53086a = h0VarArr2;
            return h0VarArr2;
        }
        if (c() < h0VarArr.length) {
            return h0VarArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(h0VarArr, c() * 2);
        Intrinsics.i(objArrCopyOf, "copyOf(this, newSize)");
        h0[] h0VarArr3 = (h0[]) objArrCopyOf;
        this.f53086a = h0VarArr3;
        return h0VarArr3;
    }

    private final void j(int i7) {
        this._size = i7;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    private final void k(int i7) {
        while (true) {
            int i8 = i7 * 2;
            int i9 = i8 + 1;
            if (i9 >= c()) {
                return;
            }
            h0[] h0VarArr = this.f53086a;
            Intrinsics.g(h0VarArr);
            int i10 = i8 + 2;
            if (i10 < c()) {
                h0 h0Var = h0VarArr[i10];
                Intrinsics.g(h0Var);
                h0 h0Var2 = h0VarArr[i9];
                Intrinsics.g(h0Var2);
                if (((Comparable) h0Var).compareTo(h0Var2) >= 0) {
                    i10 = i9;
                }
            } else {
                i10 = i9;
            }
            h0 h0Var3 = h0VarArr[i7];
            Intrinsics.g(h0Var3);
            h0 h0Var4 = h0VarArr[i10];
            Intrinsics.g(h0Var4);
            if (((Comparable) h0Var3).compareTo(h0Var4) <= 0) {
                return;
            }
            m(i7, i10);
            i7 = i10;
        }
    }

    private final void l(int i7) {
        while (i7 > 0) {
            h0[] h0VarArr = this.f53086a;
            Intrinsics.g(h0VarArr);
            int i8 = (i7 - 1) / 2;
            h0 h0Var = h0VarArr[i8];
            Intrinsics.g(h0Var);
            h0 h0Var2 = h0VarArr[i7];
            Intrinsics.g(h0Var2);
            if (((Comparable) h0Var).compareTo(h0Var2) <= 0) {
                return;
            }
            m(i7, i8);
            i7 = i8;
        }
    }

    private final void m(int i7, int i8) {
        h0[] h0VarArr = this.f53086a;
        Intrinsics.g(h0VarArr);
        h0 h0Var = h0VarArr[i8];
        Intrinsics.g(h0Var);
        h0 h0Var2 = h0VarArr[i7];
        Intrinsics.g(h0Var2);
        h0VarArr[i7] = h0Var;
        h0VarArr[i8] = h0Var2;
        h0Var.setIndex(i7);
        h0Var2.setIndex(i8);
    }

    public final void a(h0 h0Var) {
        h0Var.a(this);
        h0[] h0VarArrF = f();
        int iC = c();
        j(iC + 1);
        h0VarArrF[iC] = h0Var;
        h0Var.setIndex(iC);
        l(iC);
    }

    public final h0 b() {
        h0[] h0VarArr = this.f53086a;
        if (h0VarArr != null) {
            return h0VarArr[0];
        }
        return null;
    }

    public final int c() {
        return this._size;
    }

    public final boolean d() {
        return c() == 0;
    }

    public final h0 e() {
        h0 h0VarB;
        synchronized (this) {
            h0VarB = b();
        }
        return h0VarB;
    }

    public final boolean g(h0 h0Var) {
        boolean z6;
        synchronized (this) {
            if (h0Var.g() == null) {
                z6 = false;
            } else {
                h(h0Var.getIndex());
                z6 = true;
            }
        }
        return z6;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003a  */
    public final h0 h(int i7) {
        h0[] h0VarArr = this.f53086a;
        Intrinsics.g(h0VarArr);
        j(c() - 1);
        if (i7 < c()) {
            m(i7, c());
            int i8 = (i7 - 1) / 2;
            if (i7 > 0) {
                h0 h0Var = h0VarArr[i7];
                Intrinsics.g(h0Var);
                h0 h0Var2 = h0VarArr[i8];
                Intrinsics.g(h0Var2);
                if (((Comparable) h0Var).compareTo(h0Var2) < 0) {
                    m(i7, i8);
                    l(i8);
                } else {
                    k(i7);
                }
            } else {
                k(i7);
            }
        }
        h0 h0Var3 = h0VarArr[c()];
        Intrinsics.g(h0Var3);
        h0Var3.a(null);
        h0Var3.setIndex(-1);
        h0VarArr[c()] = null;
        return h0Var3;
    }

    public final h0 i() {
        h0 h0VarH;
        synchronized (this) {
            h0VarH = c() > 0 ? h(0) : null;
        }
        return h0VarH;
    }
}
