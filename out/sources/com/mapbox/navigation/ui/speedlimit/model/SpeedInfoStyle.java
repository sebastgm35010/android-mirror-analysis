package com.mapbox.navigation.ui.speedlimit.model;

import androidx.annotation.DrawableRes;
import androidx.annotation.StyleRes;
import com.mapbox.navigation.ui.speedlimit.R;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b \u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001e\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001e\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001e\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001e\u0010\u001b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001e\u0010\u001e\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001e\u0010!\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\b¨\u0006$"}, d2 = {"Lcom/mapbox/navigation/ui/speedlimit/model/SpeedInfoStyle;", "", "()V", "currentSpeedMutcdTextAppearance", "", "getCurrentSpeedMutcdTextAppearance", "()I", "setCurrentSpeedMutcdTextAppearance", "(I)V", "currentSpeedViennaTextAppearance", "getCurrentSpeedViennaTextAppearance", "setCurrentSpeedViennaTextAppearance", "mutcdLayoutBackground", "getMutcdLayoutBackground", "setMutcdLayoutBackground", "postedSpeedLegendTextAppearance", "getPostedSpeedLegendTextAppearance", "setPostedSpeedLegendTextAppearance", "postedSpeedMutcdLayoutBackground", "getPostedSpeedMutcdLayoutBackground", "setPostedSpeedMutcdLayoutBackground", "postedSpeedMutcdTextAppearance", "getPostedSpeedMutcdTextAppearance", "setPostedSpeedMutcdTextAppearance", "postedSpeedUnitTextAppearance", "getPostedSpeedUnitTextAppearance", "setPostedSpeedUnitTextAppearance", "postedSpeedViennaLayoutBackground", "getPostedSpeedViennaLayoutBackground", "setPostedSpeedViennaLayoutBackground", "postedSpeedViennaTextAppearance", "getPostedSpeedViennaTextAppearance", "setPostedSpeedViennaTextAppearance", "viennaLayoutBackground", "getViennaLayoutBackground", "setViennaLayoutBackground", "libnavui-speedlimit_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SpeedInfoStyle {

    @DrawableRes
    private int mutcdLayoutBackground = R.drawable.background_mutcd_outer_layout;

    @DrawableRes
    private int postedSpeedMutcdLayoutBackground = R.drawable.background_mutcd_posted_speed_limit;

    @StyleRes
    private int postedSpeedLegendTextAppearance = R.style.MapboxSpeedInfoMutcdLegendStyle;

    @StyleRes
    private int postedSpeedMutcdTextAppearance = R.style.MapboxSpeedInfoPostedSpeedMutcdStyle;

    @StyleRes
    private int postedSpeedUnitTextAppearance = R.style.MapboxSpeedInfoMutcdUnitStyle;

    @StyleRes
    private int currentSpeedMutcdTextAppearance = R.style.MapboxSpeedInfoCurrentSpeedMutcdStyle;

    @DrawableRes
    private int viennaLayoutBackground = R.drawable.background_vienna_outer_layout;

    @DrawableRes
    private int postedSpeedViennaLayoutBackground = R.drawable.background_vienna_posted_speed_limit;

    @StyleRes
    private int postedSpeedViennaTextAppearance = R.style.MapboxSpeedInfoPostedSpeedViennaStyle;

    @StyleRes
    private int currentSpeedViennaTextAppearance = R.style.MapboxSpeedInfoCurrentSpeedViennaStyle;

    public final int getCurrentSpeedMutcdTextAppearance() {
        return this.currentSpeedMutcdTextAppearance;
    }

    public final int getCurrentSpeedViennaTextAppearance() {
        return this.currentSpeedViennaTextAppearance;
    }

    public final int getMutcdLayoutBackground() {
        return this.mutcdLayoutBackground;
    }

    public final int getPostedSpeedLegendTextAppearance() {
        return this.postedSpeedLegendTextAppearance;
    }

    public final int getPostedSpeedMutcdLayoutBackground() {
        return this.postedSpeedMutcdLayoutBackground;
    }

    public final int getPostedSpeedMutcdTextAppearance() {
        return this.postedSpeedMutcdTextAppearance;
    }

    public final int getPostedSpeedUnitTextAppearance() {
        return this.postedSpeedUnitTextAppearance;
    }

    public final int getPostedSpeedViennaLayoutBackground() {
        return this.postedSpeedViennaLayoutBackground;
    }

    public final int getPostedSpeedViennaTextAppearance() {
        return this.postedSpeedViennaTextAppearance;
    }

    public final int getViennaLayoutBackground() {
        return this.viennaLayoutBackground;
    }

    public final void setCurrentSpeedMutcdTextAppearance(int i7) {
        this.currentSpeedMutcdTextAppearance = i7;
    }

    public final void setCurrentSpeedViennaTextAppearance(int i7) {
        this.currentSpeedViennaTextAppearance = i7;
    }

    public final void setMutcdLayoutBackground(int i7) {
        this.mutcdLayoutBackground = i7;
    }

    public final void setPostedSpeedLegendTextAppearance(int i7) {
        this.postedSpeedLegendTextAppearance = i7;
    }

    public final void setPostedSpeedMutcdLayoutBackground(int i7) {
        this.postedSpeedMutcdLayoutBackground = i7;
    }

    public final void setPostedSpeedMutcdTextAppearance(int i7) {
        this.postedSpeedMutcdTextAppearance = i7;
    }

    public final void setPostedSpeedUnitTextAppearance(int i7) {
        this.postedSpeedUnitTextAppearance = i7;
    }

    public final void setPostedSpeedViennaLayoutBackground(int i7) {
        this.postedSpeedViennaLayoutBackground = i7;
    }

    public final void setPostedSpeedViennaTextAppearance(int i7) {
        this.postedSpeedViennaTextAppearance = i7;
    }

    public final void setViennaLayoutBackground(int i7) {
        this.viennaLayoutBackground = i7;
    }
}
