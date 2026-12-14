package com.mapbox.maps.plugin.annotation;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/mapbox/maps/plugin/annotation/AnnotationConfig;", "", "belowLayerId", "", "layerId", "sourceId", "annotationSourceOptions", "Lcom/mapbox/maps/plugin/annotation/AnnotationSourceOptions;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/maps/plugin/annotation/AnnotationSourceOptions;)V", "getAnnotationSourceOptions", "()Lcom/mapbox/maps/plugin/annotation/AnnotationSourceOptions;", "getBelowLayerId", "()Ljava/lang/String;", "getLayerId", "getSourceId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class AnnotationConfig {

    @Nullable
    private final AnnotationSourceOptions annotationSourceOptions;

    @Nullable
    private final String belowLayerId;

    @Nullable
    private final String layerId;

    @Nullable
    private final String sourceId;

    @JvmOverloads
    public AnnotationConfig() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ AnnotationConfig copy$default(AnnotationConfig annotationConfig, String str, String str2, String str3, AnnotationSourceOptions annotationSourceOptions, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = annotationConfig.belowLayerId;
        }
        if ((i7 & 2) != 0) {
            str2 = annotationConfig.layerId;
        }
        if ((i7 & 4) != 0) {
            str3 = annotationConfig.sourceId;
        }
        if ((i7 & 8) != 0) {
            annotationSourceOptions = annotationConfig.annotationSourceOptions;
        }
        return annotationConfig.copy(str, str2, str3, annotationSourceOptions);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBelowLayerId() {
        return this.belowLayerId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLayerId() {
        return this.layerId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSourceId() {
        return this.sourceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AnnotationSourceOptions getAnnotationSourceOptions() {
        return this.annotationSourceOptions;
    }

    @NotNull
    public final AnnotationConfig copy(@Nullable String belowLayerId, @Nullable String layerId, @Nullable String sourceId, @Nullable AnnotationSourceOptions annotationSourceOptions) {
        return new AnnotationConfig(belowLayerId, layerId, sourceId, annotationSourceOptions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnnotationConfig)) {
            return false;
        }
        AnnotationConfig annotationConfig = (AnnotationConfig) other;
        return Intrinsics.e(this.belowLayerId, annotationConfig.belowLayerId) && Intrinsics.e(this.layerId, annotationConfig.layerId) && Intrinsics.e(this.sourceId, annotationConfig.sourceId) && Intrinsics.e(this.annotationSourceOptions, annotationConfig.annotationSourceOptions);
    }

    @Nullable
    public final AnnotationSourceOptions getAnnotationSourceOptions() {
        return this.annotationSourceOptions;
    }

    @Nullable
    public final String getBelowLayerId() {
        return this.belowLayerId;
    }

    @Nullable
    public final String getLayerId() {
        return this.layerId;
    }

    @Nullable
    public final String getSourceId() {
        return this.sourceId;
    }

    public int hashCode() {
        String str = this.belowLayerId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.layerId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sourceId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        AnnotationSourceOptions annotationSourceOptions = this.annotationSourceOptions;
        return iHashCode3 + (annotationSourceOptions != null ? annotationSourceOptions.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AnnotationConfig(belowLayerId=" + ((Object) this.belowLayerId) + ", layerId=" + ((Object) this.layerId) + ", sourceId=" + ((Object) this.sourceId) + ", annotationSourceOptions=" + this.annotationSourceOptions + ')';
    }

    @JvmOverloads
    public AnnotationConfig(@Nullable String str) {
        this(str, null, null, null, 14, null);
    }

    @JvmOverloads
    public AnnotationConfig(@Nullable String str, @Nullable String str2) {
        this(str, str2, null, null, 12, null);
    }

    @JvmOverloads
    public AnnotationConfig(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this(str, str2, str3, null, 8, null);
    }

    @JvmOverloads
    public AnnotationConfig(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable AnnotationSourceOptions annotationSourceOptions) {
        this.belowLayerId = str;
        this.layerId = str2;
        this.sourceId = str3;
        this.annotationSourceOptions = annotationSourceOptions;
    }

    public /* synthetic */ AnnotationConfig(String str, String str2, String str3, AnnotationSourceOptions annotationSourceOptions, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : str, (i7 & 2) != 0 ? null : str2, (i7 & 4) != 0 ? null : str3, (i7 & 8) != 0 ? null : annotationSourceOptions);
    }
}
