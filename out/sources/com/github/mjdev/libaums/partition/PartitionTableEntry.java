package com.github.mjdev.libaums.partition;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR$\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/github/mjdev/libaums/partition/PartitionTableEntry;", "", "partitionType", "", "logicalBlockAddress", "totalNumberOfSectors", "(III)V", "<set-?>", "getLogicalBlockAddress", "()I", "setLogicalBlockAddress$libaums_release", "(I)V", "getPartitionType", "setPartitionType$libaums_release", "getTotalNumberOfSectors", "setTotalNumberOfSectors$libaums_release", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class PartitionTableEntry {
    private int logicalBlockAddress;
    private int partitionType;
    private int totalNumberOfSectors;

    public PartitionTableEntry(int i7, int i8, int i9) {
        this.partitionType = i7;
        this.logicalBlockAddress = i8;
        this.totalNumberOfSectors = i9;
    }

    public final int getLogicalBlockAddress() {
        return this.logicalBlockAddress;
    }

    public final int getPartitionType() {
        return this.partitionType;
    }

    public final int getTotalNumberOfSectors() {
        return this.totalNumberOfSectors;
    }

    public final void setLogicalBlockAddress$libaums_release(int i7) {
        this.logicalBlockAddress = i7;
    }

    public final void setPartitionType$libaums_release(int i7) {
        this.partitionType = i7;
    }

    public final void setTotalNumberOfSectors$libaums_release(int i7) {
        this.totalNumberOfSectors = i7;
    }
}
