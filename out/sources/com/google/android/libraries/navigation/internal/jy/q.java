package com.google.android.libraries.navigation.internal.jy;

import com.google.android.libraries.navigation.internal.yc.es;
import com.google.android.libraries.navigation.internal.yc.et;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentMap f27271a = new ConcurrentHashMap();

    final et a() {
        es esVar = new es();
        for (String str : this.f27271a.keySet()) {
            ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) this.f27271a.get(str);
            for (com.google.android.libraries.navigation.internal.jv.c cVar = (com.google.android.libraries.navigation.internal.jv.c) concurrentLinkedQueue.poll(); cVar != null; cVar = (com.google.android.libraries.navigation.internal.jv.c) concurrentLinkedQueue.poll()) {
                esVar.b(str, cVar);
            }
        }
        return esVar.a();
    }

    final void b(String str, com.google.android.libraries.navigation.internal.jv.c cVar) {
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) this.f27271a.get(str);
        if (concurrentLinkedQueue == null) {
            concurrentLinkedQueue = new ConcurrentLinkedQueue();
            ConcurrentLinkedQueue concurrentLinkedQueue2 = (ConcurrentLinkedQueue) this.f27271a.putIfAbsent(str, concurrentLinkedQueue);
            if (concurrentLinkedQueue2 != null) {
                concurrentLinkedQueue = concurrentLinkedQueue2;
            }
        }
        concurrentLinkedQueue.add(cVar);
        if (concurrentLinkedQueue.size() > 10000) {
            concurrentLinkedQueue.poll();
        }
    }
}
