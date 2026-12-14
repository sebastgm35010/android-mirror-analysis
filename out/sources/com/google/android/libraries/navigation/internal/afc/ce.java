package com.google.android.libraries.navigation.internal.afc;

import java.util.Map;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ce extends u implements hd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cj f19683a;

    public ce(cj cjVar) {
        this.f19683a = cjVar;
    }

    public final gi a() {
        return new bz(this.f19683a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: b */
    public final gi listIterator() {
        return new bx(this.f19683a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new by(this.f19683a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19683a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Object obj2;
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getValue() != null && (entry.getValue() instanceof Integer)) {
            Object key = entry.getKey();
            int iIntValue = ((Integer) entry.getValue()).intValue();
            if (key == null) {
                cj cjVar = this.f19683a;
                return cjVar.f19701d && cjVar.f19699b[cjVar.f19702e] == iIntValue;
            }
            Object[] objArr = this.f19683a.f19698a;
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(key.hashCode()) & this.f19683a.f19700c;
            Object obj3 = objArr[iE];
            if (obj3 == null) {
                return false;
            }
            if (key.equals(obj3)) {
                return this.f19683a.f19699b[iE] == iIntValue;
            }
            do {
                iE = (iE + 1) & this.f19683a.f19700c;
                obj2 = objArr[iE];
                if (obj2 == null) {
                    return false;
                }
            } while (!key.equals(obj2));
            if (this.f19683a.f19699b[iE] == iIntValue) {
                return true;
            }
        }
        return false;
    }

    public final void d(Consumer consumer) {
        cj cjVar = this.f19683a;
        cd cdVar = new cd(cjVar);
        if (cjVar.f19701d) {
            cdVar.f19681a = cjVar.f19702e;
            consumer.accept(cdVar);
        }
        int i7 = this.f19683a.f19702e;
        while (i7 != 0) {
            i7--;
            if (this.f19683a.f19698a[i7] != null) {
                cdVar.f19681a = i7;
                consumer.accept(cdVar);
            }
        }
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        cj cjVar = this.f19683a;
        if (cjVar.f19701d) {
            consumer.accept(new cd(cjVar, cjVar.f19702e));
        }
        int i7 = this.f19683a.f19702e;
        while (i7 != 0) {
            i7--;
            cj cjVar2 = this.f19683a;
            if (cjVar2.f19698a[i7] != null) {
                consumer.accept(new cd(cjVar2, i7));
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getValue() == null || !(entry.getValue() instanceof Integer)) {
            return false;
        }
        Object key = entry.getKey();
        int iIntValue = ((Integer) entry.getValue()).intValue();
        if (key == null) {
            cj cjVar = this.f19683a;
            if (!cjVar.f19701d || cjVar.f19699b[cjVar.f19702e] != iIntValue) {
                return false;
            }
            cjVar.s();
            return true;
        }
        Object[] objArr = this.f19683a.f19698a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(key.hashCode()) & this.f19683a.f19700c;
        Object obj2 = objArr[iE];
        if (obj2 == null) {
            return false;
        }
        if (obj2.equals(key)) {
            cj cjVar2 = this.f19683a;
            if (cjVar2.f19699b[iE] != iIntValue) {
                return false;
            }
            cjVar2.r(iE);
            return true;
        }
        while (true) {
            iE = (iE + 1) & this.f19683a.f19700c;
            Object obj3 = objArr[iE];
            if (obj3 == null) {
                return false;
            }
            if (obj3.equals(key)) {
                cj cjVar3 = this.f19683a;
                if (cjVar3.f19699b[iE] == iIntValue) {
                    cjVar3.r(iE);
                    return true;
                }
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19683a.f19705h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
