package com.carbit.map.sdk.entity;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/carbit/map/sdk/entity/Feature;", "", "geometry", "Lcom/carbit/map/sdk/entity/Geometry;", "properties", "Lcom/carbit/map/sdk/entity/Properties;", "type", "", "(Lcom/carbit/map/sdk/entity/Geometry;Lcom/carbit/map/sdk/entity/Properties;Ljava/lang/String;)V", "getGeometry", "()Lcom/carbit/map/sdk/entity/Geometry;", "getProperties", "()Lcom/carbit/map/sdk/entity/Properties;", "getType", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class Feature {

    @NotNull
    private final Geometry geometry;

    @NotNull
    private final Properties properties;

    @NotNull
    private final String type;

    public Feature(@NotNull Geometry geometry, @NotNull Properties properties, @NotNull String type) {
        Intrinsics.j(geometry, "geometry");
        Intrinsics.j(properties, "properties");
        Intrinsics.j(type, "type");
        this.geometry = geometry;
        this.properties = properties;
        this.type = type;
    }

    public static /* synthetic */ Feature copy$default(Feature feature, Geometry geometry, Properties properties, String str, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            geometry = feature.geometry;
        }
        if ((i7 & 2) != 0) {
            properties = feature.properties;
        }
        if ((i7 & 4) != 0) {
            str = feature.type;
        }
        return feature.copy(geometry, properties, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Geometry getGeometry() {
        return this.geometry;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Properties getProperties() {
        return this.properties;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final Feature copy(@NotNull Geometry geometry, @NotNull Properties properties, @NotNull String type) {
        Intrinsics.j(geometry, "geometry");
        Intrinsics.j(properties, "properties");
        Intrinsics.j(type, "type");
        return new Feature(geometry, properties, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Feature)) {
            return false;
        }
        Feature feature = (Feature) other;
        return Intrinsics.e(this.geometry, feature.geometry) && Intrinsics.e(this.properties, feature.properties) && Intrinsics.e(this.type, feature.type);
    }

    @NotNull
    public final Geometry getGeometry() {
        return this.geometry;
    }

    @NotNull
    public final Properties getProperties() {
        return this.properties;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.geometry.hashCode() * 31) + this.properties.hashCode()) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "Feature(geometry=" + this.geometry + ", properties=" + this.properties + ", type=" + this.type + ')';
    }
}
