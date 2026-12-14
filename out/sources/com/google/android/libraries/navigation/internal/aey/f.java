package com.google.android.libraries.navigation.internal.aey;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends b implements Serializable, Cloneable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient double[] f18970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f18971b;

    public f() {
        this.f18970a = g.f18972a;
    }

    private final int m(double d7) {
        int i7 = this.f18971b;
        while (i7 != 0) {
            i7--;
            if (Double.doubleToLongBits(this.f18970a[i7]) == Double.doubleToLongBits(d7)) {
                return i7;
            }
        }
        return -1;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f18970a = new double[this.f18971b];
        for (int i7 = 0; i7 < this.f18971b; i7++) {
            this.f18970a[i7] = objectInputStream.readDouble();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        for (int i7 = 0; i7 < this.f18971b; i7++) {
            objectOutputStream.writeDouble(this.f18970a[i7]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aey.b, com.google.android.libraries.navigation.internal.aey.a, com.google.android.libraries.navigation.internal.aey.k
    /* JADX INFO: renamed from: a */
    public final q iterator() {
        return new d(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aey.b, com.google.android.libraries.navigation.internal.aey.a, com.google.android.libraries.navigation.internal.aey.k
    public final aa b() {
        return new e(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a, com.google.android.libraries.navigation.internal.aey.k
    public final boolean c(double d7) {
        if (m(d7) != -1) {
            return false;
        }
        int i7 = this.f18971b;
        if (i7 == this.f18970a.length) {
            double[] dArr = new double[i7 == 0 ? 2 : i7 + i7];
            while (true) {
                int i8 = i7 - 1;
                if (i7 == 0) {
                    break;
                }
                dArr[i8] = this.f18970a[i8];
                i7 = i8;
            }
            this.f18970a = dArr;
        }
        double[] dArr2 = this.f18970a;
        int i9 = this.f18971b;
        this.f18971b = i9 + 1;
        dArr2[i9] = d7;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f18971b = 0;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a, com.google.android.libraries.navigation.internal.aey.k
    public final boolean e(double d7) {
        return m(d7) != -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f18971b == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.b, com.google.android.libraries.navigation.internal.aey.a, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new d(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aey.b
    public final boolean k(double d7) {
        int iM = m(d7);
        if (iM == -1) {
            return false;
        }
        int i7 = (this.f18971b - iM) - 1;
        for (int i8 = 0; i8 < i7; i8++) {
            double[] dArr = this.f18970a;
            int i9 = iM + i8;
            dArr[i9] = dArr[i9 + 1];
        }
        this.f18971b--;
        return true;
    }

    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final f clone() {
        try {
            f fVar = (f) super.clone();
            fVar.f18970a = (double[]) this.f18970a.clone();
            return fVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f18971b;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.b, com.google.android.libraries.navigation.internal.aey.a, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return new e(this);
    }

    public f(double[] dArr) {
        this.f18970a = dArr;
        this.f18971b = 0;
    }
}
