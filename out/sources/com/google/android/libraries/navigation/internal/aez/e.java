package com.google.android.libraries.navigation.internal.aez;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends b implements Serializable, Cloneable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient float[] f18995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f18996b;

    public e() {
        this.f18995a = f.f18997a;
    }

    private final int m(float f7) {
        int i7 = this.f18996b;
        while (i7 != 0) {
            i7--;
            if (Float.floatToIntBits(this.f18995a[i7]) == Float.floatToIntBits(f7)) {
                return i7;
            }
        }
        return -1;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f18995a = new float[this.f18996b];
        for (int i7 = 0; i7 < this.f18996b; i7++) {
            this.f18995a[i7] = objectInputStream.readFloat();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        for (int i7 = 0; i7 < this.f18996b; i7++) {
            objectOutputStream.writeFloat(this.f18995a[i7]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aez.b, com.google.android.libraries.navigation.internal.aez.a, com.google.android.libraries.navigation.internal.aez.l
    /* JADX INFO: renamed from: a */
    public final v iterator() {
        return new c(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aez.b, com.google.android.libraries.navigation.internal.aez.a, com.google.android.libraries.navigation.internal.aez.l
    /* JADX INFO: renamed from: b */
    public final ao spliterator() {
        return new d(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aez.a, com.google.android.libraries.navigation.internal.aez.l
    public final boolean c(float f7) {
        if (m(f7) != -1) {
            return false;
        }
        int i7 = this.f18996b;
        if (i7 == this.f18995a.length) {
            float[] fArr = new float[i7 == 0 ? 2 : i7 + i7];
            while (true) {
                int i8 = i7 - 1;
                if (i7 == 0) {
                    break;
                }
                fArr[i8] = this.f18995a[i8];
                i7 = i8;
            }
            this.f18995a = fArr;
        }
        float[] fArr2 = this.f18995a;
        int i9 = this.f18996b;
        this.f18996b = i9 + 1;
        fArr2[i9] = f7;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f18996b = 0;
    }

    @Override // com.google.android.libraries.navigation.internal.aez.a, com.google.android.libraries.navigation.internal.aez.l
    public final boolean e(float f7) {
        return m(f7) != -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f18996b == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.aez.b, com.google.android.libraries.navigation.internal.aez.a, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new c(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aez.b
    public final boolean k(float f7) {
        int iM = m(f7);
        if (iM == -1) {
            return false;
        }
        int i7 = (this.f18996b - iM) - 1;
        for (int i8 = 0; i8 < i7; i8++) {
            float[] fArr = this.f18995a;
            int i9 = iM + i8;
            fArr[i9] = fArr[i9 + 1];
        }
        this.f18996b--;
        return true;
    }

    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final e clone() {
        try {
            e eVar = (e) super.clone();
            eVar.f18995a = (float[]) this.f18995a.clone();
            return eVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f18996b;
    }

    @Override // com.google.android.libraries.navigation.internal.aez.b, com.google.android.libraries.navigation.internal.aez.a, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return new d(this);
    }

    public e(float[] fArr) {
        this.f18995a = fArr;
        this.f18996b = 0;
    }
}
