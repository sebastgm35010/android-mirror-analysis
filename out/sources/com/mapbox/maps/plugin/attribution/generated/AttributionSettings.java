package com.mapbox.maps.plugin.attribution.generated;

import android.graphics.Color;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.material.badge.BadgeDrawable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b(\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BW\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0002\u0010\rJ\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003JY\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010-\u001a\u00020\u00032\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0005HÖ\u0001J\t\u00100\u001a\u000201HÖ\u0001R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001a\u0010\n\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017¨\u00062"}, d2 = {"Lcom/mapbox/maps/plugin/attribution/generated/AttributionSettings;", "", "enabled", "", "iconColor", "", "position", "marginLeft", "", "marginTop", "marginRight", "marginBottom", "clickable", "(ZIIFFFFZ)V", "getClickable", "()Z", "setClickable", "(Z)V", "getEnabled", "setEnabled", "getIconColor", "()I", "setIconColor", "(I)V", "getMarginBottom", "()F", "setMarginBottom", "(F)V", "getMarginLeft", "setMarginLeft", "getMarginRight", "setMarginRight", "getMarginTop", "setMarginTop", "getPosition", "setPosition", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class AttributionSettings {
    private boolean clickable;
    private boolean enabled;
    private int iconColor;
    private float marginBottom;
    private float marginLeft;
    private float marginRight;
    private float marginTop;
    private int position;

    @JvmOverloads
    public AttributionSettings() {
        this(false, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, false, 255, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIconColor() {
        return this.iconColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getMarginLeft() {
        return this.marginLeft;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getMarginTop() {
        return this.marginTop;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getMarginRight() {
        return this.marginRight;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getMarginBottom() {
        return this.marginBottom;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getClickable() {
        return this.clickable;
    }

    @NotNull
    public final AttributionSettings copy(boolean enabled, int iconColor, int position, float marginLeft, float marginTop, float marginRight, float marginBottom, boolean clickable) {
        return new AttributionSettings(enabled, iconColor, position, marginLeft, marginTop, marginRight, marginBottom, clickable);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttributionSettings)) {
            return false;
        }
        AttributionSettings attributionSettings = (AttributionSettings) other;
        return this.enabled == attributionSettings.enabled && this.iconColor == attributionSettings.iconColor && this.position == attributionSettings.position && Intrinsics.e(Float.valueOf(this.marginLeft), Float.valueOf(attributionSettings.marginLeft)) && Intrinsics.e(Float.valueOf(this.marginTop), Float.valueOf(attributionSettings.marginTop)) && Intrinsics.e(Float.valueOf(this.marginRight), Float.valueOf(attributionSettings.marginRight)) && Intrinsics.e(Float.valueOf(this.marginBottom), Float.valueOf(attributionSettings.marginBottom)) && this.clickable == attributionSettings.clickable;
    }

    public final boolean getClickable() {
        return this.clickable;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final int getIconColor() {
        return this.iconColor;
    }

    public final float getMarginBottom() {
        return this.marginBottom;
    }

    public final float getMarginLeft() {
        return this.marginLeft;
    }

    public final float getMarginRight() {
        return this.marginRight;
    }

    public final float getMarginTop() {
        return this.marginTop;
    }

    public final int getPosition() {
        return this.position;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public int hashCode() {
        boolean z6 = this.enabled;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        int iHashCode = ((((((((((((r6 * 31) + Integer.hashCode(this.iconColor)) * 31) + Integer.hashCode(this.position)) * 31) + Float.hashCode(this.marginLeft)) * 31) + Float.hashCode(this.marginTop)) * 31) + Float.hashCode(this.marginRight)) * 31) + Float.hashCode(this.marginBottom)) * 31;
        boolean z7 = this.clickable;
        return iHashCode + (z7 ? 1 : z7);
    }

    public final void setClickable(boolean z6) {
        this.clickable = z6;
    }

    public final void setEnabled(boolean z6) {
        this.enabled = z6;
    }

    public final void setIconColor(int i7) {
        this.iconColor = i7;
    }

    public final void setMarginBottom(float f7) {
        this.marginBottom = f7;
    }

    public final void setMarginLeft(float f7) {
        this.marginLeft = f7;
    }

    public final void setMarginRight(float f7) {
        this.marginRight = f7;
    }

    public final void setMarginTop(float f7) {
        this.marginTop = f7;
    }

    public final void setPosition(int i7) {
        this.position = i7;
    }

    @NotNull
    public String toString() {
        return "AttributionSettings(enabled=" + this.enabled + ", iconColor=" + this.iconColor + ", position=" + this.position + ", marginLeft=" + this.marginLeft + ", marginTop=" + this.marginTop + ", marginRight=" + this.marginRight + ", marginBottom=" + this.marginBottom + ", clickable=" + this.clickable + ')';
    }

    @JvmOverloads
    public AttributionSettings(boolean z6) {
        this(z6, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, false, 254, null);
    }

    @JvmOverloads
    public AttributionSettings(boolean z6, int i7) {
        this(z6, i7, 0, 0.0f, 0.0f, 0.0f, 0.0f, false, 252, null);
    }

    @JvmOverloads
    public AttributionSettings(boolean z6, int i7, int i8) {
        this(z6, i7, i8, 0.0f, 0.0f, 0.0f, 0.0f, false, 248, null);
    }

    @JvmOverloads
    public AttributionSettings(boolean z6, int i7, int i8, float f7) {
        this(z6, i7, i8, f7, 0.0f, 0.0f, 0.0f, false, PsExtractor.VIDEO_STREAM_MASK, null);
    }

    @JvmOverloads
    public AttributionSettings(boolean z6, int i7, int i8, float f7, float f8) {
        this(z6, i7, i8, f7, f8, 0.0f, 0.0f, false, 224, null);
    }

    @JvmOverloads
    public AttributionSettings(boolean z6, int i7, int i8, float f7, float f8, float f9) {
        this(z6, i7, i8, f7, f8, f9, 0.0f, false, PsExtractor.AUDIO_STREAM, null);
    }

    @JvmOverloads
    public AttributionSettings(boolean z6, int i7, int i8, float f7, float f8, float f9, float f10) {
        this(z6, i7, i8, f7, f8, f9, f10, false, 128, null);
    }

    @JvmOverloads
    public AttributionSettings(boolean z6, int i7, int i8, float f7, float f8, float f9, float f10, boolean z7) {
        this.enabled = z6;
        this.iconColor = i7;
        this.position = i8;
        this.marginLeft = f7;
        this.marginTop = f8;
        this.marginRight = f9;
        this.marginBottom = f10;
        this.clickable = z7;
    }

    public /* synthetic */ AttributionSettings(boolean z6, int i7, int i8, float f7, float f8, float f9, float f10, boolean z7, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? true : z6, (i9 & 2) != 0 ? Color.parseColor("#FF1E8CAB") : i7, (i9 & 4) != 0 ? BadgeDrawable.BOTTOM_START : i8, (i9 & 8) != 0 ? 92.0f : f7, (i9 & 16) != 0 ? 4.0f : f8, (i9 & 32) != 0 ? 4.0f : f9, (i9 & 64) == 0 ? f10 : 4.0f, (i9 & 128) == 0 ? z7 : true);
    }
}
