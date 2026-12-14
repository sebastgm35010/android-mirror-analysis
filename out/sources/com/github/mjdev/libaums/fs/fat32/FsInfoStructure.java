package com.github.mjdev.libaums.fs.fat32;

import android.util.Log;
import com.github.mjdev.libaums.driver.BlockDeviceDriver;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nJ\u0006\u0010\u0016\u001a\u00020\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/github/mjdev/libaums/fs/fat32/FsInfoStructure;", "", "blockDevice", "Lcom/github/mjdev/libaums/driver/BlockDeviceDriver;", "offset", "", "(Lcom/github/mjdev/libaums/driver/BlockDeviceDriver;I)V", "buffer", "Ljava/nio/ByteBuffer;", EasyDriveProp.VALUE, "", "freeClusterCount", "getFreeClusterCount", "()J", "setFreeClusterCount", "(J)V", "lastAllocatedClusterHint", "getLastAllocatedClusterHint", "setLastAllocatedClusterHint", "decreaseClusterCount", "", "numberOfClusters", "write", "Companion", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class FsInfoStructure {
    private static final int FREE_COUNT_OFF = 488;
    private static final int LEAD_SIGNATURE = 1096897106;
    private static final int LEAD_SIGNATURE_OFF = 0;
    private static final int NEXT_FREE_OFFSET = 492;
    private static final int STRUCT_SIGNATURE = 1631679090;
    private static final int STRUCT_SIGNATURE_OFF = 484;
    private static final String TAG;
    private static final int TRAIL_SIGNATURE = -1437270016;
    private static final int TRAIL_SIGNATURE_OFF = 508;
    private final BlockDeviceDriver blockDevice;
    private final ByteBuffer buffer;
    private final int offset;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int INVALID_VALUE = (int) 4294967295L;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R$\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/github/mjdev/libaums/fs/fat32/FsInfoStructure$Companion;", "", "()V", "FREE_COUNT_OFF", "", "INVALID_VALUE", "INVALID_VALUE$annotations", "getINVALID_VALUE", "()I", "setINVALID_VALUE", "(I)V", "LEAD_SIGNATURE", "LEAD_SIGNATURE_OFF", "NEXT_FREE_OFFSET", "STRUCT_SIGNATURE", "STRUCT_SIGNATURE_OFF", "TAG", "", "TRAIL_SIGNATURE", "TRAIL_SIGNATURE_OFF", "read", "Lcom/github/mjdev/libaums/fs/fat32/FsInfoStructure;", "blockDevice", "Lcom/github/mjdev/libaums/driver/BlockDeviceDriver;", "offset", "libaums_release"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public static /* synthetic */ void INVALID_VALUE$annotations() {
        }

        public final int getINVALID_VALUE() {
            return FsInfoStructure.INVALID_VALUE;
        }

        @JvmStatic
        @NotNull
        public final FsInfoStructure read(@NotNull BlockDeviceDriver blockDevice, int offset) throws IOException {
            Intrinsics.k(blockDevice, "blockDevice");
            return new FsInfoStructure(blockDevice, offset, null);
        }

        public final void setINVALID_VALUE(int i7) {
            FsInfoStructure.INVALID_VALUE = i7;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        String simpleName = FsInfoStructure.class.getSimpleName();
        Intrinsics.f(simpleName, "FsInfoStructure::class.java.simpleName");
        TAG = simpleName;
    }

    public /* synthetic */ FsInfoStructure(BlockDeviceDriver blockDeviceDriver, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(blockDeviceDriver, i7);
    }

    public static final int getINVALID_VALUE() {
        return INVALID_VALUE;
    }

    @JvmStatic
    @NotNull
    public static final FsInfoStructure read(@NotNull BlockDeviceDriver blockDeviceDriver, int i7) throws IOException {
        return INSTANCE.read(blockDeviceDriver, i7);
    }

    public static final void setINVALID_VALUE(int i7) {
        INVALID_VALUE = i7;
    }

    public final void decreaseClusterCount(long numberOfClusters) {
        if (getFreeClusterCount() != INVALID_VALUE) {
            setFreeClusterCount(getFreeClusterCount() - numberOfClusters);
        }
    }

    public final long getFreeClusterCount() {
        return this.buffer.getInt(FREE_COUNT_OFF);
    }

    public final long getLastAllocatedClusterHint() {
        return this.buffer.getInt(NEXT_FREE_OFFSET);
    }

    public final void setFreeClusterCount(long j7) {
        this.buffer.putInt(FREE_COUNT_OFF, (int) j7);
    }

    public final void setLastAllocatedClusterHint(long j7) {
        this.buffer.putInt(NEXT_FREE_OFFSET, (int) j7);
    }

    public final void write() throws IOException {
        Log.d(TAG, "writing to device");
        this.blockDevice.write(this.offset, this.buffer);
        this.buffer.clear();
    }

    private FsInfoStructure(BlockDeviceDriver blockDeviceDriver, int i7) throws IOException {
        this.blockDevice = blockDeviceDriver;
        this.offset = i7;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(512);
        Intrinsics.f(byteBufferAllocate, "ByteBuffer.allocate(512)");
        this.buffer = byteBufferAllocate;
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        blockDeviceDriver.read(i7, byteBufferAllocate);
        byteBufferAllocate.clear();
        if (byteBufferAllocate.getInt(0) != LEAD_SIGNATURE || byteBufferAllocate.getInt(STRUCT_SIGNATURE_OFF) != STRUCT_SIGNATURE || byteBufferAllocate.getInt(508) != TRAIL_SIGNATURE) {
            throw new IOException("invalid fs info structure!");
        }
    }
}
