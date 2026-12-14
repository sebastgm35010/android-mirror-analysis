package com.google.android.libraries.navigation.internal.vz;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f38130a;

    public c(Map map) {
        this.f38130a = map;
    }

    public final ArrayList a(int i7) {
        Integer numValueOf = Integer.valueOf(i7);
        ArrayList arrayList = new ArrayList();
        while (this.f38130a.containsKey(numValueOf)) {
            arrayList.add(numValueOf);
            numValueOf = (Integer) this.f38130a.get(numValueOf);
            if (numValueOf == null) {
                return arrayList;
            }
        }
        throw new IllegalArgumentException("Error: " + numValueOf + " was not found in the table.");
    }
}
