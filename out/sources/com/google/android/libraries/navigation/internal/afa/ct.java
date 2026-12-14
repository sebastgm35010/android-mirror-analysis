package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.gi;
import com.google.android.libraries.navigation.internal.afc.hd;
import com.google.android.libraries.navigation.internal.afc.hj;
import java.util.Map;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ct extends com.google.android.libraries.navigation.internal.afc.u implements hd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cy f19142a;

    public ct(cy cyVar) {
        this.f19142a = cyVar;
    }

    public final gi a() {
        return new co(this.f19142a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: b */
    public final gi listIterator() {
        return new cm(this.f19142a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new cn(this.f19142a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19142a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        cy cyVar;
        int i7;
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getKey() != null && (entry.getKey() instanceof Integer)) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            Object value = entry.getValue();
            if (iIntValue == 0) {
                cy cyVar2 = this.f19142a;
                return cyVar2.f19160d && cyVar2.f19158b[cyVar2.f19161e] == value;
            }
            cy cyVar3 = this.f19142a;
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(iIntValue);
            int[] iArr = cyVar3.f19157a;
            int i8 = iE & cyVar3.f19159c;
            int i9 = iArr[i8];
            if (i9 == 0) {
                return false;
            }
            if (iIntValue == i9) {
                return cyVar3.f19158b[i8] == value;
            }
            do {
                cyVar = this.f19142a;
                i8 = (i8 + 1) & cyVar.f19159c;
                i7 = iArr[i8];
                if (i7 == 0) {
                    return false;
                }
            } while (iIntValue != i7);
            if (cyVar.f19158b[i8] == value) {
                return true;
            }
        }
        return false;
    }

    public final void d(Consumer consumer) {
        cy cyVar = this.f19142a;
        cs csVar = new cs(cyVar);
        if (cyVar.f19160d) {
            csVar.f19140a = cyVar.f19161e;
            consumer.accept(csVar);
        }
        int i7 = this.f19142a.f19161e;
        while (i7 != 0) {
            i7--;
            if (this.f19142a.f19157a[i7] != 0) {
                csVar.f19140a = i7;
                consumer.accept(csVar);
            }
        }
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        cy cyVar = this.f19142a;
        if (cyVar.f19160d) {
            consumer.accept(new cs(cyVar, cyVar.f19161e));
        }
        int i7 = this.f19142a.f19161e;
        while (i7 != 0) {
            i7--;
            cy cyVar2 = this.f19142a;
            if (cyVar2.f19157a[i7] != 0) {
                consumer.accept(new cs(cyVar2, i7));
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getKey() == null || !(entry.getKey() instanceof Integer)) {
            return false;
        }
        int iIntValue = ((Integer) entry.getKey()).intValue();
        Object value = entry.getValue();
        if (iIntValue == 0) {
            cy cyVar = this.f19142a;
            if (!cyVar.f19160d || cyVar.f19158b[cyVar.f19161e] != value) {
                return false;
            }
            cyVar.m();
            return true;
        }
        cy cyVar2 = this.f19142a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(iIntValue);
        int[] iArr = cyVar2.f19157a;
        int i7 = iE & cyVar2.f19159c;
        int i8 = iArr[i7];
        if (i8 == 0) {
            return false;
        }
        if (i8 == iIntValue) {
            if (cyVar2.f19158b[i7] != value) {
                return false;
            }
            cyVar2.l(i7);
            return true;
        }
        while (true) {
            cy cyVar3 = this.f19142a;
            i7 = (i7 + 1) & cyVar3.f19159c;
            int i9 = iArr[i7];
            if (i9 == 0) {
                return false;
            }
            if (i9 == iIntValue && cyVar3.f19158b[i7] == value) {
                cyVar3.l(i7);
                return true;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19142a.f19164h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
