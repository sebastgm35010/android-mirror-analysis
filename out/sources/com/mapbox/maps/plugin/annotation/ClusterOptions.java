package com.mapbox.maps.plugin.annotation;

import com.mapbox.bindgen.Value;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.e;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b&\b\u0086\b\u0018\u00002\u00020\u0001B¹\u0001\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\u001a\b\u0002\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u00130\u0012\u0012(\b\u0002\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0017¢\u0006\u0002\u0010\u0018J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\u001b\u0010.\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u00130\u0012HÆ\u0003J)\u0010/\u001a\"\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0017HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00102\u001a\u00020\tHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00104\u001a\u00020\fHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00106\u001a\u00020\tHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0007HÆ\u0003J»\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000e\u001a\u00020\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00052\u001a\b\u0002\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u00130\u00122(\b\u0002\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0017HÆ\u0001J\u0013\u00109\u001a\u00020\u00032\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020\fHÖ\u0001J\t\u0010<\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R1\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0017¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R#\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001c¨\u0006="}, d2 = {"Lcom/mapbox/maps/plugin/annotation/ClusterOptions;", "", "cluster", "", "clusterRadius", "", "circleRadiusExpression", "Lcom/mapbox/bindgen/Value;", "circleRadius", "", "textColorExpression", "textColor", "", "textSizeExpression", "textSize", "textField", "clusterMaxZoom", "colorLevels", "", "Lkotlin/Pair;", "clusterProperties", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "(ZJLcom/mapbox/bindgen/Value;DLcom/mapbox/bindgen/Value;ILcom/mapbox/bindgen/Value;DLcom/mapbox/bindgen/Value;JLjava/util/List;Ljava/util/HashMap;)V", "getCircleRadius", "()D", "getCircleRadiusExpression", "()Lcom/mapbox/bindgen/Value;", "getCluster", "()Z", "getClusterMaxZoom", "()J", "getClusterProperties", "()Ljava/util/HashMap;", "getClusterRadius", "getColorLevels", "()Ljava/util/List;", "getTextColor", "()I", "getTextColorExpression", "getTextField", "getTextSize", "getTextSizeExpression", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ClusterOptions {
    private final double circleRadius;

    @Nullable
    private final Value circleRadiusExpression;
    private final boolean cluster;
    private final long clusterMaxZoom;

    @Nullable
    private final HashMap<String, Object> clusterProperties;
    private final long clusterRadius;

    @NotNull
    private final List<Pair<Integer, Integer>> colorLevels;
    private final int textColor;

    @Nullable
    private final Value textColorExpression;

    @Nullable
    private final Value textField;
    private final double textSize;

    @Nullable
    private final Value textSizeExpression;

    @JvmOverloads
    public ClusterOptions() {
        this(false, 0L, null, 0.0d, null, 0, null, 0.0d, null, 0L, null, null, 4095, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getCluster() {
        return this.cluster;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getClusterMaxZoom() {
        return this.clusterMaxZoom;
    }

    @NotNull
    public final List<Pair<Integer, Integer>> component11() {
        return this.colorLevels;
    }

    @Nullable
    public final HashMap<String, Object> component12() {
        return this.clusterProperties;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getClusterRadius() {
        return this.clusterRadius;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Value getCircleRadiusExpression() {
        return this.circleRadiusExpression;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getCircleRadius() {
        return this.circleRadius;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Value getTextColorExpression() {
        return this.textColorExpression;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTextColor() {
        return this.textColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Value getTextSizeExpression() {
        return this.textSizeExpression;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getTextSize() {
        return this.textSize;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Value getTextField() {
        return this.textField;
    }

    @NotNull
    public final ClusterOptions copy(boolean cluster, long clusterRadius, @Nullable Value circleRadiusExpression, double circleRadius, @Nullable Value textColorExpression, int textColor, @Nullable Value textSizeExpression, double textSize, @Nullable Value textField, long clusterMaxZoom, @NotNull List<Pair<Integer, Integer>> colorLevels, @Nullable HashMap<String, Object> clusterProperties) {
        Intrinsics.j(colorLevels, "colorLevels");
        return new ClusterOptions(cluster, clusterRadius, circleRadiusExpression, circleRadius, textColorExpression, textColor, textSizeExpression, textSize, textField, clusterMaxZoom, colorLevels, clusterProperties);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClusterOptions)) {
            return false;
        }
        ClusterOptions clusterOptions = (ClusterOptions) other;
        return this.cluster == clusterOptions.cluster && this.clusterRadius == clusterOptions.clusterRadius && Intrinsics.e(this.circleRadiusExpression, clusterOptions.circleRadiusExpression) && Intrinsics.e(Double.valueOf(this.circleRadius), Double.valueOf(clusterOptions.circleRadius)) && Intrinsics.e(this.textColorExpression, clusterOptions.textColorExpression) && this.textColor == clusterOptions.textColor && Intrinsics.e(this.textSizeExpression, clusterOptions.textSizeExpression) && Intrinsics.e(Double.valueOf(this.textSize), Double.valueOf(clusterOptions.textSize)) && Intrinsics.e(this.textField, clusterOptions.textField) && this.clusterMaxZoom == clusterOptions.clusterMaxZoom && Intrinsics.e(this.colorLevels, clusterOptions.colorLevels) && Intrinsics.e(this.clusterProperties, clusterOptions.clusterProperties);
    }

    public final double getCircleRadius() {
        return this.circleRadius;
    }

    @Nullable
    public final Value getCircleRadiusExpression() {
        return this.circleRadiusExpression;
    }

    public final boolean getCluster() {
        return this.cluster;
    }

    public final long getClusterMaxZoom() {
        return this.clusterMaxZoom;
    }

    @Nullable
    public final HashMap<String, Object> getClusterProperties() {
        return this.clusterProperties;
    }

    public final long getClusterRadius() {
        return this.clusterRadius;
    }

    @NotNull
    public final List<Pair<Integer, Integer>> getColorLevels() {
        return this.colorLevels;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    @Nullable
    public final Value getTextColorExpression() {
        return this.textColorExpression;
    }

    @Nullable
    public final Value getTextField() {
        return this.textField;
    }

    public final double getTextSize() {
        return this.textSize;
    }

    @Nullable
    public final Value getTextSizeExpression() {
        return this.textSizeExpression;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    public int hashCode() {
        boolean z6 = this.cluster;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        int iHashCode = ((r6 * 31) + Long.hashCode(this.clusterRadius)) * 31;
        Value value = this.circleRadiusExpression;
        int iHashCode2 = (((iHashCode + (value == null ? 0 : value.hashCode())) * 31) + Double.hashCode(this.circleRadius)) * 31;
        Value value2 = this.textColorExpression;
        int iHashCode3 = (((iHashCode2 + (value2 == null ? 0 : value2.hashCode())) * 31) + Integer.hashCode(this.textColor)) * 31;
        Value value3 = this.textSizeExpression;
        int iHashCode4 = (((iHashCode3 + (value3 == null ? 0 : value3.hashCode())) * 31) + Double.hashCode(this.textSize)) * 31;
        Value value4 = this.textField;
        int iHashCode5 = (((((iHashCode4 + (value4 == null ? 0 : value4.hashCode())) * 31) + Long.hashCode(this.clusterMaxZoom)) * 31) + this.colorLevels.hashCode()) * 31;
        HashMap<String, Object> map = this.clusterProperties;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ClusterOptions(cluster=" + this.cluster + ", clusterRadius=" + this.clusterRadius + ", circleRadiusExpression=" + this.circleRadiusExpression + ", circleRadius=" + this.circleRadius + ", textColorExpression=" + this.textColorExpression + ", textColor=" + this.textColor + ", textSizeExpression=" + this.textSizeExpression + ", textSize=" + this.textSize + ", textField=" + this.textField + ", clusterMaxZoom=" + this.clusterMaxZoom + ", colorLevels=" + this.colorLevels + ", clusterProperties=" + this.clusterProperties + ')';
    }

    @JvmOverloads
    public ClusterOptions(boolean z6) {
        this(z6, 0L, null, 0.0d, null, 0, null, 0.0d, null, 0L, null, null, 4094, null);
    }

    @JvmOverloads
    public ClusterOptions(boolean z6, long j7) {
        this(z6, j7, null, 0.0d, null, 0, null, 0.0d, null, 0L, null, null, 4092, null);
    }

    @JvmOverloads
    public ClusterOptions(boolean z6, long j7, @Nullable Value value) {
        this(z6, j7, value, 0.0d, null, 0, null, 0.0d, null, 0L, null, null, 4088, null);
    }

    @JvmOverloads
    public ClusterOptions(boolean z6, long j7, @Nullable Value value, double d7) {
        this(z6, j7, value, d7, null, 0, null, 0.0d, null, 0L, null, null, 4080, null);
    }

    @JvmOverloads
    public ClusterOptions(boolean z6, long j7, @Nullable Value value, double d7, @Nullable Value value2) {
        this(z6, j7, value, d7, value2, 0, null, 0.0d, null, 0L, null, null, 4064, null);
    }

    @JvmOverloads
    public ClusterOptions(boolean z6, long j7, @Nullable Value value, double d7, @Nullable Value value2, int i7) {
        this(z6, j7, value, d7, value2, i7, null, 0.0d, null, 0L, null, null, 4032, null);
    }

    @JvmOverloads
    public ClusterOptions(boolean z6, long j7, @Nullable Value value, double d7, @Nullable Value value2, int i7, @Nullable Value value3) {
        this(z6, j7, value, d7, value2, i7, value3, 0.0d, null, 0L, null, null, 3968, null);
    }

    @JvmOverloads
    public ClusterOptions(boolean z6, long j7, @Nullable Value value, double d7, @Nullable Value value2, int i7, @Nullable Value value3, double d8) {
        this(z6, j7, value, d7, value2, i7, value3, d8, null, 0L, null, null, 3840, null);
    }

    @JvmOverloads
    public ClusterOptions(boolean z6, long j7, @Nullable Value value, double d7, @Nullable Value value2, int i7, @Nullable Value value3, double d8, @Nullable Value value4) {
        this(z6, j7, value, d7, value2, i7, value3, d8, value4, 0L, null, null, 3584, null);
    }

    @JvmOverloads
    public ClusterOptions(boolean z6, long j7, @Nullable Value value, double d7, @Nullable Value value2, int i7, @Nullable Value value3, double d8, @Nullable Value value4, long j8) {
        this(z6, j7, value, d7, value2, i7, value3, d8, value4, j8, null, null, 3072, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ClusterOptions(boolean z6, long j7, @Nullable Value value, double d7, @Nullable Value value2, int i7, @Nullable Value value3, double d8, @Nullable Value value4, long j8, @NotNull List<Pair<Integer, Integer>> colorLevels) {
        this(z6, j7, value, d7, value2, i7, value3, d8, value4, j8, colorLevels, null, 2048, null);
        Intrinsics.j(colorLevels, "colorLevels");
    }

    @JvmOverloads
    public ClusterOptions(boolean z6, long j7, @Nullable Value value, double d7, @Nullable Value value2, int i7, @Nullable Value value3, double d8, @Nullable Value value4, long j8, @NotNull List<Pair<Integer, Integer>> colorLevels, @Nullable HashMap<String, Object> map) {
        Intrinsics.j(colorLevels, "colorLevels");
        this.cluster = z6;
        this.clusterRadius = j7;
        this.circleRadiusExpression = value;
        this.circleRadius = d7;
        this.textColorExpression = value2;
        this.textColor = i7;
        this.textSizeExpression = value3;
        this.textSize = d8;
        this.textField = value4;
        this.clusterMaxZoom = j8;
        this.colorLevels = colorLevels;
        this.clusterProperties = map;
    }

    public /* synthetic */ ClusterOptions(boolean z6, long j7, Value value, double d7, Value value2, int i7, Value value3, double d8, Value value4, long j8, List list, HashMap map, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? true : z6, (i8 & 2) != 0 ? 50L : j7, (i8 & 4) != 0 ? null : value, (i8 & 8) != 0 ? 18.0d : d7, (i8 & 16) != 0 ? null : value2, (i8 & 32) != 0 ? -1 : i7, (i8 & 64) != 0 ? null : value3, (i8 & 128) != 0 ? 12.0d : d8, (i8 & 256) != 0 ? null : value4, (i8 & 512) != 0 ? 14L : j8, (i8 & 1024) != 0 ? e.e(new Pair(0, -16776961)) : list, (i8 & 2048) != 0 ? null : map);
    }
}
