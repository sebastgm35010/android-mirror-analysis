package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.gi;
import com.google.android.libraries.navigation.internal.afc.hj;
import java.util.Map;
import java.util.Objects;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class bu extends com.google.android.libraries.navigation.internal.afc.u implements bi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bz f19102a;

    public bu(bz bzVar) {
        this.f19102a = bzVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: b */
    public final gi listIterator() {
        return new bn(this.f19102a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new bo(this.f19102a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19102a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        bz bzVar;
        int i7;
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
            bz bzVar2 = this.f19102a;
            return bzVar2.f19120d && Objects.equals(bzVar2.f19118b[bzVar2.f19121e], value);
        }
        bz bzVar3 = this.f19102a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(iIntValue);
        int[] iArr = bzVar3.f19117a;
        int i8 = iE & bzVar3.f19119c;
        int i9 = iArr[i8];
        if (i9 == 0) {
            return false;
        }
        if (iIntValue == i9) {
            return Objects.equals(bzVar3.f19118b[i8], value);
        }
        do {
            bzVar = this.f19102a;
            i8 = (i8 + 1) & bzVar.f19119c;
            i7 = iArr[i8];
            if (i7 == 0) {
                return false;
            }
        } while (iIntValue != i7);
        return Objects.equals(bzVar.f19118b[i8], value);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bi
    public final gi d() {
        return new bp(this.f19102a);
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        bz bzVar = this.f19102a;
        if (bzVar.f19120d) {
            consumer.accept(new bt(bzVar, bzVar.f19121e));
        }
        int i7 = this.f19102a.f19121e;
        while (i7 != 0) {
            i7--;
            bz bzVar2 = this.f19102a;
            if (bzVar2.f19117a[i7] != 0) {
                consumer.accept(new bt(bzVar2, i7));
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bi
    public final void h(Consumer consumer) {
        bz bzVar = this.f19102a;
        bt btVar = new bt(bzVar);
        if (bzVar.f19120d) {
            btVar.f19100a = bzVar.f19121e;
            consumer.accept(btVar);
        }
        int i7 = this.f19102a.f19121e;
        while (i7 != 0) {
            i7--;
            if (this.f19102a.f19117a[i7] != 0) {
                btVar.f19100a = i7;
                consumer.accept(btVar);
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
            bz bzVar = this.f19102a;
            if (!bzVar.f19120d || !Objects.equals(bzVar.f19118b[bzVar.f19121e], value)) {
                return false;
            }
            this.f19102a.m();
            return true;
        }
        bz bzVar2 = this.f19102a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(iIntValue);
        int[] iArr = bzVar2.f19117a;
        int i7 = iE & bzVar2.f19119c;
        int i8 = iArr[i7];
        if (i8 == 0) {
            return false;
        }
        if (i8 == iIntValue) {
            if (!Objects.equals(bzVar2.f19118b[i7], value)) {
                return false;
            }
            this.f19102a.k(i7);
            return true;
        }
        while (true) {
            bz bzVar3 = this.f19102a;
            i7 = (i7 + 1) & bzVar3.f19119c;
            int i9 = iArr[i7];
            if (i9 == 0) {
                return false;
            }
            if (i9 == iIntValue && Objects.equals(bzVar3.f19118b[i7], value)) {
                this.f19102a.k(i7);
                return true;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19102a.f19124h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
