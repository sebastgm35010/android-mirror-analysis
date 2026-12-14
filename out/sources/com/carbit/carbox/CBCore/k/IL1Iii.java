package com.carbit.carbox.CBCore.k;

import androidx.annotation.NonNull;
import java.util.AbstractSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class IL1Iii<T> extends AbstractSet<T> {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public C0034IL1Iii<T> f453O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final T[] f454Ooo;

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.k.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static final class C0034IL1Iii<T> implements Iterator<T> {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final T[] f455O8oO888;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public int f456Ooo;

        public C0034IL1Iii(T[] tArr) {
            this.f455O8oO888 = tArr;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f456Ooo != this.f455O8oO888.length;
        }

        @Override // java.util.Iterator
        public T next() {
            T[] tArr = this.f455O8oO888;
            int i7 = this.f456Ooo;
            this.f456Ooo = i7 + 1;
            return tArr[i7];
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public IL1Iii(T[] tArr) {
        this.f454Ooo = tArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    @NonNull
    public Iterator<T> iterator() {
        C0034IL1Iii<T> c0034IL1Iii = this.f453O8oO888;
        if (c0034IL1Iii != null) {
            c0034IL1Iii.f456Ooo = 0;
            return c0034IL1Iii;
        }
        C0034IL1Iii<T> c0034IL1Iii2 = new C0034IL1Iii<>(this.f454Ooo);
        this.f453O8oO888 = c0034IL1Iii2;
        return c0034IL1Iii2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f454Ooo.length;
    }
}
