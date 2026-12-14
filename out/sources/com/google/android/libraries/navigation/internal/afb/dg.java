package com.google.android.libraries.navigation.internal.afb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class dg extends j implements Serializable, Cloneable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient long[] f19412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient Object[] f19413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f19414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient dz f19415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient he f19416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient com.google.android.libraries.navigation.internal.afc.gf f19417f;

    public dg() {
        this.f19412a = fz.f19550a;
        this.f19413b = com.google.android.libraries.navigation.internal.afc.gd.f19890a;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i7 = this.f19414c;
        this.f19412a = new long[i7];
        this.f19413b = new Object[i7];
        for (int i8 = 0; i8 < this.f19414c; i8++) {
            this.f19412a[i8] = objectInputStream.readLong();
            this.f19413b[i8] = objectInputStream.readObject();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        int i7 = this.f19414c;
        for (int i8 = 0; i8 < i7; i8++) {
            objectOutputStream.writeLong(this.f19412a[i8]);
            objectOutputStream.writeObject(this.f19413b[i8]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afb.h, com.google.android.libraries.navigation.internal.afb.di
    public final Object a(long j7, Object obj) {
        int iH = h(j7);
        if (iH != -1) {
            Object[] objArr = this.f19413b;
            Object obj2 = objArr[iH];
            objArr[iH] = obj;
            return obj2;
        }
        int i7 = this.f19414c;
        if (i7 == this.f19412a.length) {
            long[] jArr = new long[i7 == 0 ? 2 : i7 + i7];
            Object[] objArr2 = new Object[i7 != 0 ? i7 + i7 : 2];
            while (true) {
                int i8 = i7 - 1;
                if (i7 == 0) {
                    break;
                }
                jArr[i8] = this.f19412a[i8];
                objArr2[i8] = this.f19413b[i8];
                i7 = i8;
            }
            this.f19412a = jArr;
            this.f19413b = objArr2;
        }
        long[] jArr2 = this.f19412a;
        int i9 = this.f19414c;
        jArr2[i9] = j7;
        this.f19413b[i9] = obj;
        this.f19414c = i9 + 1;
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.di
    public final Object aN(long j7) {
        long[] jArr = this.f19412a;
        int i7 = this.f19414c;
        while (i7 != 0) {
            i7--;
            if (jArr[i7] == j7) {
                return this.f19413b[i7];
            }
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.h, com.google.android.libraries.navigation.internal.afb.di
    public final Object b(long j7) {
        int iH = h(j7);
        if (iH == -1) {
            return null;
        }
        Object obj = this.f19413b[iH];
        int i7 = (this.f19414c - iH) - 1;
        long[] jArr = this.f19412a;
        int i8 = iH + 1;
        System.arraycopy(jArr, i8, jArr, iH, i7);
        Object[] objArr = this.f19413b;
        System.arraycopy(objArr, i8, objArr, iH, i7);
        int i9 = this.f19414c - 1;
        this.f19414c = i9;
        this.f19413b[i9] = null;
        return obj;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.j, com.google.android.libraries.navigation.internal.afb.h, com.google.android.libraries.navigation.internal.afb.di
    public final boolean c(long j7) {
        return h(j7) != -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.j, com.google.android.libraries.navigation.internal.afb.ea, java.util.Map
    public final void clear() {
        int i7 = this.f19414c;
        while (i7 != 0) {
            i7--;
            this.f19413b[i7] = null;
        }
        this.f19414c = 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.j, java.util.Map
    public final boolean containsValue(Object obj) {
        int i7 = this.f19414c;
        while (i7 != 0) {
            i7--;
            if (Objects.equals(this.f19413b[i7], obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.j, com.google.android.libraries.navigation.internal.afb.ea
    /* JADX INFO: renamed from: d */
    public final he keySet() {
        if (this.f19416e == null) {
            this.f19416e = new dc(this);
        }
        return this.f19416e;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.j, com.google.android.libraries.navigation.internal.afb.ea
    /* JADX INFO: renamed from: e */
    public final com.google.android.libraries.navigation.internal.afc.gf values() {
        if (this.f19417f == null) {
            this.f19417f = new df(this);
        }
        return this.f19417f;
    }

    public final int h(long j7) {
        long[] jArr = this.f19412a;
        int i7 = this.f19414c;
        while (i7 != 0) {
            i7--;
            if (jArr[i7] == j7) {
                return i7;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final dg clone() {
        try {
            dg dgVar = (dg) super.clone();
            dgVar.f19412a = (long[]) this.f19412a.clone();
            dgVar.f19413b = (Object[]) this.f19413b.clone();
            dgVar.f19415d = null;
            dgVar.f19416e = null;
            dgVar.f19417f = null;
            return dgVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afb.j, java.util.Map
    public final boolean isEmpty() {
        return this.f19414c == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ea
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final dz t() {
        if (this.f19415d == null) {
            this.f19415d = new cz(this);
        }
        return this.f19415d;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.j, java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.h, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return this.f19414c;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.j, java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    public dg(ea eaVar) {
        dg dgVar = (dg) eaVar;
        int i7 = dgVar.f19414c;
        this.f19412a = new long[i7];
        this.f19413b = new Object[i7];
        cw cwVar = new cw((cz) dgVar.t());
        int i8 = 0;
        while (cwVar.hasNext()) {
            dy dyVar = (dy) cwVar.next();
            this.f19412a[i8] = dyVar.a();
            this.f19413b[i8] = dyVar.getValue();
            i8++;
        }
        this.f19414c = i8;
    }
}
