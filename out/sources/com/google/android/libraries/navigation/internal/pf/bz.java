package com.google.android.libraries.navigation.internal.pf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class bz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f31584a = new ArrayList(200);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f31585b = new ArrayList(4);

    final void a(dq dqVar, List list, List list2) {
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ej ejVar = (ej) list.get(i8);
            if (ejVar.t().isEmpty()) {
                list2.add(ejVar);
            } else {
                this.f31584a.add(ejVar);
            }
        }
        Collections.sort(this.f31584a, new Comparator() { // from class: com.google.android.libraries.navigation.internal.pf.by
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((ej) obj).t().compareTo(((ej) obj2).t());
            }
        });
        while (i7 < this.f31584a.size()) {
            String strT = ((ej) this.f31584a.get(i7)).t();
            int i9 = i7 + 1;
            while (i9 < this.f31584a.size() && strT.equals(((ej) this.f31584a.get(i9)).t())) {
                i9++;
            }
            this.f31585b.clear();
            while (i7 < i9) {
                this.f31585b.add((ej) this.f31584a.get(i7));
                i7++;
            }
            dq.a(this.f31585b, list2);
            i7 = i9;
        }
        this.f31584a.clear();
    }
}
