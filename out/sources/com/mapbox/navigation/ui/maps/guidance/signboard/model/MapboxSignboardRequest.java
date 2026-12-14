package com.mapbox.navigation.ui.maps.guidance.signboard.model;

import com.mapbox.common.HttpRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/signboard/model/MapboxSignboardRequest;", "", "requestId", "", "httpRequest", "Lcom/mapbox/common/HttpRequest;", "(JLcom/mapbox/common/HttpRequest;)V", "getHttpRequest", "()Lcom/mapbox/common/HttpRequest;", "getRequestId", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class MapboxSignboardRequest {

    @NotNull
    private final HttpRequest httpRequest;
    private final long requestId;

    public MapboxSignboardRequest(long j7, @NotNull HttpRequest httpRequest) {
        Intrinsics.j(httpRequest, "httpRequest");
        this.requestId = j7;
        this.httpRequest = httpRequest;
    }

    public static /* synthetic */ MapboxSignboardRequest copy$default(MapboxSignboardRequest mapboxSignboardRequest, long j7, HttpRequest httpRequest, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            j7 = mapboxSignboardRequest.requestId;
        }
        if ((i7 & 2) != 0) {
            httpRequest = mapboxSignboardRequest.httpRequest;
        }
        return mapboxSignboardRequest.copy(j7, httpRequest);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getRequestId() {
        return this.requestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final HttpRequest getHttpRequest() {
        return this.httpRequest;
    }

    @NotNull
    public final MapboxSignboardRequest copy(long requestId, @NotNull HttpRequest httpRequest) {
        Intrinsics.j(httpRequest, "httpRequest");
        return new MapboxSignboardRequest(requestId, httpRequest);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapboxSignboardRequest)) {
            return false;
        }
        MapboxSignboardRequest mapboxSignboardRequest = (MapboxSignboardRequest) other;
        return this.requestId == mapboxSignboardRequest.requestId && Intrinsics.e(this.httpRequest, mapboxSignboardRequest.httpRequest);
    }

    @NotNull
    public final HttpRequest getHttpRequest() {
        return this.httpRequest;
    }

    public final long getRequestId() {
        return this.requestId;
    }

    public int hashCode() {
        return (Long.hashCode(this.requestId) * 31) + this.httpRequest.hashCode();
    }

    @NotNull
    public String toString() {
        return "MapboxSignboardRequest(requestId=" + this.requestId + ", httpRequest=" + this.httpRequest + ')';
    }
}
