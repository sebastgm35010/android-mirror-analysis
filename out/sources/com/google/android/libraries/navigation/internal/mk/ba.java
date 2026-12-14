package com.google.android.libraries.navigation.internal.mk;

import androidx.collection.SimpleArrayMap;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ba {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List f28759a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final SimpleArrayMap f28760b = new SimpleArrayMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final List f28761c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f28762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f28763e;

    final void a() {
        int size = this.f28759a.size();
        for (int i7 = 0; i7 < size; i7++) {
            com.google.android.libraries.navigation.internal.mp.w wVar = (com.google.android.libraries.navigation.internal.mp.w) this.f28759a.get(i7);
            cw cwVarA = wVar == null ? null : wVar.a();
            if ((cwVarA instanceof e) && ((e) cwVarA).b()) {
                this.f28761c.add(wVar);
            }
        }
    }

    final void b() {
        this.f28759a.clear();
        this.f28760b.clear();
        this.f28761c.clear();
        this.f28762d = 0;
        this.f28763e = 0;
    }

    final boolean c(cw cwVar) {
        Integer num = (Integer) this.f28760b.remove(cwVar);
        if (num == null) {
            return false;
        }
        com.google.android.libraries.navigation.internal.mp.w wVar = (com.google.android.libraries.navigation.internal.mp.w) this.f28759a.get(num.intValue());
        if (wVar == null) {
            throw new IllegalStateException("Index exists with null property.");
        }
        if (wVar.c()) {
            this.f28762d--;
        } else {
            this.f28763e--;
        }
        this.f28759a.set(num.intValue(), null);
        return true;
    }
}
