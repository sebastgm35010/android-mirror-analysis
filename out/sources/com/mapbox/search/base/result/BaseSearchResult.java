package com.mapbox.search.base.result;

import android.os.Parcelable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.common.location.LiveTrackingClientSettings;
import com.mapbox.geojson.Point;
import com.mapbox.search.base.BaseRequestOptions;
import com.mapbox.search.base.record.BaseIndexableRecord;
import com.mapbox.search.internal.bindgen.ResultAccuracy;
import com.mapbox.search.internal.bindgen.ResultMetadata;
import com.mapbox.search.internal.bindgen.RoutablePoint;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001:\u0001NB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001c\u0010\u0005\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0012\u0010\u0017\u001a\u00020\u0018X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0016\u0010\"\u001a\u0004\u0018\u00010\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010!R \u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0016\u0010(\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u001dR\u0014\u0010*\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u001dR\u0013\u0010,\u001a\u0004\u0018\u00010-8F¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0016\u00100\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u001dR\u0016\u00102\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u001dR\u0016\u00104\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\u001dR\u001c\u00106\u001a\n\u0018\u000107j\u0004\u0018\u0001`88VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010;\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\u001dR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0012\u0010?\u001a\u00020@X¦\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR \u0010C\u001a\u000e\u0012\b\u0012\u00060Dj\u0002`E\u0018\u00010\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010\u0016R\u0016\u0010G\u001a\u0004\u0018\u00010H8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0018\u0010K\u001a\b\u0012\u0004\u0012\u00020L0\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\bM\u0010\u0016¨\u0006O"}, d2 = {"Lcom/mapbox/search/base/result/BaseSearchResult;", "Landroid/os/Parcelable;", "rawSearchResult", "Lcom/mapbox/search/base/result/BaseRawSearchResult;", "(Lcom/mapbox/search/base/result/BaseRawSearchResult;)V", LiveTrackingClientSettings.ACCURACY, "Lcom/mapbox/search/internal/bindgen/ResultAccuracy;", "Lcom/mapbox/search/base/core/CoreResultAccuracy;", "getAccuracy", "()Lcom/mapbox/search/internal/bindgen/ResultAccuracy;", "address", "Lcom/mapbox/search/base/result/BaseSearchAddress;", "getAddress", "()Lcom/mapbox/search/base/result/BaseSearchAddress;", "baseType", "Lcom/mapbox/search/base/result/BaseSearchResult$Type;", "getBaseType", "()Lcom/mapbox/search/base/result/BaseSearchResult$Type;", "categories", "", "", "getCategories", "()Ljava/util/List;", "coordinate", "Lcom/mapbox/geojson/Point;", "getCoordinate", "()Lcom/mapbox/geojson/Point;", "descriptionText", "getDescriptionText", "()Ljava/lang/String;", "distanceMeters", "", "getDistanceMeters", "()Ljava/lang/Double;", "etaMinutes", "getEtaMinutes", "externalIDs", "", "getExternalIDs", "()Ljava/util/Map;", "fullAddress", "getFullAddress", "id", "getId", "indexableRecord", "Lcom/mapbox/search/base/record/BaseIndexableRecord;", "getIndexableRecord", "()Lcom/mapbox/search/base/record/BaseIndexableRecord;", "makiIcon", "getMakiIcon", "mapboxId", "getMapboxId", "matchingName", "getMatchingName", TtmlNode.TAG_METADATA, "Lcom/mapbox/search/internal/bindgen/ResultMetadata;", "Lcom/mapbox/search/base/core/CoreResultMetadata;", "getMetadata", "()Lcom/mapbox/search/internal/bindgen/ResultMetadata;", "name", "getName", "getRawSearchResult", "()Lcom/mapbox/search/base/result/BaseRawSearchResult;", "requestOptions", "Lcom/mapbox/search/base/BaseRequestOptions;", "getRequestOptions", "()Lcom/mapbox/search/base/BaseRequestOptions;", "routablePoints", "Lcom/mapbox/search/internal/bindgen/RoutablePoint;", "Lcom/mapbox/search/base/core/CoreRoutablePoint;", "getRoutablePoints", "serverIndex", "", "getServerIndex", "()Ljava/lang/Integer;", "types", "Lcom/mapbox/search/base/result/BaseSearchResultType;", "getTypes", "Type", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class BaseSearchResult implements Parcelable {

    @NotNull
    private final transient BaseRawSearchResult rawSearchResult;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/base/result/BaseSearchResult$Type;", "", "()V", "IndexableRecordSearchResult", "ServerResult", "Lcom/mapbox/search/base/result/BaseSearchResult$Type$ServerResult;", "Lcom/mapbox/search/base/result/BaseSearchResult$Type$IndexableRecordSearchResult;", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static abstract class Type {

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/search/base/result/BaseSearchResult$Type$IndexableRecordSearchResult;", "Lcom/mapbox/search/base/result/BaseSearchResult$Type;", "record", "Lcom/mapbox/search/base/record/BaseIndexableRecord;", "(Lcom/mapbox/search/base/record/BaseIndexableRecord;)V", "getRecord", "()Lcom/mapbox/search/base/record/BaseIndexableRecord;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class IndexableRecordSearchResult extends Type {

            @NotNull
            private final BaseIndexableRecord record;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public IndexableRecordSearchResult(@NotNull BaseIndexableRecord record) {
                super(null);
                Intrinsics.j(record, "record");
                this.record = record;
            }

            public static /* synthetic */ IndexableRecordSearchResult copy$default(IndexableRecordSearchResult indexableRecordSearchResult, BaseIndexableRecord baseIndexableRecord, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    baseIndexableRecord = indexableRecordSearchResult.record;
                }
                return indexableRecordSearchResult.copy(baseIndexableRecord);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final BaseIndexableRecord getRecord() {
                return this.record;
            }

            @NotNull
            public final IndexableRecordSearchResult copy(@NotNull BaseIndexableRecord record) {
                Intrinsics.j(record, "record");
                return new IndexableRecordSearchResult(record);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof IndexableRecordSearchResult) && Intrinsics.e(this.record, ((IndexableRecordSearchResult) other).record);
            }

            @NotNull
            public final BaseIndexableRecord getRecord() {
                return this.record;
            }

            public int hashCode() {
                return this.record.hashCode();
            }

            @NotNull
            public String toString() {
                return "IndexableRecordSearchResult(record=" + this.record + ')';
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/search/base/result/BaseSearchResult$Type$ServerResult;", "Lcom/mapbox/search/base/result/BaseSearchResult$Type;", "coordinate", "Lcom/mapbox/geojson/Point;", "(Lcom/mapbox/geojson/Point;)V", "getCoordinate", "()Lcom/mapbox/geojson/Point;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class ServerResult extends Type {

            @NotNull
            private final Point coordinate;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ServerResult(@NotNull Point coordinate) {
                super(null);
                Intrinsics.j(coordinate, "coordinate");
                this.coordinate = coordinate;
            }

            public static /* synthetic */ ServerResult copy$default(ServerResult serverResult, Point point, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    point = serverResult.coordinate;
                }
                return serverResult.copy(point);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Point getCoordinate() {
                return this.coordinate;
            }

            @NotNull
            public final ServerResult copy(@NotNull Point coordinate) {
                Intrinsics.j(coordinate, "coordinate");
                return new ServerResult(coordinate);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ServerResult) && Intrinsics.e(this.coordinate, ((ServerResult) other).coordinate);
            }

            @NotNull
            public final Point getCoordinate() {
                return this.coordinate;
            }

            public int hashCode() {
                return this.coordinate.hashCode();
            }

            @NotNull
            public String toString() {
                return "ServerResult(coordinate=" + this.coordinate + ')';
            }
        }

        public /* synthetic */ Type(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Type() {
        }
    }

    public BaseSearchResult(@NotNull BaseRawSearchResult rawSearchResult) {
        Intrinsics.j(rawSearchResult, "rawSearchResult");
        this.rawSearchResult = rawSearchResult;
    }

    @Nullable
    public ResultAccuracy getAccuracy() {
        return getRawSearchResult().getAccuracy();
    }

    @Nullable
    public BaseSearchAddress getAddress() {
        List<BaseSearchAddress> addresses = getRawSearchResult().getAddresses();
        if (addresses == null) {
            return null;
        }
        return addresses.get(0);
    }

    @NotNull
    public abstract Type getBaseType();

    @Nullable
    public List<String> getCategories() {
        return getRawSearchResult().getCategories();
    }

    @NotNull
    public abstract Point getCoordinate();

    @Nullable
    public String getDescriptionText() {
        return getRawSearchResult().getDescriptionAddress();
    }

    @Nullable
    public Double getDistanceMeters() {
        return getRawSearchResult().getDistanceMeters();
    }

    @Nullable
    public Double getEtaMinutes() {
        return getRawSearchResult().getEtaMinutes();
    }

    @NotNull
    public Map<String, String> getExternalIDs() {
        Map<String, String> externalIDs = getRawSearchResult().getExternalIDs();
        if (externalIDs == null) {
            externalIDs = t.i();
        }
        Map<String, String> mapUnmodifiableMap = Collections.unmodifiableMap(externalIDs);
        Intrinsics.i(mapUnmodifiableMap, "unmodifiableMap(rawSearc…xternalIDs ?: emptyMap())");
        return mapUnmodifiableMap;
    }

    @Nullable
    public String getFullAddress() {
        return getRawSearchResult().getFullAddress();
    }

    @NotNull
    public String getId() {
        return getRawSearchResult().getId();
    }

    @Nullable
    public final BaseIndexableRecord getIndexableRecord() {
        Type baseType = getBaseType();
        Type.IndexableRecordSearchResult indexableRecordSearchResult = baseType instanceof Type.IndexableRecordSearchResult ? (Type.IndexableRecordSearchResult) baseType : null;
        if (indexableRecordSearchResult == null) {
            return null;
        }
        return indexableRecordSearchResult.getRecord();
    }

    @Nullable
    public String getMakiIcon() {
        return getRawSearchResult().getIcon();
    }

    @Nullable
    public String getMapboxId() {
        return getRawSearchResult().getMapboxId();
    }

    @Nullable
    public String getMatchingName() {
        return getRawSearchResult().getMatchingName();
    }

    @Nullable
    public ResultMetadata getMetadata() {
        return getRawSearchResult().getMetadata();
    }

    @NotNull
    public String getName() {
        return getRawSearchResult().getNames().get(0);
    }

    @NotNull
    public BaseRawSearchResult getRawSearchResult() {
        return this.rawSearchResult;
    }

    @NotNull
    public abstract BaseRequestOptions getRequestOptions();

    @Nullable
    public List<RoutablePoint> getRoutablePoints() {
        return getRawSearchResult().getRoutablePoints();
    }

    @Nullable
    public Integer getServerIndex() {
        return getRawSearchResult().getServerIndex();
    }

    @NotNull
    public abstract List<BaseSearchResultType> getTypes();
}
