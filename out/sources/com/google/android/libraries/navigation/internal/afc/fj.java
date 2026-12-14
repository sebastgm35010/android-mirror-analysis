package com.google.android.libraries.navigation.internal.afc;

import java.util.Map;
import java.util.Objects;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class fj extends u implements ex {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fo f19841a;

    public fj(fo foVar) {
        this.f19841a = foVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ex
    public final gi aT() {
        return new fe(this.f19841a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: b */
    public final gi listIterator() {
        return new fc(this.f19841a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new fd(this.f19841a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19841a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Object obj2;
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        if (key == null) {
            fo foVar = this.f19841a;
            return foVar.f19859d && Objects.equals(foVar.f19857b[foVar.f19860e], value);
        }
        Object[] objArr = this.f19841a.f19856a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(key.hashCode()) & this.f19841a.f19858c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return false;
        }
        if (key.equals(obj3)) {
            return Objects.equals(this.f19841a.f19857b[iE], value);
        }
        do {
            iE = (iE + 1) & this.f19841a.f19858c;
            obj2 = objArr[iE];
            if (obj2 == null) {
                return false;
            }
        } while (!key.equals(obj2));
        return Objects.equals(this.f19841a.f19857b[iE], value);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ex
    public final void d(Consumer consumer) {
        fo foVar = this.f19841a;
        fi fiVar = new fi(foVar);
        if (foVar.f19859d) {
            fiVar.f19839a = foVar.f19860e;
            consumer.accept(fiVar);
        }
        int i7 = this.f19841a.f19860e;
        while (i7 != 0) {
            i7--;
            if (this.f19841a.f19856a[i7] != null) {
                fiVar.f19839a = i7;
                consumer.accept(fiVar);
            }
        }
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        fo foVar = this.f19841a;
        if (foVar.f19859d) {
            consumer.accept(new fi(foVar, foVar.f19860e));
        }
        int i7 = this.f19841a.f19860e;
        while (i7 != 0) {
            i7--;
            fo foVar2 = this.f19841a;
            if (foVar2.f19856a[i7] != null) {
                consumer.accept(new fi(foVar2, i7));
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
            fo foVar = this.f19841a;
            if (!foVar.f19859d || !Objects.equals(foVar.f19857b[foVar.f19860e], value)) {
                return false;
            }
            this.f19841a.h();
            return true;
        }
        Object[] objArr = this.f19841a.f19856a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(key.hashCode()) & this.f19841a.f19858c;
        Object obj2 = objArr[iE];
        if (obj2 == null) {
            return false;
        }
        if (obj2.equals(key)) {
            if (!Objects.equals(this.f19841a.f19857b[iE], value)) {
                return false;
            }
            this.f19841a.g(iE);
            return true;
        }
        while (true) {
            iE = (iE + 1) & this.f19841a.f19858c;
            Object obj3 = objArr[iE];
            if (obj3 == null) {
                return false;
            }
            if (obj3.equals(key) && Objects.equals(this.f19841a.f19857b[iE], value)) {
                this.f19841a.g(iE);
                return true;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19841a.f19863h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
