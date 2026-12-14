package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public abstract class h0 {
    public static final Object a(Object obj, Continuation continuation) {
        if (!(obj instanceof d0)) {
            return Result.b(obj);
        }
        Result.Companion companion = Result.INSTANCE;
        return Result.b(ResultKt.a(((d0) obj).f52820a));
    }

    public static final Object b(Object obj, Function1 function1) {
        Throwable thD = Result.d(obj);
        if (thD == null) {
            return function1 != null ? new e0(obj, function1) : obj;
        }
        return new d0(thD, false, 2, null);
    }

    public static final Object c(Object obj, p pVar) {
        Throwable thD = Result.d(obj);
        if (thD == null) {
            return obj;
        }
        return new d0(thD, false, 2, null);
    }

    public static /* synthetic */ Object d(Object obj, Function1 function1, int i7, Object obj2) {
        if ((i7 & 1) != 0) {
            function1 = null;
        }
        return b(obj, function1);
    }
}
