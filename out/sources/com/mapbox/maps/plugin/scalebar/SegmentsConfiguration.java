package com.mapbox.maps.plugin.scalebar;

import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u001e\u0010\n\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000b0\b¢\u0006\u0002\u0010\fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J!\u0010!\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000b0\bHÆ\u0003JY\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2 \b\u0002\u0010\n\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000b0\bHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0006HÖ\u0001J\t\u0010'\u001a\u00020\tHÖ\u0001R2\u0010\n\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000b0\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001a¨\u0006("}, d2 = {"Lcom/mapbox/maps/plugin/scalebar/SegmentsConfiguration;", "", "unitDistance", "", "unitBarWidth", "rectCount", "", "labelTexts", "", "", "labelMarginsAndAnchor", "Lkotlin/Triple;", "(FFILjava/util/List;Ljava/util/List;)V", "getLabelMarginsAndAnchor", "()Ljava/util/List;", "setLabelMarginsAndAnchor", "(Ljava/util/List;)V", "getLabelTexts", "setLabelTexts", "getRectCount", "()I", "setRectCount", "(I)V", "getUnitBarWidth", "()F", "setUnitBarWidth", "(F)V", "getUnitDistance", "setUnitDistance", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "plugin-scalebar_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class SegmentsConfiguration {

    @NotNull
    private List<Triple<Float, Float, Float>> labelMarginsAndAnchor;

    @NotNull
    private List<String> labelTexts;
    private int rectCount;
    private float unitBarWidth;
    private float unitDistance;

    public SegmentsConfiguration(float f7, float f8, int i7, @NotNull List<String> labelTexts, @NotNull List<Triple<Float, Float, Float>> labelMarginsAndAnchor) {
        Intrinsics.j(labelTexts, "labelTexts");
        Intrinsics.j(labelMarginsAndAnchor, "labelMarginsAndAnchor");
        this.unitDistance = f7;
        this.unitBarWidth = f8;
        this.rectCount = i7;
        this.labelTexts = labelTexts;
        this.labelMarginsAndAnchor = labelMarginsAndAnchor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SegmentsConfiguration copy$default(SegmentsConfiguration segmentsConfiguration, float f7, float f8, int i7, List list, List list2, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            f7 = segmentsConfiguration.unitDistance;
        }
        if ((i8 & 2) != 0) {
            f8 = segmentsConfiguration.unitBarWidth;
        }
        float f9 = f8;
        if ((i8 & 4) != 0) {
            i7 = segmentsConfiguration.rectCount;
        }
        int i9 = i7;
        if ((i8 & 8) != 0) {
            list = segmentsConfiguration.labelTexts;
        }
        List list3 = list;
        if ((i8 & 16) != 0) {
            list2 = segmentsConfiguration.labelMarginsAndAnchor;
        }
        return segmentsConfiguration.copy(f7, f9, i9, list3, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getUnitDistance() {
        return this.unitDistance;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getUnitBarWidth() {
        return this.unitBarWidth;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRectCount() {
        return this.rectCount;
    }

    @NotNull
    public final List<String> component4() {
        return this.labelTexts;
    }

    @NotNull
    public final List<Triple<Float, Float, Float>> component5() {
        return this.labelMarginsAndAnchor;
    }

    @NotNull
    public final SegmentsConfiguration copy(float unitDistance, float unitBarWidth, int rectCount, @NotNull List<String> labelTexts, @NotNull List<Triple<Float, Float, Float>> labelMarginsAndAnchor) {
        Intrinsics.j(labelTexts, "labelTexts");
        Intrinsics.j(labelMarginsAndAnchor, "labelMarginsAndAnchor");
        return new SegmentsConfiguration(unitDistance, unitBarWidth, rectCount, labelTexts, labelMarginsAndAnchor);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SegmentsConfiguration)) {
            return false;
        }
        SegmentsConfiguration segmentsConfiguration = (SegmentsConfiguration) other;
        return Intrinsics.e(Float.valueOf(this.unitDistance), Float.valueOf(segmentsConfiguration.unitDistance)) && Intrinsics.e(Float.valueOf(this.unitBarWidth), Float.valueOf(segmentsConfiguration.unitBarWidth)) && this.rectCount == segmentsConfiguration.rectCount && Intrinsics.e(this.labelTexts, segmentsConfiguration.labelTexts) && Intrinsics.e(this.labelMarginsAndAnchor, segmentsConfiguration.labelMarginsAndAnchor);
    }

    @NotNull
    public final List<Triple<Float, Float, Float>> getLabelMarginsAndAnchor() {
        return this.labelMarginsAndAnchor;
    }

    @NotNull
    public final List<String> getLabelTexts() {
        return this.labelTexts;
    }

    public final int getRectCount() {
        return this.rectCount;
    }

    public final float getUnitBarWidth() {
        return this.unitBarWidth;
    }

    public final float getUnitDistance() {
        return this.unitDistance;
    }

    public int hashCode() {
        return (((((((Float.hashCode(this.unitDistance) * 31) + Float.hashCode(this.unitBarWidth)) * 31) + Integer.hashCode(this.rectCount)) * 31) + this.labelTexts.hashCode()) * 31) + this.labelMarginsAndAnchor.hashCode();
    }

    public final void setLabelMarginsAndAnchor(@NotNull List<Triple<Float, Float, Float>> list) {
        Intrinsics.j(list, "<set-?>");
        this.labelMarginsAndAnchor = list;
    }

    public final void setLabelTexts(@NotNull List<String> list) {
        Intrinsics.j(list, "<set-?>");
        this.labelTexts = list;
    }

    public final void setRectCount(int i7) {
        this.rectCount = i7;
    }

    public final void setUnitBarWidth(float f7) {
        this.unitBarWidth = f7;
    }

    public final void setUnitDistance(float f7) {
        this.unitDistance = f7;
    }

    @NotNull
    public String toString() {
        return "SegmentsConfiguration(unitDistance=" + this.unitDistance + ", unitBarWidth=" + this.unitBarWidth + ", rectCount=" + this.rectCount + ", labelTexts=" + this.labelTexts + ", labelMarginsAndAnchor=" + this.labelMarginsAndAnchor + ')';
    }
}
