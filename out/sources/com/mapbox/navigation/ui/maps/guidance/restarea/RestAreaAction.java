package com.mapbox.navigation.ui.maps.guidance.restarea;

import com.mapbox.api.directions.v5.models.BannerInstructions;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.ResourceLoadError;
import com.mapbox.common.ResourceLoadResult;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.ui.maps.guidance.restarea.model.MapboxRestAreaOptions;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/restarea/RestAreaAction;", "", "()V", "CheckRestAreaMapAvailability", "CheckUpcomingRestStop", "ParseSvgToBitmap", "PrepareRestAreaMapRequest", "ProcessRestAreaMapResponse", "Lcom/mapbox/navigation/ui/maps/guidance/restarea/RestAreaAction$CheckRestAreaMapAvailability;", "Lcom/mapbox/navigation/ui/maps/guidance/restarea/RestAreaAction$CheckUpcomingRestStop;", "Lcom/mapbox/navigation/ui/maps/guidance/restarea/RestAreaAction$PrepareRestAreaMapRequest;", "Lcom/mapbox/navigation/ui/maps/guidance/restarea/RestAreaAction$ProcessRestAreaMapResponse;", "Lcom/mapbox/navigation/ui/maps/guidance/restarea/RestAreaAction$ParseSvgToBitmap;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class RestAreaAction {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/restarea/RestAreaAction$CheckRestAreaMapAvailability;", "Lcom/mapbox/navigation/ui/maps/guidance/restarea/RestAreaAction;", "instructions", "Lcom/mapbox/api/directions/v5/models/BannerInstructions;", "(Lcom/mapbox/api/directions/v5/models/BannerInstructions;)V", "getInstructions", "()Lcom/mapbox/api/directions/v5/models/BannerInstructions;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class CheckRestAreaMapAvailability extends RestAreaAction {

        @NotNull
        private final BannerInstructions instructions;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckRestAreaMapAvailability(@NotNull BannerInstructions instructions) {
            super(null);
            Intrinsics.j(instructions, "instructions");
            this.instructions = instructions;
        }

        public static /* synthetic */ CheckRestAreaMapAvailability copy$default(CheckRestAreaMapAvailability checkRestAreaMapAvailability, BannerInstructions bannerInstructions, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                bannerInstructions = checkRestAreaMapAvailability.instructions;
            }
            return checkRestAreaMapAvailability.copy(bannerInstructions);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final BannerInstructions getInstructions() {
            return this.instructions;
        }

        @NotNull
        public final CheckRestAreaMapAvailability copy(@NotNull BannerInstructions instructions) {
            Intrinsics.j(instructions, "instructions");
            return new CheckRestAreaMapAvailability(instructions);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CheckRestAreaMapAvailability) && Intrinsics.e(this.instructions, ((CheckRestAreaMapAvailability) other).instructions);
        }

        @NotNull
        public final BannerInstructions getInstructions() {
            return this.instructions;
        }

        public int hashCode() {
            return this.instructions.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckRestAreaMapAvailability(instructions=" + this.instructions + ')';
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/restarea/RestAreaAction$CheckUpcomingRestStop;", "Lcom/mapbox/navigation/ui/maps/guidance/restarea/RestAreaAction;", "routeProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "(Lcom/mapbox/navigation/base/trip/model/RouteProgress;)V", "getRouteProgress", "()Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class CheckUpcomingRestStop extends RestAreaAction {

        @NotNull
        private final RouteProgress routeProgress;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckUpcomingRestStop(@NotNull RouteProgress routeProgress) {
            super(null);
            Intrinsics.j(routeProgress, "routeProgress");
            this.routeProgress = routeProgress;
        }

        public static /* synthetic */ CheckUpcomingRestStop copy$default(CheckUpcomingRestStop checkUpcomingRestStop, RouteProgress routeProgress, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                routeProgress = checkUpcomingRestStop.routeProgress;
            }
            return checkUpcomingRestStop.copy(routeProgress);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RouteProgress getRouteProgress() {
            return this.routeProgress;
        }

        @NotNull
        public final CheckUpcomingRestStop copy(@NotNull RouteProgress routeProgress) {
            Intrinsics.j(routeProgress, "routeProgress");
            return new CheckUpcomingRestStop(routeProgress);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CheckUpcomingRestStop) && Intrinsics.e(this.routeProgress, ((CheckUpcomingRestStop) other).routeProgress);
        }

        @NotNull
        public final RouteProgress getRouteProgress() {
            return this.routeProgress;
        }

        public int hashCode() {
            return this.routeProgress.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckUpcomingRestStop(routeProgress=" + this.routeProgress + ')';
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/restarea/RestAreaAction$ParseSvgToBitmap;", "Lcom/mapbox/navigation/ui/maps/guidance/restarea/RestAreaAction;", "svg", "", "options", "Lcom/mapbox/navigation/ui/maps/guidance/restarea/model/MapboxRestAreaOptions;", "([BLcom/mapbox/navigation/ui/maps/guidance/restarea/model/MapboxRestAreaOptions;)V", "getOptions", "()Lcom/mapbox/navigation/ui/maps/guidance/restarea/model/MapboxRestAreaOptions;", "getSvg", "()[B", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class ParseSvgToBitmap extends RestAreaAction {

        @NotNull
        private final MapboxRestAreaOptions options;

        @NotNull
        private final byte[] svg;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ParseSvgToBitmap(@NotNull byte[] svg, @NotNull MapboxRestAreaOptions options) {
            super(null);
            Intrinsics.j(svg, "svg");
            Intrinsics.j(options, "options");
            this.svg = svg;
            this.options = options;
        }

        public static /* synthetic */ ParseSvgToBitmap copy$default(ParseSvgToBitmap parseSvgToBitmap, byte[] bArr, MapboxRestAreaOptions mapboxRestAreaOptions, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                bArr = parseSvgToBitmap.svg;
            }
            if ((i7 & 2) != 0) {
                mapboxRestAreaOptions = parseSvgToBitmap.options;
            }
            return parseSvgToBitmap.copy(bArr, mapboxRestAreaOptions);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte[] getSvg() {
            return this.svg;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MapboxRestAreaOptions getOptions() {
            return this.options;
        }

        @NotNull
        public final ParseSvgToBitmap copy(@NotNull byte[] svg, @NotNull MapboxRestAreaOptions options) {
            Intrinsics.j(svg, "svg");
            Intrinsics.j(options, "options");
            return new ParseSvgToBitmap(svg, options);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.e(ParseSvgToBitmap.class, other == null ? null : other.getClass())) {
                return false;
            }
            if (other == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maps.guidance.restarea.RestAreaAction.ParseSvgToBitmap");
            }
            ParseSvgToBitmap parseSvgToBitmap = (ParseSvgToBitmap) other;
            return Arrays.equals(this.svg, parseSvgToBitmap.svg) && Intrinsics.e(this.options, parseSvgToBitmap.options);
        }

        @NotNull
        public final MapboxRestAreaOptions getOptions() {
            return this.options;
        }

        @NotNull
        public final byte[] getSvg() {
            return this.svg;
        }

        public int hashCode() {
            return (Arrays.hashCode(this.svg) * 31) + this.options.hashCode();
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("ParseSvgToBitmap(svg=");
            String string = Arrays.toString(this.svg);
            Intrinsics.i(string, "java.util.Arrays.toString(this)");
            sb.append(string);
            sb.append(", options=");
            sb.append(this.options);
            sb.append(')');
            return sb.toString();
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/restarea/RestAreaAction$PrepareRestAreaMapRequest;", "Lcom/mapbox/navigation/ui/maps/guidance/restarea/RestAreaAction;", "sapaMapUrl", "", "(Ljava/lang/String;)V", "getSapaMapUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class PrepareRestAreaMapRequest extends RestAreaAction {

        @NotNull
        private final String sapaMapUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PrepareRestAreaMapRequest(@NotNull String sapaMapUrl) {
            super(null);
            Intrinsics.j(sapaMapUrl, "sapaMapUrl");
            this.sapaMapUrl = sapaMapUrl;
        }

        public static /* synthetic */ PrepareRestAreaMapRequest copy$default(PrepareRestAreaMapRequest prepareRestAreaMapRequest, String str, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = prepareRestAreaMapRequest.sapaMapUrl;
            }
            return prepareRestAreaMapRequest.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSapaMapUrl() {
            return this.sapaMapUrl;
        }

        @NotNull
        public final PrepareRestAreaMapRequest copy(@NotNull String sapaMapUrl) {
            Intrinsics.j(sapaMapUrl, "sapaMapUrl");
            return new PrepareRestAreaMapRequest(sapaMapUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PrepareRestAreaMapRequest) && Intrinsics.e(this.sapaMapUrl, ((PrepareRestAreaMapRequest) other).sapaMapUrl);
        }

        @NotNull
        public final String getSapaMapUrl() {
            return this.sapaMapUrl;
        }

        public int hashCode() {
            return this.sapaMapUrl.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrepareRestAreaMapRequest(sapaMapUrl=" + this.sapaMapUrl + ')';
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/restarea/RestAreaAction$ProcessRestAreaMapResponse;", "Lcom/mapbox/navigation/ui/maps/guidance/restarea/RestAreaAction;", "response", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/common/ResourceLoadError;", "Lcom/mapbox/common/ResourceLoadResult;", "(Lcom/mapbox/bindgen/Expected;)V", "getResponse", "()Lcom/mapbox/bindgen/Expected;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class ProcessRestAreaMapResponse extends RestAreaAction {

        @NotNull
        private final Expected<ResourceLoadError, ResourceLoadResult> response;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProcessRestAreaMapResponse(@NotNull Expected<ResourceLoadError, ResourceLoadResult> response) {
            super(null);
            Intrinsics.j(response, "response");
            this.response = response;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ProcessRestAreaMapResponse copy$default(ProcessRestAreaMapResponse processRestAreaMapResponse, Expected expected, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                expected = processRestAreaMapResponse.response;
            }
            return processRestAreaMapResponse.copy(expected);
        }

        @NotNull
        public final Expected<ResourceLoadError, ResourceLoadResult> component1() {
            return this.response;
        }

        @NotNull
        public final ProcessRestAreaMapResponse copy(@NotNull Expected<ResourceLoadError, ResourceLoadResult> response) {
            Intrinsics.j(response, "response");
            return new ProcessRestAreaMapResponse(response);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProcessRestAreaMapResponse) && Intrinsics.e(this.response, ((ProcessRestAreaMapResponse) other).response);
        }

        @NotNull
        public final Expected<ResourceLoadError, ResourceLoadResult> getResponse() {
            return this.response;
        }

        public int hashCode() {
            return this.response.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProcessRestAreaMapResponse(response=" + this.response + ')';
        }
    }

    public /* synthetic */ RestAreaAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private RestAreaAction() {
    }
}
