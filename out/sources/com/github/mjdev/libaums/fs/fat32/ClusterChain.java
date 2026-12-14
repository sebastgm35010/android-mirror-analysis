package com.github.mjdev.libaums.fs.fat32;

import android.util.Log;
import com.github.mjdev.libaums.driver.BlockDeviceDriver;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 )2\u00020\u0001:\u0001)B'\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0018\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0010H\u0002J\u001d\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$H\u0000¢\u0006\u0002\b%J\u001d\u0010&\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010'\u001a\u00020$H\u0000¢\u0006\u0002\b(R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00038@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006*"}, d2 = {"Lcom/github/mjdev/libaums/fs/fat32/ClusterChain;", "", "startCluster", "", "blockDevice", "Lcom/github/mjdev/libaums/driver/BlockDeviceDriver;", "fat", "Lcom/github/mjdev/libaums/fs/fat32/FAT;", "bootSector", "Lcom/github/mjdev/libaums/fs/fat32/Fat32BootSector;", "(JLcom/github/mjdev/libaums/driver/BlockDeviceDriver;Lcom/github/mjdev/libaums/fs/fat32/FAT;Lcom/github/mjdev/libaums/fs/fat32/Fat32BootSector;)V", "chain", "", "[Ljava/lang/Long;", "clusterSize", "newNumberOfClusters", "", "clusters", "getClusters", "()I", "setClusters", "(I)V", "dataAreaOffset", "newLength", "length", "getLength$libaums_release", "()J", "setLength$libaums_release", "(J)V", "getFileSystemOffset", "cluster", "clusterOffset", "read", "", "offset", "dest", "Ljava/nio/ByteBuffer;", "read$libaums_release", "write", "source", "write$libaums_release", "Companion", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class ClusterChain {
    private static final String TAG;
    private final BlockDeviceDriver blockDevice;
    private Long[] chain;
    private final long clusterSize;
    private final long dataAreaOffset;
    private final FAT fat;

    static {
        String simpleName = ClusterChain.class.getSimpleName();
        Intrinsics.f(simpleName, "ClusterChain::class.java.simpleName");
        TAG = simpleName;
    }

    public ClusterChain(long j7, @NotNull BlockDeviceDriver blockDevice, @NotNull FAT fat, @NotNull Fat32BootSector bootSector) throws IOException {
        Intrinsics.k(blockDevice, "blockDevice");
        Intrinsics.k(fat, "fat");
        Intrinsics.k(bootSector, "bootSector");
        this.blockDevice = blockDevice;
        this.fat = fat;
        String str = TAG;
        Log.d(str, "Init a cluster chain, reading from FAT");
        this.chain = fat.getChain$libaums_release(j7);
        this.clusterSize = bootSector.getBytesPerCluster();
        this.dataAreaOffset = bootSector.getDataAreaOffset();
        Log.d(str, "Finished init of a cluster chain");
    }

    private final int getClusters() {
        return this.chain.length;
    }

    private final long getFileSystemOffset(long cluster, int clusterOffset) {
        return this.dataAreaOffset + ((long) clusterOffset) + ((cluster - ((long) 2)) * this.clusterSize);
    }

    private final void setClusters(int i7) throws IOException {
        Long[] lArrFree$libaums_release;
        int clusters = getClusters();
        if (i7 == clusters) {
            return;
        }
        if (i7 > clusters) {
            Log.d(TAG, "grow chain");
            lArrFree$libaums_release = this.fat.alloc$libaums_release(this.chain, i7 - clusters);
        } else {
            Log.d(TAG, "shrink chain");
            lArrFree$libaums_release = this.fat.free$libaums_release(this.chain, clusters - i7);
        }
        this.chain = lArrFree$libaums_release;
    }

    public final long getLength$libaums_release() {
        return ((long) this.chain.length) * this.clusterSize;
    }

    public final void read$libaums_release(long offset, @NotNull ByteBuffer dest) throws IOException {
        Intrinsics.k(dest, "dest");
        int iRemaining = dest.remaining();
        long j7 = this.clusterSize;
        int i7 = (int) (offset / j7);
        if (offset % j7 != 0) {
            int i8 = (int) (offset % j7);
            int iMin = Math.min(iRemaining, (int) (j7 - ((long) i8)));
            dest.limit(dest.position() + iMin);
            this.blockDevice.read(getFileSystemOffset(this.chain[i7].longValue(), i8), dest);
            i7++;
            iRemaining -= iMin;
        }
        while (iRemaining > 0) {
            int iMin2 = (int) Math.min(this.clusterSize, iRemaining);
            dest.limit(dest.position() + iMin2);
            this.blockDevice.read(getFileSystemOffset(this.chain[i7].longValue(), 0), dest);
            i7++;
            iRemaining -= iMin2;
        }
    }

    public final void setLength$libaums_release(long j7) throws IOException {
        long j8 = this.clusterSize;
        setClusters((int) (((j7 + j8) - 1) / j8));
    }

    public final void write$libaums_release(long offset, @NotNull ByteBuffer source) throws IOException {
        int i7;
        Intrinsics.k(source, "source");
        int iRemaining = source.remaining();
        long j7 = this.clusterSize;
        int i8 = (int) (offset / j7);
        if (offset % j7 != 0) {
            int i9 = (int) (offset % j7);
            int iMin = Math.min(iRemaining, (int) (j7 - ((long) i9)));
            source.limit(source.position() + iMin);
            this.blockDevice.write(getFileSystemOffset(this.chain[i8].longValue(), i9), source);
            i8++;
            iRemaining -= iMin;
        }
        long j8 = ((long) iRemaining) / this.clusterSize;
        while (iRemaining > 0) {
            int length = this.chain.length - 1;
            int i10 = 1;
            int i11 = i8;
            while (i11 < length) {
                long jLongValue = this.chain[i11].longValue() + 1;
                i11++;
                if (jLongValue != this.chain[i11].longValue()) {
                    break;
                } else {
                    i10++;
                }
            }
            int iMin2 = Math.min(i10, 4);
            long j9 = iMin2;
            if (j8 > j9) {
                i7 = (int) (this.clusterSize * j9);
                j8 -= j9;
            } else if (j8 > 0) {
                int i12 = (int) j8;
                int iMin3 = (int) (this.clusterSize * ((long) Math.min(i12, iMin2)));
                int iMin4 = Math.min(i12, iMin2);
                j8 -= (long) iMin4;
                iMin2 = iMin4;
                i7 = iMin3;
            } else {
                iMin2 = 1;
                i7 = iRemaining;
            }
            source.limit(source.position() + i7);
            this.blockDevice.write(getFileSystemOffset(this.chain[i8].longValue(), 0), source);
            i8 += iMin2;
            iRemaining -= i7;
        }
    }
}
