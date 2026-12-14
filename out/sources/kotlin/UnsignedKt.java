package kotlin;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.umeng.analytics.pro.bc;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "v1", "v2", bc.aB, "(II)I", "", "b", "(JJ)I", EasyDriveProp.VALUE, TtmlNode.RUBY_BASE, "", bc.aL, "(JI)Ljava/lang/String;", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0})
@JvmName(name = "UnsignedKt")
public final class UnsignedKt {
    public static final int a(int i7, int i8) {
        return Intrinsics.l(i7 ^ Integer.MIN_VALUE, i8 ^ Integer.MIN_VALUE);
    }

    public static final int b(long j7, long j8) {
        return Intrinsics.m(j7 ^ Long.MIN_VALUE, j8 ^ Long.MIN_VALUE);
    }

    public static final String c(long j7, int i7) {
        if (j7 >= 0) {
            String string = Long.toString(j7, kotlin.text.a.a(i7));
            Intrinsics.i(string, "toString(...)");
            return string;
        }
        long j8 = i7;
        long j9 = ((j7 >>> 1) / j8) << 1;
        long j10 = j7 - (j9 * j8);
        if (j10 >= j8) {
            j10 -= j8;
            j9++;
        }
        StringBuilder sb = new StringBuilder();
        String string2 = Long.toString(j9, kotlin.text.a.a(i7));
        Intrinsics.i(string2, "toString(...)");
        sb.append(string2);
        String string3 = Long.toString(j10, kotlin.text.a.a(i7));
        Intrinsics.i(string3, "toString(...)");
        sb.append(string3);
        return sb.toString();
    }
}
