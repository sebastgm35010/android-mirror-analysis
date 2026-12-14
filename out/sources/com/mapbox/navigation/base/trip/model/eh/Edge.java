package com.mapbox.navigation.base.trip.model.eh;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.HttpConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.mapbox.navigation.base.trip.model.eh.EHorizonEdge, reason: from toString */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B-\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\t¢\u0006\u0002\u0010\nJ\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0006\u0010\u0018\u001a\u00020\u0014J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/eh/EHorizonEdge;", "", "id", "", HttpConstants.LEVEL, "", "probability", "", "out", "", "(JBDLjava/util/List;)V", "getId", "()J", "getLevel", "()B", "getOut", "()Ljava/util/List;", "getProbability", "()D", "equals", "", "other", "hashCode", "", "isMpp", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Edge {
    private final long id;
    private final byte level;

    @NotNull
    private final List<Edge> out;
    private final double probability;

    public Edge(long j7, byte b7, double d7, @NotNull List<Edge> out) {
        Intrinsics.j(out, "out");
        this.id = j7;
        this.level = b7;
        this.probability = d7;
        this.out = out;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(Edge.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.eh.EHorizonEdge");
        }
        Edge edge = (Edge) other;
        return this.id == edge.id && this.level == edge.level && this.probability == edge.probability && Intrinsics.e(this.out, edge.out);
    }

    public final long getId() {
        return this.id;
    }

    public final byte getLevel() {
        return this.level;
    }

    @NotNull
    public final List<Edge> getOut() {
        return this.out;
    }

    public final double getProbability() {
        return this.probability;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.id) * 31) + this.level) * 31) + Double.hashCode(this.probability)) * 31) + this.out.hashCode();
    }

    public final boolean isMpp() {
        return this.level == 0;
    }

    @NotNull
    public String toString() {
        return "Edge(id=" + this.id + ", level=" + ((int) this.level) + ", probability=" + this.probability + ", out=" + this.out + ')';
    }
}
