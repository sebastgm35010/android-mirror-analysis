package com.mapbox.maps.extension.observable.eventdata;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.annotations.SerializedName;
import com.mapbox.maps.extension.observable.model.SourceDataType;
import com.mapbox.maps.extension.observable.model.TileID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u000eJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010#\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\\\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020\n2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lcom/mapbox/maps/extension/observable/eventdata/SourceDataLoadedEventData;", "", "begin", "", TtmlNode.END, "id", "", "type", "Lcom/mapbox/maps/extension/observable/model/SourceDataType;", "loaded", "", "tileID", "Lcom/mapbox/maps/extension/observable/model/TileID;", "dataId", "(JLjava/lang/Long;Ljava/lang/String;Lcom/mapbox/maps/extension/observable/model/SourceDataType;Ljava/lang/Boolean;Lcom/mapbox/maps/extension/observable/model/TileID;Ljava/lang/String;)V", "getBegin", "()J", "getDataId", "()Ljava/lang/String;", "getEnd", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getId", "getLoaded", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTileID", "()Lcom/mapbox/maps/extension/observable/model/TileID;", "getType", "()Lcom/mapbox/maps/extension/observable/model/SourceDataType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(JLjava/lang/Long;Ljava/lang/String;Lcom/mapbox/maps/extension/observable/model/SourceDataType;Ljava/lang/Boolean;Lcom/mapbox/maps/extension/observable/model/TileID;Ljava/lang/String;)Lcom/mapbox/maps/extension/observable/eventdata/SourceDataLoadedEventData;", "equals", "other", "hashCode", "", "toString", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class SourceDataLoadedEventData {

    @SerializedName("begin")
    private final long begin;

    @SerializedName("data-id")
    @Nullable
    private final String dataId;

    @SerializedName(TtmlNode.END)
    @Nullable
    private final Long end;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("loaded")
    @Nullable
    private final Boolean loaded;

    @SerializedName("tile-id")
    @Nullable
    private final TileID tileID;

    @SerializedName("type")
    @NotNull
    private final SourceDataType type;

    public SourceDataLoadedEventData(long j7, @Nullable Long l6, @NotNull String id, @NotNull SourceDataType type, @Nullable Boolean bool, @Nullable TileID tileID, @Nullable String str) {
        Intrinsics.j(id, "id");
        Intrinsics.j(type, "type");
        this.begin = j7;
        this.end = l6;
        this.id = id;
        this.type = type;
        this.loaded = bool;
        this.tileID = tileID;
        this.dataId = str;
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
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SourceDataType getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getLoaded() {
        return this.loaded;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TileID getTileID() {
        return this.tileID;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDataId() {
        return this.dataId;
    }

    @NotNull
    public final SourceDataLoadedEventData copy(long begin, @Nullable Long end, @NotNull String id, @NotNull SourceDataType type, @Nullable Boolean loaded, @Nullable TileID tileID, @Nullable String dataId) {
        Intrinsics.j(id, "id");
        Intrinsics.j(type, "type");
        return new SourceDataLoadedEventData(begin, end, id, type, loaded, tileID, dataId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SourceDataLoadedEventData)) {
            return false;
        }
        SourceDataLoadedEventData sourceDataLoadedEventData = (SourceDataLoadedEventData) other;
        return this.begin == sourceDataLoadedEventData.begin && Intrinsics.e(this.end, sourceDataLoadedEventData.end) && Intrinsics.e(this.id, sourceDataLoadedEventData.id) && this.type == sourceDataLoadedEventData.type && Intrinsics.e(this.loaded, sourceDataLoadedEventData.loaded) && Intrinsics.e(this.tileID, sourceDataLoadedEventData.tileID) && Intrinsics.e(this.dataId, sourceDataLoadedEventData.dataId);
    }

    public final long getBegin() {
        return this.begin;
    }

    @Nullable
    public final String getDataId() {
        return this.dataId;
    }

    @Nullable
    public final Long getEnd() {
        return this.end;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final Boolean getLoaded() {
        return this.loaded;
    }

    @Nullable
    public final TileID getTileID() {
        return this.tileID;
    }

    @NotNull
    public final SourceDataType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.begin) * 31;
        Long l6 = this.end;
        int iHashCode2 = (((((iHashCode + (l6 == null ? 0 : l6.hashCode())) * 31) + this.id.hashCode()) * 31) + this.type.hashCode()) * 31;
        Boolean bool = this.loaded;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        TileID tileID = this.tileID;
        int iHashCode4 = (iHashCode3 + (tileID == null ? 0 : tileID.hashCode())) * 31;
        String str = this.dataId;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SourceDataLoadedEventData(begin=" + this.begin + ", end=" + this.end + ", id=" + this.id + ", type=" + this.type + ", loaded=" + this.loaded + ", tileID=" + this.tileID + ", dataId=" + ((Object) this.dataId) + ')';
    }
}
