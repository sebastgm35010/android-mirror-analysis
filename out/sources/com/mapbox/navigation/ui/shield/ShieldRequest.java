package com.mapbox.navigation.ui.shield;

import com.mapbox.navigation.ui.shield.internal.model.RouteShieldToDownload;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/ui/shield/ShieldRequest;", "", "toDownload", "Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload;", "(Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload;)V", "id", "Ljava/util/UUID;", "getId", "()Ljava/util/UUID;", "getToDownload", "()Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload;", "equals", "", "other", "hashCode", "", "toString", "", "libnavui-shield_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
final class ShieldRequest {

    @NotNull
    private final UUID id;

    @NotNull
    private final RouteShieldToDownload toDownload;

    public ShieldRequest(@NotNull RouteShieldToDownload toDownload) {
        Intrinsics.j(toDownload, "toDownload");
        this.toDownload = toDownload;
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.i(uuidRandomUUID, "randomUUID()");
        this.id = uuidRandomUUID;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(ShieldRequest.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other != null) {
            return Intrinsics.e(this.id, ((ShieldRequest) other).id);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.shield.ShieldRequest");
    }

    @NotNull
    public final UUID getId() {
        return this.id;
    }

    @NotNull
    public final RouteShieldToDownload getToDownload() {
        return this.toDownload;
    }

    public int hashCode() {
        return this.id.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShieldRequest(toDownload=" + this.toDownload + ", id=" + this.id + ')';
    }
}
