package com.carbit.map.sdk.entity;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.umeng.analytics.pro.bc;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B¥\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0019J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0013HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010<\u001a\u00020\bHÆ\u0003J\t\u0010=\u001a\u00020\nHÆ\u0003J\t\u0010>\u001a\u00020\fHÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003JË\u0001\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010C\u001a\u00020D2\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010F\u001a\u00020GHÖ\u0001J\t\u0010H\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001bR\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001bR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001dR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001d¨\u0006I"}, d2 = {"Lcom/carbit/map/sdk/entity/Properties;", "", "address", "", "brand", "", "brand_id", "context", "Lcom/carbit/map/sdk/entity/Context;", "coordinates", "Lcom/carbit/map/sdk/entity/Coordinates;", "external_ids", "Lcom/carbit/map/sdk/entity/ExternalIds;", "feature_type", "full_address", bc.N, "maki", "mapbox_id", TtmlNode.TAG_METADATA, "Lcom/carbit/map/sdk/entity/Metadata;", "name", "operational_status", "place_formatted", "poi_category", "poi_category_ids", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/carbit/map/sdk/entity/Context;Lcom/carbit/map/sdk/entity/Coordinates;Lcom/carbit/map/sdk/entity/ExternalIds;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/carbit/map/sdk/entity/Metadata;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getAddress", "()Ljava/lang/String;", "getBrand", "()Ljava/util/List;", "getBrand_id", "getContext", "()Lcom/carbit/map/sdk/entity/Context;", "getCoordinates", "()Lcom/carbit/map/sdk/entity/Coordinates;", "getExternal_ids", "()Lcom/carbit/map/sdk/entity/ExternalIds;", "getFeature_type", "getFull_address", "getLanguage", "getMaki", "getMapbox_id", "getMetadata", "()Lcom/carbit/map/sdk/entity/Metadata;", "getName", "getOperational_status", "getPlace_formatted", "getPoi_category", "getPoi_category_ids", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class Properties {

    @NotNull
    private final String address;

    @NotNull
    private final List<String> brand;

    @NotNull
    private final List<String> brand_id;

    @NotNull
    private final Context context;

    @NotNull
    private final Coordinates coordinates;

    @NotNull
    private final ExternalIds external_ids;

    @NotNull
    private final String feature_type;

    @NotNull
    private final String full_address;

    @NotNull
    private final String language;

    @NotNull
    private final String maki;

    @NotNull
    private final String mapbox_id;

    @NotNull
    private final Metadata metadata;

    @NotNull
    private final String name;

    @NotNull
    private final String operational_status;

    @NotNull
    private final String place_formatted;

    @NotNull
    private final List<String> poi_category;

    @NotNull
    private final List<String> poi_category_ids;

    public Properties(@NotNull String address, @NotNull List<String> brand, @NotNull List<String> brand_id, @NotNull Context context, @NotNull Coordinates coordinates, @NotNull ExternalIds external_ids, @NotNull String feature_type, @NotNull String full_address, @NotNull String language, @NotNull String maki, @NotNull String mapbox_id, @NotNull Metadata metadata, @NotNull String name, @NotNull String operational_status, @NotNull String place_formatted, @NotNull List<String> poi_category, @NotNull List<String> poi_category_ids) {
        Intrinsics.j(address, "address");
        Intrinsics.j(brand, "brand");
        Intrinsics.j(brand_id, "brand_id");
        Intrinsics.j(context, "context");
        Intrinsics.j(coordinates, "coordinates");
        Intrinsics.j(external_ids, "external_ids");
        Intrinsics.j(feature_type, "feature_type");
        Intrinsics.j(full_address, "full_address");
        Intrinsics.j(language, "language");
        Intrinsics.j(maki, "maki");
        Intrinsics.j(mapbox_id, "mapbox_id");
        Intrinsics.j(metadata, "metadata");
        Intrinsics.j(name, "name");
        Intrinsics.j(operational_status, "operational_status");
        Intrinsics.j(place_formatted, "place_formatted");
        Intrinsics.j(poi_category, "poi_category");
        Intrinsics.j(poi_category_ids, "poi_category_ids");
        this.address = address;
        this.brand = brand;
        this.brand_id = brand_id;
        this.context = context;
        this.coordinates = coordinates;
        this.external_ids = external_ids;
        this.feature_type = feature_type;
        this.full_address = full_address;
        this.language = language;
        this.maki = maki;
        this.mapbox_id = mapbox_id;
        this.metadata = metadata;
        this.name = name;
        this.operational_status = operational_status;
        this.place_formatted = place_formatted;
        this.poi_category = poi_category;
        this.poi_category_ids = poi_category_ids;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMaki() {
        return this.maki;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getMapbox_id() {
        return this.mapbox_id;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Metadata getMetadata() {
        return this.metadata;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getOperational_status() {
        return this.operational_status;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getPlace_formatted() {
        return this.place_formatted;
    }

    @NotNull
    public final List<String> component16() {
        return this.poi_category;
    }

    @NotNull
    public final List<String> component17() {
        return this.poi_category_ids;
    }

    @NotNull
    public final List<String> component2() {
        return this.brand;
    }

    @NotNull
    public final List<String> component3() {
        return this.brand_id;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Coordinates getCoordinates() {
        return this.coordinates;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ExternalIds getExternal_ids() {
        return this.external_ids;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFeature_type() {
        return this.feature_type;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFull_address() {
        return this.full_address;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    @NotNull
    public final Properties copy(@NotNull String address, @NotNull List<String> brand, @NotNull List<String> brand_id, @NotNull Context context, @NotNull Coordinates coordinates, @NotNull ExternalIds external_ids, @NotNull String feature_type, @NotNull String full_address, @NotNull String language, @NotNull String maki, @NotNull String mapbox_id, @NotNull Metadata metadata, @NotNull String name, @NotNull String operational_status, @NotNull String place_formatted, @NotNull List<String> poi_category, @NotNull List<String> poi_category_ids) {
        Intrinsics.j(address, "address");
        Intrinsics.j(brand, "brand");
        Intrinsics.j(brand_id, "brand_id");
        Intrinsics.j(context, "context");
        Intrinsics.j(coordinates, "coordinates");
        Intrinsics.j(external_ids, "external_ids");
        Intrinsics.j(feature_type, "feature_type");
        Intrinsics.j(full_address, "full_address");
        Intrinsics.j(language, "language");
        Intrinsics.j(maki, "maki");
        Intrinsics.j(mapbox_id, "mapbox_id");
        Intrinsics.j(metadata, "metadata");
        Intrinsics.j(name, "name");
        Intrinsics.j(operational_status, "operational_status");
        Intrinsics.j(place_formatted, "place_formatted");
        Intrinsics.j(poi_category, "poi_category");
        Intrinsics.j(poi_category_ids, "poi_category_ids");
        return new Properties(address, brand, brand_id, context, coordinates, external_ids, feature_type, full_address, language, maki, mapbox_id, metadata, name, operational_status, place_formatted, poi_category, poi_category_ids);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Properties)) {
            return false;
        }
        Properties properties = (Properties) other;
        return Intrinsics.e(this.address, properties.address) && Intrinsics.e(this.brand, properties.brand) && Intrinsics.e(this.brand_id, properties.brand_id) && Intrinsics.e(this.context, properties.context) && Intrinsics.e(this.coordinates, properties.coordinates) && Intrinsics.e(this.external_ids, properties.external_ids) && Intrinsics.e(this.feature_type, properties.feature_type) && Intrinsics.e(this.full_address, properties.full_address) && Intrinsics.e(this.language, properties.language) && Intrinsics.e(this.maki, properties.maki) && Intrinsics.e(this.mapbox_id, properties.mapbox_id) && Intrinsics.e(this.metadata, properties.metadata) && Intrinsics.e(this.name, properties.name) && Intrinsics.e(this.operational_status, properties.operational_status) && Intrinsics.e(this.place_formatted, properties.place_formatted) && Intrinsics.e(this.poi_category, properties.poi_category) && Intrinsics.e(this.poi_category_ids, properties.poi_category_ids);
    }

    @NotNull
    public final String getAddress() {
        return this.address;
    }

    @NotNull
    public final List<String> getBrand() {
        return this.brand;
    }

    @NotNull
    public final List<String> getBrand_id() {
        return this.brand_id;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final Coordinates getCoordinates() {
        return this.coordinates;
    }

    @NotNull
    public final ExternalIds getExternal_ids() {
        return this.external_ids;
    }

    @NotNull
    public final String getFeature_type() {
        return this.feature_type;
    }

    @NotNull
    public final String getFull_address() {
        return this.full_address;
    }

    @NotNull
    public final String getLanguage() {
        return this.language;
    }

    @NotNull
    public final String getMaki() {
        return this.maki;
    }

    @NotNull
    public final String getMapbox_id() {
        return this.mapbox_id;
    }

    @NotNull
    public final Metadata getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getOperational_status() {
        return this.operational_status;
    }

    @NotNull
    public final String getPlace_formatted() {
        return this.place_formatted;
    }

    @NotNull
    public final List<String> getPoi_category() {
        return this.poi_category;
    }

    @NotNull
    public final List<String> getPoi_category_ids() {
        return this.poi_category_ids;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((this.address.hashCode() * 31) + this.brand.hashCode()) * 31) + this.brand_id.hashCode()) * 31) + this.context.hashCode()) * 31) + this.coordinates.hashCode()) * 31) + this.external_ids.hashCode()) * 31) + this.feature_type.hashCode()) * 31) + this.full_address.hashCode()) * 31) + this.language.hashCode()) * 31) + this.maki.hashCode()) * 31) + this.mapbox_id.hashCode()) * 31) + this.metadata.hashCode()) * 31) + this.name.hashCode()) * 31) + this.operational_status.hashCode()) * 31) + this.place_formatted.hashCode()) * 31) + this.poi_category.hashCode()) * 31) + this.poi_category_ids.hashCode();
    }

    @NotNull
    public String toString() {
        return "Properties(address=" + this.address + ", brand=" + this.brand + ", brand_id=" + this.brand_id + ", context=" + this.context + ", coordinates=" + this.coordinates + ", external_ids=" + this.external_ids + ", feature_type=" + this.feature_type + ", full_address=" + this.full_address + ", language=" + this.language + ", maki=" + this.maki + ", mapbox_id=" + this.mapbox_id + ", metadata=" + this.metadata + ", name=" + this.name + ", operational_status=" + this.operational_status + ", place_formatted=" + this.place_formatted + ", poi_category=" + this.poi_category + ", poi_category_ids=" + this.poi_category_ids + ')';
    }
}
