package com.mapbox.navigation.core.trip.session;

import com.mapbox.api.directions.v5.models.BannerInstructions;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001a\u001bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u0017J!\u0010\u0018\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0002\u0010\u0017R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/mapbox/navigation/core/trip/session/BannerInstructionEvent;", "", "()V", "<set-?>", "Lcom/mapbox/api/directions/v5/models/BannerInstructions;", "bannerInstructions", "getBannerInstructions", "()Lcom/mapbox/api/directions/v5/models/BannerInstructions;", "latestBannerInstructions", "getLatestBannerInstructions", "latestInstructionIndex", "", "getLatestInstructionIndex", "()Ljava/lang/Integer;", "Lcom/mapbox/navigation/core/trip/session/BannerInstructionEvent$LatestInstructionWrapper;", "latestInstructionWrapper", "getLatestInstructionWrapper", "()Lcom/mapbox/navigation/core/trip/session/BannerInstructionEvent$LatestInstructionWrapper;", "invalidateLatestBannerInstructions", "", "isOccurring", "", "instructionIndex", "(Lcom/mapbox/api/directions/v5/models/BannerInstructions;Ljava/lang/Integer;)Z", "updateCurrentBanner", "banner", "Companion", "LatestInstructionWrapper", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class BannerInstructionEvent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private BannerInstructions bannerInstructions;

    @Nullable
    private LatestInstructionWrapper latestInstructionWrapper;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004H\u0086\u0002¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/core/trip/session/BannerInstructionEvent$Companion;", "", "()V", "invoke", "Lcom/mapbox/navigation/core/trip/session/BannerInstructionEvent;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final BannerInstructionEvent invoke() {
            return new BannerInstructionEvent(null);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/core/trip/session/BannerInstructionEvent$LatestInstructionWrapper;", "", "latestInstructionIndex", "", "latestBannerInstructions", "Lcom/mapbox/api/directions/v5/models/BannerInstructions;", "(ILcom/mapbox/api/directions/v5/models/BannerInstructions;)V", "getLatestBannerInstructions", "()Lcom/mapbox/api/directions/v5/models/BannerInstructions;", "getLatestInstructionIndex", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class LatestInstructionWrapper {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final BannerInstructions latestBannerInstructions;
        private final int latestInstructionIndex;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J!\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/core/trip/session/BannerInstructionEvent$LatestInstructionWrapper$Companion;", "", "()V", "createOrNull", "Lcom/mapbox/navigation/core/trip/session/BannerInstructionEvent$LatestInstructionWrapper;", "latestInstructionIndex", "", "latestBannerInstructions", "Lcom/mapbox/api/directions/v5/models/BannerInstructions;", "(Ljava/lang/Integer;Lcom/mapbox/api/directions/v5/models/BannerInstructions;)Lcom/mapbox/navigation/core/trip/session/BannerInstructionEvent$LatestInstructionWrapper;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @Nullable
            public final LatestInstructionWrapper createOrNull(@Nullable Integer latestInstructionIndex, @Nullable BannerInstructions latestBannerInstructions) {
                if (latestInstructionIndex == null || latestBannerInstructions == null) {
                    return null;
                }
                return new LatestInstructionWrapper(latestInstructionIndex.intValue(), latestBannerInstructions);
            }

            private Companion() {
            }
        }

        public LatestInstructionWrapper(int i7, @NotNull BannerInstructions latestBannerInstructions) {
            Intrinsics.j(latestBannerInstructions, "latestBannerInstructions");
            this.latestInstructionIndex = i7;
            this.latestBannerInstructions = latestBannerInstructions;
        }

        public static /* synthetic */ LatestInstructionWrapper copy$default(LatestInstructionWrapper latestInstructionWrapper, int i7, BannerInstructions bannerInstructions, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                i7 = latestInstructionWrapper.latestInstructionIndex;
            }
            if ((i8 & 2) != 0) {
                bannerInstructions = latestInstructionWrapper.latestBannerInstructions;
            }
            return latestInstructionWrapper.copy(i7, bannerInstructions);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getLatestInstructionIndex() {
            return this.latestInstructionIndex;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final BannerInstructions getLatestBannerInstructions() {
            return this.latestBannerInstructions;
        }

        @NotNull
        public final LatestInstructionWrapper copy(int latestInstructionIndex, @NotNull BannerInstructions latestBannerInstructions) {
            Intrinsics.j(latestBannerInstructions, "latestBannerInstructions");
            return new LatestInstructionWrapper(latestInstructionIndex, latestBannerInstructions);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LatestInstructionWrapper)) {
                return false;
            }
            LatestInstructionWrapper latestInstructionWrapper = (LatestInstructionWrapper) other;
            return this.latestInstructionIndex == latestInstructionWrapper.latestInstructionIndex && Intrinsics.e(this.latestBannerInstructions, latestInstructionWrapper.latestBannerInstructions);
        }

        @NotNull
        public final BannerInstructions getLatestBannerInstructions() {
            return this.latestBannerInstructions;
        }

        public final int getLatestInstructionIndex() {
            return this.latestInstructionIndex;
        }

        public int hashCode() {
            return (Integer.hashCode(this.latestInstructionIndex) * 31) + this.latestBannerInstructions.hashCode();
        }

        @NotNull
        public String toString() {
            return "LatestInstructionWrapper(latestInstructionIndex=" + this.latestInstructionIndex + ", latestBannerInstructions=" + this.latestBannerInstructions + ')';
        }
    }

    public /* synthetic */ BannerInstructionEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final boolean updateCurrentBanner(BannerInstructions banner, Integer instructionIndex) {
        this.bannerInstructions = banner;
        if (banner == null) {
            return false;
        }
        Intrinsics.g(banner);
        if (Intrinsics.e(banner, getLatestBannerInstructions())) {
            return false;
        }
        this.latestInstructionWrapper = LatestInstructionWrapper.INSTANCE.createOrNull(instructionIndex, this.bannerInstructions);
        return true;
    }

    @Nullable
    public final BannerInstructions getBannerInstructions() {
        return this.bannerInstructions;
    }

    @Nullable
    public final BannerInstructions getLatestBannerInstructions() {
        LatestInstructionWrapper latestInstructionWrapper = this.latestInstructionWrapper;
        if (latestInstructionWrapper == null) {
            return null;
        }
        return latestInstructionWrapper.getLatestBannerInstructions();
    }

    @Nullable
    public final Integer getLatestInstructionIndex() {
        LatestInstructionWrapper latestInstructionWrapper = this.latestInstructionWrapper;
        if (latestInstructionWrapper == null) {
            return null;
        }
        return Integer.valueOf(latestInstructionWrapper.getLatestInstructionIndex());
    }

    @Nullable
    public final LatestInstructionWrapper getLatestInstructionWrapper() {
        return this.latestInstructionWrapper;
    }

    public final void invalidateLatestBannerInstructions(@Nullable LatestInstructionWrapper latestInstructionWrapper) {
        if (Intrinsics.e(latestInstructionWrapper, this.latestInstructionWrapper)) {
            this.latestInstructionWrapper = null;
        }
    }

    public final boolean isOccurring(@Nullable BannerInstructions bannerInstructions, @Nullable Integer instructionIndex) {
        return updateCurrentBanner(bannerInstructions, instructionIndex);
    }

    private BannerInstructionEvent() {
    }
}
