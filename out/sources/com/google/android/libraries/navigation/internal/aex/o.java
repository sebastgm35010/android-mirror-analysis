package com.google.android.libraries.navigation.internal.aex;

import java.util.List;
import java.util.ListIterator;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
final class o extends c {
    private static final long serialVersionUID = -3185226345314976296L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ p f18952d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected o(p pVar, int i7, int i8) {
        super(pVar, i7, i8);
        this.f18952d = pVar;
    }

    private final byte[] L() {
        return this.f18952d.f18953a;
    }

    final int J(byte[] bArr, int i7, int i8) {
        int i9;
        if (this.f18952d.f18953a == bArr && this.f18939b == i7 && this.f18940c == i8) {
            return 0;
        }
        int i10 = this.f18939b;
        while (true) {
            i9 = this.f18940c;
            if (i10 >= i9 || i10 >= i8) {
                break;
            }
            int iCompare = Byte.compare(this.f18952d.f18953a[i10], bArr[i7]);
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

    final boolean K(byte[] bArr, int i7, int i8) {
        if (this.f18952d.f18953a == bArr && this.f18939b == i7 && this.f18940c == i8) {
            return true;
        }
        if (i8 - i7 != size()) {
            return false;
        }
        int i9 = this.f18939b;
        while (i9 < this.f18940c) {
            int i10 = i9 + 1;
            int i11 = i7 + 1;
            if (this.f18952d.f18953a[i9] != bArr[i7]) {
                return false;
            }
            i7 = i11;
            i9 = i10;
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.f, com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.a, com.google.android.libraries.navigation.internal.aex.v
    public final bd b() {
        return new n(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((List) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof List)) {
            return false;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            return K(pVar.f18953a, 0, pVar.f18954b);
        }
        if (!(obj instanceof o)) {
            return super.equals(obj);
        }
        o oVar = (o) obj;
        return K(oVar.L(), oVar.f18939b, oVar.f18940c);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.f, com.google.android.libraries.navigation.internal.aex.an
    public final byte l(int i7) {
        E(i7);
        return this.f18952d.f18953a[i7 + this.f18939b];
    }

    @Override // com.google.android.libraries.navigation.internal.aex.f, com.google.android.libraries.navigation.internal.aex.h, java.util.List
    public final /* synthetic */ ListIterator listIterator(int i7) {
        return new m(this, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.f, com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.an
    /* JADX INFO: renamed from: o */
    public final ap listIterator(int i7) {
        return new m(this, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.f, com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.a, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return new n(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h
    /* JADX INFO: renamed from: u */
    public final int compareTo(List list) {
        if (list instanceof p) {
            p pVar = (p) list;
            return J(pVar.f18953a, 0, pVar.f18954b);
        }
        if (!(list instanceof o)) {
            return super.compareTo(list);
        }
        o oVar = (o) list;
        return J(oVar.L(), oVar.f18939b, oVar.f18940c);
    }
}
