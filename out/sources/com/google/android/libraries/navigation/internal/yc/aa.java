package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
class aa extends y implements List {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ ae f39718f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa(ae aeVar, Object obj, List list, y yVar) {
        super(aeVar, obj, list, yVar);
        this.f39718f = aeVar;
    }

    @Override // java.util.List
    public final void add(int i7, Object obj) {
        b();
        boolean zIsEmpty = this.f40237b.isEmpty();
        d().add(i7, obj);
        this.f39718f.f39723b++;
        if (zIsEmpty) {
            a();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i7, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = d().addAll(i7, collection);
        if (!zAddAll) {
            return zAddAll;
        }
        int size2 = this.f40237b.size();
        this.f39718f.f39723b += size2 - size;
        if (size != 0) {
            return zAddAll;
        }
        a();
        return true;
    }

    final List d() {
        return (List) this.f40237b;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        b();
        return d().get(i7);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        b();
        return d().indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        b();
        return d().lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        b();
        return new z(this);
    }

    @Override // java.util.List
    public final Object remove(int i7) {
        b();
        Object objRemove = d().remove(i7);
        this.f39718f.f39723b--;
        c();
        return objRemove;
    }

    @Override // java.util.List
    public final Object set(int i7, Object obj) {
        b();
        return d().set(i7, obj);
    }

    @Override // java.util.List
    public final List subList(int i7, int i8) {
        b();
        List listSubList = d().subList(i7, i8);
        y yVar = this.f40238c;
        if (yVar == null) {
            yVar = this;
        }
        return this.f39718f.n(this.f40236a, listSubList, yVar);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i7) {
        b();
        return new z(this, i7);
    }
}
