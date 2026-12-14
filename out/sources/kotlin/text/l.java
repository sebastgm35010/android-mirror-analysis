package kotlin.text;

import com.google.android.exoplayer2.C;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class l extends k {
    public static Integer k(String str) {
        Intrinsics.j(str, "<this>");
        return l(str, 10);
    }

    public static final Integer l(String str, int i7) {
        boolean z6;
        int i8;
        int i9;
        Intrinsics.j(str, "<this>");
        a.a(i7);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i10 = 0;
        char cCharAt = str.charAt(0);
        int iL = Intrinsics.l(cCharAt, 48);
        int i11 = C.RATE_UNSET_INT;
        if (iL < 0) {
            i8 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '-') {
                i11 = Integer.MIN_VALUE;
                z6 = true;
            } else {
                if (cCharAt != '+') {
                    return null;
                }
                z6 = false;
            }
        } else {
            z6 = false;
            i8 = 0;
        }
        int i12 = -59652323;
        while (i8 < length) {
            int iB = a.b(str.charAt(i8), i7);
            if (iB < 0) {
                return null;
            }
            if ((i10 < i12 && (i12 != -59652323 || i10 < (i12 = i11 / i7))) || (i9 = i10 * i7) < i11 + iB) {
                return null;
            }
            i10 = i9 - iB;
            i8++;
        }
        return z6 ? Integer.valueOf(i10) : Integer.valueOf(-i10);
    }

    public static Long m(String str) {
        Intrinsics.j(str, "<this>");
        return n(str, 10);
    }

    public static final Long n(String str, int i7) {
        boolean z6;
        Intrinsics.j(str, "<this>");
        a.a(i7);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i8 = 0;
        char cCharAt = str.charAt(0);
        int iL = Intrinsics.l(cCharAt, 48);
        long j7 = C.TIME_UNSET;
        if (iL < 0) {
            z6 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '-') {
                j7 = Long.MIN_VALUE;
                i8 = 1;
            } else {
                if (cCharAt != '+') {
                    return null;
                }
                z6 = false;
                i8 = 1;
            }
        } else {
            z6 = false;
        }
        long j8 = -256204778801521550L;
        long j9 = 0;
        long j10 = -256204778801521550L;
        while (i8 < length) {
            int iB = a.b(str.charAt(i8), i7);
            if (iB < 0) {
                return null;
            }
            if (j9 < j10) {
                if (j10 == j8) {
                    j10 = j7 / ((long) i7);
                    if (j9 < j10) {
                    }
                }
                return null;
            }
            long j11 = j9 * ((long) i7);
            long j12 = iB;
            if (j11 < j7 + j12) {
                return null;
            }
            j9 = j11 - j12;
            i8++;
            j8 = -256204778801521550L;
        }
        return z6 ? Long.valueOf(j9) : Long.valueOf(-j9);
    }
}
