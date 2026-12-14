package com.mapbox.navigation.ui.utils.internal.resource;

import com.mapbox.common.NetworkRestriction;
import com.mapbox.common.ResourceLoadFlags;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoadRequest;", "", "url", "", "(Ljava/lang/String;)V", "flags", "Lcom/mapbox/common/ResourceLoadFlags;", "getFlags", "()Lcom/mapbox/common/ResourceLoadFlags;", "setFlags", "(Lcom/mapbox/common/ResourceLoadFlags;)V", "networkRestriction", "Lcom/mapbox/common/NetworkRestriction;", "getNetworkRestriction", "()Lcom/mapbox/common/NetworkRestriction;", "setNetworkRestriction", "(Lcom/mapbox/common/NetworkRestriction;)V", "getUrl", "()Ljava/lang/String;", "libnavui-util_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ResourceLoadRequest {

    @NotNull
    private ResourceLoadFlags flags;

    @NotNull
    private NetworkRestriction networkRestriction;

    @NotNull
    private final String url;

    public ResourceLoadRequest(@NotNull String url) {
        Intrinsics.j(url, "url");
        this.url = url;
        this.flags = ResourceLoadFlags.NONE;
        this.networkRestriction = NetworkRestriction.NONE;
    }

    @NotNull
    public final ResourceLoadFlags getFlags() {
        return this.flags;
    }

    @NotNull
    public final NetworkRestriction getNetworkRestriction() {
        return this.networkRestriction;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final void setFlags(@NotNull ResourceLoadFlags resourceLoadFlags) {
        Intrinsics.j(resourceLoadFlags, "<set-?>");
        this.flags = resourceLoadFlags;
    }

    public final void setNetworkRestriction(@NotNull NetworkRestriction networkRestriction) {
        Intrinsics.j(networkRestriction, "<set-?>");
        this.networkRestriction = networkRestriction;
    }
}
