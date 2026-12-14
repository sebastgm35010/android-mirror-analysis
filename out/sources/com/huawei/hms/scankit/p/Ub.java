package com.huawei.hms.scankit.p;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes5.dex */
public final class Ub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String[] f44234a = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[][] f44235b = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[][] f44236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int[][] f44237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f44238e;

    static class a<State> implements Comparator<Wb> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Wb wb, Wb wb2) {
            return wb.b() - wb2.b();
        }
    }

    static {
        int i7;
        int i8;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 5, 256);
        f44236c = iArr;
        iArr[0][32] = 1;
        for (int i9 = 65; i9 <= 90; i9++) {
            f44236c[0][i9] = i9 - 63;
        }
        f44236c[1][32] = 1;
        for (int i10 = 97; i10 <= 122; i10++) {
            f44236c[1][i10] = i10 - 95;
        }
        f44236c[2][32] = 1;
        for (int i11 = 48; i11 <= 57; i11++) {
            f44236c[2][i11] = i11 - 46;
        }
        int[] iArr2 = f44236c[2];
        iArr2[44] = 12;
        iArr2[46] = 13;
        int[] iArr3 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, 126, 127};
        int i12 = 0;
        for (int i13 = 28; i12 < i13; i13 = 28) {
            f44236c[3][iArr3[i12]] = i12;
            i12++;
        }
        int[] iArr4 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, 125};
        for (int i14 = 0; i14 < 31; i14++) {
            int i15 = iArr4[i14];
            if (i15 > 0) {
                f44236c[4][i15] = i14;
            }
        }
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 6, 6);
        f44237d = iArr5;
        for (int[] iArr6 : iArr5) {
            Arrays.fill(iArr6, -1);
        }
        int[][] iArr7 = f44237d;
        if (com.huawei.hms.scankit.util.b.a(iArr7, 0)) {
            i7 = 4;
            if (com.huawei.hms.scankit.util.b.a(iArr7[0], 4)) {
                iArr7[0][4] = 0;
            }
        } else {
            i7 = 4;
        }
        if (com.huawei.hms.scankit.util.b.a(iArr7, 1) && com.huawei.hms.scankit.util.b.a(iArr7[1], i7)) {
            iArr7[1][i7] = 0;
        }
        if (com.huawei.hms.scankit.util.b.a(iArr7, 1) && com.huawei.hms.scankit.util.b.a(iArr7[1], 0)) {
            iArr7[1][0] = 28;
        }
        if (com.huawei.hms.scankit.util.b.a(iArr7, 3)) {
            i8 = 4;
            if (com.huawei.hms.scankit.util.b.a(iArr7[3], 4)) {
                iArr7[3][4] = 0;
            }
        } else {
            i8 = 4;
        }
        if (com.huawei.hms.scankit.util.b.a(iArr7, 2) && com.huawei.hms.scankit.util.b.a(iArr7[2], i8)) {
            iArr7[2][i8] = 0;
        }
        if (com.huawei.hms.scankit.util.b.a(iArr7, 2) && com.huawei.hms.scankit.util.b.a(iArr7[2], 0)) {
            iArr7[2][0] = 15;
        }
    }

    public Ub(byte[] bArr) {
        this.f44238e = bArr;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x003d  */
    public C0650x a() {
        int i7;
        Collection<Wb> collectionSingletonList = Collections.singletonList(Wb.f44264a);
        int i8 = 0;
        while (true) {
            byte[] bArr = this.f44238e;
            if (i8 >= bArr.length) {
                return ((Wb) Collections.min(collectionSingletonList, new a())).a(this.f44238e);
            }
            int i9 = i8 + 1;
            byte b7 = i9 < bArr.length ? bArr[i9] : (byte) 0;
            byte b8 = bArr[i8];
            if (b8 != 13) {
                if (b8 != 44) {
                    if (b8 != 46) {
                        if (b8 == 58 && b7 == 32) {
                            i7 = 5;
                        } else {
                            i7 = 0;
                        }
                    } else if (b7 == 32) {
                        i7 = 3;
                    } else {
                        i7 = 0;
                    }
                } else if (b7 == 32) {
                    i7 = 4;
                } else {
                    i7 = 0;
                }
            } else if (b7 == 10) {
                i7 = 2;
            } else {
                i7 = 0;
            }
            if (i7 > 0) {
                collectionSingletonList = a(collectionSingletonList, i8, i7);
                i8 = i9;
            } else {
                collectionSingletonList = a(collectionSingletonList, i8);
            }
            i8++;
        }
    }

    private Collection<Wb> a(Iterable<Wb> iterable, int i7) {
        LinkedList linkedList = new LinkedList();
        Iterator<Wb> it = iterable.iterator();
        while (it.hasNext()) {
            a(it.next(), i7, linkedList);
        }
        return a(linkedList);
    }

    private void a(Wb wb, int i7, Collection<Wb> collection) {
        if (com.huawei.hms.scankit.util.b.a(this.f44238e, i7)) {
            char c7 = (char) (this.f44238e[i7] & 255);
            int[][] iArr = f44236c;
            boolean z6 = com.huawei.hms.scankit.util.b.a(iArr, wb.c()) && com.huawei.hms.scankit.util.b.a(iArr[wb.c()], (int) c7) && iArr[wb.c()][c7] > 0;
            Wb wbB = null;
            for (int i8 = 0; i8 <= 4; i8++) {
                int[][] iArr2 = f44236c;
                int i9 = (com.huawei.hms.scankit.util.b.a(iArr2, i8) && com.huawei.hms.scankit.util.b.a(iArr2[i8], (int) c7)) ? iArr2[i8][c7] : 0;
                if (i9 > 0) {
                    if (wbB == null) {
                        wbB = wb.b(i7);
                    }
                    if (!z6 || i8 == wb.c() || i8 == 2) {
                        collection.add(wbB.a(i8, i9));
                    }
                    if (!z6 && f44237d[wb.c()][i8] >= 0) {
                        collection.add(wbB.b(i8, i9));
                    }
                }
            }
            int[][] iArr3 = f44236c;
            if (com.huawei.hms.scankit.util.b.a(iArr3, wb.c()) && com.huawei.hms.scankit.util.b.a(iArr3[wb.c()], (int) c7)) {
                if (wb.a() > 0 || iArr3[wb.c()][c7] == 0) {
                    collection.add(wb.a(i7));
                }
            }
        }
    }

    private static Collection<Wb> a(Iterable<Wb> iterable, int i7, int i8) {
        LinkedList linkedList = new LinkedList();
        Iterator<Wb> it = iterable.iterator();
        while (it.hasNext()) {
            a(it.next(), i7, i8, linkedList);
        }
        return a(linkedList);
    }

    private static void a(Wb wb, int i7, int i8, Collection<Wb> collection) {
        Wb wbB = wb.b(i7);
        collection.add(wbB.a(4, i8));
        if (wb.c() != 4) {
            collection.add(wbB.b(4, i8));
        }
        if (i8 == 3 || i8 == 4) {
            collection.add(wbB.a(2, 16 - i8).a(2, 1));
        }
        if (wb.a() > 0) {
            collection.add(wb.a(i7).a(i7 + 1));
        }
    }

    private static Collection<Wb> a(Iterable<Wb> iterable) {
        LinkedList linkedList = new LinkedList();
        for (Wb wb : iterable) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (it.hasNext()) {
                    Wb wb2 = (Wb) it.next();
                    if (wb2.a(wb)) {
                        break;
                    }
                    if (wb.a(wb2)) {
                        it.remove();
                    }
                } else {
                    linkedList.add(wb);
                    break;
                }
            }
        }
        return linkedList;
    }
}
