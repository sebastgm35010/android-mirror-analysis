package kotlin.internal;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.ULong;
import z0.c;
import z0.d;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\u001a'\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0004\u001a'\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0002\u0010\u0006\u001a'\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\u0004\u001a'\u0010\u0003\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0003\u0010\u0006¨\u0006\r"}, d2 = {"Lkotlin/UInt;", bc.aB, "b", bc.aL, "(III)I", "Lkotlin/ULong;", "(JJJ)J", TtmlNode.START, TtmlNode.END, "", "step", "d", "", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0})
public final class UProgressionUtilKt {
    private static final int a(int i7, int i8, int i9) {
        int iA = c.a(i7, i9);
        int iA2 = c.a(i8, i9);
        int iCompare = Integer.compare(iA ^ Integer.MIN_VALUE, iA2 ^ Integer.MIN_VALUE);
        int iB = UInt.b(iA - iA2);
        return iCompare >= 0 ? iB : UInt.b(iB + i9);
    }

    private static final long b(long j7, long j8, long j9) {
        long jA = d.a(j7, j9);
        long jA2 = d.a(j8, j9);
        int iCompare = Long.compare(jA ^ Long.MIN_VALUE, jA2 ^ Long.MIN_VALUE);
        long jB = ULong.b(jA - jA2);
        return iCompare >= 0 ? jB : ULong.b(jB + j9);
    }

    public static final long c(long j7, long j8, long j9) {
        if (j9 > 0) {
            return Long.compare(j7 ^ Long.MIN_VALUE, j8 ^ Long.MIN_VALUE) >= 0 ? j8 : ULong.b(j8 - b(j8, j7, ULong.b(j9)));
        }
        if (j9 < 0) {
            return Long.compare(j7 ^ Long.MIN_VALUE, j8 ^ Long.MIN_VALUE) <= 0 ? j8 : ULong.b(j8 + b(j7, j8, ULong.b(-j9)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    public static final int d(int i7, int i8, int i9) {
        if (i9 > 0) {
            return Integer.compare(i7 ^ Integer.MIN_VALUE, i8 ^ Integer.MIN_VALUE) >= 0 ? i8 : UInt.b(i8 - a(i8, i7, UInt.b(i9)));
        }
        if (i9 < 0) {
            return Integer.compare(i7 ^ Integer.MIN_VALUE, i8 ^ Integer.MIN_VALUE) <= 0 ? i8 : UInt.b(i8 + a(i7, i8, UInt.b(-i9)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }
}
