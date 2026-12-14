package com.google.android.libraries.navigation.internal.mk;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class cv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mq.l f28839a = new com.google.android.libraries.navigation.internal.mq.l();

    public cv() {
        Collections.newSetFromMap(new IdentityHashMap());
    }

    final List a(cs csVar, boolean z6) {
        List arrayList = (List) this.f28839a.a(csVar);
        if (arrayList == null && z6) {
            arrayList = new ArrayList();
            com.google.android.libraries.navigation.internal.mq.l lVar = this.f28839a;
            synchronized (lVar.f29006b) {
                Map map = lVar.f29006b;
                map.put(new com.google.android.libraries.navigation.internal.mq.k(csVar, map), arrayList);
            }
        }
        if (arrayList != null) {
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                if (((WeakReference) arrayList.get(size)).isEnqueued()) {
                    arrayList.remove(size);
                }
            }
        }
        return arrayList;
    }
}
