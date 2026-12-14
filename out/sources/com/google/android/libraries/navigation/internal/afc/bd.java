package com.google.android.libraries.navigation.internal.afc;

import java.util.Map;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class bd extends u implements hd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bi f19639a;

    public bd(bi biVar) {
        this.f19639a = biVar;
    }

    public final gi a() {
        return new ay(this.f19639a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: b */
    public final gi listIterator() {
        return new aw(this.f19639a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new ax(this.f19639a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19639a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Object obj2;
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getValue() != null && (entry.getValue() instanceof Float)) {
            Object key = entry.getKey();
            float fFloatValue = ((Float) entry.getValue()).floatValue();
            if (key == null) {
                bi biVar = this.f19639a;
                return biVar.f19657d && Float.floatToIntBits(biVar.f19655b[biVar.f19658e]) == Float.floatToIntBits(fFloatValue);
            }
            Object[] objArr = this.f19639a.f19654a;
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(key.hashCode()) & this.f19639a.f19656c;
            Object obj3 = objArr[iE];
            if (obj3 == null) {
                return false;
            }
            if (key.equals(obj3)) {
                return Float.floatToIntBits(this.f19639a.f19655b[iE]) == Float.floatToIntBits(fFloatValue);
            }
            do {
                iE = (iE + 1) & this.f19639a.f19656c;
                obj2 = objArr[iE];
                if (obj2 == null) {
                    return false;
                }
            } while (!key.equals(obj2));
            if (Float.floatToIntBits(this.f19639a.f19655b[iE]) == Float.floatToIntBits(fFloatValue)) {
                return true;
            }
        }
        return false;
    }

    public final void d(Consumer consumer) {
        bi biVar = this.f19639a;
        bc bcVar = new bc(biVar);
        if (biVar.f19657d) {
            bcVar.f19637a = biVar.f19658e;
            consumer.accept(bcVar);
        }
        int i7 = this.f19639a.f19658e;
        while (i7 != 0) {
            i7--;
            if (this.f19639a.f19654a[i7] != null) {
                bcVar.f19637a = i7;
                consumer.accept(bcVar);
            }
        }
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        bi biVar = this.f19639a;
        if (biVar.f19657d) {
            consumer.accept(new bc(biVar, biVar.f19658e));
        }
        int i7 = this.f19639a.f19658e;
        while (i7 != 0) {
            i7--;
            bi biVar2 = this.f19639a;
            if (biVar2.f19654a[i7] != null) {
                consumer.accept(new bc(biVar2, i7));
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getValue() == null || !(entry.getValue() instanceof Float)) {
            return false;
        }
        Object key = entry.getKey();
        float fFloatValue = ((Float) entry.getValue()).floatValue();
        if (key == null) {
            bi biVar = this.f19639a;
            if (!biVar.f19657d || Float.floatToIntBits(biVar.f19655b[biVar.f19658e]) != Float.floatToIntBits(fFloatValue)) {
                return false;
            }
            biVar.r();
            return true;
        }
        Object[] objArr = this.f19639a.f19654a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(key.hashCode()) & this.f19639a.f19656c;
        Object obj2 = objArr[iE];
        if (obj2 == null) {
            return false;
        }
        if (obj2.equals(key)) {
            bi biVar2 = this.f19639a;
            if (Float.floatToIntBits(biVar2.f19655b[iE]) != Float.floatToIntBits(fFloatValue)) {
                return false;
            }
            biVar2.q(iE);
            return true;
        }
        while (true) {
            iE = (iE + 1) & this.f19639a.f19656c;
            Object obj3 = objArr[iE];
            if (obj3 == null) {
                return false;
            }
            if (obj3.equals(key)) {
                bi biVar3 = this.f19639a;
                if (Float.floatToIntBits(biVar3.f19655b[iE]) == Float.floatToIntBits(fFloatValue)) {
                    biVar3.q(iE);
                    return true;
                }
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19639a.f19661h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
