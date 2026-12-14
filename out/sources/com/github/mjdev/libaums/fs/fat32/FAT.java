package com.github.mjdev.libaums.fs.fat32;

import android.util.Log;
import com.github.mjdev.libaums.driver.BlockDeviceDriver;
import com.github.mjdev.libaums.util.LRUCache;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ+\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0018\u0010\u0016J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\f2\u0006\u0010\u001a\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001b\u0010\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/github/mjdev/libaums/fs/fat32/FAT;", "", "blockDevice", "Lcom/github/mjdev/libaums/driver/BlockDeviceDriver;", "bootSector", "Lcom/github/mjdev/libaums/fs/fat32/Fat32BootSector;", "fsInfoStructure", "Lcom/github/mjdev/libaums/fs/fat32/FsInfoStructure;", "(Lcom/github/mjdev/libaums/driver/BlockDeviceDriver;Lcom/github/mjdev/libaums/fs/fat32/Fat32BootSector;Lcom/github/mjdev/libaums/fs/fat32/FsInfoStructure;)V", "cache", "Lcom/github/mjdev/libaums/util/LRUCache;", "", "", "fatNumbers", "", "fatOffset", "", "alloc", "chain", "numberOfClusters", "", "alloc$libaums_release", "([Ljava/lang/Long;I)[Ljava/lang/Long;", "free", "free$libaums_release", "getChain", "startCluster", "getChain$libaums_release", "(J)[Ljava/lang/Long;", "Companion", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class FAT {
    private static final int FAT32_EOF_CLUSTER = 268435448;
    private static final String TAG;
    private final BlockDeviceDriver blockDevice;
    private final LRUCache<Long, Long[]> cache;
    private int[] fatNumbers;
    private final long[] fatOffset;
    private final FsInfoStructure fsInfoStructure;

    static {
        String simpleName = FAT.class.getSimpleName();
        Intrinsics.f(simpleName, "FAT::class.java.simpleName");
        TAG = simpleName;
    }

    public FAT(@NotNull BlockDeviceDriver blockDevice, @NotNull Fat32BootSector bootSector, @NotNull FsInfoStructure fsInfoStructure) {
        Intrinsics.k(blockDevice, "blockDevice");
        Intrinsics.k(bootSector, "bootSector");
        Intrinsics.k(fsInfoStructure, "fsInfoStructure");
        this.blockDevice = blockDevice;
        this.fsInfoStructure = fsInfoStructure;
        this.cache = new LRUCache<>(64);
        if (bootSector.getFatMirrored()) {
            int fatCount = bootSector.getFatCount();
            this.fatNumbers = new int[fatCount];
            for (int i7 = 0; i7 < fatCount; i7++) {
                this.fatNumbers[i7] = i7;
            }
            Log.i(TAG, "fat is mirrored, fat count: " + fatCount);
        } else {
            int validFat = bootSector.getValidFat();
            this.fatNumbers = new int[]{validFat};
            Log.i(TAG, "fat is not mirrored, fat " + validFat + " is valid");
        }
        long[] jArr = new long[this.fatNumbers.length];
        this.fatOffset = jArr;
        int length = jArr.length;
        for (int i8 = 0; i8 < length; i8++) {
            this.fatOffset[i8] = bootSector.getFatOffset(this.fatNumbers[i8]);
        }
    }

    @NotNull
    public final Long[] alloc$libaums_release(@NotNull Long[] chain, int numberOfClusters) throws IOException {
        String str;
        long j7;
        Intrinsics.k(chain, "chain");
        ArrayList arrayList = new ArrayList(chain.length + numberOfClusters);
        arrayList.addAll(Arrays.asList((Long[]) Arrays.copyOf(chain, chain.length)));
        int blockSize = this.blockDevice.getBlockSize() * 2;
        ByteBuffer buffer = ByteBuffer.allocate(blockSize);
        buffer.order(ByteOrder.LITTLE_ENDIAN);
        char c7 = 0;
        long jLongValue = (chain.length == 0) ^ true ? chain[chain.length - 1].longValue() : -1L;
        long lastAllocatedClusterHint = this.fsInfoStructure.getLastAllocatedClusterHint();
        if (lastAllocatedClusterHint == FsInfoStructure.INSTANCE.getINVALID_VALUE()) {
            lastAllocatedClusterHint = 2;
        }
        int i7 = numberOfClusters;
        long j8 = -1;
        while (true) {
            str = "buffer";
            if (i7 <= 0) {
                break;
            }
            lastAllocatedClusterHint++;
            long j9 = this.fatOffset[c7];
            long j10 = j8;
            long j11 = ((long) 4) * lastAllocatedClusterHint;
            ArrayList arrayList2 = arrayList;
            long j12 = blockSize;
            long j13 = jLongValue;
            long j14 = ((j9 + j11) / j12) * j12;
            long j15 = (j9 + j11) % j12;
            if (j10 != j14) {
                buffer.clear();
                BlockDeviceDriver blockDeviceDriver = this.blockDevice;
                Intrinsics.f(buffer, "buffer");
                blockDeviceDriver.read(j14, buffer);
                j10 = j14;
            }
            if (buffer.getInt((int) j15) == 0) {
                arrayList2.add(Long.valueOf(lastAllocatedClusterHint));
                i7--;
            }
            arrayList = arrayList2;
            j8 = j10;
            jLongValue = j13;
            c7 = 0;
        }
        long j16 = j8;
        ArrayList arrayList3 = arrayList;
        if (((int) jLongValue) != -1) {
            long j17 = this.fatOffset[0];
            long j18 = jLongValue * ((long) 4);
            long j19 = blockSize;
            j7 = ((j17 + j18) / j19) * j19;
            long j20 = (j17 + j18) % j19;
            if (j16 != j7) {
                buffer.clear();
                BlockDeviceDriver blockDeviceDriver2 = this.blockDevice;
                Intrinsics.f(buffer, "buffer");
                blockDeviceDriver2.read(j7, buffer);
            } else {
                j7 = j16;
            }
            buffer.putInt((int) j20, (int) ((Number) arrayList3.get(chain.length)).longValue());
        } else {
            j7 = j16;
        }
        int length = chain.length;
        int size = arrayList3.size() - 1;
        while (length < size) {
            Object obj = arrayList3.get(length);
            Intrinsics.f(obj, "result[i]");
            long jLongValue2 = ((Number) obj).longValue();
            long j21 = this.fatOffset[0];
            long j22 = jLongValue2 * ((long) 4);
            int i8 = size;
            String str2 = str;
            long j23 = blockSize;
            long j24 = ((j21 + j22) / j23) * j23;
            long j25 = (j21 + j22) % j23;
            if (j7 != j24) {
                buffer.clear();
                BlockDeviceDriver blockDeviceDriver3 = this.blockDevice;
                str = str2;
                Intrinsics.f(buffer, str);
                blockDeviceDriver3.write(j7, buffer);
                buffer.clear();
                this.blockDevice.read(j24, buffer);
                j7 = j24;
            } else {
                str = str2;
            }
            length++;
            buffer.putInt((int) j25, (int) ((Number) arrayList3.get(length)).longValue());
            size = i8;
        }
        Object obj2 = arrayList3.get(arrayList3.size() - 1);
        Intrinsics.f(obj2, "result[result.size - 1]");
        long jLongValue3 = ((Number) obj2).longValue();
        long j26 = this.fatOffset[0];
        long j27 = ((long) 4) * jLongValue3;
        long j28 = blockSize;
        String str3 = str;
        long j29 = ((j26 + j27) / j28) * j28;
        long j30 = (j26 + j27) % j28;
        if (j7 != j29) {
            buffer.clear();
            BlockDeviceDriver blockDeviceDriver4 = this.blockDevice;
            Intrinsics.f(buffer, str3);
            blockDeviceDriver4.write(j7, buffer);
            buffer.clear();
            this.blockDevice.read(j29, buffer);
        }
        buffer.putInt((int) j30, FAT32_EOF_CLUSTER);
        buffer.clear();
        BlockDeviceDriver blockDeviceDriver5 = this.blockDevice;
        Intrinsics.f(buffer, str3);
        blockDeviceDriver5.write(j29, buffer);
        this.fsInfoStructure.setLastAllocatedClusterHint(jLongValue3);
        this.fsInfoStructure.decreaseClusterCount(numberOfClusters);
        this.fsInfoStructure.write();
        Log.i(TAG, "allocating clusters finished");
        Object[] array = arrayList3.toArray(new Long[0]);
        if (array == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        Long[] lArr = (Long[]) array;
        this.cache.put(lArr[0], lArr);
        return lArr;
    }

    @NotNull
    public final Long[] free$libaums_release(@NotNull Long[] chain, int numberOfClusters) throws IOException {
        Long[] lArr;
        Long[] chain2 = chain;
        Intrinsics.k(chain2, "chain");
        int length = chain2.length - numberOfClusters;
        int blockSize = this.blockDevice.getBlockSize() * 2;
        ByteBuffer buffer = ByteBuffer.allocate(blockSize);
        buffer.order(ByteOrder.LITTLE_ENDIAN);
        char c7 = 0;
        if (!(length >= 0)) {
            throw new IllegalStateException("trying to remove more clusters in chain than currently exist!".toString());
        }
        int length2 = chain2.length;
        long j7 = -1;
        int i7 = length;
        while (i7 < length2) {
            long jLongValue = chain2[i7].longValue();
            long j8 = this.fatOffset[c7];
            int i8 = length2;
            long j9 = jLongValue * ((long) 4);
            long j10 = blockSize;
            long j11 = ((j8 + j9) / j10) * j10;
            long j12 = (j8 + j9) % j10;
            if (j7 != j11) {
                if (((int) j7) != -1) {
                    buffer.clear();
                    BlockDeviceDriver blockDeviceDriver = this.blockDevice;
                    Intrinsics.f(buffer, "buffer");
                    blockDeviceDriver.write(j7, buffer);
                }
                buffer.clear();
                BlockDeviceDriver blockDeviceDriver2 = this.blockDevice;
                Intrinsics.f(buffer, "buffer");
                blockDeviceDriver2.read(j11, buffer);
                j7 = j11;
            }
            buffer.putInt((int) j12, 0);
            i7++;
            chain2 = chain;
            c7 = 0;
            length2 = i8;
        }
        char c8 = c7;
        if (length > 0) {
            lArr = chain;
            long jLongValue2 = lArr[length - 1].longValue();
            long j13 = this.fatOffset[c8];
            long j14 = jLongValue2 * ((long) 4);
            long j15 = blockSize;
            long j16 = ((j13 + j14) / j15) * j15;
            long j17 = (j13 + j14) % j15;
            if (j7 != j16) {
                buffer.clear();
                BlockDeviceDriver blockDeviceDriver3 = this.blockDevice;
                Intrinsics.f(buffer, "buffer");
                blockDeviceDriver3.write(j7, buffer);
                buffer.clear();
                this.blockDevice.read(j16, buffer);
            }
            buffer.putInt((int) j17, FAT32_EOF_CLUSTER);
            buffer.clear();
            BlockDeviceDriver blockDeviceDriver4 = this.blockDevice;
            Intrinsics.f(buffer, "buffer");
            blockDeviceDriver4.write(j16, buffer);
        } else {
            lArr = chain;
            buffer.clear();
            BlockDeviceDriver blockDeviceDriver5 = this.blockDevice;
            Intrinsics.f(buffer, "buffer");
            blockDeviceDriver5.write(j7, buffer);
        }
        Log.i(TAG, "freed " + numberOfClusters + " clusters");
        this.fsInfoStructure.decreaseClusterCount((long) (-numberOfClusters));
        this.fsInfoStructure.write();
        Long[] arr = (Long[]) Arrays.copyOfRange(lArr, 0, length);
        Intrinsics.f(arr, "arr");
        if (!(arr.length == 0)) {
            this.cache.put(arr[0], arr);
        }
        return arr;
    }

    @NotNull
    public final Long[] getChain$libaums_release(long startCluster) throws IOException {
        if (startCluster == 0) {
            return new Long[0];
        }
        Long[] lArr = this.cache.get(Long.valueOf(startCluster));
        if (lArr != null) {
            return lArr;
        }
        ArrayList arrayList = new ArrayList();
        int blockSize = this.blockDevice.getBlockSize() * 2;
        ByteBuffer buffer = ByteBuffer.allocate(blockSize);
        buffer.order(ByteOrder.LITTLE_ENDIAN);
        long j7 = -1;
        long j8 = startCluster;
        do {
            arrayList.add(Long.valueOf(j8));
            long j9 = this.fatOffset[0];
            long j10 = j8 * ((long) 4);
            long j11 = blockSize;
            long j12 = ((j9 + j10) / j11) * j11;
            long j13 = (j9 + j10) % j11;
            if (j7 != j12) {
                buffer.clear();
                BlockDeviceDriver blockDeviceDriver = this.blockDevice;
                Intrinsics.f(buffer, "buffer");
                blockDeviceDriver.read(j12, buffer);
                j7 = j12;
            }
            j8 = buffer.getInt((int) j13) & 268435455;
        } while (j8 < FAT32_EOF_CLUSTER);
        Object[] array = arrayList.toArray(new Long[0]);
        if (array == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        Long[] lArr2 = (Long[]) array;
        this.cache.put(Long.valueOf(startCluster), lArr2);
        return lArr2;
    }
}
