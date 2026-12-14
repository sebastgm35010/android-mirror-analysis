package kotlin.random;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.mapbox.search.result.SearchAddress;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lkotlin/random/Random;", "Lkotlin/ranges/IntRange;", "range", "", "d", "(Lkotlin/random/Random;Lkotlin/ranges/IntRange;)I", EasyDriveProp.VALUE, bc.aL, "(I)I", "bitCount", "e", "(II)I", TypedValues.TransitionType.S_FROM, "until", "", "b", "(II)V", "", "", bc.aB, "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nRandom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Random.kt\nkotlin/random/RandomKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,383:1\n1#2:384\n*E\n"})
public final class RandomKt {
    public static final String a(Object from, Object until) {
        Intrinsics.j(from, "from");
        Intrinsics.j(until, "until");
        return "Random range is empty: [" + from + SearchAddress.SEPARATOR + until + ").";
    }

    public static final void b(int i7, int i8) {
        if (i8 <= i7) {
            throw new IllegalArgumentException(a(Integer.valueOf(i7), Integer.valueOf(i8)).toString());
        }
    }

    public static final int c(int i7) {
        return 31 - Integer.numberOfLeadingZeros(i7);
    }

    public static final int d(Random random, IntRange range) {
        Intrinsics.j(random, "<this>");
        Intrinsics.j(range, "range");
        if (!range.isEmpty()) {
            if (range.getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String() < Integer.MAX_VALUE) {
                return random.i(range.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String(), range.getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String() + 1);
            }
            return range.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String() > Integer.MIN_VALUE ? random.i(range.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String() - 1, range.getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String()) + 1 : random.h();
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + range);
    }

    public static final int e(int i7, int i8) {
        return (i7 >>> (32 - i8)) & ((-i8) >> 31);
    }
}
