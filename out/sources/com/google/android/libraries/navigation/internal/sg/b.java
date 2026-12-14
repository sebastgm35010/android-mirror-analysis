package com.google.android.libraries.navigation.internal.sg;

import com.google.android.libraries.navigation.internal.sn.r;
import com.google.android.libraries.navigation.internal.ya.as;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f35395a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f35396b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f35397c = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final as f35398d = new a(this);

    public b(Set set) {
        for (r rVar : r.values()) {
            HashSet hashSet = new HashSet();
            if (set.contains(rVar)) {
                hashSet.add("Globally Blocked Prompts");
            }
            this.f35395a.put(rVar, hashSet);
        }
    }
}
