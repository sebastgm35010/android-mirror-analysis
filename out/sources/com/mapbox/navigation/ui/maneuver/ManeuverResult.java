package com.mapbox.navigation.ui.maneuver;

import com.mapbox.navigation.ui.maneuver.model.Maneuver;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/ManeuverResult;", "", "()V", "GetManeuverList", "GetManeuverListWithProgress", "Lcom/mapbox/navigation/ui/maneuver/ManeuverResult$GetManeuverList;", "Lcom/mapbox/navigation/ui/maneuver/ManeuverResult$GetManeuverListWithProgress;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class ManeuverResult {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/ManeuverResult$GetManeuverList;", "Lcom/mapbox/navigation/ui/maneuver/ManeuverResult;", "()V", "Failure", "Success", "Lcom/mapbox/navigation/ui/maneuver/ManeuverResult$GetManeuverList$Failure;", "Lcom/mapbox/navigation/ui/maneuver/ManeuverResult$GetManeuverList$Success;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static abstract class GetManeuverList extends ManeuverResult {

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/ManeuverResult$GetManeuverList$Failure;", "Lcom/mapbox/navigation/ui/maneuver/ManeuverResult$GetManeuverList;", "error", "", "(Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Failure extends GetManeuverList {

            @Nullable
            private final String error;

            public Failure(@Nullable String str) {
                super(null);
                this.error = str;
            }

            public static /* synthetic */ Failure copy$default(Failure failure, String str, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    str = failure.error;
                }
                return failure.copy(str);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getError() {
                return this.error;
            }

            @NotNull
            public final Failure copy(@Nullable String error) {
                return new Failure(error);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failure) && Intrinsics.e(this.error, ((Failure) other).error);
            }

            @Nullable
            public final String getError() {
                return this.error;
            }

            public int hashCode() {
                String str = this.error;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            @NotNull
            public String toString() {
                return "Failure(error=" + ((Object) this.error) + ')';
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/ManeuverResult$GetManeuverList$Success;", "Lcom/mapbox/navigation/ui/maneuver/ManeuverResult$GetManeuverList;", "maneuvers", "", "Lcom/mapbox/navigation/ui/maneuver/model/Maneuver;", "(Ljava/util/List;)V", "getManeuvers", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Success extends GetManeuverList {

            @NotNull
            private final List<Maneuver> maneuvers;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(@NotNull List<Maneuver> maneuvers) {
                super(null);
                Intrinsics.j(maneuvers, "maneuvers");
                this.maneuvers = maneuvers;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Success copy$default(Success success, List list, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    list = success.maneuvers;
                }
                return success.copy(list);
            }

            @NotNull
            public final List<Maneuver> component1() {
                return this.maneuvers;
            }

            @NotNull
            public final Success copy(@NotNull List<Maneuver> maneuvers) {
                Intrinsics.j(maneuvers, "maneuvers");
                return new Success(maneuvers);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.e(this.maneuvers, ((Success) other).maneuvers);
            }

            @NotNull
            public final List<Maneuver> getManeuvers() {
                return this.maneuvers;
            }

            public int hashCode() {
                return this.maneuvers.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(maneuvers=" + this.maneuvers + ')';
            }
        }

        public /* synthetic */ GetManeuverList(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private GetManeuverList() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/ManeuverResult$GetManeuverListWithProgress;", "Lcom/mapbox/navigation/ui/maneuver/ManeuverResult;", "()V", "Failure", "Success", "Lcom/mapbox/navigation/ui/maneuver/ManeuverResult$GetManeuverListWithProgress$Failure;", "Lcom/mapbox/navigation/ui/maneuver/ManeuverResult$GetManeuverListWithProgress$Success;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static abstract class GetManeuverListWithProgress extends ManeuverResult {

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/ManeuverResult$GetManeuverListWithProgress$Failure;", "Lcom/mapbox/navigation/ui/maneuver/ManeuverResult$GetManeuverListWithProgress;", "error", "", "(Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Failure extends GetManeuverListWithProgress {

            @Nullable
            private final String error;

            public Failure(@Nullable String str) {
                super(null);
                this.error = str;
            }

            public static /* synthetic */ Failure copy$default(Failure failure, String str, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    str = failure.error;
                }
                return failure.copy(str);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getError() {
                return this.error;
            }

            @NotNull
            public final Failure copy(@Nullable String error) {
                return new Failure(error);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failure) && Intrinsics.e(this.error, ((Failure) other).error);
            }

            @Nullable
            public final String getError() {
                return this.error;
            }

            public int hashCode() {
                String str = this.error;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            @NotNull
            public String toString() {
                return "Failure(error=" + ((Object) this.error) + ')';
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/ManeuverResult$GetManeuverListWithProgress$Success;", "Lcom/mapbox/navigation/ui/maneuver/ManeuverResult$GetManeuverListWithProgress;", "maneuvers", "", "Lcom/mapbox/navigation/ui/maneuver/model/Maneuver;", "(Ljava/util/List;)V", "getManeuvers", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Success extends GetManeuverListWithProgress {

            @NotNull
            private final List<Maneuver> maneuvers;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(@NotNull List<Maneuver> maneuvers) {
                super(null);
                Intrinsics.j(maneuvers, "maneuvers");
                this.maneuvers = maneuvers;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Success copy$default(Success success, List list, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    list = success.maneuvers;
                }
                return success.copy(list);
            }

            @NotNull
            public final List<Maneuver> component1() {
                return this.maneuvers;
            }

            @NotNull
            public final Success copy(@NotNull List<Maneuver> maneuvers) {
                Intrinsics.j(maneuvers, "maneuvers");
                return new Success(maneuvers);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.e(this.maneuvers, ((Success) other).maneuvers);
            }

            @NotNull
            public final List<Maneuver> getManeuvers() {
                return this.maneuvers;
            }

            public int hashCode() {
                return this.maneuvers.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(maneuvers=" + this.maneuvers + ')';
            }
        }

        public /* synthetic */ GetManeuverListWithProgress(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private GetManeuverListWithProgress() {
            super(null);
        }
    }

    public /* synthetic */ ManeuverResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ManeuverResult() {
    }
}
