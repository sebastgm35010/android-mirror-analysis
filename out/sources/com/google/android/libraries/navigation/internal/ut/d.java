package com.google.android.libraries.navigation.internal.ut;

import com.google.android.libraries.navigation.internal.ya.ax;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f37780a = new HashMap();

    public final void a(final ax axVar) {
        ez ezVarJ;
        synchronized (this) {
            ezVarJ = ez.j(this.f37780a);
        }
        nj njVarListIterator = ezVarJ.entrySet().listIterator();
        while (njVarListIterator.hasNext()) {
            final c cVar = (c) ((Map.Entry) njVarListIterator.next()).getValue();
            cVar.f37778b.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ut.b
                @Override // java.lang.Runnable
                public final void run() {
                    c cVar2 = cVar;
                    ax axVar2 = axVar;
                    synchronized (cVar2) {
                        try {
                            if (!cVar2.f37779c) {
                                axVar2.a(cVar2.f37777a);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            });
        }
    }

    public final void b(Object obj) {
        c cVar;
        synchronized (this) {
            cVar = (c) this.f37780a.remove(obj);
        }
        if (cVar != null) {
            cVar.a();
        }
    }

    public final void c(Object obj, Executor executor) {
        c cVar = new c(obj, executor);
        synchronized (this) {
            try {
                if (this.f37780a.put(obj, cVar) != null) {
                    throw new IllegalArgumentException("Listener is already registered.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
