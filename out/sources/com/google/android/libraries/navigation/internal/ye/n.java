package com.google.android.libraries.navigation.internal.ye;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class n extends ac {
    public n(Class cls) {
        super("tags", cls, false);
    }

    @Override // com.google.android.libraries.navigation.internal.ye.ac
    public final /* bridge */ /* synthetic */ void b(Object obj, ab abVar) {
        com.google.android.libraries.navigation.internal.yj.h hVar = new com.google.android.libraries.navigation.internal.yj.h((com.google.android.libraries.navigation.internal.yj.i) ((com.google.android.libraries.navigation.internal.yj.l) obj).f40452c.f40442d);
        while (hVar.hasNext()) {
            Map.Entry entry = (Map.Entry) hVar.next();
            if (((Set) entry.getValue()).isEmpty()) {
                abVar.a((String) entry.getKey(), null);
            } else {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    abVar.a((String) entry.getKey(), it.next());
                }
            }
        }
    }
}
