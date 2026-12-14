package com.google.android.libraries.navigation.internal.yc;

import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public final class ng implements lp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NavigableMap f40213a = new TreeMap();

    private static ln d(ln lnVar, Object obj, Map.Entry entry) {
        return (entry != null && ((nf) entry.getValue()).f40211a.h(lnVar) && ((nf) entry.getValue()).f40212b.equals(obj)) ? lnVar.d(((nf) entry.getValue()).f40211a) : lnVar;
    }

    private final void e(cr crVar, cr crVar2, Object obj) {
        this.f40213a.put(crVar, new nf(new ln(crVar, crVar2), obj));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lp
    public final Map a() {
        return new ne(this, this.f40213a.values());
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lp
    public final void b(ln lnVar, Object obj) {
        if (lnVar.i()) {
            return;
        }
        if (!lnVar.i()) {
            Map.Entry entryLowerEntry = this.f40213a.lowerEntry(lnVar.f40140b);
            if (entryLowerEntry != null) {
                nf nfVar = (nf) entryLowerEntry.getValue();
                if (nfVar.a().compareTo(lnVar.f40140b) > 0) {
                    if (nfVar.a().compareTo(lnVar.f40141c) > 0) {
                        e(lnVar.f40141c, nfVar.a(), ((nf) entryLowerEntry.getValue()).f40212b);
                    }
                    e(nfVar.f40211a.f40140b, lnVar.f40140b, ((nf) entryLowerEntry.getValue()).f40212b);
                }
            }
            Map.Entry entryLowerEntry2 = this.f40213a.lowerEntry(lnVar.f40141c);
            if (entryLowerEntry2 != null) {
                nf nfVar2 = (nf) entryLowerEntry2.getValue();
                if (nfVar2.a().compareTo(lnVar.f40141c) > 0) {
                    e(lnVar.f40141c, nfVar2.a(), ((nf) entryLowerEntry2.getValue()).f40212b);
                }
            }
            this.f40213a.subMap(lnVar.f40140b, lnVar.f40141c).clear();
        }
        this.f40213a.put(lnVar.f40140b, new nf(lnVar, obj));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lp
    public final void c(ln lnVar, Object obj) {
        if (this.f40213a.isEmpty()) {
            b(lnVar, obj);
        } else {
            b(d(d(lnVar, obj, this.f40213a.lowerEntry(lnVar.f40140b)), obj, this.f40213a.floorEntry(lnVar.f40141c)), obj);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lp) {
            return a().equals(((lp) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return this.f40213a.values().toString();
    }
}
