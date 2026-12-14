package com.google.android.libraries.navigation.internal.nd;

import com.google.android.libraries.navigation.internal.ya.ax;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f29232a = new HashMap();

    public final synchronized int a() {
        return this.f29232a.size();
    }

    public final synchronized void b(Object obj, Executor executor) {
        Executor executor2 = (Executor) this.f29232a.put(obj, executor);
        if (executor2 != null && executor2 != executor) {
            throw new IllegalArgumentException("Listener already registered with different executor.");
        }
    }

    public final synchronized void c() {
        this.f29232a.clear();
    }

    public final void d(final ax axVar) {
        ez ezVarJ;
        synchronized (this) {
            ezVarJ = ez.j(this.f29232a);
        }
        nj njVarListIterator = ezVarJ.entrySet().listIterator();
        while (njVarListIterator.hasNext()) {
            Map.Entry entry = (Map.Entry) njVarListIterator.next();
            final Object key = entry.getKey();
            ((Executor) entry.getValue()).execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.nd.a
                @Override // java.lang.Runnable
                public final void run() {
                    axVar.a(key);
                }
            });
        }
    }

    public final synchronized void e(Object obj) {
        this.f29232a.remove(obj);
    }
}
