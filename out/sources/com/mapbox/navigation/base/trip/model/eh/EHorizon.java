package com.mapbox.navigation.base.trip.model.eh;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.e;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tJ\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u001c\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000e0\u000eJ\u001c\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000e0\u000e2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u001a\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000e0\u000e2\u0006\u0010\b\u001a\u00020\tJ\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/eh/EHorizon;", "", TtmlNode.START, "Lcom/mapbox/navigation/base/trip/model/eh/EHorizonEdge;", "(Lcom/mapbox/navigation/base/trip/model/eh/EHorizonEdge;)V", "getStart", "()Lcom/mapbox/navigation/base/trip/model/eh/EHorizonEdge;", "current", "position", "Lcom/mapbox/navigation/base/trip/model/eh/EHorizonPosition;", "equals", "", "other", "getChildEdges", "", "", "edge", "hashCode", "", "mpp", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class EHorizon {

    @NotNull
    private final Edge start;

    public EHorizon(@NotNull Edge start) {
        Intrinsics.j(start, "start");
        this.start = start;
    }

    private final List<List<Edge>> getChildEdges(Edge edge) {
        List<Edge> out = edge.getOut();
        ArrayList arrayList = new ArrayList();
        for (Object obj : out) {
            if (((Edge) obj).isMpp()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return e.e(f.q(edge));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = getChildEdges((Edge) it.next()).iterator();
            while (it2.hasNext()) {
                List list = (List) it2.next();
                list.add(0, edge);
                arrayList2.add(list);
            }
        }
        return arrayList2;
    }

    @NotNull
    public final Edge current(@NotNull EHorizonPosition position) {
        Intrinsics.j(position, "position");
        LinkedList linkedList = new LinkedList();
        linkedList.push(this.start);
        while (!linkedList.isEmpty()) {
            Object objPoll = linkedList.poll();
            Intrinsics.g(objPoll);
            Edge edge = (Edge) objPoll;
            if (edge.getId() == position.getEHorizonGraphPosition().getEdgeId()) {
                return edge;
            }
            List<Edge> out = edge.getOut();
            ArrayList arrayList = new ArrayList();
            for (Object obj : out) {
                if (((Edge) obj).isMpp()) {
                    arrayList.add(obj);
                }
            }
            linkedList.addAll(arrayList);
        }
        throw new IllegalArgumentException(Intrinsics.s("No edge with id ", Long.valueOf(position.getEHorizonGraphPosition().getEdgeId())));
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(EHorizon.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other != null) {
            return Intrinsics.e(this.start, ((EHorizon) other).start);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.eh.EHorizon");
    }

    @NotNull
    public final Edge getStart() {
        return this.start;
    }

    public int hashCode() {
        return this.start.hashCode();
    }

    @NotNull
    public final List<List<Edge>> mpp() {
        return mpp(this.start);
    }

    @NotNull
    public String toString() {
        return "EHorizon(start=" + this.start + ')';
    }

    @NotNull
    public final List<List<Edge>> mpp(@NotNull EHorizonPosition position) {
        Intrinsics.j(position, "position");
        return mpp(current(position));
    }

    private final List<List<Edge>> mpp(Edge start) {
        if (!start.isMpp()) {
            return f.k();
        }
        return getChildEdges(start);
    }
}
