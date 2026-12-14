package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public final class ni extends ar implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final NavigableMap f40215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient Set f40216b;

    private ni(NavigableMap navigableMap) {
        this.f40215a = navigableMap;
    }

    public static ni f() {
        return new ni(new TreeMap());
    }

    private final void g(ln lnVar) {
        if (lnVar.i()) {
            this.f40215a.remove(lnVar.f40140b);
        } else {
            this.f40215a.put(lnVar.f40140b, lnVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ar, com.google.android.libraries.navigation.internal.yc.lq
    public final void a(ln lnVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(lnVar);
        if (lnVar.i()) {
            return;
        }
        cr crVar = lnVar.f40140b;
        cr crVar2 = lnVar.f40141c;
        Map.Entry entryLowerEntry = this.f40215a.lowerEntry(crVar);
        if (entryLowerEntry != null) {
            ln lnVar2 = (ln) entryLowerEntry.getValue();
            if (lnVar2.f40141c.compareTo(crVar) >= 0) {
                if (lnVar2.f40141c.compareTo(crVar2) >= 0) {
                    crVar2 = lnVar2.f40141c;
                }
                crVar = lnVar2.f40140b;
            }
        }
        Map.Entry entryFloorEntry = this.f40215a.floorEntry(crVar2);
        if (entryFloorEntry != null) {
            ln lnVar3 = (ln) entryFloorEntry.getValue();
            if (lnVar3.f40141c.compareTo(crVar2) >= 0) {
                crVar2 = lnVar3.f40141c;
            }
        }
        this.f40215a.subMap(crVar, crVar2).clear();
        g(new ln(crVar, crVar2));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ar
    public final void c(ln lnVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(lnVar);
        if (lnVar.i()) {
            return;
        }
        Map.Entry entryLowerEntry = this.f40215a.lowerEntry(lnVar.f40140b);
        if (entryLowerEntry != null) {
            ln lnVar2 = (ln) entryLowerEntry.getValue();
            if (lnVar2.f40141c.compareTo(lnVar.f40140b) >= 0) {
                if (lnVar.g() && lnVar2.f40141c.compareTo(lnVar.f40141c) >= 0) {
                    g(new ln(lnVar.f40141c, lnVar2.f40141c));
                }
                g(new ln(lnVar2.f40140b, lnVar.f40140b));
            }
        }
        Map.Entry entryFloorEntry = this.f40215a.floorEntry(lnVar.f40141c);
        if (entryFloorEntry != null) {
            ln lnVar3 = (ln) entryFloorEntry.getValue();
            if (lnVar.g() && lnVar3.f40141c.compareTo(lnVar.f40141c) >= 0) {
                g(new ln(lnVar.f40141c, lnVar3.f40141c));
            }
        }
        this.f40215a.subMap(lnVar.f40140b, lnVar.f40141c).clear();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lq
    public final Set e() {
        Set set = this.f40216b;
        if (set != null) {
            return set;
        }
        nh nhVar = new nh(this.f40215a.values());
        this.f40216b = nhVar;
        return nhVar;
    }
}
