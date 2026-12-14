package com.mapbox.maps.extension.observable.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010&\u001a\u00020\rHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jk\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010)\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\rHÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006-"}, d2 = {"Lcom/mapbox/maps/extension/observable/model/Response;", "", "eTag", "", "mustRevalidate", "", "noContent", "modified", "source", "Lcom/mapbox/maps/extension/observable/model/ResponseSourceType;", "notModified", "expires", "size", "", "error", "Lcom/mapbox/maps/extension/observable/model/Error;", "(Ljava/lang/String;ZZLjava/lang/String;Lcom/mapbox/maps/extension/observable/model/ResponseSourceType;ZLjava/lang/String;ILcom/mapbox/maps/extension/observable/model/Error;)V", "getETag", "()Ljava/lang/String;", "getError", "()Lcom/mapbox/maps/extension/observable/model/Error;", "getExpires", "getModified", "getMustRevalidate", "()Z", "getNoContent", "getNotModified", "getSize", "()I", "getSource", "()Lcom/mapbox/maps/extension/observable/model/ResponseSourceType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class Response {

    @SerializedName("etag")
    @Nullable
    private final String eTag;

    @SerializedName("error")
    @Nullable
    private final Error error;

    @SerializedName("expires")
    @Nullable
    private final String expires;

    @SerializedName("modified")
    @Nullable
    private final String modified;

    @SerializedName("must-revalidate")
    private final boolean mustRevalidate;

    @SerializedName("no-content")
    private final boolean noContent;

    @SerializedName("not-modified")
    private final boolean notModified;

    @SerializedName("size")
    private final int size;

    @SerializedName("source")
    @NotNull
    private final ResponseSourceType source;

    public Response(@Nullable String str, boolean z6, boolean z7, @Nullable String str2, @NotNull ResponseSourceType source, boolean z8, @Nullable String str3, int i7, @Nullable Error error) {
        Intrinsics.j(source, "source");
        this.eTag = str;
        this.mustRevalidate = z6;
        this.noContent = z7;
        this.modified = str2;
        this.source = source;
        this.notModified = z8;
        this.expires = str3;
        this.size = i7;
        this.error = error;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getETag() {
        return this.eTag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getMustRevalidate() {
        return this.mustRevalidate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getNoContent() {
        return this.noContent;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getModified() {
        return this.modified;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ResponseSourceType getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getNotModified() {
        return this.notModified;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getExpires() {
        return this.expires;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Error getError() {
        return this.error;
    }

    @NotNull
    public final Response copy(@Nullable String eTag, boolean mustRevalidate, boolean noContent, @Nullable String modified, @NotNull ResponseSourceType source, boolean notModified, @Nullable String expires, int size, @Nullable Error error) {
        Intrinsics.j(source, "source");
        return new Response(eTag, mustRevalidate, noContent, modified, source, notModified, expires, size, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Response)) {
            return false;
        }
        Response response = (Response) other;
        return Intrinsics.e(this.eTag, response.eTag) && this.mustRevalidate == response.mustRevalidate && this.noContent == response.noContent && Intrinsics.e(this.modified, response.modified) && this.source == response.source && this.notModified == response.notModified && Intrinsics.e(this.expires, response.expires) && this.size == response.size && Intrinsics.e(this.error, response.error);
    }

    @Nullable
    public final String getETag() {
        return this.eTag;
    }

    @Nullable
    public final Error getError() {
        return this.error;
    }

    @Nullable
    public final String getExpires() {
        return this.expires;
    }

    @Nullable
    public final String getModified() {
        return this.modified;
    }

    public final boolean getMustRevalidate() {
        return this.mustRevalidate;
    }

    public final boolean getNoContent() {
        return this.noContent;
    }

    public final boolean getNotModified() {
        return this.notModified;
    }

    public final int getSize() {
        return this.size;
    }

    @NotNull
    public final ResponseSourceType getSource() {
        return this.source;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        String str = this.eTag;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        boolean z6 = this.mustRevalidate;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        int i7 = (iHashCode + r6) * 31;
        boolean z7 = this.noContent;
        ?? r7 = z7;
        if (z7) {
            r7 = 1;
        }
        int i8 = (i7 + r7) * 31;
        String str2 = this.modified;
        int iHashCode2 = (((i8 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.source.hashCode()) * 31;
        boolean z8 = this.notModified;
        int i9 = (iHashCode2 + (z8 ? 1 : z8)) * 31;
        String str3 = this.expires;
        int iHashCode3 = (((i9 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.size)) * 31;
        Error error = this.error;
        return iHashCode3 + (error != null ? error.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Response(eTag=" + ((Object) this.eTag) + ", mustRevalidate=" + this.mustRevalidate + ", noContent=" + this.noContent + ", modified=" + ((Object) this.modified) + ", source=" + this.source + ", notModified=" + this.notModified + ", expires=" + ((Object) this.expires) + ", size=" + this.size + ", error=" + this.error + ')';
    }
}
