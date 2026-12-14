package com.mapbox.navigation.base.options;

import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\u001d\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u001c\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/mapbox/navigation/base/options/PredictiveCacheOptions;", "", "predictiveCacheNavigationOptions", "Lcom/mapbox/navigation/base/options/PredictiveCacheNavigationOptions;", "predictiveCacheMapsOptionsList", "", "Lcom/mapbox/navigation/base/options/PredictiveCacheMapsOptions;", "(Lcom/mapbox/navigation/base/options/PredictiveCacheNavigationOptions;Ljava/util/List;)V", "predictiveCacheMapsOptions", "getPredictiveCacheMapsOptions$annotations", "()V", "getPredictiveCacheMapsOptions", "()Lcom/mapbox/navigation/base/options/PredictiveCacheMapsOptions;", "getPredictiveCacheMapsOptionsList", "()Ljava/util/List;", "getPredictiveCacheNavigationOptions", "()Lcom/mapbox/navigation/base/options/PredictiveCacheNavigationOptions;", "equals", "", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/base/options/PredictiveCacheOptions$Builder;", "toString", "", "Builder", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PredictiveCacheOptions {

    @NotNull
    private final PredictiveCacheMapsOptions predictiveCacheMapsOptions;

    @NotNull
    private final List<PredictiveCacheMapsOptions> predictiveCacheMapsOptionsList;

    @NotNull
    private final PredictiveCacheNavigationOptions predictiveCacheNavigationOptions;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005H\u0007J\u0014\u0010\u0003\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/base/options/PredictiveCacheOptions$Builder;", "", "()V", "predictiveCacheMapsOptionsList", "", "Lcom/mapbox/navigation/base/options/PredictiveCacheMapsOptions;", "predictiveCacheNavigationOptions", "Lcom/mapbox/navigation/base/options/PredictiveCacheNavigationOptions;", "build", "Lcom/mapbox/navigation/base/options/PredictiveCacheOptions;", "predictiveCacheMapsOptions", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @NotNull
        private PredictiveCacheNavigationOptions predictiveCacheNavigationOptions = new PredictiveCacheNavigationOptions.Builder().build();

        @NotNull
        private List<PredictiveCacheMapsOptions> predictiveCacheMapsOptionsList = e.e(new PredictiveCacheMapsOptions.Builder().build());

        @NotNull
        public final PredictiveCacheOptions build() {
            return new PredictiveCacheOptions(this.predictiveCacheNavigationOptions, this.predictiveCacheMapsOptionsList, null);
        }

        @Deprecated(message = "Use predictiveCacheMapsOptionsList", replaceWith = @ReplaceWith(expression = "predictiveCacheMapsOptionsList(listOf(predictiveCacheMapsOptions))", imports = {}))
        @NotNull
        public final Builder predictiveCacheMapsOptions(@NotNull PredictiveCacheMapsOptions predictiveCacheMapsOptions) {
            Intrinsics.j(predictiveCacheMapsOptions, "predictiveCacheMapsOptions");
            return predictiveCacheMapsOptionsList(e.e(predictiveCacheMapsOptions));
        }

        @NotNull
        public final Builder predictiveCacheMapsOptionsList(@NotNull List<PredictiveCacheMapsOptions> predictiveCacheMapsOptionsList) throws IllegalArgumentException {
            Intrinsics.j(predictiveCacheMapsOptionsList, "predictiveCacheMapsOptionsList");
            if (predictiveCacheMapsOptionsList.isEmpty()) {
                throw new IllegalArgumentException("predictiveCacheMapsOptionsList must not be empty");
            }
            this.predictiveCacheMapsOptionsList = CollectionsKt___CollectionsKt.S0(predictiveCacheMapsOptionsList);
            return this;
        }

        @NotNull
        public final Builder predictiveCacheNavigationOptions(@NotNull PredictiveCacheNavigationOptions predictiveCacheNavigationOptions) {
            Intrinsics.j(predictiveCacheNavigationOptions, "predictiveCacheNavigationOptions");
            this.predictiveCacheNavigationOptions = predictiveCacheNavigationOptions;
            return this;
        }
    }

    public /* synthetic */ PredictiveCacheOptions(PredictiveCacheNavigationOptions predictiveCacheNavigationOptions, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(predictiveCacheNavigationOptions, list);
    }

    @Deprecated(message = "Use predictiveCacheMapsOptionsList")
    public static /* synthetic */ void getPredictiveCacheMapsOptions$annotations() {
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(PredictiveCacheOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.options.PredictiveCacheOptions");
        }
        PredictiveCacheOptions predictiveCacheOptions = (PredictiveCacheOptions) other;
        return Intrinsics.e(this.predictiveCacheNavigationOptions, predictiveCacheOptions.predictiveCacheNavigationOptions) && Intrinsics.e(this.predictiveCacheMapsOptionsList, predictiveCacheOptions.predictiveCacheMapsOptionsList);
    }

    @NotNull
    public final PredictiveCacheMapsOptions getPredictiveCacheMapsOptions() {
        return this.predictiveCacheMapsOptions;
    }

    @NotNull
    public final List<PredictiveCacheMapsOptions> getPredictiveCacheMapsOptionsList() {
        return this.predictiveCacheMapsOptionsList;
    }

    @NotNull
    public final PredictiveCacheNavigationOptions getPredictiveCacheNavigationOptions() {
        return this.predictiveCacheNavigationOptions;
    }

    public int hashCode() {
        return (this.predictiveCacheNavigationOptions.hashCode() * 31) + this.predictiveCacheMapsOptionsList.hashCode();
    }

    @NotNull
    public final Builder toBuilder() {
        Builder builder = new Builder();
        builder.predictiveCacheNavigationOptions(getPredictiveCacheNavigationOptions());
        builder.predictiveCacheMapsOptionsList(getPredictiveCacheMapsOptionsList());
        return builder;
    }

    @NotNull
    public String toString() {
        return "PredictiveCacheOptions(predictiveCacheNavigationOptions=" + this.predictiveCacheNavigationOptions + ", predictiveCacheMapsOptionsList=" + this.predictiveCacheMapsOptionsList + ')';
    }

    private PredictiveCacheOptions(PredictiveCacheNavigationOptions predictiveCacheNavigationOptions, List<PredictiveCacheMapsOptions> list) {
        this.predictiveCacheNavigationOptions = predictiveCacheNavigationOptions;
        this.predictiveCacheMapsOptionsList = list;
        this.predictiveCacheMapsOptions = (PredictiveCacheMapsOptions) CollectionsKt___CollectionsKt.g0(list);
    }
}
