package com.google.android.libraries.navigation.internal.kw;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f28077a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f28078b = Collections.synchronizedMap(new WeakHashMap());

    public final void a(boolean z6, com.google.android.libraries.navigation.internal.kv.ac acVar) {
        HashMap map;
        HashMap map2;
        synchronized (this.f28077a) {
            map = new HashMap(this.f28077a);
        }
        synchronized (this.f28078b) {
            map2 = new HashMap(this.f28078b);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z6 || ((Boolean) entry.getValue()).booleanValue()) {
                ((q) entry.getKey()).g(acVar);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z6 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((com.google.android.libraries.navigation.internal.lw.r) entry2.getKey()).c(new com.google.android.libraries.navigation.internal.kv.l(acVar));
            }
        }
    }
}
