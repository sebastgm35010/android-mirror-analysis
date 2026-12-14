package e1;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.internal.g;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    private static final void a(Continuation continuation, Throwable th) throws Throwable {
        Result.Companion companion = Result.INSTANCE;
        continuation.resumeWith(Result.b(ResultKt.a(th)));
        throw th;
    }

    public static final void b(Continuation continuation, Continuation continuation2) throws Throwable {
        try {
            Continuation continuationB = IntrinsicsKt__IntrinsicsJvmKt.b(continuation);
            Result.Companion companion = Result.INSTANCE;
            g.c(continuationB, Result.b(Unit.f48771a), null, 2, null);
        } catch (Throwable th) {
            a(continuation2, th);
        }
    }

    public static final void c(Function2 function2, Object obj, Continuation continuation, Function1 function1) throws Throwable {
        try {
            Continuation continuationB = IntrinsicsKt__IntrinsicsJvmKt.b(IntrinsicsKt__IntrinsicsJvmKt.a(function2, obj, continuation));
            Result.Companion companion = Result.INSTANCE;
            g.b(continuationB, Result.b(Unit.f48771a), function1);
        } catch (Throwable th) {
            a(continuation, th);
        }
    }

    public static /* synthetic */ void d(Function2 function2, Object obj, Continuation continuation, Function1 function1, int i7, Object obj2) throws Throwable {
        if ((i7 & 4) != 0) {
            function1 = null;
        }
        c(function2, obj, continuation, function1);
    }
}
