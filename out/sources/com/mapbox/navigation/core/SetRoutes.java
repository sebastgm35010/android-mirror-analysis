package com.mapbox.navigation.core;

import com.mapbox.navigation.core.internal.RouteProgressData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0006\t\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/core/SetRoutes;", "", "()V", "Alternatives", "CleanUp", "NewRoutes", "RefreshRoutes", "Reorder", "Reroute", "Lcom/mapbox/navigation/core/SetRoutes$CleanUp;", "Lcom/mapbox/navigation/core/SetRoutes$NewRoutes;", "Lcom/mapbox/navigation/core/SetRoutes$Reroute;", "Lcom/mapbox/navigation/core/SetRoutes$Alternatives;", "Lcom/mapbox/navigation/core/SetRoutes$Reorder;", "Lcom/mapbox/navigation/core/SetRoutes$RefreshRoutes;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class SetRoutes {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/core/SetRoutes$Alternatives;", "Lcom/mapbox/navigation/core/SetRoutes;", "legIndex", "", "(I)V", "getLegIndex", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class Alternatives extends SetRoutes {
        private final int legIndex;

        public Alternatives(int i7) {
            super(null);
            this.legIndex = i7;
        }

        public static /* synthetic */ Alternatives copy$default(Alternatives alternatives, int i7, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                i7 = alternatives.legIndex;
            }
            return alternatives.copy(i7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getLegIndex() {
            return this.legIndex;
        }

        @NotNull
        public final Alternatives copy(int legIndex) {
            return new Alternatives(legIndex);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Alternatives) && this.legIndex == ((Alternatives) other).legIndex;
        }

        public final int getLegIndex() {
            return this.legIndex;
        }

        public int hashCode() {
            return Integer.hashCode(this.legIndex);
        }

        @NotNull
        public String toString() {
            return "Alternatives(legIndex=" + this.legIndex + ')';
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/navigation/core/SetRoutes$CleanUp;", "Lcom/mapbox/navigation/core/SetRoutes;", "()V", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class CleanUp extends SetRoutes {

        @NotNull
        public static final CleanUp INSTANCE = new CleanUp();

        private CleanUp() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/core/SetRoutes$NewRoutes;", "Lcom/mapbox/navigation/core/SetRoutes;", "legIndex", "", "(I)V", "getLegIndex", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class NewRoutes extends SetRoutes {
        private final int legIndex;

        public NewRoutes(int i7) {
            super(null);
            this.legIndex = i7;
        }

        public static /* synthetic */ NewRoutes copy$default(NewRoutes newRoutes, int i7, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                i7 = newRoutes.legIndex;
            }
            return newRoutes.copy(i7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getLegIndex() {
            return this.legIndex;
        }

        @NotNull
        public final NewRoutes copy(int legIndex) {
            return new NewRoutes(legIndex);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NewRoutes) && this.legIndex == ((NewRoutes) other).legIndex;
        }

        public final int getLegIndex() {
            return this.legIndex;
        }

        public int hashCode() {
            return Integer.hashCode(this.legIndex);
        }

        @NotNull
        public String toString() {
            return "NewRoutes(legIndex=" + this.legIndex + ')';
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/core/SetRoutes$RefreshRoutes;", "Lcom/mapbox/navigation/core/SetRoutes;", "routeProgressData", "Lcom/mapbox/navigation/core/internal/RouteProgressData;", "(Lcom/mapbox/navigation/core/internal/RouteProgressData;)V", "getRouteProgressData", "()Lcom/mapbox/navigation/core/internal/RouteProgressData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class RefreshRoutes extends SetRoutes {

        @NotNull
        private final RouteProgressData routeProgressData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RefreshRoutes(@NotNull RouteProgressData routeProgressData) {
            super(null);
            Intrinsics.j(routeProgressData, "routeProgressData");
            this.routeProgressData = routeProgressData;
        }

        public static /* synthetic */ RefreshRoutes copy$default(RefreshRoutes refreshRoutes, RouteProgressData routeProgressData, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                routeProgressData = refreshRoutes.routeProgressData;
            }
            return refreshRoutes.copy(routeProgressData);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RouteProgressData getRouteProgressData() {
            return this.routeProgressData;
        }

        @NotNull
        public final RefreshRoutes copy(@NotNull RouteProgressData routeProgressData) {
            Intrinsics.j(routeProgressData, "routeProgressData");
            return new RefreshRoutes(routeProgressData);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RefreshRoutes) && Intrinsics.e(this.routeProgressData, ((RefreshRoutes) other).routeProgressData);
        }

        @NotNull
        public final RouteProgressData getRouteProgressData() {
            return this.routeProgressData;
        }

        public int hashCode() {
            return this.routeProgressData.hashCode();
        }

        @NotNull
        public String toString() {
            return "RefreshRoutes(routeProgressData=" + this.routeProgressData + ')';
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/core/SetRoutes$Reorder;", "Lcom/mapbox/navigation/core/SetRoutes;", "legIndex", "", "(I)V", "getLegIndex", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class Reorder extends SetRoutes {
        private final int legIndex;

        public Reorder(int i7) {
            super(null);
            this.legIndex = i7;
        }

        public static /* synthetic */ Reorder copy$default(Reorder reorder, int i7, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                i7 = reorder.legIndex;
            }
            return reorder.copy(i7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getLegIndex() {
            return this.legIndex;
        }

        @NotNull
        public final Reorder copy(int legIndex) {
            return new Reorder(legIndex);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Reorder) && this.legIndex == ((Reorder) other).legIndex;
        }

        public final int getLegIndex() {
            return this.legIndex;
        }

        public int hashCode() {
            return Integer.hashCode(this.legIndex);
        }

        @NotNull
        public String toString() {
            return "Reorder(legIndex=" + this.legIndex + ')';
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/core/SetRoutes$Reroute;", "Lcom/mapbox/navigation/core/SetRoutes;", "legIndex", "", "(I)V", "getLegIndex", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class Reroute extends SetRoutes {
        private final int legIndex;

        public Reroute(int i7) {
            super(null);
            this.legIndex = i7;
        }

        public static /* synthetic */ Reroute copy$default(Reroute reroute, int i7, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                i7 = reroute.legIndex;
            }
            return reroute.copy(i7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getLegIndex() {
            return this.legIndex;
        }

        @NotNull
        public final Reroute copy(int legIndex) {
            return new Reroute(legIndex);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Reroute) && this.legIndex == ((Reroute) other).legIndex;
        }

        public final int getLegIndex() {
            return this.legIndex;
        }

        public int hashCode() {
            return Integer.hashCode(this.legIndex);
        }

        @NotNull
        public String toString() {
            return "Reroute(legIndex=" + this.legIndex + ')';
        }
    }

    public /* synthetic */ SetRoutes(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SetRoutes() {
    }
}
