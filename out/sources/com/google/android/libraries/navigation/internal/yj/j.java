package com.google.android.libraries.navigation.internal.yj;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Comparator f40439a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f40440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f40441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f40442d = new i(this, -1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f40443e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f40444f = null;

    public j(j jVar, j jVar2) {
        Object objC;
        Object[] objArr;
        int i7 = -1;
        int size = jVar.size() + jVar2.size();
        int iB = jVar.b() + jVar2.b();
        int i8 = size + 1;
        Object[] objArr2 = new Object[iB];
        int[] iArr = new int[i8];
        int i9 = 0;
        iArr[0] = size;
        int i10 = size;
        Map.Entry entryC = jVar.c(0);
        Map.Entry entryC2 = jVar2.c(0);
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (entryC == null && entryC2 == null) {
                break;
            }
            i11++;
            int iCompareTo = entryC == null ? 1 : entryC2 == null ? i7 : i9;
            if (iCompareTo == 0 && (iCompareTo = ((String) entryC.getKey()).compareTo((String) entryC2.getKey())) == 0) {
                int i14 = i13 + 1;
                int i15 = i12 + 1;
                objArr2[i11] = d((String) entryC.getKey(), i11);
                i iVar = (i) entryC.getValue();
                i iVar2 = (i) entryC2.getValue();
                int i16 = i9;
                int i17 = i16;
                while (true) {
                    if (i17 >= iVar.size() && i16 >= iVar2.size()) {
                        break;
                    }
                    int iCompare = i17 == iVar.size() ? 1 : i16 == iVar2.size() ? -1 : i9;
                    if (iCompare == 0) {
                        iCompare = l.f40450a.compare(iVar.c(i17), iVar2.c(i16));
                    }
                    if (iCompare < 0) {
                        objC = iVar.c(i17);
                        i17++;
                    } else {
                        int i18 = i16 + 1;
                        Object objC2 = iVar2.c(i16);
                        i17 = iCompare == 0 ? i17 + 1 : i17;
                        objC = objC2;
                        i16 = i18;
                    }
                    objArr2[i10] = objC;
                    i10++;
                    i14 = i14;
                    i9 = 0;
                }
                iArr[i11] = i10;
                entryC = jVar.c(i15);
                entryC2 = jVar2.c(i14);
                i13 = i14;
                i12 = i15;
                i7 = -1;
            } else {
                if (iCompareTo < 0) {
                    int i19 = i12 + 1;
                    int iA = a(entryC, i11, i10, objArr2, iArr);
                    entryC = jVar.c(i19);
                    i10 = iA;
                    i12 = i19;
                } else {
                    int i20 = i13 + 1;
                    int iA2 = a(entryC2, i11, i10, objArr2, iArr);
                    entryC2 = jVar2.c(i20);
                    i10 = iA2;
                    i13 = i20;
                }
                i7 = -1;
                i9 = 0;
            }
        }
        int i21 = iArr[i9];
        int i22 = i21 - i11;
        if (i22 != 0) {
            for (int i23 = i9; i23 <= i11; i23++) {
                iArr[i23] = iArr[i23] - i22;
            }
            int i24 = iArr[i11];
            int i25 = i24 - i11;
            if (e(iB, i24)) {
                objArr = new Object[i24];
                System.arraycopy(objArr2, i9, objArr, i9, i11);
            } else {
                objArr = objArr2;
            }
            System.arraycopy(objArr2, i21, objArr, i11, i25);
            objArr2 = objArr;
        }
        this.f40440b = objArr2;
        int i26 = iArr[i9] + 1;
        this.f40441c = e(i8, i26) ? Arrays.copyOf(iArr, i26) : iArr;
    }

    private final int a(Map.Entry entry, int i7, int i8, Object[] objArr, int[] iArr) {
        i iVar = (i) entry.getValue();
        int iA = iVar.a() - iVar.b();
        System.arraycopy(iVar.f40438b.f40440b, iVar.b(), objArr, i8, iA);
        objArr[i7] = d((String) entry.getKey(), i7);
        int i9 = i8 + iA;
        iArr[i7 + 1] = i9;
        return i9;
    }

    private final int b() {
        return this.f40441c[size()];
    }

    private final Map.Entry c(int i7) {
        if (i7 < this.f40441c[0]) {
            return (Map.Entry) this.f40440b[i7];
        }
        return null;
    }

    private final Map.Entry d(String str, int i7) {
        return new AbstractMap.SimpleImmutableEntry(str, new i(this, i7));
    }

    private static boolean e(int i7, int i8) {
        return i7 > 16 && i7 * 9 > i8 * 10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return this.f40442d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        if (this.f40443e == null) {
            this.f40443e = Integer.valueOf(super.hashCode());
        }
        return this.f40443e.intValue();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        if (this.f40444f == null) {
            this.f40444f = super.toString();
        }
        return this.f40444f;
    }

    public j(List list) {
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            int size = list.size();
            Object[] objArr = new Object[size];
            int[] iArr = new int[1];
            Iterator it2 = list.iterator();
            if (!it2.hasNext()) {
                iArr[0] = 0;
                this.f40440b = e(size, 0) ? Arrays.copyOf(objArr, 0) : objArr;
                this.f40441c = iArr;
                return;
            }
            ((f) it2.next()).f40434a;
            throw null;
        }
        ((f) it.next()).f40434a;
        throw null;
    }
}
