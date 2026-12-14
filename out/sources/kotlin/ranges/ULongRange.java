package kotlin.ranges;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.umeng.analytics.pro.bc;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.ULong;
import kotlin.WasExperimental;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.5")
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u0000 \u001c2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00020\u00030\u0004:\u0001\u001dB\u0017\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0017\u001a\u00020\u00038VX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0019\u001a\u00020\u00038VX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016\u0082\u0002\u0004\n\u0002\b!¨\u0006\u001e"}, d2 = {"Lkotlin/ranges/ULongRange;", "Lkotlin/ranges/ULongProgression;", "Lkotlin/ranges/ClosedRange;", "Lkotlin/ULong;", "Lkotlin/ranges/OpenEndRange;", EasyDriveProp.VALUE, "", bc.aM, "(J)Z", "isEmpty", "()Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "o", "()J", TtmlNode.START, "n", "endInclusive", "<init>", "(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "i0", "Companion", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
@WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
public final class ULongRange extends ULongProgression implements ClosedRange<ULong>, OpenEndRange<ULong> {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final ULongRange f49222j0 = new ULongRange(-1, 0, null);

    public /* synthetic */ ULongRange(long j7, long j8, DefaultConstructorMarker defaultConstructorMarker) {
        this(j7, j8);
    }

    @Override // kotlin.ranges.ClosedRange
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return h(((ULong) comparable).getData());
    }

    @Override // kotlin.ranges.ULongProgression
    public boolean equals(Object other) {
        if (other instanceof ULongRange) {
            if (!isEmpty() || !((ULongRange) other).isEmpty()) {
                ULongRange uLongRange = (ULongRange) other;
                if (getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String() != uLongRange.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String() || getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String() != uLongRange.getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String()) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kotlin.ranges.ClosedRange
    public /* bridge */ /* synthetic */ Comparable getEndInclusive() {
        return ULong.a(n());
    }

    @Override // kotlin.ranges.ClosedRange
    public /* bridge */ /* synthetic */ Comparable getStart() {
        return ULong.a(o());
    }

    public boolean h(long value) {
        return Long.compare(getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String() ^ Long.MIN_VALUE, value ^ Long.MIN_VALUE) <= 0 && Long.compare(value ^ Long.MIN_VALUE, getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String() ^ Long.MIN_VALUE) <= 0;
    }

    @Override // kotlin.ranges.ULongProgression
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((int) ULong.b(getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String() ^ ULong.b(getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String() >>> 32))) * 31) + ((int) ULong.b(getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String() ^ ULong.b(getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String() >>> 32)));
    }

    @Override // kotlin.ranges.ULongProgression
    public boolean isEmpty() {
        return Long.compare(getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String() ^ Long.MIN_VALUE, getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String() ^ Long.MIN_VALUE) > 0;
    }

    public long n() {
        return getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String();
    }

    public long o() {
        return getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
    }

    @Override // kotlin.ranges.ULongProgression
    public String toString() {
        return ((Object) ULong.f(getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String())) + ".." + ((Object) ULong.f(getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String()));
    }

    private ULongRange(long j7, long j8) {
        super(j7, j8, 1L, null);
    }
}
