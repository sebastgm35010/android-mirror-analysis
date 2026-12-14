package com.mapbox.navigation.base.trip.model.eh;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B-\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0002\u0010\tJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/eh/EHorizonGraphPath;", "", "edges", "", "", "percentAlongBegin", "", "percentAlongEnd", "length", "(Ljava/util/List;DDD)V", "getEdges", "()Ljava/util/List;", "getLength", "()D", "getPercentAlongBegin", "getPercentAlongEnd", "equals", "", "other", "hashCode", "", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class EHorizonGraphPath {

    @NotNull
    private final List<Long> edges;
    private final double length;
    private final double percentAlongBegin;
    private final double percentAlongEnd;

    public EHorizonGraphPath(@NotNull List<Long> edges, double d7, double d8, double d9) {
        Intrinsics.j(edges, "edges");
        this.edges = edges;
        this.percentAlongBegin = d7;
        this.percentAlongEnd = d8;
        this.length = d9;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(EHorizonGraphPath.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.eh.EHorizonGraphPath");
        }
        EHorizonGraphPath eHorizonGraphPath = (EHorizonGraphPath) other;
        return Intrinsics.e(this.edges, eHorizonGraphPath.edges) && this.percentAlongBegin == eHorizonGraphPath.percentAlongBegin && this.percentAlongEnd == eHorizonGraphPath.percentAlongEnd && this.length == eHorizonGraphPath.length;
    }

    @NotNull
    public final List<Long> getEdges() {
        return this.edges;
    }

    public final double getLength() {
        return this.length;
    }

    public final double getPercentAlongBegin() {
        return this.percentAlongBegin;
    }

    public final double getPercentAlongEnd() {
        return this.percentAlongEnd;
    }

    public int hashCode() {
        return (((((this.edges.hashCode() * 31) + Double.hashCode(this.percentAlongBegin)) * 31) + Double.hashCode(this.percentAlongEnd)) * 31) + Double.hashCode(this.length);
    }

    @NotNull
    public String toString() {
        return "EHorizonGraphPath(edges=" + this.edges + ", percentAlongBegin=" + this.percentAlongBegin + ", percentAlongEnd=" + this.percentAlongEnd + ", length=" + this.length + ')';
    }
}
