package kotlin.ranges;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import java.util.Iterator;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.ULong;
import kotlin.WasExperimental;
import kotlin.internal.UProgressionUtilKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.5")
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\n\b\u0017\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B!\b\u0000\u0012\u0006\u0010\u001f\u001a\u00020\u0002\u0012\u0006\u0010 \u001a\u00020\u0002\u0012\u0006\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b!\u0010\"J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0086\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u0017\u0010\u001e\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016\u0082\u0002\u0004\n\u0002\b!¨\u0006%"}, d2 = {"Lkotlin/ranges/ULongProgression;", "", "Lkotlin/ULong;", "", "iterator", "()Ljava/util/Iterator;", "", "isEmpty", "()Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "b", "J", "e", "()J", DirectionsCriteria.SOURCE_FIRST, "f0", "g", DirectionsCriteria.DESTINATION_LAST, "", "g0", "getStep", "step", TtmlNode.START, "endInclusive", "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "h0", "Companion", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
@WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
public class ULongProgression implements Iterable<ULong>, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long first;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    private final long last;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    private final long step;

    public /* synthetic */ ULongProgression(long j7, long j8, long j9, DefaultConstructorMarker defaultConstructorMarker) {
        this(j7, j8, j9);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getFirst() {
        return this.first;
    }

    public boolean equals(Object other) {
        if (other instanceof ULongProgression) {
            if (!isEmpty() || !((ULongProgression) other).isEmpty()) {
                ULongProgression uLongProgression = (ULongProgression) other;
                if (this.first != uLongProgression.first || this.last != uLongProgression.last || this.step != uLongProgression.step) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getLast() {
        return this.last;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j7 = this.first;
        int iB = ((int) ULong.b(j7 ^ ULong.b(j7 >>> 32))) * 31;
        long j8 = this.last;
        int iB2 = (iB + ((int) ULong.b(j8 ^ ULong.b(j8 >>> 32)))) * 31;
        long j9 = this.step;
        return iB2 + ((int) ((j9 >>> 32) ^ j9));
    }

    public boolean isEmpty() {
        long j7 = this.step;
        long j8 = this.first;
        long j9 = this.last;
        if (j7 > 0) {
            if (Long.compare(j8 ^ Long.MIN_VALUE, j9 ^ Long.MIN_VALUE) <= 0) {
                return false;
            }
        } else if (Long.compare(j8 ^ Long.MIN_VALUE, j9 ^ Long.MIN_VALUE) >= 0) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator<ULong> iterator() {
        return new f(this.first, this.last, this.step, null);
    }

    public String toString() {
        StringBuilder sb;
        long j7;
        if (this.step > 0) {
            sb = new StringBuilder();
            sb.append((Object) ULong.f(this.first));
            sb.append("..");
            sb.append((Object) ULong.f(this.last));
            sb.append(" step ");
            j7 = this.step;
        } else {
            sb = new StringBuilder();
            sb.append((Object) ULong.f(this.first));
            sb.append(" downTo ");
            sb.append((Object) ULong.f(this.last));
            sb.append(" step ");
            j7 = -this.step;
        }
        sb.append(j7);
        return sb.toString();
    }

    private ULongProgression(long j7, long j8, long j9) {
        if (j9 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (j9 == Long.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        this.first = j7;
        this.last = UProgressionUtilKt.c(j7, j8, j9);
        this.step = j9;
    }
}
