package com.google.android.libraries.navigation.internal.afb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public final class fy extends v implements Serializable, Cloneable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient long[] f19548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f19549b;

    public fy() {
        this.f19548a = fz.f19550a;
    }

    private final int n(long j7) {
        int i7 = this.f19549b;
        while (i7 != 0) {
            i7--;
            if (this.f19548a[i7] == j7) {
                return i7;
            }
        }
        return -1;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f19548a = new long[this.f19549b];
        for (int i7 = 0; i7 < this.f19549b; i7++) {
            this.f19548a[i7] = objectInputStream.readLong();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        for (int i7 = 0; i7 < this.f19549b; i7++) {
            objectOutputStream.writeLong(this.f19548a[i7]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf, com.google.android.libraries.navigation.internal.afb.he
    /* JADX INFO: renamed from: a */
    public final gs iterator() {
        return new fw(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf, com.google.android.libraries.navigation.internal.afb.he
    public final hl b() {
        return new fx(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf
    public final boolean c(long j7) {
        if (n(j7) != -1) {
            return false;
        }
        int i7 = this.f19549b;
        if (i7 == this.f19548a.length) {
            long[] jArr = new long[i7 == 0 ? 2 : i7 + i7];
            while (true) {
                int i8 = i7 - 1;
                if (i7 == 0) {
                    break;
                }
                jArr[i8] = this.f19548a[i8];
                i7 = i8;
            }
            this.f19548a = jArr;
        }
        long[] jArr2 = this.f19548a;
        int i9 = this.f19549b;
        this.f19549b = i9 + 1;
        jArr2[i9] = j7;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19549b = 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf
    public final boolean e(long j7) {
        return n(j7) != -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f19549b == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new fw(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v
    public final boolean l(long j7) {
        int iN = n(j7);
        if (iN == -1) {
            return false;
        }
        int i7 = (this.f19549b - iN) - 1;
        for (int i8 = 0; i8 < i7; i8++) {
            long[] jArr = this.f19548a;
            int i9 = iN + i8;
            jArr[i9] = jArr[i9 + 1];
        }
        this.f19549b--;
        return true;
    }

    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final fy clone() {
        try {
            fy fyVar = (fy) super.clone();
            fyVar.f19548a = (long[]) this.f19548a.clone();
            return fyVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19549b;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Spliterator spliterator() {
        return new fx(this);
    }

    public fy(he heVar) {
        this.f19548a = new long[heVar.size()];
        gs it = heVar.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            this.f19548a[i7] = it.next().longValue();
            i7++;
        }
        this.f19549b = i7;
    }

    public fy(long[] jArr) {
        this.f19548a = jArr;
        this.f19549b = 0;
    }
}
