package com.mapbox.common.experimental;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.MapboxSDKCommonInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class DeferredDeliveryServiceOptions implements Serializable {
    private final long batchFlushTimeout;
    private final long batchLengthToFlush;

    @Nullable
    private final String dataStoragePath;

    @Nullable
    private final Long maxStorageUsage;
    private final long memoryQueueFlushTimeout;
    private final long memoryQueueLengthToFlush;

    @Nullable
    private final Long memoryQueueMaxLength;

    @NonNull
    private final DeferredDeliveryOverflowPolicy memoryQueueOverflowPolicy;
    private final long persistentQueueFlushTimeout;
    private final long persistentQueueLengthToFlush;

    @Nullable
    private final Long persistentQueueMaxLength;

    @NonNull
    private final DeferredDeliveryOverflowPolicy persistentQueueOverflowPolicy;

    @NonNull
    private final DeferredDeliveryOverflowPolicy storageOverflowPolicy;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public DeferredDeliveryServiceOptions(long j7, long j8, @Nullable Long l6, long j9, long j10, @NonNull DeferredDeliveryOverflowPolicy deferredDeliveryOverflowPolicy, @Nullable Long l7, long j11, long j12, @NonNull DeferredDeliveryOverflowPolicy deferredDeliveryOverflowPolicy2, @Nullable String str, @Nullable Long l8, @NonNull DeferredDeliveryOverflowPolicy deferredDeliveryOverflowPolicy3) {
        this.batchLengthToFlush = j7;
        this.batchFlushTimeout = j8;
        this.memoryQueueMaxLength = l6;
        this.memoryQueueLengthToFlush = j9;
        this.memoryQueueFlushTimeout = j10;
        this.memoryQueueOverflowPolicy = deferredDeliveryOverflowPolicy;
        this.persistentQueueMaxLength = l7;
        this.persistentQueueLengthToFlush = j11;
        this.persistentQueueFlushTimeout = j12;
        this.persistentQueueOverflowPolicy = deferredDeliveryOverflowPolicy2;
        this.dataStoragePath = str;
        this.maxStorageUsage = l8;
        this.storageOverflowPolicy = deferredDeliveryOverflowPolicy3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DeferredDeliveryServiceOptions deferredDeliveryServiceOptions = (DeferredDeliveryServiceOptions) obj;
        return this.batchLengthToFlush == deferredDeliveryServiceOptions.batchLengthToFlush && this.batchFlushTimeout == deferredDeliveryServiceOptions.batchFlushTimeout && Objects.equals(this.memoryQueueMaxLength, deferredDeliveryServiceOptions.memoryQueueMaxLength) && this.memoryQueueLengthToFlush == deferredDeliveryServiceOptions.memoryQueueLengthToFlush && this.memoryQueueFlushTimeout == deferredDeliveryServiceOptions.memoryQueueFlushTimeout && Objects.equals(this.memoryQueueOverflowPolicy, deferredDeliveryServiceOptions.memoryQueueOverflowPolicy) && Objects.equals(this.persistentQueueMaxLength, deferredDeliveryServiceOptions.persistentQueueMaxLength) && this.persistentQueueLengthToFlush == deferredDeliveryServiceOptions.persistentQueueLengthToFlush && this.persistentQueueFlushTimeout == deferredDeliveryServiceOptions.persistentQueueFlushTimeout && Objects.equals(this.persistentQueueOverflowPolicy, deferredDeliveryServiceOptions.persistentQueueOverflowPolicy) && Objects.equals(this.dataStoragePath, deferredDeliveryServiceOptions.dataStoragePath) && Objects.equals(this.maxStorageUsage, deferredDeliveryServiceOptions.maxStorageUsage) && Objects.equals(this.storageOverflowPolicy, deferredDeliveryServiceOptions.storageOverflowPolicy);
    }

    public long getBatchFlushTimeout() {
        return this.batchFlushTimeout;
    }

    public long getBatchLengthToFlush() {
        return this.batchLengthToFlush;
    }

    @Nullable
    public String getDataStoragePath() {
        return this.dataStoragePath;
    }

    @Nullable
    public Long getMaxStorageUsage() {
        return this.maxStorageUsage;
    }

    public long getMemoryQueueFlushTimeout() {
        return this.memoryQueueFlushTimeout;
    }

    public long getMemoryQueueLengthToFlush() {
        return this.memoryQueueLengthToFlush;
    }

    @Nullable
    public Long getMemoryQueueMaxLength() {
        return this.memoryQueueMaxLength;
    }

    @NonNull
    public DeferredDeliveryOverflowPolicy getMemoryQueueOverflowPolicy() {
        return this.memoryQueueOverflowPolicy;
    }

    public long getPersistentQueueFlushTimeout() {
        return this.persistentQueueFlushTimeout;
    }

    public long getPersistentQueueLengthToFlush() {
        return this.persistentQueueLengthToFlush;
    }

    @Nullable
    public Long getPersistentQueueMaxLength() {
        return this.persistentQueueMaxLength;
    }

    @NonNull
    public DeferredDeliveryOverflowPolicy getPersistentQueueOverflowPolicy() {
        return this.persistentQueueOverflowPolicy;
    }

    @NonNull
    public DeferredDeliveryOverflowPolicy getStorageOverflowPolicy() {
        return this.storageOverflowPolicy;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.batchLengthToFlush), Long.valueOf(this.batchFlushTimeout), this.memoryQueueMaxLength, Long.valueOf(this.memoryQueueLengthToFlush), Long.valueOf(this.memoryQueueFlushTimeout), this.memoryQueueOverflowPolicy, this.persistentQueueMaxLength, Long.valueOf(this.persistentQueueLengthToFlush), Long.valueOf(this.persistentQueueFlushTimeout), this.persistentQueueOverflowPolicy, this.dataStoragePath, this.maxStorageUsage, this.storageOverflowPolicy);
    }

    public String toString() {
        return "[batchLengthToFlush: " + RecordUtils.fieldToString(Long.valueOf(this.batchLengthToFlush)) + ", batchFlushTimeout: " + RecordUtils.fieldToString(Long.valueOf(this.batchFlushTimeout)) + ", memoryQueueMaxLength: " + RecordUtils.fieldToString(this.memoryQueueMaxLength) + ", memoryQueueLengthToFlush: " + RecordUtils.fieldToString(Long.valueOf(this.memoryQueueLengthToFlush)) + ", memoryQueueFlushTimeout: " + RecordUtils.fieldToString(Long.valueOf(this.memoryQueueFlushTimeout)) + ", memoryQueueOverflowPolicy: " + RecordUtils.fieldToString(this.memoryQueueOverflowPolicy) + ", persistentQueueMaxLength: " + RecordUtils.fieldToString(this.persistentQueueMaxLength) + ", persistentQueueLengthToFlush: " + RecordUtils.fieldToString(Long.valueOf(this.persistentQueueLengthToFlush)) + ", persistentQueueFlushTimeout: " + RecordUtils.fieldToString(Long.valueOf(this.persistentQueueFlushTimeout)) + ", persistentQueueOverflowPolicy: " + RecordUtils.fieldToString(this.persistentQueueOverflowPolicy) + ", dataStoragePath: " + RecordUtils.fieldToString(this.dataStoragePath) + ", maxStorageUsage: " + RecordUtils.fieldToString(this.maxStorageUsage) + ", storageOverflowPolicy: " + RecordUtils.fieldToString(this.storageOverflowPolicy) + "]";
    }

    public DeferredDeliveryServiceOptions(@Nullable Long l6, @Nullable Long l7, @Nullable String str, @Nullable Long l8) {
        this.memoryQueueMaxLength = l6;
        this.persistentQueueMaxLength = l7;
        this.dataStoragePath = str;
        this.maxStorageUsage = l8;
        this.batchLengthToFlush = 180L;
        this.batchFlushTimeout = 180000L;
        this.memoryQueueLengthToFlush = 180L;
        this.memoryQueueFlushTimeout = 180000L;
        DeferredDeliveryOverflowPolicy deferredDeliveryOverflowPolicy = DeferredDeliveryOverflowPolicy.RETIRE_OLDEST;
        this.memoryQueueOverflowPolicy = deferredDeliveryOverflowPolicy;
        this.persistentQueueLengthToFlush = 180L;
        this.persistentQueueFlushTimeout = 180000L;
        this.persistentQueueOverflowPolicy = deferredDeliveryOverflowPolicy;
        this.storageOverflowPolicy = DeferredDeliveryOverflowPolicy.DISCARD_INCOMING;
    }
}
