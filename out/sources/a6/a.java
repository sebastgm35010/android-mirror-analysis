package a6;

import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;
import okio.f;
import okio.t;
import okio.y;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f1398a = okio.b.a("0123456789abcdef");

    public static final byte[] a() {
        return f1398a;
    }

    public static final boolean b(y segment, int i7, byte[] bytes, int i8, int i9) {
        Intrinsics.j(segment, "segment");
        Intrinsics.j(bytes, "bytes");
        int i10 = segment.f59263c;
        byte[] bArr = segment.f59261a;
        while (i8 < i9) {
            if (i7 == i10) {
                segment = segment.f59266f;
                Intrinsics.g(segment);
                byte[] bArr2 = segment.f59261a;
                bArr = bArr2;
                i7 = segment.f59262b;
                i10 = segment.f59263c;
            }
            if (bArr[i7] != bytes[i8]) {
                return false;
            }
            i7++;
            i8++;
        }
        return true;
    }

    public static final String c(f readUtf8Line, long j7) throws EOFException {
        Intrinsics.j(readUtf8Line, "$this$readUtf8Line");
        if (j7 > 0) {
            long j8 = j7 - 1;
            if (readUtf8Line.s(j8) == ((byte) 13)) {
                String strO = readUtf8Line.O(j8);
                readUtf8Line.skip(2L);
                return strO;
            }
        }
        String strO2 = readUtf8Line.O(j7);
        readUtf8Line.skip(1L);
        return strO2;
    }

    public static final int d(f selectPrefix, t options, boolean z6) {
        int i7;
        int i8;
        y yVar;
        int i9;
        int i10;
        Intrinsics.j(selectPrefix, "$this$selectPrefix");
        Intrinsics.j(options, "options");
        y yVar2 = selectPrefix.f59210b;
        if (yVar2 == null) {
            return z6 ? -2 : -1;
        }
        byte[] bArr = yVar2.f59261a;
        int i11 = yVar2.f59262b;
        int i12 = yVar2.f59263c;
        int[] iArrC = options.C();
        y yVar3 = yVar2;
        int i13 = -1;
        int i14 = 0;
        loop0: while (true) {
            int i15 = i14 + 1;
            int i16 = iArrC[i14];
            int i17 = i14 + 2;
            int i18 = iArrC[i15];
            if (i18 != -1) {
                i13 = i18;
            }
            if (yVar3 == null) {
                break;
            }
            if (i16 >= 0) {
                i7 = i11 + 1;
                int i19 = bArr[i11] & 255;
                int i20 = i17 + i16;
                while (i17 != i20) {
                    if (i19 == iArrC[i17]) {
                        i8 = iArrC[i17 + i16];
                        if (i7 == i12) {
                            yVar3 = yVar3.f59266f;
                            Intrinsics.g(yVar3);
                            i7 = yVar3.f59262b;
                            bArr = yVar3.f59261a;
                            i12 = yVar3.f59263c;
                            if (yVar3 == yVar2) {
                                yVar3 = null;
                            }
                        }
                    } else {
                        i17++;
                    }
                }
                return i13;
            }
            int i21 = i17 + (i16 * (-1));
            while (true) {
                int i22 = i11 + 1;
                int i23 = i17 + 1;
                if ((bArr[i11] & 255) != iArrC[i17]) {
                    return i13;
                }
                boolean z7 = i23 == i21;
                if (i22 == i12) {
                    Intrinsics.g(yVar3);
                    y yVar4 = yVar3.f59266f;
                    Intrinsics.g(yVar4);
                    i10 = yVar4.f59262b;
                    byte[] bArr2 = yVar4.f59261a;
                    i9 = yVar4.f59263c;
                    if (yVar4 != yVar2) {
                        yVar = yVar4;
                        bArr = bArr2;
                    } else {
                        if (!z7) {
                            break loop0;
                        }
                        bArr = bArr2;
                        yVar = null;
                    }
                } else {
                    yVar = yVar3;
                    i9 = i12;
                    i10 = i22;
                }
                if (z7) {
                    i8 = iArrC[i23];
                    i7 = i10;
                    i12 = i9;
                    yVar3 = yVar;
                    break;
                }
                i11 = i10;
                i12 = i9;
                yVar3 = yVar;
                i17 = i23;
            }
            if (i8 >= 0) {
                return i8;
            }
            i14 = -i8;
            i11 = i7;
        }
        if (z6) {
            return -2;
        }
        return i13;
    }

    public static /* synthetic */ int e(f fVar, t tVar, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        return d(fVar, tVar, z6);
    }
}
