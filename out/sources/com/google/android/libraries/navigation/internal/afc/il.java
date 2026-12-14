package com.google.android.libraries.navigation.internal.afc;

import java.util.Map;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class il extends u implements hz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ iq f19970a;

    public il(iq iqVar) {
        this.f19970a = iqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hz
    public final gi a() {
        return new ig(this.f19970a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: b */
    public final gi listIterator() {
        return new ie(this.f19970a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new Cif(this.f19970a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19970a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        iq iqVar;
        Object obj2;
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getValue() != null && (entry.getValue() instanceof Integer)) {
            Object key = entry.getKey();
            int iIntValue = ((Integer) entry.getValue()).intValue();
            if (key == null) {
                iq iqVar2 = this.f19970a;
                return iqVar2.f19988d && iqVar2.f19986b[iqVar2.f19989e] == iIntValue;
            }
            iq iqVar3 = this.f19970a;
            Object[] objArr = iqVar3.f19985a;
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(key)) & iqVar3.f19987c;
            Object obj3 = objArr[iE];
            if (obj3 == null) {
                return false;
            }
            if (key == obj3) {
                return iqVar3.f19986b[iE] == iIntValue;
            }
            do {
                iqVar = this.f19970a;
                iE = (iE + 1) & iqVar.f19987c;
                obj2 = objArr[iE];
                if (obj2 == null) {
                    return false;
                }
            } while (key != obj2);
            if (iqVar.f19986b[iE] == iIntValue) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hz
    public final void d(Consumer consumer) {
        iq iqVar = this.f19970a;
        ik ikVar = new ik(iqVar);
        if (iqVar.f19988d) {
            ikVar.f19968a = iqVar.f19989e;
            consumer.accept(ikVar);
        }
        int i7 = this.f19970a.f19989e;
        while (i7 != 0) {
            i7--;
            if (this.f19970a.f19985a[i7] != null) {
                ikVar.f19968a = i7;
                consumer.accept(ikVar);
            }
        }
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        iq iqVar = this.f19970a;
        if (iqVar.f19988d) {
            consumer.accept(new ik(iqVar, iqVar.f19989e));
        }
        int i7 = this.f19970a.f19989e;
        while (i7 != 0) {
            i7--;
            iq iqVar2 = this.f19970a;
            if (iqVar2.f19985a[i7] != null) {
                consumer.accept(new ik(iqVar2, i7));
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
            iq iqVar = this.f19970a;
            if (!iqVar.f19988d || iqVar.f19986b[iqVar.f19989e] != iIntValue) {
                return false;
            }
            iqVar.s();
            return true;
        }
        iq iqVar2 = this.f19970a;
        Object[] objArr = iqVar2.f19985a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(key)) & iqVar2.f19987c;
        Object obj2 = objArr[iE];
        if (obj2 == null) {
            return false;
        }
        if (obj2 == key) {
            if (iqVar2.f19986b[iE] != iIntValue) {
                return false;
            }
            iqVar2.r(iE);
            return true;
        }
        while (true) {
            iq iqVar3 = this.f19970a;
            iE = (iE + 1) & iqVar3.f19987c;
            Object obj3 = objArr[iE];
            if (obj3 == null) {
                return false;
            }
            if (obj3 == key && iqVar3.f19986b[iE] == iIntValue) {
                iqVar3.r(iE);
                return true;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19970a.f19992h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
