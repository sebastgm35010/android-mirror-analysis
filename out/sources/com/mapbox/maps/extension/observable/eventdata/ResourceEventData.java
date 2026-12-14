package com.mapbox.maps.extension.observable.eventdata;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.annotations.SerializedName;
import com.mapbox.maps.extension.observable.model.DataSourceType;
import com.mapbox.maps.extension.observable.model.Request;
import com.mapbox.maps.extension.observable.model.Response;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003JN\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lcom/mapbox/maps/extension/observable/eventdata/ResourceEventData;", "", "begin", "", TtmlNode.END, "dataSource", "Lcom/mapbox/maps/extension/observable/model/DataSourceType;", "request", "Lcom/mapbox/maps/extension/observable/model/Request;", "response", "Lcom/mapbox/maps/extension/observable/model/Response;", "cancelled", "", "(JLjava/lang/Long;Lcom/mapbox/maps/extension/observable/model/DataSourceType;Lcom/mapbox/maps/extension/observable/model/Request;Lcom/mapbox/maps/extension/observable/model/Response;Z)V", "getBegin", "()J", "getCancelled", "()Z", "getDataSource", "()Lcom/mapbox/maps/extension/observable/model/DataSourceType;", "getEnd", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRequest", "()Lcom/mapbox/maps/extension/observable/model/Request;", "getResponse", "()Lcom/mapbox/maps/extension/observable/model/Response;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(JLjava/lang/Long;Lcom/mapbox/maps/extension/observable/model/DataSourceType;Lcom/mapbox/maps/extension/observable/model/Request;Lcom/mapbox/maps/extension/observable/model/Response;Z)Lcom/mapbox/maps/extension/observable/eventdata/ResourceEventData;", "equals", "other", "hashCode", "", "toString", "", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ResourceEventData {

    @SerializedName("begin")
    private final long begin;

    @SerializedName("cancelled")
    private final boolean cancelled;

    @SerializedName("data-source")
    @NotNull
    private final DataSourceType dataSource;

    @SerializedName(TtmlNode.END)
    @Nullable
    private final Long end;

    @SerializedName("request")
    @NotNull
    private final Request request;

    @SerializedName("response")
    @Nullable
    private final Response response;

    public ResourceEventData(long j7, @Nullable Long l6, @NotNull DataSourceType dataSource, @NotNull Request request, @Nullable Response response, boolean z6) {
        Intrinsics.j(dataSource, "dataSource");
        Intrinsics.j(request, "request");
        this.begin = j7;
        this.end = l6;
        this.dataSource = dataSource;
        this.request = request;
        this.response = response;
        this.cancelled = z6;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getBegin() {
        return this.begin;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getEnd() {
        return this.end;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DataSourceType getDataSource() {
        return this.dataSource;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Request getRequest() {
        return this.request;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Response getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getCancelled() {
        return this.cancelled;
    }

    @NotNull
    public final ResourceEventData copy(long begin, @Nullable Long end, @NotNull DataSourceType dataSource, @NotNull Request request, @Nullable Response response, boolean cancelled) {
        Intrinsics.j(dataSource, "dataSource");
        Intrinsics.j(request, "request");
        return new ResourceEventData(begin, end, dataSource, request, response, cancelled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResourceEventData)) {
            return false;
        }
        ResourceEventData resourceEventData = (ResourceEventData) other;
        return this.begin == resourceEventData.begin && Intrinsics.e(this.end, resourceEventData.end) && this.dataSource == resourceEventData.dataSource && Intrinsics.e(this.request, resourceEventData.request) && Intrinsics.e(this.response, resourceEventData.response) && this.cancelled == resourceEventData.cancelled;
    }

    public final long getBegin() {
        return this.begin;
    }

    public final boolean getCancelled() {
        return this.cancelled;
    }

    @NotNull
    public final DataSourceType getDataSource() {
        return this.dataSource;
    }

    @Nullable
    public final Long getEnd() {
        return this.end;
    }

    @NotNull
    public final Request getRequest() {
        return this.request;
    }

    @Nullable
    public final Response getResponse() {
        return this.response;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    public int hashCode() {
        int iHashCode = Long.hashCode(this.begin) * 31;
        Long l6 = this.end;
        int iHashCode2 = (((((iHashCode + (l6 == null ? 0 : l6.hashCode())) * 31) + this.dataSource.hashCode()) * 31) + this.request.hashCode()) * 31;
        Response response = this.response;
        int iHashCode3 = (iHashCode2 + (response != null ? response.hashCode() : 0)) * 31;
        boolean z6 = this.cancelled;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        return iHashCode3 + r6;
    }

    @NotNull
    public String toString() {
        return "ResourceEventData(begin=" + this.begin + ", end=" + this.end + ", dataSource=" + this.dataSource + ", request=" + this.request + ", response=" + this.response + ", cancelled=" + this.cancelled + ')';
    }
}
