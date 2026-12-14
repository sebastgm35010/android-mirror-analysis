package d1;

import java.util.Arrays;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.i0;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d[] f47247b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f47248f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f47249g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private z f47250h0;

    protected final d e() {
        d dVarH;
        z zVar;
        synchronized (this) {
            try {
                d[] dVarArrJ = this.f47247b;
                if (dVarArrJ == null) {
                    dVarArrJ = j(2);
                    this.f47247b = dVarArrJ;
                } else if (this.f47248f0 >= dVarArrJ.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(dVarArrJ, dVarArrJ.length * 2);
                    Intrinsics.i(objArrCopyOf, "copyOf(this, newSize)");
                    this.f47247b = (d[]) objArrCopyOf;
                    dVarArrJ = (d[]) objArrCopyOf;
                }
                int i7 = this.f47249g0;
                do {
                    dVarH = dVarArrJ[i7];
                    if (dVarH == null) {
                        dVarH = h();
                        dVarArrJ[i7] = dVarH;
                    }
                    i7++;
                    if (i7 >= dVarArrJ.length) {
                        i7 = 0;
                    }
                } while (!dVarH.a(this));
                this.f47249g0 = i7;
                this.f47248f0++;
                zVar = this.f47250h0;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zVar != null) {
            zVar.Z(1);
        }
        return dVarH;
    }

    protected abstract d h();

    public final i0 i() {
        z zVar;
        synchronized (this) {
            zVar = this.f47250h0;
            if (zVar == null) {
                zVar = new z(this.f47248f0);
                this.f47250h0 = zVar;
            }
        }
        return zVar;
    }

    protected abstract d[] j(int i7);

    protected final void k(d dVar) {
        z zVar;
        int i7;
        Continuation[] continuationArrB;
        synchronized (this) {
            try {
                int i8 = this.f47248f0 - 1;
                this.f47248f0 = i8;
                zVar = this.f47250h0;
                if (i8 == 0) {
                    this.f47249g0 = 0;
                }
                continuationArrB = dVar.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation continuation : continuationArrB) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.b(Unit.f48771a));
            }
        }
        if (zVar != null) {
            zVar.Z(-1);
        }
    }

    protected final int l() {
        return this.f47248f0;
    }

    protected final d[] m() {
        return this.f47247b;
    }
}
