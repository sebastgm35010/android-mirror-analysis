package com.google.android.libraries.navigation.internal.ir;

import com.google.android.libraries.navigation.internal.yc.fy;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f26736a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f26737b;

    public m(i iVar) {
        this.f26737b = iVar;
    }

    public final synchronized void a(fy fyVar) {
        nj njVarListIterator = fyVar.e().listIterator();
        while (njVarListIterator.hasNext()) {
            Map.Entry entry = (Map.Entry) njVarListIterator.next();
            com.google.android.libraries.navigation.internal.it.a aVar = (com.google.android.libraries.navigation.internal.it.a) this.f26736a.get(entry.getKey());
            if (aVar != null) {
                this.f26737b.g(aVar, (l) entry.getValue());
            }
        }
    }

    public final synchronized void b(com.google.android.libraries.navigation.internal.it.a aVar, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            this.f26736a.put((Class) it.next(), aVar);
        }
    }
}
