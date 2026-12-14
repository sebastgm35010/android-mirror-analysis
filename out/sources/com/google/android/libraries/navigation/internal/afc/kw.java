package com.google.android.libraries.navigation.internal.afc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public final class kw extends ak implements Serializable, Cloneable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient Object[] f20097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20098b;

    public kw() {
        this.f20097a = gd.f19890a;
    }

    private final int d(Object obj) {
        int i7 = this.f20098b;
        while (i7 != 0) {
            i7--;
            if (this.f20097a[i7] == obj) {
                return i7;
            }
        }
        return -1;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f20097a = new Object[this.f20098b];
        for (int i7 = 0; i7 < this.f20098b; i7++) {
            this.f20097a[i7] = objectInputStream.readObject();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        for (int i7 = 0; i7 < this.f20098b; i7++) {
            objectOutputStream.writeObject(this.f20097a[i7]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ak, com.google.android.libraries.navigation.internal.afc.ad, com.google.android.libraries.navigation.internal.afc.kx
    /* JADX INFO: renamed from: a */
    public final gi iterator() {
        return new ku(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        if (d(obj) != -1) {
            return false;
        }
        int i7 = this.f20098b;
        if (i7 == this.f20097a.length) {
            Object[] objArr = new Object[i7 == 0 ? 2 : i7 + i7];
            while (true) {
                int i8 = i7 - 1;
                if (i7 == 0) {
                    break;
                }
                objArr[i8] = this.f20097a[i8];
                i7 = i8;
            }
            this.f20097a = objArr;
        }
        Object[] objArr2 = this.f20097a;
        int i9 = this.f20098b;
        this.f20098b = i9 + 1;
        objArr2[i9] = obj;
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ak, com.google.android.libraries.navigation.internal.afc.ad, com.google.android.libraries.navigation.internal.afc.kx
    /* JADX INFO: renamed from: b */
    public final hj spliterator() {
        return new kv(this);
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final kw clone() {
        try {
            kw kwVar = (kw) super.clone();
            kwVar.f20097a = (Object[]) this.f20097a.clone();
            return kwVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        Arrays.fill(this.f20097a, 0, this.f20098b, (Object) null);
        this.f20098b = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return d(obj) != -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f20098b == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ak, com.google.android.libraries.navigation.internal.afc.ad, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new ku(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iD = d(obj);
        if (iD == -1) {
            return false;
        }
        int i7 = (this.f20098b - iD) - 1;
        for (int i8 = 0; i8 < i7; i8++) {
            Object[] objArr = this.f20097a;
            int i9 = iD + i8;
            objArr[i9] = objArr[i9 + 1];
        }
        int i10 = this.f20098b - 1;
        this.f20098b = i10;
        this.f20097a[i10] = null;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f20098b;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ak, com.google.android.libraries.navigation.internal.afc.ad, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return new kv(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        int i7 = this.f20098b;
        return i7 == 0 ? gd.f19890a : Arrays.copyOf(this.f20097a, i7, Object[].class);
    }

    public kw(Object[] objArr) {
        this.f20097a = objArr;
        this.f20098b = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        if (objArr == null) {
            objArr = new Object[this.f20098b];
        } else {
            if (objArr.length < this.f20098b) {
                objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f20098b);
            }
        }
        System.arraycopy(this.f20097a, 0, objArr, 0, this.f20098b);
        int length = objArr.length;
        int i7 = this.f20098b;
        if (length > i7) {
            objArr[i7] = null;
        }
        return objArr;
    }
}
