package com.mapbox.maps.plugin.logo.generated;

import com.google.android.material.badge.BadgeDrawable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b!\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003JE\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0013\u0010%\u001a\u00020\u00032\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0005HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\n\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006*"}, d2 = {"Lcom/mapbox/maps/plugin/logo/generated/LogoSettings;", "", "enabled", "", "position", "", "marginLeft", "", "marginTop", "marginRight", "marginBottom", "(ZIFFFF)V", "getEnabled", "()Z", "setEnabled", "(Z)V", "getMarginBottom", "()F", "setMarginBottom", "(F)V", "getMarginLeft", "setMarginLeft", "getMarginRight", "setMarginRight", "getMarginTop", "setMarginTop", "getPosition", "()I", "setPosition", "(I)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class LogoSettings {
    private boolean enabled;
    private float marginBottom;
    private float marginLeft;
    private float marginRight;
    private float marginTop;
    private int position;

    @JvmOverloads
    public LogoSettings() {
        this(false, 0, 0.0f, 0.0f, 0.0f, 0.0f, 63, null);
    }

    public static /* synthetic */ LogoSettings copy$default(LogoSettings logoSettings, boolean z6, int i7, float f7, float f8, float f9, float f10, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            z6 = logoSettings.enabled;
        }
        if ((i8 & 2) != 0) {
            i7 = logoSettings.position;
        }
        int i9 = i7;
        if ((i8 & 4) != 0) {
            f7 = logoSettings.marginLeft;
        }
        float f11 = f7;
        if ((i8 & 8) != 0) {
            f8 = logoSettings.marginTop;
        }
        float f12 = f8;
        if ((i8 & 16) != 0) {
            f9 = logoSettings.marginRight;
        }
        float f13 = f9;
        if ((i8 & 32) != 0) {
            f10 = logoSettings.marginBottom;
        }
        return logoSettings.copy(z6, i9, f11, f12, f13, f10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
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

    @NotNull
    public final LogoSettings copy(boolean enabled, int position, float marginLeft, float marginTop, float marginRight, float marginBottom) {
        return new LogoSettings(enabled, position, marginLeft, marginTop, marginRight, marginBottom);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogoSettings)) {
            return false;
        }
        LogoSettings logoSettings = (LogoSettings) other;
        return this.enabled == logoSettings.enabled && this.position == logoSettings.position && Intrinsics.e(Float.valueOf(this.marginLeft), Float.valueOf(logoSettings.marginLeft)) && Intrinsics.e(Float.valueOf(this.marginTop), Float.valueOf(logoSettings.marginTop)) && Intrinsics.e(Float.valueOf(this.marginRight), Float.valueOf(logoSettings.marginRight)) && Intrinsics.e(Float.valueOf(this.marginBottom), Float.valueOf(logoSettings.marginBottom));
    }

    public final boolean getEnabled() {
        return this.enabled;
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
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    public int hashCode() {
        boolean z6 = this.enabled;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        return (((((((((r6 * 31) + Integer.hashCode(this.position)) * 31) + Float.hashCode(this.marginLeft)) * 31) + Float.hashCode(this.marginTop)) * 31) + Float.hashCode(this.marginRight)) * 31) + Float.hashCode(this.marginBottom);
    }

    public final void setEnabled(boolean z6) {
        this.enabled = z6;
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
        return "LogoSettings(enabled=" + this.enabled + ", position=" + this.position + ", marginLeft=" + this.marginLeft + ", marginTop=" + this.marginTop + ", marginRight=" + this.marginRight + ", marginBottom=" + this.marginBottom + ')';
    }

    @JvmOverloads
    public LogoSettings(boolean z6) {
        this(z6, 0, 0.0f, 0.0f, 0.0f, 0.0f, 62, null);
    }

    @JvmOverloads
    public LogoSettings(boolean z6, int i7) {
        this(z6, i7, 0.0f, 0.0f, 0.0f, 0.0f, 60, null);
    }

    @JvmOverloads
    public LogoSettings(boolean z6, int i7, float f7) {
        this(z6, i7, f7, 0.0f, 0.0f, 0.0f, 56, null);
    }

    @JvmOverloads
    public LogoSettings(boolean z6, int i7, float f7, float f8) {
        this(z6, i7, f7, f8, 0.0f, 0.0f, 48, null);
    }

    @JvmOverloads
    public LogoSettings(boolean z6, int i7, float f7, float f8, float f9) {
        this(z6, i7, f7, f8, f9, 0.0f, 32, null);
    }

    @JvmOverloads
    public LogoSettings(boolean z6, int i7, float f7, float f8, float f9, float f10) {
        this.enabled = z6;
        this.position = i7;
        this.marginLeft = f7;
        this.marginTop = f8;
        this.marginRight = f9;
        this.marginBottom = f10;
    }

    public /* synthetic */ LogoSettings(boolean z6, int i7, float f7, float f8, float f9, float f10, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? true : z6, (i8 & 2) != 0 ? BadgeDrawable.BOTTOM_START : i7, (i8 & 4) != 0 ? 4.0f : f7, (i8 & 8) != 0 ? 4.0f : f8, (i8 & 16) != 0 ? 4.0f : f9, (i8 & 32) == 0 ? f10 : 4.0f);
    }
}
