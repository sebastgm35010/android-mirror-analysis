package com.google.android.libraries.navigation.internal.vz;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f38129a;

    public b() {
        HashMap map = new HashMap();
        this.f38129a = map;
        map.put(0, null);
    }

    public final c a() {
        return new c(this.f38129a);
    }

    public final void b(int[] iArr) {
        for (int i7 : iArr) {
            Map map = this.f38129a;
            Integer numValueOf = Integer.valueOf(i7);
            if (map.containsKey(numValueOf)) {
                throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.j(i7, "Error: ", " was already added as a primaryvalue to the table."));
            }
            this.f38129a.put(numValueOf, 0);
        }
    }
}
