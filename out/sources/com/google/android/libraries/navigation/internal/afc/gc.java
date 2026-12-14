package com.google.android.libraries.navigation.internal.afc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public final class gc extends u implements Serializable, Cloneable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient Object[] f19888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f19889b;

    public gc() {
        this.f19888a = gd.f19890a;
    }

    private final int d(Object obj) {
        int i7 = this.f19889b;
        while (i7 != 0) {
            i7--;
            if (Objects.equals(this.f19888a[i7], obj)) {
                return i7;
            }
        }
        return -1;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f19888a = new Object[this.f19889b];
        for (int i7 = 0; i7 < this.f19889b; i7++) {
            this.f19888a[i7] = objectInputStream.readObject();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        for (int i7 = 0; i7 < this.f19889b; i7++) {
            objectOutputStream.writeObject(this.f19888a[i7]);
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final gc clone() {
        try {
            gc gcVar = (gc) super.clone();
            gcVar.f19888a = (Object[]) this.f19888a.clone();
            return gcVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        if (d(obj) != -1) {
            return false;
        }
        int i7 = this.f19889b;
        if (i7 == this.f19888a.length) {
            Object[] objArr = new Object[i7 == 0 ? 2 : i7 + i7];
            while (true) {
                int i8 = i7 - 1;
                if (i7 == 0) {
                    break;
                }
                objArr[i8] = this.f19888a[i8];
                i7 = i8;
            }
            this.f19888a = objArr;
        }
        Object[] objArr2 = this.f19888a;
        int i9 = this.f19889b;
        this.f19889b = i9 + 1;
        objArr2[i9] = obj;
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: b */
    public final gi iterator() {
        return new ga(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new gb(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        Arrays.fill(this.f19888a, 0, this.f19889b, (Object) null);
        this.f19889b = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return d(obj) != -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f19889b == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new ga(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iD = d(obj);
        if (iD == -1) {
            return false;
        }
        int i7 = (this.f19889b - iD) - 1;
        for (int i8 = 0; i8 < i7; i8++) {
            Object[] objArr = this.f19888a;
            int i9 = iD + i8;
            objArr[i9] = objArr[i9 + 1];
        }
        int i10 = this.f19889b - 1;
        this.f19889b = i10;
        this.f19888a[i10] = null;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19889b;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Spliterator spliterator() {
        return new gb(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        int i7 = this.f19889b;
        return i7 == 0 ? gd.f19890a : Arrays.copyOf(this.f19888a, i7, Object[].class);
    }

    public gc(Object[] objArr) {
        this.f19888a = objArr;
        this.f19889b = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        if (objArr == null) {
            objArr = new Object[this.f19889b];
        } else {
            if (objArr.length < this.f19889b) {
                objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f19889b);
            }
        }
        System.arraycopy(this.f19888a, 0, objArr, 0, this.f19889b);
        int length = objArr.length;
        int i7 = this.f19889b;
        if (length > i7) {
            objArr[i7] = null;
        }
        return objArr;
    }
}
