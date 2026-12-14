package kotlinx.coroutines;

import java.util.Collection;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {
    public static final Object a(Collection collection, Continuation continuation) {
        if (collection.isEmpty()) {
            return kotlin.collections.f.k();
        }
        Object[] array = collection.toArray(new u0[0]);
        if (array != null) {
            return new e((u0[]) array).b(continuation);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }
}
