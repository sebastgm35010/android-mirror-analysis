package com.mapbox.maps.plugin;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003JC\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0007HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000e¨\u0006("}, d2 = {"Lcom/mapbox/maps/plugin/LocationPuck2D;", "Lcom/mapbox/maps/plugin/LocationPuck;", "topImage", "Landroid/graphics/drawable/Drawable;", "bearingImage", "shadowImage", "scaleExpression", "", "opacity", "", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Ljava/lang/String;F)V", "getBearingImage", "()Landroid/graphics/drawable/Drawable;", "setBearingImage", "(Landroid/graphics/drawable/Drawable;)V", "getOpacity", "()F", "setOpacity", "(F)V", "getScaleExpression", "()Ljava/lang/String;", "setScaleExpression", "(Ljava/lang/String;)V", "getShadowImage", "setShadowImage", "getTopImage", "setTopImage", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class LocationPuck2D extends LocationPuck {

    @Nullable
    private Drawable bearingImage;
    private float opacity;

    @Nullable
    private String scaleExpression;

    @Nullable
    private Drawable shadowImage;

    @Nullable
    private Drawable topImage;

    @JvmOverloads
    public LocationPuck2D() {
        this(null, null, null, null, 0.0f, 31, null);
    }

    public static /* synthetic */ LocationPuck2D copy$default(LocationPuck2D locationPuck2D, Drawable drawable, Drawable drawable2, Drawable drawable3, String str, float f7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            drawable = locationPuck2D.topImage;
        }
        if ((i7 & 2) != 0) {
            drawable2 = locationPuck2D.bearingImage;
        }
        Drawable drawable4 = drawable2;
        if ((i7 & 4) != 0) {
            drawable3 = locationPuck2D.shadowImage;
        }
        Drawable drawable5 = drawable3;
        if ((i7 & 8) != 0) {
            str = locationPuck2D.scaleExpression;
        }
        String str2 = str;
        if ((i7 & 16) != 0) {
            f7 = locationPuck2D.opacity;
        }
        return locationPuck2D.copy(drawable, drawable4, drawable5, str2, f7);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Drawable getTopImage() {
        return this.topImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Drawable getBearingImage() {
        return this.bearingImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Drawable getShadowImage() {
        return this.shadowImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getScaleExpression() {
        return this.scaleExpression;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getOpacity() {
        return this.opacity;
    }

    @NotNull
    public final LocationPuck2D copy(@Nullable Drawable topImage, @Nullable Drawable bearingImage, @Nullable Drawable shadowImage, @Nullable String scaleExpression, float opacity) {
        return new LocationPuck2D(topImage, bearingImage, shadowImage, scaleExpression, opacity);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationPuck2D)) {
            return false;
        }
        LocationPuck2D locationPuck2D = (LocationPuck2D) other;
        return Intrinsics.e(this.topImage, locationPuck2D.topImage) && Intrinsics.e(this.bearingImage, locationPuck2D.bearingImage) && Intrinsics.e(this.shadowImage, locationPuck2D.shadowImage) && Intrinsics.e(this.scaleExpression, locationPuck2D.scaleExpression) && Intrinsics.e(Float.valueOf(this.opacity), Float.valueOf(locationPuck2D.opacity));
    }

    @Nullable
    public final Drawable getBearingImage() {
        return this.bearingImage;
    }

    public final float getOpacity() {
        return this.opacity;
    }

    @Nullable
    public final String getScaleExpression() {
        return this.scaleExpression;
    }

    @Nullable
    public final Drawable getShadowImage() {
        return this.shadowImage;
    }

    @Nullable
    public final Drawable getTopImage() {
        return this.topImage;
    }

    public int hashCode() {
        Drawable drawable = this.topImage;
        int iHashCode = (drawable == null ? 0 : drawable.hashCode()) * 31;
        Drawable drawable2 = this.bearingImage;
        int iHashCode2 = (iHashCode + (drawable2 == null ? 0 : drawable2.hashCode())) * 31;
        Drawable drawable3 = this.shadowImage;
        int iHashCode3 = (iHashCode2 + (drawable3 == null ? 0 : drawable3.hashCode())) * 31;
        String str = this.scaleExpression;
        return ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + Float.hashCode(this.opacity);
    }

    public final void setBearingImage(@Nullable Drawable drawable) {
        this.bearingImage = drawable;
    }

    public final void setOpacity(float f7) {
        this.opacity = f7;
    }

    public final void setScaleExpression(@Nullable String str) {
        this.scaleExpression = str;
    }

    public final void setShadowImage(@Nullable Drawable drawable) {
        this.shadowImage = drawable;
    }

    public final void setTopImage(@Nullable Drawable drawable) {
        this.topImage = drawable;
    }

    @NotNull
    public String toString() {
        return "LocationPuck2D(topImage=" + this.topImage + ", bearingImage=" + this.bearingImage + ", shadowImage=" + this.shadowImage + ", scaleExpression=" + ((Object) this.scaleExpression) + ", opacity=" + this.opacity + ')';
    }

    @JvmOverloads
    public LocationPuck2D(@Nullable Drawable drawable) {
        this(drawable, null, null, null, 0.0f, 30, null);
    }

    @JvmOverloads
    public LocationPuck2D(@Nullable Drawable drawable, @Nullable Drawable drawable2) {
        this(drawable, drawable2, null, null, 0.0f, 28, null);
    }

    @JvmOverloads
    public LocationPuck2D(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3) {
        this(drawable, drawable2, drawable3, null, 0.0f, 24, null);
    }

    @JvmOverloads
    public LocationPuck2D(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable String str) {
        this(drawable, drawable2, drawable3, str, 0.0f, 16, null);
    }

    public /* synthetic */ LocationPuck2D(Drawable drawable, Drawable drawable2, Drawable drawable3, String str, float f7, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : drawable, (i7 & 2) != 0 ? null : drawable2, (i7 & 4) != 0 ? null : drawable3, (i7 & 8) == 0 ? str : null, (i7 & 16) != 0 ? 1.0f : f7);
    }

    @JvmOverloads
    public LocationPuck2D(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable String str, float f7) {
        super(null);
        this.topImage = drawable;
        this.bearingImage = drawable2;
        this.shadowImage = drawable3;
        this.scaleExpression = str;
        this.opacity = f7;
    }
}
