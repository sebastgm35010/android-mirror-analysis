package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class DefaultAllocator implements Allocator {
    private static final int AVAILABLE_EXTRA_CAPACITY = 100;
    private int allocatedCount;
    private Allocation[] availableAllocations;
    private int availableCount;
    private final int individualAllocationSize;

    @Nullable
    private final byte[] initialAllocationBlock;
    private int targetBufferSize;
    private final boolean trimOnReset;

    public DefaultAllocator(boolean z6, int i7) {
        this(z6, i7, 0);
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    public synchronized Allocation allocate() {
        Allocation allocation;
        try {
            this.allocatedCount++;
            int i7 = this.availableCount;
            if (i7 > 0) {
                Allocation[] allocationArr = this.availableAllocations;
                int i8 = i7 - 1;
                this.availableCount = i8;
                allocation = (Allocation) Assertions.checkNotNull(allocationArr[i8]);
                this.availableAllocations[this.availableCount] = null;
            } else {
                allocation = new Allocation(new byte[this.individualAllocationSize], 0);
                int i9 = this.allocatedCount;
                Allocation[] allocationArr2 = this.availableAllocations;
                if (i9 > allocationArr2.length) {
                    this.availableAllocations = (Allocation[]) Arrays.copyOf(allocationArr2, allocationArr2.length * 2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return allocation;
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    public int getIndividualAllocationLength() {
        return this.individualAllocationSize;
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    public synchronized int getTotalBytesAllocated() {
        return this.allocatedCount * this.individualAllocationSize;
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    public synchronized void release(Allocation allocation) {
        Allocation[] allocationArr = this.availableAllocations;
        int i7 = this.availableCount;
        this.availableCount = i7 + 1;
        allocationArr[i7] = allocation;
        this.allocatedCount--;
        notifyAll();
    }

    public synchronized void reset() {
        if (this.trimOnReset) {
            setTargetBufferSize(0);
        }
    }

    public synchronized void setTargetBufferSize(int i7) {
        boolean z6 = i7 < this.targetBufferSize;
        this.targetBufferSize = i7;
        if (z6) {
            trim();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    public synchronized void trim() {
        try {
            int i7 = 0;
            int iMax = Math.max(0, Util.ceilDivide(this.targetBufferSize, this.individualAllocationSize) - this.allocatedCount);
            int i8 = this.availableCount;
            if (iMax >= i8) {
                return;
            }
            if (this.initialAllocationBlock != null) {
                int i9 = i8 - 1;
                while (i7 <= i9) {
                    Allocation allocation = (Allocation) Assertions.checkNotNull(this.availableAllocations[i7]);
                    if (allocation.data == this.initialAllocationBlock) {
                        i7++;
                    } else {
                        Allocation allocation2 = (Allocation) Assertions.checkNotNull(this.availableAllocations[i9]);
                        if (allocation2.data != this.initialAllocationBlock) {
                            i9--;
                        } else {
                            Allocation[] allocationArr = this.availableAllocations;
                            allocationArr[i7] = allocation2;
                            allocationArr[i9] = allocation;
                            i9--;
                            i7++;
                        }
                    }
                }
                iMax = Math.max(iMax, i7);
                if (iMax >= this.availableCount) {
                    return;
                }
            }
            Arrays.fill(this.availableAllocations, iMax, this.availableCount, (Object) null);
            this.availableCount = iMax;
        } catch (Throwable th) {
            throw th;
        }
    }

    public DefaultAllocator(boolean z6, int i7, int i8) {
        Assertions.checkArgument(i7 > 0);
        Assertions.checkArgument(i8 >= 0);
        this.trimOnReset = z6;
        this.individualAllocationSize = i7;
        this.availableCount = i8;
        this.availableAllocations = new Allocation[i8 + 100];
        if (i8 <= 0) {
            this.initialAllocationBlock = null;
            return;
        }
        this.initialAllocationBlock = new byte[i8 * i7];
        for (int i9 = 0; i9 < i8; i9++) {
            this.availableAllocations[i9] = new Allocation(this.initialAllocationBlock, i9 * i7);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    public synchronized void release(@Nullable Allocator.AllocationNode allocationNode) {
        while (allocationNode != null) {
            try {
                Allocation[] allocationArr = this.availableAllocations;
                int i7 = this.availableCount;
                this.availableCount = i7 + 1;
                allocationArr[i7] = allocationNode.getAllocation();
                this.allocatedCount--;
                allocationNode = allocationNode.next();
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyAll();
    }
}
