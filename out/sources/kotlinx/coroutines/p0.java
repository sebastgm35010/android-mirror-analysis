package kotlinx.coroutines;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
public enum p0 {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f53145a;

        static {
            int[] iArr = new int[p0.values().length];
            iArr[p0.DEFAULT.ordinal()] = 1;
            iArr[p0.ATOMIC.ordinal()] = 2;
            iArr[p0.UNDISPATCHED.ordinal()] = 3;
            iArr[p0.LAZY.ordinal()] = 4;
            f53145a = iArr;
        }
    }

    public final void g(Function2 function2, Object obj, Continuation continuation) throws Throwable {
        int i7 = a.f53145a[ordinal()];
        if (i7 == 1) {
            e1.a.d(function2, obj, continuation, null, 4, null);
            return;
        }
        if (i7 == 2) {
            ContinuationKt.a(function2, obj, continuation);
        } else if (i7 == 3) {
            e1.b.a(function2, obj, continuation);
        } else if (i7 != 4) {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean k() {
        return this == LAZY;
    }
}
