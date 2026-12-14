package com.mapbox.maps.plugin.annotation;

import androidx.exifinterface.media.ExifInterface;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mapbox.android.gestures.MoveDistancesObject;
import com.mapbox.geojson.Geometry;
import com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b&\u0018\u0000 -*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0001-B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0002\u0010\tJ\n\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0006\u0010 \u001a\u00020\u0007J\u001f\u0010!\u001a\u0004\u0018\u00018\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H&¢\u0006\u0002\u0010&J\b\u0010'\u001a\u00020(H&J\u0012\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010,\u001a\u00020*H&R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\b\u001a\u00028\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u0007X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006."}, d2 = {"Lcom/mapbox/maps/plugin/annotation/Annotation;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/mapbox/geojson/Geometry;", "", "id", "", "jsonObject", "Lcom/google/gson/JsonObject;", "geometry", "(JLcom/google/gson/JsonObject;Lcom/mapbox/geojson/Geometry;)V", "featureIdentifier", "", "getFeatureIdentifier", "()Ljava/lang/String;", "getGeometry", "()Lcom/mapbox/geojson/Geometry;", "setGeometry", "(Lcom/mapbox/geojson/Geometry;)V", "Lcom/mapbox/geojson/Geometry;", "getId", "()J", "isDraggable", "", "()Z", "setDraggable", "(Z)V", "isSelected", "setSelected", "getJsonObject", "()Lcom/google/gson/JsonObject;", "getData", "Lcom/google/gson/JsonElement;", "getJsonObjectCopy", "getOffsetGeometry", "mapCameraManagerDelegate", "Lcom/mapbox/maps/plugin/delegates/MapCameraManagerDelegate;", "moveDistancesObject", "Lcom/mapbox/android/gestures/MoveDistancesObject;", "(Lcom/mapbox/maps/plugin/delegates/MapCameraManagerDelegate;Lcom/mapbox/android/gestures/MoveDistancesObject;)Lcom/mapbox/geojson/Geometry;", "getType", "Lcom/mapbox/maps/plugin/annotation/AnnotationType;", "setData", "", "jsonElement", "setUsedDataDrivenProperties", "Companion", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class Annotation<T extends Geometry> {

    @NotNull
    private static final String FEATURE_IDENTIFIER_PREFIX = "mapbox_annotation_";

    @NotNull
    public static final String ID_DATA = "custom_data";
    public static final double MAX_MERCATOR_LATITUDE = 85.05112877980659d;
    public static final double MIN_MERCATOR_LATITUDE = -85.05112877980659d;

    @NotNull
    private final String featureIdentifier;

    @NotNull
    private T geometry;
    private final long id;
    private boolean isDraggable;
    private boolean isSelected;

    @NotNull
    private final JsonObject jsonObject;

    public Annotation(long j7, @NotNull JsonObject jsonObject, @NotNull T geometry) {
        Intrinsics.j(jsonObject, "jsonObject");
        Intrinsics.j(geometry, "geometry");
        this.id = j7;
        this.jsonObject = jsonObject;
        this.geometry = geometry;
        this.featureIdentifier = Intrinsics.s(FEATURE_IDENTIFIER_PREFIX, Long.valueOf(j7));
    }

    @Nullable
    public JsonElement getData() {
        return this.jsonObject.get(ID_DATA);
    }

    @NotNull
    public final String getFeatureIdentifier() {
        return this.featureIdentifier;
    }

    @NotNull
    public final T getGeometry() {
        return this.geometry;
    }

    public final long getId() {
        return this.id;
    }

    @NotNull
    protected final JsonObject getJsonObject() {
        return this.jsonObject;
    }

    @NotNull
    public final JsonObject getJsonObjectCopy() {
        JsonObject jsonObjectDeepCopy = this.jsonObject.deepCopy();
        Intrinsics.i(jsonObjectDeepCopy, "jsonObject.deepCopy()");
        return jsonObjectDeepCopy;
    }

    @Nullable
    public abstract T getOffsetGeometry(@NotNull MapCameraManagerDelegate mapCameraManagerDelegate, @NotNull MoveDistancesObject moveDistancesObject);

    @NotNull
    public abstract AnnotationType getType();

    /* JADX INFO: renamed from: isDraggable, reason: from getter */
    public final boolean getIsDraggable() {
        return this.isDraggable;
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public void setData(@Nullable JsonElement jsonElement) {
        this.jsonObject.add(ID_DATA, jsonElement);
    }

    public final void setDraggable(boolean z6) {
        this.isDraggable = z6;
    }

    public final void setGeometry(@NotNull T t6) {
        Intrinsics.j(t6, "<set-?>");
        this.geometry = t6;
    }

    public final void setSelected(boolean z6) {
        this.isSelected = z6;
    }

    public abstract void setUsedDataDrivenProperties();
}
