package com.mapbox.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class ResourceLoadResult implements Serializable {

    @NonNull
    private final String contentType;

    @Nullable
    private final ResourceData data;

    @NonNull
    private final Date expires;
    private final boolean immutable;
    private final boolean mustRevalidate;

    @NonNull
    private final ResourceLoadStatus status;
    private final long totalBytes;
    private final long transferredBytes;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public ResourceLoadResult(@Nullable ResourceData resourceData, @NonNull ResourceLoadStatus resourceLoadStatus, boolean z6, boolean z7, @NonNull Date date, long j7, long j8, @NonNull String str) {
        this.data = resourceData;
        this.status = resourceLoadStatus;
        this.immutable = z6;
        this.mustRevalidate = z7;
        this.expires = date;
        this.totalBytes = j7;
        this.transferredBytes = j8;
        this.contentType = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ResourceLoadResult resourceLoadResult = (ResourceLoadResult) obj;
        return Objects.equals(this.data, resourceLoadResult.data) && Objects.equals(this.status, resourceLoadResult.status) && this.immutable == resourceLoadResult.immutable && this.mustRevalidate == resourceLoadResult.mustRevalidate && Objects.equals(this.expires, resourceLoadResult.expires) && this.totalBytes == resourceLoadResult.totalBytes && this.transferredBytes == resourceLoadResult.transferredBytes && Objects.equals(this.contentType, resourceLoadResult.contentType);
    }

    @NonNull
    public String getContentType() {
        return this.contentType;
    }

    @Nullable
    public ResourceData getData() {
        return this.data;
    }

    @NonNull
    public Date getExpires() {
        return this.expires;
    }

    public boolean getImmutable() {
        return this.immutable;
    }

    public boolean getMustRevalidate() {
        return this.mustRevalidate;
    }

    @NonNull
    public ResourceLoadStatus getStatus() {
        return this.status;
    }

    public long getTotalBytes() {
        return this.totalBytes;
    }

    public long getTransferredBytes() {
        return this.transferredBytes;
    }

    public int hashCode() {
        return Objects.hash(this.data, this.status, Boolean.valueOf(this.immutable), Boolean.valueOf(this.mustRevalidate), this.expires, Long.valueOf(this.totalBytes), Long.valueOf(this.transferredBytes), this.contentType);
    }

    public String toString() {
        return "[data: " + RecordUtils.fieldToString(this.data) + ", status: " + RecordUtils.fieldToString(this.status) + ", immutable: " + RecordUtils.fieldToString(Boolean.valueOf(this.immutable)) + ", mustRevalidate: " + RecordUtils.fieldToString(Boolean.valueOf(this.mustRevalidate)) + ", expires: " + RecordUtils.fieldToString(this.expires) + ", totalBytes: " + RecordUtils.fieldToString(Long.valueOf(this.totalBytes)) + ", transferredBytes: " + RecordUtils.fieldToString(Long.valueOf(this.transferredBytes)) + ", contentType: " + RecordUtils.fieldToString(this.contentType) + "]";
    }
}
