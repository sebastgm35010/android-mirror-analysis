package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a2 extends CancellationException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient z1 f52807b;

    public a2(String str, Throwable th, z1 z1Var) {
        super(str);
        this.f52807b = z1Var;
        if (th != null) {
            initCause(th);
        }
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof a2) {
                a2 a2Var = (a2) obj;
                if (!Intrinsics.e(a2Var.getMessage(), getMessage()) || !Intrinsics.e(a2Var.f52807b, this.f52807b) || !Intrinsics.e(a2Var.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        Intrinsics.g(message);
        int iHashCode = ((message.hashCode() * 31) + this.f52807b.hashCode()) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + this.f52807b;
    }
}
