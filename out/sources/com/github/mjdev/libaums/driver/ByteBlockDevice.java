package com.github.mjdev.libaums.driver;

import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0012H\u0016R\u0014\u0010\u0006\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/github/mjdev/libaums/driver/ByteBlockDevice;", "Lcom/github/mjdev/libaums/driver/BlockDeviceDriver;", "targetBlockDevice", "logicalOffsetToAdd", "", "(Lcom/github/mjdev/libaums/driver/BlockDeviceDriver;I)V", "blockSize", "getBlockSize", "()I", "blocks", "", "getBlocks", "()J", "init", "", "read", "byteOffset", "dest", "Ljava/nio/ByteBuffer;", "write", "src", "Companion", "libaums_release"}, k = 1, mv = {1, 1, 15})
public class ByteBlockDevice implements BlockDeviceDriver {
    private static final String TAG;
    private final int logicalOffsetToAdd;
    private final BlockDeviceDriver targetBlockDevice;

    static {
        String simpleName = ByteBlockDevice.class.getSimpleName();
        Intrinsics.f(simpleName, "ByteBlockDevice::class.java.simpleName");
        TAG = simpleName;
    }

    @JvmOverloads
    public ByteBlockDevice(@NotNull BlockDeviceDriver blockDeviceDriver) {
        this(blockDeviceDriver, 0, 2, null);
    }

    @Override // com.github.mjdev.libaums.driver.BlockDeviceDriver
    public int getBlockSize() {
        return this.targetBlockDevice.getBlockSize();
    }

    @Override // com.github.mjdev.libaums.driver.BlockDeviceDriver
    public long getBlocks() {
        return this.targetBlockDevice.getBlocks();
    }

    @Override // com.github.mjdev.libaums.driver.BlockDeviceDriver
    public void init() throws IOException {
        this.targetBlockDevice.init();
    }

    @Override // com.github.mjdev.libaums.driver.BlockDeviceDriver
    public void read(long byteOffset, @NotNull ByteBuffer dest) throws IOException {
        ByteBuffer byteBufferAllocate;
        Intrinsics.k(dest, "dest");
        long blockSize = (byteOffset / ((long) getBlockSize())) + ((long) this.logicalOffsetToAdd);
        if (byteOffset % ((long) getBlockSize()) != 0) {
            ByteBuffer tmp = ByteBuffer.allocate(getBlockSize());
            BlockDeviceDriver blockDeviceDriver = this.targetBlockDevice;
            Intrinsics.f(tmp, "tmp");
            blockDeviceDriver.read(blockSize, tmp);
            tmp.clear();
            tmp.position((int) (byteOffset % ((long) getBlockSize())));
            tmp.limit(tmp.position() + Math.min(dest.remaining(), tmp.remaining()));
            dest.put(tmp);
            blockSize++;
        }
        if (dest.remaining() > 0) {
            if (dest.remaining() % getBlockSize() != 0) {
                int blockSize2 = (getBlockSize() - (dest.remaining() % getBlockSize())) + dest.remaining();
                byteBufferAllocate = ByteBuffer.allocate(blockSize2);
                Intrinsics.f(byteBufferAllocate, "ByteBuffer.allocate(rounded)");
                byteBufferAllocate.limit(blockSize2);
            } else {
                byteBufferAllocate = dest;
            }
            this.targetBlockDevice.read(blockSize, byteBufferAllocate);
            if (dest.remaining() % getBlockSize() != 0) {
                System.arraycopy(byteBufferAllocate.array(), 0, dest.array(), dest.position(), dest.remaining());
            }
            dest.position(dest.limit());
        }
    }

    @Override // com.github.mjdev.libaums.driver.BlockDeviceDriver
    public void write(long byteOffset, @NotNull ByteBuffer src) throws IOException {
        Intrinsics.k(src, "src");
        long blockSize = (byteOffset / ((long) getBlockSize())) + ((long) this.logicalOffsetToAdd);
        if (byteOffset % ((long) getBlockSize()) != 0) {
            ByteBuffer tmp = ByteBuffer.allocate(getBlockSize());
            BlockDeviceDriver blockDeviceDriver = this.targetBlockDevice;
            Intrinsics.f(tmp, "tmp");
            blockDeviceDriver.read(blockSize, tmp);
            tmp.clear();
            tmp.position((int) (byteOffset % ((long) getBlockSize())));
            int iMin = Math.min(tmp.remaining(), src.remaining());
            tmp.put(src.array(), src.position(), iMin);
            src.position(src.position() + iMin);
            tmp.clear();
            this.targetBlockDevice.write(blockSize, tmp);
            blockSize++;
        }
        if (src.remaining() > 0) {
            if (src.remaining() % getBlockSize() != 0) {
                int blockSize2 = (getBlockSize() - (src.remaining() % getBlockSize())) + src.remaining();
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(blockSize2);
                Intrinsics.f(byteBufferAllocate, "ByteBuffer.allocate(rounded)");
                byteBufferAllocate.limit(blockSize2);
                System.arraycopy(src.array(), src.position(), byteBufferAllocate.array(), 0, src.remaining());
                src.position(src.limit());
                src = byteBufferAllocate;
            }
            this.targetBlockDevice.write(blockSize, src);
        }
    }

    @JvmOverloads
    public ByteBlockDevice(@NotNull BlockDeviceDriver targetBlockDevice, int i7) {
        Intrinsics.k(targetBlockDevice, "targetBlockDevice");
        this.targetBlockDevice = targetBlockDevice;
        this.logicalOffsetToAdd = i7;
    }

    public /* synthetic */ ByteBlockDevice(BlockDeviceDriver blockDeviceDriver, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(blockDeviceDriver, (i8 & 2) != 0 ? 0 : i7);
    }
}
