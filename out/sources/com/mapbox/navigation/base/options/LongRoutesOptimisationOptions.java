package com.mapbox.navigation.base.options;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/base/options/LongRoutesOptimisationOptions;", "", "()V", "NoOptimisations", "OptimiseNavigationForLongRoutes", "Lcom/mapbox/navigation/base/options/LongRoutesOptimisationOptions$OptimiseNavigationForLongRoutes;", "Lcom/mapbox/navigation/base/options/LongRoutesOptimisationOptions$NoOptimisations;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public abstract class LongRoutesOptimisationOptions {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/navigation/base/options/LongRoutesOptimisationOptions$NoOptimisations;", "Lcom/mapbox/navigation/base/options/LongRoutesOptimisationOptions;", "()V", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class NoOptimisations extends LongRoutesOptimisationOptions {

        @NotNull
        public static final NoOptimisations INSTANCE = new NoOptimisations();

        private NoOptimisations() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/base/options/LongRoutesOptimisationOptions$OptimiseNavigationForLongRoutes;", "Lcom/mapbox/navigation/base/options/LongRoutesOptimisationOptions;", "responseToParseSizeBytes", "", "(I)V", "getResponseToParseSizeBytes", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class OptimiseNavigationForLongRoutes extends LongRoutesOptimisationOptions {
        private final int responseToParseSizeBytes;

        public OptimiseNavigationForLongRoutes(int i7) {
            super(null);
            this.responseToParseSizeBytes = i7;
        }

        public static /* synthetic */ OptimiseNavigationForLongRoutes copy$default(OptimiseNavigationForLongRoutes optimiseNavigationForLongRoutes, int i7, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                i7 = optimiseNavigationForLongRoutes.responseToParseSizeBytes;
            }
            return optimiseNavigationForLongRoutes.copy(i7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getResponseToParseSizeBytes() {
            return this.responseToParseSizeBytes;
        }

        @NotNull
        public final OptimiseNavigationForLongRoutes copy(int responseToParseSizeBytes) {
            return new OptimiseNavigationForLongRoutes(responseToParseSizeBytes);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OptimiseNavigationForLongRoutes) && this.responseToParseSizeBytes == ((OptimiseNavigationForLongRoutes) other).responseToParseSizeBytes;
        }

        public final int getResponseToParseSizeBytes() {
            return this.responseToParseSizeBytes;
        }

        public int hashCode() {
            return Integer.hashCode(this.responseToParseSizeBytes);
        }

        @NotNull
        public String toString() {
            return "OptimiseNavigationForLongRoutes(responseToParseSizeBytes=" + this.responseToParseSizeBytes + ')';
        }
    }

    public /* synthetic */ LongRoutesOptimisationOptions(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private LongRoutesOptimisationOptions() {
    }
}
