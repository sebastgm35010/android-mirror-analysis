package com.mapbox.navigation.ui.maneuver.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/Lane;", "", "allLanes", "", "Lcom/mapbox/navigation/ui/maneuver/model/LaneIndicator;", "(Ljava/util/List;)V", "getAllLanes", "()Ljava/util/List;", "equals", "", "other", "hashCode", "", "toString", "", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Lane {

    @NotNull
    private final List<LaneIndicator> allLanes;

    /* JADX WARN: Multi-variable type inference failed */
    public Lane() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(Lane.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other != null) {
            return Intrinsics.e(this.allLanes, ((Lane) other).allLanes);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maneuver.model.Lane");
    }

    @NotNull
    public final List<LaneIndicator> getAllLanes() {
        return this.allLanes;
    }

    public int hashCode() {
        return this.allLanes.hashCode();
    }

    @NotNull
    public String toString() {
        return "Lane(allLanes=" + this.allLanes + ')';
    }

    public Lane(@NotNull List<LaneIndicator> allLanes) {
        Intrinsics.j(allLanes, "allLanes");
        this.allLanes = allLanes;
    }

    public /* synthetic */ Lane(List list, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? f.k() : list);
    }
}
