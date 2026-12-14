package com.google.android.libraries.navigation.internal.afc;

import java.util.Map;
import java.util.Objects;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final class ji extends u implements hd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ jn f20012a;

    public ji(jn jnVar) {
        this.f20012a = jnVar;
    }

    public final gi a() {
        return new jd(this.f20012a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: b */
    public final gi listIterator() {
        return new jb(this.f20012a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new jc(this.f20012a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f20012a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        jn jnVar;
        Object obj2;
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        if (key == null) {
            jn jnVar2 = this.f20012a;
            return jnVar2.f20030d && Objects.equals(jnVar2.f20028b[jnVar2.f20031e], value);
        }
        jn jnVar3 = this.f20012a;
        Object[] objArr = jnVar3.f20027a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(key)) & jnVar3.f20029c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return false;
        }
        if (key == obj3) {
            return Objects.equals(jnVar3.f20028b[iE], value);
        }
        do {
            jnVar = this.f20012a;
            iE = (iE + 1) & jnVar.f20029c;
            obj2 = objArr[iE];
            if (obj2 == null) {
                return false;
            }
        } while (key != obj2);
        return Objects.equals(jnVar.f20028b[iE], value);
    }

    public final void d(Consumer consumer) {
        jn jnVar = this.f20012a;
        jh jhVar = new jh(jnVar);
        if (jnVar.f20030d) {
            jhVar.f20010a = jnVar.f20031e;
            consumer.accept(jhVar);
        }
        int i7 = this.f20012a.f20031e;
        while (i7 != 0) {
            i7--;
            if (this.f20012a.f20027a[i7] != null) {
                jhVar.f20010a = i7;
                consumer.accept(jhVar);
            }
        }
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        jn jnVar = this.f20012a;
        if (jnVar.f20030d) {
            consumer.accept(new jh(jnVar, jnVar.f20031e));
        }
        int i7 = this.f20012a.f20031e;
        while (i7 != 0) {
            i7--;
            jn jnVar2 = this.f20012a;
            if (jnVar2.f20027a[i7] != null) {
                consumer.accept(new jh(jnVar2, i7));
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        if (key == null) {
            jn jnVar = this.f20012a;
            if (!jnVar.f20030d || !Objects.equals(jnVar.f20028b[jnVar.f20031e], value)) {
                return false;
            }
            this.f20012a.h();
            return true;
        }
        jn jnVar2 = this.f20012a;
        Object[] objArr = jnVar2.f20027a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(key)) & jnVar2.f20029c;
        Object obj2 = objArr[iE];
        if (obj2 == null) {
            return false;
        }
        if (obj2 == key) {
            if (!Objects.equals(jnVar2.f20028b[iE], value)) {
                return false;
            }
            this.f20012a.g(iE);
            return true;
        }
        while (true) {
            jn jnVar3 = this.f20012a;
            iE = (iE + 1) & jnVar3.f20029c;
            Object obj3 = objArr[iE];
            if (obj3 == null) {
                return false;
            }
            if (obj3 == key && Objects.equals(jnVar3.f20028b[iE], value)) {
                this.f20012a.g(iE);
                return true;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f20012a.f20034h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
