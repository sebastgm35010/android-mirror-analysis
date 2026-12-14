package kotlin.ranges;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u001c2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00020\u00030\u0004:\u0001\u001dB\u0017\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001e"}, d2 = {"Lkotlin/ranges/LongRange;", "Lkotlin/ranges/LongProgression;", "Lkotlin/ranges/ClosedRange;", "", "Lkotlin/ranges/OpenEndRange;", EasyDriveProp.VALUE, "", "o", "(J)Z", "isEmpty", "()Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "B", "()Ljava/lang/Long;", TtmlNode.START, "p", "endInclusive", "<init>", "(JJ)V", "i0", "Companion", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
public final class LongRange extends LongProgression implements ClosedRange<Long>, OpenEndRange<Long> {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final LongRange f49210j0 = new LongRange(1, 0);

    public LongRange(long j7, long j8) {
        super(j7, j8, 1L);
    }

    @Override // kotlin.ranges.ClosedRange
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public Long getStart() {
        return Long.valueOf(getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.ranges.ClosedRange
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return o(((Number) comparable).longValue());
    }

    @Override // kotlin.ranges.LongProgression
    public boolean equals(Object other) {
        if (other instanceof LongRange) {
            if (!isEmpty() || !((LongRange) other).isEmpty()) {
                LongRange longRange = (LongRange) other;
                if (getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String() != longRange.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String() || getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String() != longRange.getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String()) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kotlin.ranges.LongProgression
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (int) ((((long) 31) * (getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String() ^ (getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String() >>> 32))) + (getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String() ^ (getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String() >>> 32)));
    }

    @Override // kotlin.ranges.LongProgression
    public boolean isEmpty() {
        return getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String() > getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String();
    }

    public boolean o(long value) {
        return getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String() <= value && value <= getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String();
    }

    @Override // kotlin.ranges.ClosedRange
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Long getEndInclusive() {
        return Long.valueOf(getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String());
    }

    @Override // kotlin.ranges.LongProgression
    public String toString() {
        return getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String() + ".." + getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String();
    }
}
