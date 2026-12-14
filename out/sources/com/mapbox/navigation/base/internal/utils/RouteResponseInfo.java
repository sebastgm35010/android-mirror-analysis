package com.mapbox.navigation.base.internal.utils;

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\u0003HÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/base/internal/utils/RouteResponseInfo;", "", "sizeBytes", "", "(I)V", "getSizeBytes", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RouteResponseInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final int sizeBytes;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0014\u0010\u0007\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/base/internal/utils/RouteResponseInfo$Companion;", "", "()V", "fromResponse", "Lcom/mapbox/navigation/base/internal/utils/RouteResponseInfo;", "response", "Ljava/nio/ByteBuffer;", "fromResponses", "responses", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final RouteResponseInfo fromResponse(@NotNull ByteBuffer response) {
            Intrinsics.j(response, "response");
            return new RouteResponseInfo(response.capacity());
        }

        @NotNull
        public final RouteResponseInfo fromResponses(@NotNull List<? extends ByteBuffer> responses) {
            Intrinsics.j(responses, "responses");
            Iterator<T> it = responses.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            int iCapacity = ((ByteBuffer) it.next()).capacity();
            while (it.hasNext()) {
                int iCapacity2 = ((ByteBuffer) it.next()).capacity();
                if (iCapacity < iCapacity2) {
                    iCapacity = iCapacity2;
                }
            }
            return new RouteResponseInfo(iCapacity);
        }

        private Companion() {
        }
    }

    public RouteResponseInfo(int i7) {
        this.sizeBytes = i7;
    }

    public static /* synthetic */ RouteResponseInfo copy$default(RouteResponseInfo routeResponseInfo, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i7 = routeResponseInfo.sizeBytes;
        }
        return routeResponseInfo.copy(i7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSizeBytes() {
        return this.sizeBytes;
    }

    @NotNull
    public final RouteResponseInfo copy(int sizeBytes) {
        return new RouteResponseInfo(sizeBytes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RouteResponseInfo) && this.sizeBytes == ((RouteResponseInfo) other).sizeBytes;
    }

    public final int getSizeBytes() {
        return this.sizeBytes;
    }

    public int hashCode() {
        return Integer.hashCode(this.sizeBytes);
    }

    @NotNull
    public String toString() {
        return "RouteResponseInfo(sizeBytes=" + this.sizeBytes + ')';
    }
}
