package com.google.android.libraries.navigation.internal.afc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class cu extends h implements Serializable, Cloneable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient Object[] f19726b = gd.f19890a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient long[] f19727c = com.google.android.libraries.navigation.internal.afb.fz.f19550a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f19728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient dd f19729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient hd f19730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected transient com.google.android.libraries.navigation.internal.afb.gf f19731g;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i7 = this.f19728d;
        this.f19726b = new Object[i7];
        this.f19727c = new long[i7];
        for (int i8 = 0; i8 < this.f19728d; i8++) {
            this.f19726b[i8] = objectInputStream.readObject();
            this.f19727c[i8] = objectInputStream.readLong();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        int i7 = this.f19728d;
        for (int i8 = 0; i8 < i7; i8++) {
            objectOutputStream.writeObject(this.f19726b[i8]);
            objectOutputStream.writeLong(this.f19727c[i8]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.f, com.google.android.libraries.navigation.internal.afc.cw
    public final long b(Object obj, long j7) {
        int iP = p(obj);
        if (iP != -1) {
            long[] jArr = this.f19727c;
            long j8 = jArr[iP];
            jArr[iP] = j7;
            return j8;
        }
        int i7 = this.f19728d;
        if (i7 == this.f19726b.length) {
            Object[] objArr = new Object[i7 == 0 ? 2 : i7 + i7];
            long[] jArr2 = new long[i7 != 0 ? i7 + i7 : 2];
            while (true) {
                int i8 = i7 - 1;
                if (i7 == 0) {
                    break;
                }
                objArr[i8] = this.f19726b[i8];
                jArr2[i8] = this.f19727c[i8];
                i7 = i8;
            }
            this.f19726b = objArr;
            this.f19727c = jArr2;
        }
        Object[] objArr2 = this.f19726b;
        int i9 = this.f19728d;
        objArr2[i9] = obj;
        this.f19727c[i9] = j7;
        this.f19728d = i9 + 1;
        return this.f19828a;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.f, com.google.android.libraries.navigation.internal.afc.cw
    public final long c(Object obj) {
        int iP = p(obj);
        if (iP == -1) {
            return this.f19828a;
        }
        long j7 = this.f19727c[iP];
        int i7 = (this.f19728d - iP) - 1;
        Object[] objArr = this.f19726b;
        int i8 = iP + 1;
        System.arraycopy(objArr, i8, objArr, iP, i7);
        long[] jArr = this.f19727c;
        System.arraycopy(jArr, i8, jArr, iP, i7);
        int i9 = this.f19728d - 1;
        this.f19728d = i9;
        this.f19726b[i9] = null;
        return j7;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.h, java.util.Map
    public final void clear() {
        int i7 = this.f19728d;
        while (i7 != 0) {
            i7--;
            this.f19726b[i7] = null;
        }
        this.f19728d = 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.h, com.google.android.libraries.navigation.internal.afc.f, com.google.android.libraries.navigation.internal.aew.d
    public final boolean containsKey(Object obj) {
        return p(obj) != -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.h
    /* JADX INFO: renamed from: e */
    public final com.google.android.libraries.navigation.internal.afb.gf values() {
        if (this.f19731g == null) {
            this.f19731g = new ct(this);
        }
        return this.f19731g;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.h
    /* JADX INFO: renamed from: g */
    public final hd keySet() {
        if (this.f19730f == null) {
            this.f19730f = new cq(this);
        }
        return this.f19730f;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.h, java.util.Map
    public final boolean isEmpty() {
        return this.f19728d == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.h, java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.h, com.google.android.libraries.navigation.internal.afc.de
    public final boolean m(long j7) {
        int i7 = this.f19728d;
        while (i7 != 0) {
            i7--;
            if (this.f19727c[i7] == j7) {
                return true;
            }
        }
        return false;
    }

    public final int p(Object obj) {
        Object[] objArr = this.f19726b;
        int i7 = this.f19728d;
        while (i7 != 0) {
            i7--;
            if (Objects.equals(objArr[i7], obj)) {
                return i7;
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.cw
    public final long q(Object obj) {
        Object[] objArr = this.f19726b;
        int i7 = this.f19728d;
        while (i7 != 0) {
            i7--;
            if (Objects.equals(objArr[i7], obj)) {
                return this.f19727c[i7];
            }
        }
        return this.f19828a;
    }

    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final cu clone() {
        try {
            cu cuVar = (cu) super.clone();
            cuVar.f19726b = (Object[]) this.f19726b.clone();
            cuVar.f19727c = (long[]) this.f19727c.clone();
            cuVar.f19729e = null;
            cuVar.f19730f = null;
            cuVar.f19731g = null;
            return cuVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.de
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final dd t() {
        if (this.f19729e == null) {
            this.f19729e = new cn(this);
        }
        return this.f19729e;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.f, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return this.f19728d;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.h, java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return values();
    }
}
