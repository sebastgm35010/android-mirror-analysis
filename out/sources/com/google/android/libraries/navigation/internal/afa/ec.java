package com.google.android.libraries.navigation.internal.afa;

import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
final class ec extends eu implements RandomAccess, Serializable {
    private static final long serialVersionUID = 7054639518438982401L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ee f19206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f19207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f19208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient int[] f19209d;

    public ec(ee eeVar, int i7, int i8) {
        this.f19206a = eeVar;
        this.f19207b = i7;
        this.f19208c = i8;
        int i9 = ee.f19214c;
        this.f19209d = eeVar.f19215b;
    }

    private Object readResolve() throws ObjectStreamException {
        try {
            return this.f19206a.subList(this.f19207b, this.f19208c);
        } catch (IllegalArgumentException | IndexOutOfBoundsException e7) {
            throw ((InvalidObjectException) new InvalidObjectException(e7.getMessage()).initCause(e7));
        }
    }

    final int L(int[] iArr, int i7, int i8) {
        int i9;
        if (this.f19209d == iArr && this.f19207b == i7 && this.f19208c == i8) {
            return 0;
        }
        int i10 = this.f19207b;
        while (true) {
            i9 = this.f19208c;
            if (i10 >= i9 || i10 >= i8) {
                break;
            }
            int iCompare = Integer.compare(this.f19209d[i10], iArr[i7]);
            if (iCompare != 0) {
                return iCompare;
            }
            i10++;
            i7++;
        }
        if (i10 < i8) {
            return -1;
        }
        return i10 >= i9 ? 0 : 1;
    }

    final boolean M(int[] iArr, int i7, int i8) {
        if (this.f19209d == iArr && this.f19207b == i7 && this.f19208c == i8) {
            return true;
        }
        if (i8 - i7 != size()) {
            return false;
        }
        int i9 = this.f19207b;
        while (i9 < this.f19208c) {
            int i10 = i9 + 1;
            int i11 = i7 + 1;
            if (this.f19209d[i9] != iArr[i7]) {
                return false;
            }
            i9 = i10;
            i7 = i11;
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    /* JADX INFO: renamed from: b */
    public final fg spliterator() {
        return new eb(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((List) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof List)) {
            return false;
        }
        if (obj instanceof ee) {
            ee eeVar = (ee) obj;
            return M(eeVar.f19215b, 0, eeVar.size());
        }
        if (!(obj instanceof ec)) {
            return super.equals(obj);
        }
        ec ecVar = (ec) obj;
        return M(ecVar.f19209d, ecVar.f19207b, ecVar.f19208c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f19208c <= this.f19207b;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    public final int[] l() {
        return Arrays.copyOfRange(this.f19209d, this.f19207b, this.f19208c);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i7) {
        return listIterator(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    /* JADX INFO: renamed from: m */
    public final er subList(int i7, int i8) {
        F(i7);
        F(i8);
        if (i7 == i8) {
            return ee.f19213a;
        }
        if (i7 > i8) {
            throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Start index (", ") is greater than end index (", ")"));
        }
        ee eeVar = this.f19206a;
        int i9 = this.f19207b;
        return new ec(eeVar, i7 + i9, i8 + i9);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.er
    public final int n(int i7) {
        G(i7);
        return this.f19209d[i7 + this.f19207b];
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    /* JADX INFO: renamed from: q */
    public final et listIterator(int i7) {
        G(this.f19207b + i7);
        return new ea(this, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    public final void s(int i7, int[] iArr, int i8, int i9) {
        di.a(iArr, i8, i9);
        G(i7);
        int i10 = this.f19207b;
        int i11 = i10 + i9;
        if (i11 <= this.f19208c) {
            System.arraycopy(this.f19209d, i7 + i10, iArr, i8, i9);
            return;
        }
        throw new IndexOutOfBoundsException("Final index " + i11 + " (startingIndex: " + i10 + " + length: " + i9 + ") is greater then list length " + size());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19208c - this.f19207b;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.h, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return new eb(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i7, int i8) {
        return subList(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o
    /* JADX INFO: renamed from: w */
    public final int compareTo(List list) {
        if (list instanceof ee) {
            ee eeVar = (ee) list;
            int i7 = ee.f19214c;
            return L(eeVar.f19215b, 0, eeVar.size());
        }
        if (!(list instanceof ec)) {
            return super.compareTo(list);
        }
        ec ecVar = (ec) list;
        return L(ecVar.f19209d, ecVar.f19207b, ecVar.f19208c);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    public final int x(int i7) {
        for (int i8 = this.f19207b; i8 < this.f19208c; i8++) {
            if (i7 == this.f19209d[i8]) {
                return i8 - this.f19207b;
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    public final int y(int i7) {
        int i8;
        int i9 = this.f19208c;
        do {
            i8 = this.f19207b;
            if (i9 == i8) {
                return -1;
            }
            i9--;
        } while (i7 != this.f19209d[i9]);
        return i9 - i8;
    }
}
