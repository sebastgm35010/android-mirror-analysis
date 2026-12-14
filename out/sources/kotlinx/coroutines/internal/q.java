package kotlinx.coroutines.internal;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.l2;

/* JADX INFO: loaded from: classes7.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f53113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l2 f53114b;

    static {
        q qVar = new q();
        f53113a = qVar;
        a0.e("kotlinx.coroutines.fast.service.loader", true);
        f53114b = qVar.a();
    }

    private q() {
    }

    private final l2 a() {
        Object next;
        l2 l2VarE;
        try {
            List listH = SequencesKt___SequencesKt.H(SequencesKt__SequencesKt.c(ServiceLoader.load(p.class, p.class.getClassLoader()).iterator()));
            Iterator it = listH.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iA = ((p) next).a();
                    do {
                        Object next2 = it.next();
                        int iA2 = ((p) next2).a();
                        if (iA < iA2) {
                            next = next2;
                            iA = iA2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            p pVar = (p) next;
            if (pVar != null && (l2VarE = r.e(pVar, listH)) != null) {
                return l2VarE;
            }
            return r.b(null, null, 3, null);
        } catch (Throwable th) {
            return r.b(th, null, 2, null);
        }
    }
}
