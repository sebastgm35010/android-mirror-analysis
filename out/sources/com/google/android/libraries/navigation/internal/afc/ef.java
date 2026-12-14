package com.google.android.libraries.navigation.internal.afc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class ef extends k implements Serializable, Cloneable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient Object[] f19790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient Object[] f19791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f19792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient ex f19793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient hd f19794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient gf f19795f;

    public ef() {
        Object[] objArr = gd.f19890a;
        this.f19790a = objArr;
        this.f19791b = objArr;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i7 = this.f19792c;
        this.f19790a = new Object[i7];
        this.f19791b = new Object[i7];
        for (int i8 = 0; i8 < this.f19792c; i8++) {
            this.f19790a[i8] = objectInputStream.readObject();
            this.f19791b[i8] = objectInputStream.readObject();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        int i7 = this.f19792c;
        for (int i8 = 0; i8 < i7; i8++) {
            objectOutputStream.writeObject(this.f19790a[i8]);
            objectOutputStream.writeObject(this.f19791b[i8]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k
    /* JADX INFO: renamed from: a */
    public final gf values() {
        if (this.f19795f == null) {
            this.f19795f = new ee(this);
        }
        return this.f19795f;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k
    /* JADX INFO: renamed from: c */
    public final hd keySet() {
        if (this.f19794e == null) {
            this.f19794e = new eb(this);
        }
        return this.f19794e;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, com.google.android.libraries.navigation.internal.afc.ey, java.util.Map
    public final void clear() {
        int i7 = this.f19792c;
        while (i7 != 0) {
            i7--;
            this.f19790a[i7] = null;
            this.f19791b[i7] = null;
        }
        this.f19792c = 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, com.google.android.libraries.navigation.internal.afc.i, com.google.android.libraries.navigation.internal.aew.d
    public final boolean containsKey(Object obj) {
        return e(obj) != -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final boolean containsValue(Object obj) {
        int i7 = this.f19792c;
        while (i7 != 0) {
            i7--;
            if (Objects.equals(this.f19791b[i7], obj)) {
                return true;
            }
        }
        return false;
    }

    public final int e(Object obj) {
        Object[] objArr = this.f19790a;
        int i7 = this.f19792c;
        while (i7 != 0) {
            i7--;
            if (Objects.equals(objArr[i7], obj)) {
                return i7;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final ef clone() {
        try {
            ef efVar = (ef) super.clone();
            efVar.f19790a = (Object[]) this.f19790a.clone();
            efVar.f19791b = (Object[]) this.f19791b.clone();
            efVar.f19793d = null;
            efVar.f19794e = null;
            efVar.f19795f = null;
            return efVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ey
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final ex i() {
        if (this.f19793d == null) {
            this.f19793d = new dy(this);
        }
        return this.f19793d;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.eh, com.google.android.libraries.navigation.internal.aew.d
    public final Object get(Object obj) {
        Object[] objArr = this.f19790a;
        int i7 = this.f19792c;
        while (i7 != 0) {
            i7--;
            if (Objects.equals(objArr[i7], obj)) {
                return this.f19791b[i7];
            }
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final boolean isEmpty() {
        return this.f19792c == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, com.google.android.libraries.navigation.internal.afc.ey, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE != -1) {
            Object[] objArr = this.f19791b;
            Object obj3 = objArr[iE];
            objArr[iE] = obj2;
            return obj3;
        }
        int i7 = this.f19792c;
        if (i7 == this.f19790a.length) {
            Object[] objArr2 = new Object[i7 == 0 ? 2 : i7 + i7];
            Object[] objArr3 = new Object[i7 != 0 ? i7 + i7 : 2];
            while (true) {
                int i8 = i7 - 1;
                if (i7 == 0) {
                    break;
                }
                objArr2[i8] = this.f19790a[i8];
                objArr3[i8] = this.f19791b[i8];
                i7 = i8;
            }
            this.f19790a = objArr2;
            this.f19791b = objArr3;
        }
        Object[] objArr4 = this.f19790a;
        int i9 = this.f19792c;
        objArr4[i9] = obj;
        this.f19791b[i9] = obj2;
        this.f19792c = i9 + 1;
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, com.google.android.libraries.navigation.internal.afc.ey, java.util.Map
    public final Object remove(Object obj) {
        int iE = e(obj);
        if (iE == -1) {
            return null;
        }
        Object obj2 = this.f19791b[iE];
        int i7 = (this.f19792c - iE) - 1;
        Object[] objArr = this.f19790a;
        int i8 = iE + 1;
        System.arraycopy(objArr, i8, objArr, iE, i7);
        Object[] objArr2 = this.f19791b;
        System.arraycopy(objArr2, i8, objArr2, iE, i7);
        int i9 = this.f19792c - 1;
        this.f19792c = i9;
        this.f19790a[i9] = null;
        this.f19791b[i9] = null;
        return obj2;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.i, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return this.f19792c;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return values();
    }
}
