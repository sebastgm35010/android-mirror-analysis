package com.google.android.libraries.navigation.internal.afa;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public final class dh extends p implements Serializable, Cloneable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient int[] f19187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19188b;

    public dh() {
        this.f19187a = di.f19189a;
    }

    private final int o(int i7) {
        int i8 = this.f19188b;
        while (i8 != 0) {
            i8--;
            if (this.f19187a[i8] == i7) {
                return i8;
            }
        }
        return -1;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f19187a = new int[this.f19188b];
        for (int i7 = 0; i7 < this.f19188b; i7++) {
            this.f19187a[i7] = objectInputStream.readInt();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        for (int i7 = 0; i7 < this.f19188b; i7++) {
            objectOutputStream.writeInt(this.f19187a[i7]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    /* JADX INFO: renamed from: a */
    public final eh iterator() {
        return new df(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    public final fg b() {
        return new dg(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo, com.google.android.libraries.navigation.internal.afa.er
    public final boolean c(int i7) {
        if (o(i7) != -1) {
            return false;
        }
        int i8 = this.f19188b;
        if (i8 == this.f19187a.length) {
            int[] iArr = new int[i8 == 0 ? 2 : i8 + i8];
            while (true) {
                int i9 = i8 - 1;
                if (i8 == 0) {
                    break;
                }
                iArr[i9] = this.f19187a[i9];
                i8 = i9;
            }
            this.f19187a = iArr;
        }
        int[] iArr2 = this.f19187a;
        int i10 = this.f19188b;
        this.f19188b = i10 + 1;
        iArr2[i10] = i7;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19188b = 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    public final boolean f(int i7) {
        return o(i7) != -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f19188b == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new df(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p
    public final boolean m(int i7) {
        int iO = o(i7);
        if (iO == -1) {
            return false;
        }
        int i8 = (this.f19188b - iO) - 1;
        for (int i9 = 0; i9 < i8; i9++) {
            int[] iArr = this.f19187a;
            int i10 = iO + i9;
            iArr[i10] = iArr[i10 + 1];
        }
        this.f19188b--;
        return true;
    }

    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final dh clone() {
        try {
            dh dhVar = (dh) super.clone();
            dhVar.f19187a = (int[]) this.f19187a.clone();
            return dhVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19188b;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return new dg(this);
    }

    public dh(int i7) {
        this.f19187a = new int[i7];
    }

    public dh(int[] iArr) {
        this.f19187a = iArr;
        this.f19188b = 0;
    }
}
