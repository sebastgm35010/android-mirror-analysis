package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.gi;
import com.google.android.libraries.navigation.internal.afc.hd;
import com.google.android.libraries.navigation.internal.afc.hj;
import java.util.Map;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class al extends com.google.android.libraries.navigation.internal.afc.u implements hd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ aq f19032a;

    public al(aq aqVar) {
        this.f19032a = aqVar;
    }

    public final gi a() {
        return new ag(this.f19032a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: b */
    public final gi listIterator() {
        return new ae(this.f19032a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new af(this.f19032a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19032a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        aq aqVar;
        int i7;
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getKey() != null && (entry.getKey() instanceof Integer) && entry.getValue() != null && (entry.getValue() instanceof Integer)) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if (iIntValue == 0) {
                aq aqVar2 = this.f19032a;
                return aqVar2.f19050d && aqVar2.f19048b[aqVar2.f19051e] == iIntValue2;
            }
            aq aqVar3 = this.f19032a;
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(iIntValue);
            int[] iArr = aqVar3.f19047a;
            int i8 = iE & aqVar3.f19049c;
            int i9 = iArr[i8];
            if (i9 == 0) {
                return false;
            }
            if (iIntValue == i9) {
                return aqVar3.f19048b[i8] == iIntValue2;
            }
            do {
                aqVar = this.f19032a;
                i8 = (i8 + 1) & aqVar.f19049c;
                i7 = iArr[i8];
                if (i7 == 0) {
                    return false;
                }
            } while (iIntValue != i7);
            if (aqVar.f19048b[i8] == iIntValue2) {
                return true;
            }
        }
        return false;
    }

    public final void d(Consumer consumer) {
        aq aqVar = this.f19032a;
        ak akVar = new ak(aqVar);
        if (aqVar.f19050d) {
            akVar.f19030a = aqVar.f19051e;
            consumer.accept(akVar);
        }
        int i7 = this.f19032a.f19051e;
        while (i7 != 0) {
            i7--;
            if (this.f19032a.f19047a[i7] != 0) {
                akVar.f19030a = i7;
                consumer.accept(akVar);
            }
        }
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        aq aqVar = this.f19032a;
        if (aqVar.f19050d) {
            consumer.accept(new ak(aqVar, aqVar.f19051e));
        }
        int i7 = this.f19032a.f19051e;
        while (i7 != 0) {
            i7--;
            aq aqVar2 = this.f19032a;
            if (aqVar2.f19047a[i7] != 0) {
                consumer.accept(new ak(aqVar2, i7));
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getKey() == null || !(entry.getKey() instanceof Integer) || entry.getValue() == null || !(entry.getValue() instanceof Integer)) {
            return false;
        }
        int iIntValue = ((Integer) entry.getKey()).intValue();
        int iIntValue2 = ((Integer) entry.getValue()).intValue();
        if (iIntValue == 0) {
            aq aqVar = this.f19032a;
            if (!aqVar.f19050d || aqVar.f19048b[aqVar.f19051e] != iIntValue2) {
                return false;
            }
            aqVar.w();
            return true;
        }
        aq aqVar2 = this.f19032a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(iIntValue);
        int[] iArr = aqVar2.f19047a;
        int i7 = iE & aqVar2.f19049c;
        int i8 = iArr[i7];
        if (i8 == 0) {
            return false;
        }
        if (i8 == iIntValue) {
            if (aqVar2.f19048b[i7] != iIntValue2) {
                return false;
            }
            aqVar2.v(i7);
            return true;
        }
        while (true) {
            aq aqVar3 = this.f19032a;
            i7 = (i7 + 1) & aqVar3.f19049c;
            int i9 = iArr[i7];
            if (i9 == 0) {
                return false;
            }
            if (i9 == iIntValue && aqVar3.f19048b[i7] == iIntValue2) {
                aqVar3.v(i7);
                return true;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19032a.f19054h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
