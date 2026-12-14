package kotlin;

import androidx.exifinterface.media.ExifInterface;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.search.result.SearchAddress;
import com.umeng.analytics.pro.bc;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0001*\u0006\b\u0001\u0010\u0002 \u0001*\u0006\b\u0002\u0010\u0003 \u00012\u00060\u0004j\u0002`\u0005B\u001f\u0012\u0006\u0010\u0018\u001a\u00028\u0000\u0012\u0006\u0010\u001b\u001a\u00028\u0001\u0012\u0006\u0010\u001e\u001a\u00028\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00028\u0001HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00028\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0018\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u0017\u0010\u001b\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u001e\u001a\u00028\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\n¨\u0006!"}, d2 = {"Lkotlin/Triple;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "toString", "()Ljava/lang/String;", "f", "()Ljava/lang/Object;", "g", bc.aM, "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/Object;", bc.aI, DirectionsCriteria.SOURCE_FIRST, "f0", "j", "second", "g0", "k", "third", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
public final /* data */ class Triple<A, B, C> implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Object first;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    private final Object second;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    private final Object third;

    public Triple(Object obj, Object obj2, Object obj3) {
        this.first = obj;
        this.second = obj2;
        this.third = obj3;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Triple)) {
            return false;
        }
        Triple triple = (Triple) other;
        return Intrinsics.e(this.first, triple.first) && Intrinsics.e(this.second, triple.second) && Intrinsics.e(this.third, triple.third);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Object getFirst() {
        return this.first;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Object getSecond() {
        return this.second;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Object getThird() {
        return this.third;
    }

    public int hashCode() {
        Object obj = this.first;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.second;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.third;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final Object i() {
        return this.first;
    }

    public final Object j() {
        return this.second;
    }

    public final Object k() {
        return this.third;
    }

    public String toString() {
        return '(' + this.first + SearchAddress.SEPARATOR + this.second + SearchAddress.SEPARATOR + this.third + ')';
    }
}
