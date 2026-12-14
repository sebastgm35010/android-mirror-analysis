package com.mapbox.navigation.core;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\bJ\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/core/DeveloperMetadata;", "", "copilotSessionId", "", "(Ljava/lang/String;)V", "getCopilotSessionId", "()Ljava/lang/String;", "copy", "copy$libnavigation_core_release", "equals", "", "other", "hashCode", "", "toString", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class DeveloperMetadata {

    @NotNull
    private final String copilotSessionId;

    public DeveloperMetadata(@NotNull String copilotSessionId) {
        Intrinsics.j(copilotSessionId, "copilotSessionId");
        this.copilotSessionId = copilotSessionId;
    }

    public static /* synthetic */ DeveloperMetadata copy$libnavigation_core_release$default(DeveloperMetadata developerMetadata, String str, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = developerMetadata.copilotSessionId;
        }
        return developerMetadata.copy$libnavigation_core_release(str);
    }

    @NotNull
    public final DeveloperMetadata copy$libnavigation_core_release(@NotNull String copilotSessionId) {
        Intrinsics.j(copilotSessionId, "copilotSessionId");
        return new DeveloperMetadata(copilotSessionId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(DeveloperMetadata.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other != null) {
            return Intrinsics.e(this.copilotSessionId, ((DeveloperMetadata) other).copilotSessionId);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.DeveloperMetadata");
    }

    @NotNull
    public final String getCopilotSessionId() {
        return this.copilotSessionId;
    }

    public int hashCode() {
        return this.copilotSessionId.hashCode();
    }

    @NotNull
    public String toString() {
        return "DeveloperMetadata(copilotSessionId='" + this.copilotSessionId + "')";
    }
}
