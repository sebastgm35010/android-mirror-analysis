package com.mapbox.search.offline;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.geojson.BoundingBox;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxMap;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001!B7\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0005H\u0016J\u0006\u0010\u0018\u001a\u00020\u0019J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0019\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\""}, d2 = {"Lcom/mapbox/search/offline/OfflineSearchOptions;", "Landroid/os/Parcelable;", "proximity", "Lcom/mapbox/geojson/Point;", MapboxMap.QFE_LIMIT, "", "origin", "boundingBox", "Lcom/mapbox/geojson/BoundingBox;", "(Lcom/mapbox/geojson/Point;Ljava/lang/Integer;Lcom/mapbox/geojson/Point;Lcom/mapbox/geojson/BoundingBox;)V", "getBoundingBox", "()Lcom/mapbox/geojson/BoundingBox;", "getLimit", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOrigin", "()Lcom/mapbox/geojson/Point;", "getProximity", "describeContents", "equals", "", "other", "", "hashCode", "toBuilder", "Lcom/mapbox/search/offline/OfflineSearchOptions$Builder;", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Builder", "offline-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OfflineSearchOptions implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OfflineSearchOptions> CREATOR = new Creator();

    @Nullable
    private final BoundingBox boundingBox;

    @Nullable
    private final Integer limit;

    @Nullable
    private final Point origin;

    @Nullable
    private final Point proximity;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\u000e\u001a\u00020\u0003J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\fR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mapbox/search/offline/OfflineSearchOptions$Builder;", "", "options", "Lcom/mapbox/search/offline/OfflineSearchOptions;", "(Lcom/mapbox/search/offline/OfflineSearchOptions;)V", "()V", "boundingBox", "Lcom/mapbox/geojson/BoundingBox;", MapboxMap.QFE_LIMIT, "", "Ljava/lang/Integer;", "origin", "Lcom/mapbox/geojson/Point;", "proximity", "build", "offline-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @Nullable
        private BoundingBox boundingBox;

        @Nullable
        private Integer limit;

        @Nullable
        private Point origin;

        @Nullable
        private Point proximity;

        public Builder() {
        }

        @NotNull
        public final Builder boundingBox(@NotNull BoundingBox boundingBox) {
            Intrinsics.j(boundingBox, "boundingBox");
            this.boundingBox = boundingBox;
            return this;
        }

        @NotNull
        public final OfflineSearchOptions build() {
            return new OfflineSearchOptions(this.proximity, this.limit, this.origin, this.boundingBox);
        }

        @NotNull
        public final Builder limit(int limit) {
            this.limit = Integer.valueOf(limit);
            return this;
        }

        @NotNull
        public final Builder origin(@NotNull Point origin) {
            Intrinsics.j(origin, "origin");
            this.origin = origin;
            return this;
        }

        @NotNull
        public final Builder proximity(@Nullable Point proximity) {
            this.proximity = proximity;
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull OfflineSearchOptions options) {
            this();
            Intrinsics.j(options, "options");
            this.proximity = options.getProximity();
            this.limit = options.getLimit();
            this.origin = options.getOrigin();
            this.boundingBox = options.getBoundingBox();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OfflineSearchOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final OfflineSearchOptions createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new OfflineSearchOptions((Point) parcel.readSerializable(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), (Point) parcel.readSerializable(), (BoundingBox) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final OfflineSearchOptions[] newArray(int i7) {
            return new OfflineSearchOptions[i7];
        }
    }

    @JvmOverloads
    public OfflineSearchOptions() {
        this(null, null, null, null, 15, null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(OfflineSearchOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.offline.OfflineSearchOptions");
        }
        OfflineSearchOptions offlineSearchOptions = (OfflineSearchOptions) other;
        return Intrinsics.e(this.proximity, offlineSearchOptions.proximity) && Intrinsics.e(this.limit, offlineSearchOptions.limit) && Intrinsics.e(this.origin, offlineSearchOptions.origin) && Intrinsics.e(this.boundingBox, offlineSearchOptions.boundingBox);
    }

    @Nullable
    public final BoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    @Nullable
    public final Integer getLimit() {
        return this.limit;
    }

    @Nullable
    public final Point getOrigin() {
        return this.origin;
    }

    @Nullable
    public final Point getProximity() {
        return this.proximity;
    }

    public int hashCode() {
        Point point = this.proximity;
        int iHashCode = (point == null ? 0 : point.hashCode()) * 31;
        Integer num = this.limit;
        int iIntValue = (iHashCode + (num == null ? 0 : num.intValue())) * 31;
        Point point2 = this.origin;
        int iHashCode2 = (iIntValue + (point2 == null ? 0 : point2.hashCode())) * 31;
        BoundingBox boundingBox = this.boundingBox;
        return iHashCode2 + (boundingBox != null ? boundingBox.hashCode() : 0);
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder(this);
    }

    @NotNull
    public String toString() {
        return "OfflineSearchOptions(proximity=" + this.proximity + ", limit=" + this.limit + ", origin=" + this.origin + ", boundingBox=" + this.boundingBox + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        int iIntValue;
        Intrinsics.j(parcel, "out");
        parcel.writeSerializable(this.proximity);
        Integer num = this.limit;
        if (num == null) {
            iIntValue = 0;
        } else {
            parcel.writeInt(1);
            iIntValue = num.intValue();
        }
        parcel.writeInt(iIntValue);
        parcel.writeSerializable(this.origin);
        parcel.writeSerializable(this.boundingBox);
    }

    @JvmOverloads
    public OfflineSearchOptions(@Nullable Point point) {
        this(point, null, null, null, 14, null);
    }

    @JvmOverloads
    public OfflineSearchOptions(@Nullable Point point, @Nullable Integer num) {
        this(point, num, null, null, 12, null);
    }

    @JvmOverloads
    public OfflineSearchOptions(@Nullable Point point, @Nullable Integer num, @Nullable Point point2) {
        this(point, num, point2, null, 8, null);
    }

    @JvmOverloads
    public OfflineSearchOptions(@Nullable Point point, @Nullable Integer num, @Nullable Point point2, @Nullable BoundingBox boundingBox) {
        this.proximity = point;
        this.limit = num;
        this.origin = point2;
        this.boundingBox = boundingBox;
        if (num == null || num.intValue() > 0) {
            return;
        }
        throw new IllegalStateException(("Provided limit should be greater than 0 (was found: " + getLimit() + ").").toString());
    }

    public /* synthetic */ OfflineSearchOptions(Point point, Integer num, Point point2, BoundingBox boundingBox, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : point, (i7 & 2) != 0 ? null : num, (i7 & 4) != 0 ? null : point2, (i7 & 8) != 0 ? null : boundingBox);
    }
}
