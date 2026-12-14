package com.mapbox.maps.plugin.scalebar.generated;

import androidx.core.view.ViewCompat;
import com.google.android.material.badge.BadgeDrawable;
import com.huawei.hms.framework.common.EmuiUtil;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\t\n\u0002\bI\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BÅ\u0001\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003¢\u0006\u0002\u0010\u0019J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0007HÆ\u0003J\t\u0010I\u001a\u00020\u0007HÆ\u0003J\t\u0010J\u001a\u00020\u0007HÆ\u0003J\t\u0010K\u001a\u00020\u0007HÆ\u0003J\t\u0010L\u001a\u00020\u0007HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0015HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0007HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0005HÆ\u0003J\t\u0010S\u001a\u00020\u0007HÆ\u0003J\t\u0010T\u001a\u00020\u0007HÆ\u0003J\t\u0010U\u001a\u00020\u0007HÆ\u0003J\t\u0010V\u001a\u00020\u0007HÆ\u0003J\t\u0010W\u001a\u00020\u0005HÆ\u0003J\t\u0010X\u001a\u00020\u0005HÆ\u0003J\t\u0010Y\u001a\u00020\u0005HÆ\u0003JÇ\u0001\u0010Z\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0003HÆ\u0001J\u0013\u0010[\u001a\u00020\u00032\b\u0010\\\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010]\u001a\u00020\u0005HÖ\u0001J\t\u0010^\u001a\u00020_HÖ\u0001R\u001a\u0010\u000e\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR\u001a\u0010\u0013\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u001f\"\u0004\b$\u0010!R\u001a\u0010\n\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010\u001dR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001b\"\u0004\b(\u0010\u001dR\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001b\"\u0004\b*\u0010\u001dR\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001b\"\u0004\b,\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010.\"\u0004\b2\u00100R\u001a\u0010\u0017\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001b\"\u0004\b4\u0010\u001dR\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010.\"\u0004\b:\u00100R\u001a\u0010\u0016\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u001f\"\u0004\b<\u0010!R\u001a\u0010\u0010\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u001b\"\u0004\b>\u0010\u001dR\u001a\u0010\u0011\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u001b\"\u0004\b@\u0010\u001dR\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010.\"\u0004\bB\u00100R\u001a\u0010\u0012\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u001b\"\u0004\bD\u0010\u001dR\u001a\u0010\u0018\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\u001f\"\u0004\bF\u0010!¨\u0006`"}, d2 = {"Lcom/mapbox/maps/plugin/scalebar/generated/ScaleBarSettings;", "", "enabled", "", "position", "", "marginLeft", "", "marginTop", "marginRight", "marginBottom", "textColor", "primaryColor", "secondaryColor", "borderWidth", "height", "textBarMargin", "textBorderWidth", "textSize", "isMetricUnits", "refreshInterval", "", "showTextBorder", "ratio", "useContinuousRendering", "(ZIFFFFIIIFFFFFZJZFZ)V", "getBorderWidth", "()F", "setBorderWidth", "(F)V", "getEnabled", "()Z", "setEnabled", "(Z)V", "getHeight", "setHeight", "setMetricUnits", "getMarginBottom", "setMarginBottom", "getMarginLeft", "setMarginLeft", "getMarginRight", "setMarginRight", "getMarginTop", "setMarginTop", "getPosition", "()I", "setPosition", "(I)V", EmuiUtil.GET_PRIMARY_COLOR, "setPrimaryColor", "getRatio", "setRatio", "getRefreshInterval", "()J", "setRefreshInterval", "(J)V", "getSecondaryColor", "setSecondaryColor", "getShowTextBorder", "setShowTextBorder", "getTextBarMargin", "setTextBarMargin", "getTextBorderWidth", "setTextBorderWidth", "getTextColor", "setTextColor", "getTextSize", "setTextSize", "getUseContinuousRendering", "setUseContinuousRendering", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ScaleBarSettings {
    private float borderWidth;
    private boolean enabled;
    private float height;
    private boolean isMetricUnits;
    private float marginBottom;
    private float marginLeft;
    private float marginRight;
    private float marginTop;
    private int position;
    private int primaryColor;
    private float ratio;
    private long refreshInterval;
    private int secondaryColor;
    private boolean showTextBorder;
    private float textBarMargin;
    private float textBorderWidth;
    private int textColor;
    private float textSize;
    private boolean useContinuousRendering;

    @JvmOverloads
    public ScaleBarSettings() {
        this(false, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, 0L, false, 0.0f, false, 524287, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final float getBorderWidth() {
        return this.borderWidth;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final float getTextBarMargin() {
        return this.textBarMargin;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final float getTextBorderWidth() {
        return this.textBorderWidth;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final float getTextSize() {
        return this.textSize;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIsMetricUnits() {
        return this.isMetricUnits;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final long getRefreshInterval() {
        return this.refreshInterval;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getShowTextBorder() {
        return this.showTextBorder;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final float getRatio() {
        return this.ratio;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getUseContinuousRendering() {
        return this.useContinuousRendering;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getMarginLeft() {
        return this.marginLeft;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getMarginTop() {
        return this.marginTop;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getMarginRight() {
        return this.marginRight;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getMarginBottom() {
        return this.marginBottom;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getPrimaryColor() {
        return this.primaryColor;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getSecondaryColor() {
        return this.secondaryColor;
    }

    @NotNull
    public final ScaleBarSettings copy(boolean enabled, int position, float marginLeft, float marginTop, float marginRight, float marginBottom, int textColor, int primaryColor, int secondaryColor, float borderWidth, float height, float textBarMargin, float textBorderWidth, float textSize, boolean isMetricUnits, long refreshInterval, boolean showTextBorder, float ratio, boolean useContinuousRendering) {
        return new ScaleBarSettings(enabled, position, marginLeft, marginTop, marginRight, marginBottom, textColor, primaryColor, secondaryColor, borderWidth, height, textBarMargin, textBorderWidth, textSize, isMetricUnits, refreshInterval, showTextBorder, ratio, useContinuousRendering);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScaleBarSettings)) {
            return false;
        }
        ScaleBarSettings scaleBarSettings = (ScaleBarSettings) other;
        return this.enabled == scaleBarSettings.enabled && this.position == scaleBarSettings.position && Intrinsics.e(Float.valueOf(this.marginLeft), Float.valueOf(scaleBarSettings.marginLeft)) && Intrinsics.e(Float.valueOf(this.marginTop), Float.valueOf(scaleBarSettings.marginTop)) && Intrinsics.e(Float.valueOf(this.marginRight), Float.valueOf(scaleBarSettings.marginRight)) && Intrinsics.e(Float.valueOf(this.marginBottom), Float.valueOf(scaleBarSettings.marginBottom)) && this.textColor == scaleBarSettings.textColor && this.primaryColor == scaleBarSettings.primaryColor && this.secondaryColor == scaleBarSettings.secondaryColor && Intrinsics.e(Float.valueOf(this.borderWidth), Float.valueOf(scaleBarSettings.borderWidth)) && Intrinsics.e(Float.valueOf(this.height), Float.valueOf(scaleBarSettings.height)) && Intrinsics.e(Float.valueOf(this.textBarMargin), Float.valueOf(scaleBarSettings.textBarMargin)) && Intrinsics.e(Float.valueOf(this.textBorderWidth), Float.valueOf(scaleBarSettings.textBorderWidth)) && Intrinsics.e(Float.valueOf(this.textSize), Float.valueOf(scaleBarSettings.textSize)) && this.isMetricUnits == scaleBarSettings.isMetricUnits && this.refreshInterval == scaleBarSettings.refreshInterval && this.showTextBorder == scaleBarSettings.showTextBorder && Intrinsics.e(Float.valueOf(this.ratio), Float.valueOf(scaleBarSettings.ratio)) && this.useContinuousRendering == scaleBarSettings.useContinuousRendering;
    }

    public final float getBorderWidth() {
        return this.borderWidth;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final float getHeight() {
        return this.height;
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

    public final int getPrimaryColor() {
        return this.primaryColor;
    }

    public final float getRatio() {
        return this.ratio;
    }

    public final long getRefreshInterval() {
        return this.refreshInterval;
    }

    public final int getSecondaryColor() {
        return this.secondaryColor;
    }

    public final boolean getShowTextBorder() {
        return this.showTextBorder;
    }

    public final float getTextBarMargin() {
        return this.textBarMargin;
    }

    public final float getTextBorderWidth() {
        return this.textBorderWidth;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final float getTextSize() {
        return this.textSize;
    }

    public final boolean getUseContinuousRendering() {
        return this.useContinuousRendering;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v29, types: [int] */
    /* JADX WARN: Type inference failed for: r0v33, types: [int] */
    /* JADX WARN: Type inference failed for: r0v37, types: [int] */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v27, types: [int] */
    /* JADX WARN: Type inference failed for: r2v31, types: [int] */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    public int hashCode() {
        boolean z6 = this.enabled;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        int iHashCode = ((((((((((((((((((((((((((r6 * 31) + Integer.hashCode(this.position)) * 31) + Float.hashCode(this.marginLeft)) * 31) + Float.hashCode(this.marginTop)) * 31) + Float.hashCode(this.marginRight)) * 31) + Float.hashCode(this.marginBottom)) * 31) + Integer.hashCode(this.textColor)) * 31) + Integer.hashCode(this.primaryColor)) * 31) + Integer.hashCode(this.secondaryColor)) * 31) + Float.hashCode(this.borderWidth)) * 31) + Float.hashCode(this.height)) * 31) + Float.hashCode(this.textBarMargin)) * 31) + Float.hashCode(this.textBorderWidth)) * 31) + Float.hashCode(this.textSize)) * 31;
        boolean z7 = this.isMetricUnits;
        ?? r7 = z7;
        if (z7) {
            r7 = 1;
        }
        int iHashCode2 = (((iHashCode + r7) * 31) + Long.hashCode(this.refreshInterval)) * 31;
        boolean z8 = this.showTextBorder;
        ?? r8 = z8;
        if (z8) {
            r8 = 1;
        }
        int iHashCode3 = (((iHashCode2 + r8) * 31) + Float.hashCode(this.ratio)) * 31;
        boolean z9 = this.useContinuousRendering;
        return iHashCode3 + (z9 ? 1 : z9);
    }

    public final boolean isMetricUnits() {
        return this.isMetricUnits;
    }

    public final void setBorderWidth(float f7) {
        this.borderWidth = f7;
    }

    public final void setEnabled(boolean z6) {
        this.enabled = z6;
    }

    public final void setHeight(float f7) {
        this.height = f7;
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

    public final void setMetricUnits(boolean z6) {
        this.isMetricUnits = z6;
    }

    public final void setPosition(int i7) {
        this.position = i7;
    }

    public final void setPrimaryColor(int i7) {
        this.primaryColor = i7;
    }

    public final void setRatio(float f7) {
        this.ratio = f7;
    }

    public final void setRefreshInterval(long j7) {
        this.refreshInterval = j7;
    }

    public final void setSecondaryColor(int i7) {
        this.secondaryColor = i7;
    }

    public final void setShowTextBorder(boolean z6) {
        this.showTextBorder = z6;
    }

    public final void setTextBarMargin(float f7) {
        this.textBarMargin = f7;
    }

    public final void setTextBorderWidth(float f7) {
        this.textBorderWidth = f7;
    }

    public final void setTextColor(int i7) {
        this.textColor = i7;
    }

    public final void setTextSize(float f7) {
        this.textSize = f7;
    }

    public final void setUseContinuousRendering(boolean z6) {
        this.useContinuousRendering = z6;
    }

    @NotNull
    public String toString() {
        return "ScaleBarSettings(enabled=" + this.enabled + ", position=" + this.position + ", marginLeft=" + this.marginLeft + ", marginTop=" + this.marginTop + ", marginRight=" + this.marginRight + ", marginBottom=" + this.marginBottom + ", textColor=" + this.textColor + ", primaryColor=" + this.primaryColor + ", secondaryColor=" + this.secondaryColor + ", borderWidth=" + this.borderWidth + ", height=" + this.height + ", textBarMargin=" + this.textBarMargin + ", textBorderWidth=" + this.textBorderWidth + ", textSize=" + this.textSize + ", isMetricUnits=" + this.isMetricUnits + ", refreshInterval=" + this.refreshInterval + ", showTextBorder=" + this.showTextBorder + ", ratio=" + this.ratio + ", useContinuousRendering=" + this.useContinuousRendering + ')';
    }

    @JvmOverloads
    public ScaleBarSettings(boolean z6) {
        this(z6, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, 0L, false, 0.0f, false, 524286, null);
    }

    @JvmOverloads
    public ScaleBarSettings(boolean z6, int i7) {
        this(z6, i7, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, 0L, false, 0.0f, false, 524284, null);
    }

    @JvmOverloads
    public ScaleBarSettings(boolean z6, int i7, float f7) {
        this(z6, i7, f7, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, 0L, false, 0.0f, false, 524280, null);
    }

    @JvmOverloads
    public ScaleBarSettings(boolean z6, int i7, float f7, float f8) {
        this(z6, i7, f7, f8, 0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, 0L, false, 0.0f, false, 524272, null);
    }

    @JvmOverloads
    public ScaleBarSettings(boolean z6, int i7, float f7, float f8, float f9) {
        this(z6, i7, f7, f8, f9, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, 0L, false, 0.0f, false, 524256, null);
    }

    @JvmOverloads
    public ScaleBarSettings(boolean z6, int i7, float f7, float f8, float f9, float f10) {
        this(z6, i7, f7, f8, f9, f10, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, 0L, false, 0.0f, false, 524224, null);
    }

    @JvmOverloads
    public ScaleBarSettings(boolean z6, int i7, float f7, float f8, float f9, float f10, int i8) {
        this(z6, i7, f7, f8, f9, f10, i8, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, 0L, false, 0.0f, false, 524160, null);
    }

    @JvmOverloads
    public ScaleBarSettings(boolean z6, int i7, float f7, float f8, float f9, float f10, int i8, int i9) {
        this(z6, i7, f7, f8, f9, f10, i8, i9, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, 0L, false, 0.0f, false, 524032, null);
    }

    @JvmOverloads
    public ScaleBarSettings(boolean z6, int i7, float f7, float f8, float f9, float f10, int i8, int i9, int i10) {
        this(z6, i7, f7, f8, f9, f10, i8, i9, i10, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, 0L, false, 0.0f, false, 523776, null);
    }

    @JvmOverloads
    public ScaleBarSettings(boolean z6, int i7, float f7, float f8, float f9, float f10, int i8, int i9, int i10, float f11) {
        this(z6, i7, f7, f8, f9, f10, i8, i9, i10, f11, 0.0f, 0.0f, 0.0f, 0.0f, false, 0L, false, 0.0f, false, 523264, null);
    }

    @JvmOverloads
    public ScaleBarSettings(boolean z6, int i7, float f7, float f8, float f9, float f10, int i8, int i9, int i10, float f11, float f12) {
        this(z6, i7, f7, f8, f9, f10, i8, i9, i10, f11, f12, 0.0f, 0.0f, 0.0f, false, 0L, false, 0.0f, false, 522240, null);
    }

    @JvmOverloads
    public ScaleBarSettings(boolean z6, int i7, float f7, float f8, float f9, float f10, int i8, int i9, int i10, float f11, float f12, float f13) {
        this(z6, i7, f7, f8, f9, f10, i8, i9, i10, f11, f12, f13, 0.0f, 0.0f, false, 0L, false, 0.0f, false, 520192, null);
    }

    @JvmOverloads
    public ScaleBarSettings(boolean z6, int i7, float f7, float f8, float f9, float f10, int i8, int i9, int i10, float f11, float f12, float f13, float f14) {
        this(z6, i7, f7, f8, f9, f10, i8, i9, i10, f11, f12, f13, f14, 0.0f, false, 0L, false, 0.0f, false, 516096, null);
    }

    @JvmOverloads
    public ScaleBarSettings(boolean z6, int i7, float f7, float f8, float f9, float f10, int i8, int i9, int i10, float f11, float f12, float f13, float f14, float f15) {
        this(z6, i7, f7, f8, f9, f10, i8, i9, i10, f11, f12, f13, f14, f15, false, 0L, false, 0.0f, false, 507904, null);
    }

    @JvmOverloads
    public ScaleBarSettings(boolean z6, int i7, float f7, float f8, float f9, float f10, int i8, int i9, int i10, float f11, float f12, float f13, float f14, float f15, boolean z7) {
        this(z6, i7, f7, f8, f9, f10, i8, i9, i10, f11, f12, f13, f14, f15, z7, 0L, false, 0.0f, false, 491520, null);
    }

    @JvmOverloads
    public ScaleBarSettings(boolean z6, int i7, float f7, float f8, float f9, float f10, int i8, int i9, int i10, float f11, float f12, float f13, float f14, float f15, boolean z7, long j7) {
        this(z6, i7, f7, f8, f9, f10, i8, i9, i10, f11, f12, f13, f14, f15, z7, j7, false, 0.0f, false, 458752, null);
    }

    @JvmOverloads
    public ScaleBarSettings(boolean z6, int i7, float f7, float f8, float f9, float f10, int i8, int i9, int i10, float f11, float f12, float f13, float f14, float f15, boolean z7, long j7, boolean z8) {
        this(z6, i7, f7, f8, f9, f10, i8, i9, i10, f11, f12, f13, f14, f15, z7, j7, z8, 0.0f, false, 393216, null);
    }

    @JvmOverloads
    public ScaleBarSettings(boolean z6, int i7, float f7, float f8, float f9, float f10, int i8, int i9, int i10, float f11, float f12, float f13, float f14, float f15, boolean z7, long j7, boolean z8, float f16) {
        this(z6, i7, f7, f8, f9, f10, i8, i9, i10, f11, f12, f13, f14, f15, z7, j7, z8, f16, false, 262144, null);
    }

    @JvmOverloads
    public ScaleBarSettings(boolean z6, int i7, float f7, float f8, float f9, float f10, int i8, int i9, int i10, float f11, float f12, float f13, float f14, float f15, boolean z7, long j7, boolean z8, float f16, boolean z9) {
        this.enabled = z6;
        this.position = i7;
        this.marginLeft = f7;
        this.marginTop = f8;
        this.marginRight = f9;
        this.marginBottom = f10;
        this.textColor = i8;
        this.primaryColor = i9;
        this.secondaryColor = i10;
        this.borderWidth = f11;
        this.height = f12;
        this.textBarMargin = f13;
        this.textBorderWidth = f14;
        this.textSize = f15;
        this.isMetricUnits = z7;
        this.refreshInterval = j7;
        this.showTextBorder = z8;
        this.ratio = f16;
        this.useContinuousRendering = z9;
    }

    public /* synthetic */ ScaleBarSettings(boolean z6, int i7, float f7, float f8, float f9, float f10, int i8, int i9, int i10, float f11, float f12, float f13, float f14, float f15, boolean z7, long j7, boolean z8, float f16, boolean z9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? true : z6, (i11 & 2) != 0 ? BadgeDrawable.TOP_START : i7, (i11 & 4) != 0 ? 4.0f : f7, (i11 & 8) != 0 ? 4.0f : f8, (i11 & 16) != 0 ? 4.0f : f9, (i11 & 32) == 0 ? f10 : 4.0f, (i11 & 64) != 0 ? -16777216 : i8, (i11 & 128) == 0 ? i9 : ViewCompat.MEASURED_STATE_MASK, (i11 & 256) != 0 ? -1 : i10, (i11 & 512) != 0 ? 2.0f : f11, (i11 & 1024) != 0 ? 2.0f : f12, (i11 & 2048) != 0 ? 8.0f : f13, (i11 & 4096) == 0 ? f14 : 2.0f, (i11 & 8192) == 0 ? f15 : 8.0f, (i11 & 16384) != 0 ? true : z7, (i11 & 32768) != 0 ? 15L : j7, (i11 & 65536) != 0 ? true : z8, (i11 & 131072) != 0 ? 0.5f : f16, (i11 & 262144) != 0 ? false : z9);
    }
}
