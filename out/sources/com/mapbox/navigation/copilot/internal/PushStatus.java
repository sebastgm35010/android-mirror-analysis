package com.mapbox.navigation.copilot.internal;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007\b\u0004¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/copilot/internal/PushStatus;", "", "()V", TtmlNode.TAG_METADATA, "Lcom/mapbox/navigation/copilot/internal/CopilotMetadata;", "getMetadata", "()Lcom/mapbox/navigation/copilot/internal/CopilotMetadata;", "Failed", "Success", "Lcom/mapbox/navigation/copilot/internal/PushStatus$Success;", "Lcom/mapbox/navigation/copilot/internal/PushStatus$Failed;", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class PushStatus {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/copilot/internal/PushStatus$Failed;", "Lcom/mapbox/navigation/copilot/internal/PushStatus;", TtmlNode.TAG_METADATA, "Lcom/mapbox/navigation/copilot/internal/CopilotMetadata;", "(Lcom/mapbox/navigation/copilot/internal/CopilotMetadata;)V", "getMetadata", "()Lcom/mapbox/navigation/copilot/internal/CopilotMetadata;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class Failed extends PushStatus {

        @NotNull
        private final CopilotMetadata metadata;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failed(@NotNull CopilotMetadata metadata) {
            super(null);
            Intrinsics.j(metadata, "metadata");
            this.metadata = metadata;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, CopilotMetadata copilotMetadata, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                copilotMetadata = failed.getMetadata();
            }
            return failed.copy(copilotMetadata);
        }

        @NotNull
        public final CopilotMetadata component1() {
            return getMetadata();
        }

        @NotNull
        public final Failed copy(@NotNull CopilotMetadata metadata) {
            Intrinsics.j(metadata, "metadata");
            return new Failed(metadata);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && Intrinsics.e(getMetadata(), ((Failed) other).getMetadata());
        }

        @Override // com.mapbox.navigation.copilot.internal.PushStatus
        @NotNull
        public CopilotMetadata getMetadata() {
            return this.metadata;
        }

        public int hashCode() {
            return getMetadata().hashCode();
        }

        @NotNull
        public String toString() {
            return "Failed(metadata=" + getMetadata() + ')';
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/copilot/internal/PushStatus$Success;", "Lcom/mapbox/navigation/copilot/internal/PushStatus;", TtmlNode.TAG_METADATA, "Lcom/mapbox/navigation/copilot/internal/CopilotMetadata;", "(Lcom/mapbox/navigation/copilot/internal/CopilotMetadata;)V", "getMetadata", "()Lcom/mapbox/navigation/copilot/internal/CopilotMetadata;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class Success extends PushStatus {

        @NotNull
        private final CopilotMetadata metadata;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull CopilotMetadata metadata) {
            super(null);
            Intrinsics.j(metadata, "metadata");
            this.metadata = metadata;
        }

        public static /* synthetic */ Success copy$default(Success success, CopilotMetadata copilotMetadata, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                copilotMetadata = success.getMetadata();
            }
            return success.copy(copilotMetadata);
        }

        @NotNull
        public final CopilotMetadata component1() {
            return getMetadata();
        }

        @NotNull
        public final Success copy(@NotNull CopilotMetadata metadata) {
            Intrinsics.j(metadata, "metadata");
            return new Success(metadata);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.e(getMetadata(), ((Success) other).getMetadata());
        }

        @Override // com.mapbox.navigation.copilot.internal.PushStatus
        @NotNull
        public CopilotMetadata getMetadata() {
            return this.metadata;
        }

        public int hashCode() {
            return getMetadata().hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(metadata=" + getMetadata() + ')';
        }
    }

    public /* synthetic */ PushStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract CopilotMetadata getMetadata();

    private PushStatus() {
    }
}
