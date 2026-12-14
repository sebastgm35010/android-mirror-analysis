package com.google.android.libraries.navigation.internal.afb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class ai extends c implements Serializable, Cloneable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient long[] f19299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient double[] f19300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f19301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient ar f19302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient he f19303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected transient com.google.android.libraries.navigation.internal.aey.k f19304g;

    public ai() {
        this.f19299b = fz.f19550a;
        this.f19300c = com.google.android.libraries.navigation.internal.aey.g.f18972a;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i7 = this.f19301d;
        this.f19299b = new long[i7];
        this.f19300c = new double[i7];
        for (int i8 = 0; i8 < this.f19301d; i8++) {
            this.f19299b[i8] = objectInputStream.readLong();
            this.f19300c[i8] = objectInputStream.readDouble();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        int i7 = this.f19301d;
        for (int i8 = 0; i8 < i7; i8++) {
            objectOutputStream.writeLong(this.f19299b[i8]);
            objectOutputStream.writeDouble(this.f19300c[i8]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afb.a, com.google.android.libraries.navigation.internal.afb.al
    public final double b(long j7, double d7) {
        int iU = u(j7);
        if (iU != -1) {
            double[] dArr = this.f19300c;
            double d8 = dArr[iU];
            dArr[iU] = d7;
            return d8;
        }
        int i7 = this.f19301d;
        if (i7 == this.f19299b.length) {
            long[] jArr = new long[i7 == 0 ? 2 : i7 + i7];
            double[] dArr2 = new double[i7 != 0 ? i7 + i7 : 2];
            while (true) {
                int i8 = i7 - 1;
                if (i7 == 0) {
                    break;
                }
                jArr[i8] = this.f19299b[i8];
                dArr2[i8] = this.f19300c[i8];
                i7 = i8;
            }
            this.f19299b = jArr;
            this.f19300c = dArr2;
        }
        long[] jArr2 = this.f19299b;
        int i9 = this.f19301d;
        jArr2[i9] = j7;
        this.f19300c[i9] = d7;
        this.f19301d = i9 + 1;
        return this.f19288a;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.a, com.google.android.libraries.navigation.internal.afb.al
    public final double c(long j7) {
        int iU = u(j7);
        if (iU == -1) {
            return this.f19288a;
        }
        double d7 = this.f19300c[iU];
        int i7 = (this.f19301d - iU) - 1;
        long[] jArr = this.f19299b;
        int i8 = iU + 1;
        System.arraycopy(jArr, i8, jArr, iU, i7);
        double[] dArr = this.f19300c;
        System.arraycopy(dArr, i8, dArr, iU, i7);
        this.f19301d--;
        return d7;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.c, java.util.Map
    public final void clear() {
        this.f19301d = 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.c, com.google.android.libraries.navigation.internal.afb.a, com.google.android.libraries.navigation.internal.afb.al
    public final boolean e(long j7) {
        return u(j7) != -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.c
    /* JADX INFO: renamed from: f */
    public final com.google.android.libraries.navigation.internal.aey.k values() {
        if (this.f19304g == null) {
            this.f19304g = new ah(this);
        }
        return this.f19304g;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.c, com.google.android.libraries.navigation.internal.afb.as
    /* JADX INFO: renamed from: g */
    public final he keySet() {
        if (this.f19303f == null) {
            this.f19303f = new ae(this);
        }
        return this.f19303f;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.c, java.util.Map
    public final boolean isEmpty() {
        return this.f19301d == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.c, java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.c, com.google.android.libraries.navigation.internal.afb.as
    public final boolean q(double d7) {
        int i7 = this.f19301d;
        while (i7 != 0) {
            i7--;
            if (Double.doubleToLongBits(this.f19300c[i7]) == Double.doubleToLongBits(d7)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.a, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return this.f19301d;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.al
    public final double t(long j7) {
        long[] jArr = this.f19299b;
        int i7 = this.f19301d;
        while (i7 != 0) {
            i7--;
            if (jArr[i7] == j7) {
                return this.f19300c[i7];
            }
        }
        return this.f19288a;
    }

    public final int u(long j7) {
        long[] jArr = this.f19299b;
        int i7 = this.f19301d;
        while (i7 != 0) {
            i7--;
            if (jArr[i7] == j7) {
                return i7;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public final ai clone() {
        try {
            ai aiVar = (ai) super.clone();
            aiVar.f19299b = (long[]) this.f19299b.clone();
            aiVar.f19300c = (double[]) this.f19300c.clone();
            aiVar.f19302e = null;
            aiVar.f19303f = null;
            aiVar.f19304g = null;
            return aiVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afb.c, java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.as
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final ar x() {
        if (this.f19302e == null) {
            this.f19302e = new ab(this);
        }
        return this.f19302e;
    }

    public ai(as asVar) {
        ai aiVar = (ai) asVar;
        int i7 = aiVar.f19301d;
        this.f19299b = new long[i7];
        this.f19300c = new double[i7];
        y yVar = new y((ab) aiVar.x());
        int i8 = 0;
        while (yVar.hasNext()) {
            b bVar = (b) yVar.next();
            this.f19299b[i8] = bVar.b();
            this.f19300c[i8] = bVar.a();
            i8++;
        }
        this.f19301d = i8;
    }
}
