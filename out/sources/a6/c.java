package a6;

import kotlin.jvm.internal.Intrinsics;
import okio.a0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {
    public static final int a(int[] binarySearch, int i7, int i8, int i9) {
        Intrinsics.j(binarySearch, "$this$binarySearch");
        int i10 = i9 - 1;
        while (i8 <= i10) {
            int i11 = (i8 + i10) >>> 1;
            int i12 = binarySearch[i11];
            if (i12 < i7) {
                i8 = i11 + 1;
            } else {
                if (i12 <= i7) {
                    return i11;
                }
                i10 = i11 - 1;
            }
        }
        return (-i8) - 1;
    }

    public static final int b(a0 segment, int i7) {
        Intrinsics.j(segment, "$this$segment");
        int iA = a(segment.W(), i7 + 1, 0, segment.X().length);
        return iA >= 0 ? iA : ~iA;
    }
}
