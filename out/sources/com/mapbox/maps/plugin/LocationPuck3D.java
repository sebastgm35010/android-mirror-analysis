package com.mapbox.maps.plugin;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b#\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Be\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\fJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003Ji\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014¨\u00060"}, d2 = {"Lcom/mapbox/maps/plugin/LocationPuck3D;", "Lcom/mapbox/maps/plugin/LocationPuck;", "modelUri", "", "position", "", "", "modelOpacity", "modelScale", "modelScaleExpression", "modelTranslation", "modelRotation", "(Ljava/lang/String;Ljava/util/List;FLjava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getModelOpacity", "()F", "setModelOpacity", "(F)V", "getModelRotation", "()Ljava/util/List;", "setModelRotation", "(Ljava/util/List;)V", "getModelScale", "setModelScale", "getModelScaleExpression", "()Ljava/lang/String;", "setModelScaleExpression", "(Ljava/lang/String;)V", "getModelTranslation", "setModelTranslation", "getModelUri", "setModelUri", "getPosition", "setPosition", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class LocationPuck3D extends LocationPuck {
    private float modelOpacity;

    @NotNull
    private List<Float> modelRotation;

    @NotNull
    private List<Float> modelScale;

    @Nullable
    private String modelScaleExpression;

    @NotNull
    private List<Float> modelTranslation;

    @NotNull
    private String modelUri;

    @NotNull
    private List<Float> position;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LocationPuck3D(@NotNull String modelUri) {
        this(modelUri, null, 0.0f, null, null, null, null, 126, null);
        Intrinsics.j(modelUri, "modelUri");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LocationPuck3D copy$default(LocationPuck3D locationPuck3D, String str, List list, float f7, List list2, String str2, List list3, List list4, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = locationPuck3D.modelUri;
        }
        if ((i7 & 2) != 0) {
            list = locationPuck3D.position;
        }
        List list5 = list;
        if ((i7 & 4) != 0) {
            f7 = locationPuck3D.modelOpacity;
        }
        float f8 = f7;
        if ((i7 & 8) != 0) {
            list2 = locationPuck3D.modelScale;
        }
        List list6 = list2;
        if ((i7 & 16) != 0) {
            str2 = locationPuck3D.modelScaleExpression;
        }
        String str3 = str2;
        if ((i7 & 32) != 0) {
            list3 = locationPuck3D.modelTranslation;
        }
        List list7 = list3;
        if ((i7 & 64) != 0) {
            list4 = locationPuck3D.modelRotation;
        }
        return locationPuck3D.copy(str, list5, f8, list6, str3, list7, list4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModelUri() {
        return this.modelUri;
    }

    @NotNull
    public final List<Float> component2() {
        return this.position;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getModelOpacity() {
        return this.modelOpacity;
    }

    @NotNull
    public final List<Float> component4() {
        return this.modelScale;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getModelScaleExpression() {
        return this.modelScaleExpression;
    }

    @NotNull
    public final List<Float> component6() {
        return this.modelTranslation;
    }

    @NotNull
    public final List<Float> component7() {
        return this.modelRotation;
    }

    @NotNull
    public final LocationPuck3D copy(@NotNull String modelUri, @NotNull List<Float> position, float modelOpacity, @NotNull List<Float> modelScale, @Nullable String modelScaleExpression, @NotNull List<Float> modelTranslation, @NotNull List<Float> modelRotation) {
        Intrinsics.j(modelUri, "modelUri");
        Intrinsics.j(position, "position");
        Intrinsics.j(modelScale, "modelScale");
        Intrinsics.j(modelTranslation, "modelTranslation");
        Intrinsics.j(modelRotation, "modelRotation");
        return new LocationPuck3D(modelUri, position, modelOpacity, modelScale, modelScaleExpression, modelTranslation, modelRotation);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationPuck3D)) {
            return false;
        }
        LocationPuck3D locationPuck3D = (LocationPuck3D) other;
        return Intrinsics.e(this.modelUri, locationPuck3D.modelUri) && Intrinsics.e(this.position, locationPuck3D.position) && Intrinsics.e(Float.valueOf(this.modelOpacity), Float.valueOf(locationPuck3D.modelOpacity)) && Intrinsics.e(this.modelScale, locationPuck3D.modelScale) && Intrinsics.e(this.modelScaleExpression, locationPuck3D.modelScaleExpression) && Intrinsics.e(this.modelTranslation, locationPuck3D.modelTranslation) && Intrinsics.e(this.modelRotation, locationPuck3D.modelRotation);
    }

    public final float getModelOpacity() {
        return this.modelOpacity;
    }

    @NotNull
    public final List<Float> getModelRotation() {
        return this.modelRotation;
    }

    @NotNull
    public final List<Float> getModelScale() {
        return this.modelScale;
    }

    @Nullable
    public final String getModelScaleExpression() {
        return this.modelScaleExpression;
    }

    @NotNull
    public final List<Float> getModelTranslation() {
        return this.modelTranslation;
    }

    @NotNull
    public final String getModelUri() {
        return this.modelUri;
    }

    @NotNull
    public final List<Float> getPosition() {
        return this.position;
    }

    public int hashCode() {
        int iHashCode = ((((((this.modelUri.hashCode() * 31) + this.position.hashCode()) * 31) + Float.hashCode(this.modelOpacity)) * 31) + this.modelScale.hashCode()) * 31;
        String str = this.modelScaleExpression;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.modelTranslation.hashCode()) * 31) + this.modelRotation.hashCode();
    }

    public final void setModelOpacity(float f7) {
        this.modelOpacity = f7;
    }

    public final void setModelRotation(@NotNull List<Float> list) {
        Intrinsics.j(list, "<set-?>");
        this.modelRotation = list;
    }

    public final void setModelScale(@NotNull List<Float> list) {
        Intrinsics.j(list, "<set-?>");
        this.modelScale = list;
    }

    public final void setModelScaleExpression(@Nullable String str) {
        this.modelScaleExpression = str;
    }

    public final void setModelTranslation(@NotNull List<Float> list) {
        Intrinsics.j(list, "<set-?>");
        this.modelTranslation = list;
    }

    public final void setModelUri(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.modelUri = str;
    }

    public final void setPosition(@NotNull List<Float> list) {
        Intrinsics.j(list, "<set-?>");
        this.position = list;
    }

    @NotNull
    public String toString() {
        return "LocationPuck3D(modelUri=" + this.modelUri + ", position=" + this.position + ", modelOpacity=" + this.modelOpacity + ", modelScale=" + this.modelScale + ", modelScaleExpression=" + ((Object) this.modelScaleExpression) + ", modelTranslation=" + this.modelTranslation + ", modelRotation=" + this.modelRotation + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LocationPuck3D(@NotNull String modelUri, @NotNull List<Float> position) {
        this(modelUri, position, 0.0f, null, null, null, null, 124, null);
        Intrinsics.j(modelUri, "modelUri");
        Intrinsics.j(position, "position");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LocationPuck3D(@NotNull String modelUri, @NotNull List<Float> position, float f7) {
        this(modelUri, position, f7, null, null, null, null, 120, null);
        Intrinsics.j(modelUri, "modelUri");
        Intrinsics.j(position, "position");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LocationPuck3D(@NotNull String modelUri, @NotNull List<Float> position, float f7, @NotNull List<Float> modelScale) {
        this(modelUri, position, f7, modelScale, null, null, null, 112, null);
        Intrinsics.j(modelUri, "modelUri");
        Intrinsics.j(position, "position");
        Intrinsics.j(modelScale, "modelScale");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LocationPuck3D(@NotNull String modelUri, @NotNull List<Float> position, float f7, @NotNull List<Float> modelScale, @Nullable String str) {
        this(modelUri, position, f7, modelScale, str, null, null, 96, null);
        Intrinsics.j(modelUri, "modelUri");
        Intrinsics.j(position, "position");
        Intrinsics.j(modelScale, "modelScale");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LocationPuck3D(@NotNull String modelUri, @NotNull List<Float> position, float f7, @NotNull List<Float> modelScale, @Nullable String str, @NotNull List<Float> modelTranslation) {
        this(modelUri, position, f7, modelScale, str, modelTranslation, null, 64, null);
        Intrinsics.j(modelUri, "modelUri");
        Intrinsics.j(position, "position");
        Intrinsics.j(modelScale, "modelScale");
        Intrinsics.j(modelTranslation, "modelTranslation");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LocationPuck3D(String str, List list, float f7, List list2, String str2, List list3, List list4, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        int i8 = i7 & 2;
        Float fValueOf = Float.valueOf(0.0f);
        this(str, i8 != 0 ? f.n(fValueOf, fValueOf) : list, (i7 & 4) != 0 ? 1.0f : f7, (i7 & 8) != 0 ? f.n(Float.valueOf(1.0f), Float.valueOf(1.0f), Float.valueOf(1.0f)) : list2, (i7 & 16) != 0 ? null : str2, (i7 & 32) != 0 ? f.n(fValueOf, fValueOf, fValueOf) : list3, (i7 & 64) != 0 ? f.n(fValueOf, fValueOf, Float.valueOf(90.0f)) : list4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LocationPuck3D(@NotNull String modelUri, @NotNull List<Float> position, float f7, @NotNull List<Float> modelScale, @Nullable String str, @NotNull List<Float> modelTranslation, @NotNull List<Float> modelRotation) {
        super(null);
        Intrinsics.j(modelUri, "modelUri");
        Intrinsics.j(position, "position");
        Intrinsics.j(modelScale, "modelScale");
        Intrinsics.j(modelTranslation, "modelTranslation");
        Intrinsics.j(modelRotation, "modelRotation");
        this.modelUri = modelUri;
        this.position = position;
        this.modelOpacity = f7;
        this.modelScale = modelScale;
        this.modelScaleExpression = str;
        this.modelTranslation = modelTranslation;
        this.modelRotation = modelRotation;
    }
}
