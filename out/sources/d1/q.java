package d1;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: loaded from: classes7.dex */
public interface q extends kotlinx.coroutines.flow.e {

    public static final class a {
        public static /* synthetic */ kotlinx.coroutines.flow.e a(q qVar, CoroutineContext coroutineContext, int i7, c1.e eVar, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
            }
            if ((i8 & 1) != 0) {
                coroutineContext = EmptyCoroutineContext.f48964b;
            }
            if ((i8 & 2) != 0) {
                i7 = -3;
            }
            if ((i8 & 4) != 0) {
                eVar = c1.e.SUSPEND;
            }
            return qVar.b(coroutineContext, i7, eVar);
        }
    }

    kotlinx.coroutines.flow.e b(CoroutineContext coroutineContext, int i7, c1.e eVar);
}
