package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class de extends db implements List {
    protected de() {
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db
    protected /* bridge */ /* synthetic */ Collection a() {
        throw null;
    }

    @Override // java.util.List
    public void add(int i7, Object obj) {
        b().add(i7, obj);
    }

    @Override // java.util.List
    public boolean addAll(int i7, Collection collection) {
        return b().addAll(i7, collection);
    }

    protected abstract List b();

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        return obj == this || b().equals(obj);
    }

    @Override // java.util.List
    public final Object get(int i7) {
        return b().get(i7);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        return b().hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return b().indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return b().lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return b().listIterator();
    }

    @Override // java.util.List
    public final Object remove(int i7) {
        return b().remove(i7);
    }

    @Override // java.util.List
    public Object set(int i7, Object obj) {
        return b().set(i7, obj);
    }

    @Override // java.util.List
    public List subList(int i7, int i8) {
        return b().subList(i7, i8);
    }

    @Override // java.util.List
    public ListIterator listIterator(int i7) {
        return b().listIterator(i7);
    }
}
