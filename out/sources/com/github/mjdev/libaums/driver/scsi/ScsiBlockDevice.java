package com.github.mjdev.libaums.driver.scsi;

import android.util.Log;
import com.github.mjdev.libaums.ErrNo;
import com.github.mjdev.libaums.driver.BlockDeviceDriver;
import com.github.mjdev.libaums.driver.scsi.commands.CommandBlockWrapper;
import com.github.mjdev.libaums.driver.scsi.commands.CommandStatusWrapper;
import com.github.mjdev.libaums.driver.scsi.commands.ScsiInquiry;
import com.github.mjdev.libaums.driver.scsi.commands.ScsiInquiryResponse;
import com.github.mjdev.libaums.driver.scsi.commands.ScsiRead10;
import com.github.mjdev.libaums.driver.scsi.commands.ScsiReadCapacity;
import com.github.mjdev.libaums.driver.scsi.commands.ScsiReadCapacityResponse;
import com.github.mjdev.libaums.driver.scsi.commands.ScsiTestUnitReady;
import com.github.mjdev.libaums.driver.scsi.commands.ScsiWrite10;
import com.github.mjdev.libaums.usb.UsbCommunication;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 (2\u00020\u0001:\u0001(B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u0014H\u0016J\u0018\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0014H\u0002J\u0018\u0010%\u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0014H\u0002J\u0018\u0010&\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010'\u001a\u00020\u0014H\u0016R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/github/mjdev/libaums/driver/scsi/ScsiBlockDevice;", "Lcom/github/mjdev/libaums/driver/BlockDeviceDriver;", "usbCommunication", "Lcom/github/mjdev/libaums/usb/UsbCommunication;", "lun", "", "(Lcom/github/mjdev/libaums/usb/UsbCommunication;B)V", "<set-?>", "", "blockSize", "getBlockSize", "()I", "blocks", "", "getBlocks", "()J", "cbwTagCounter", "csw", "Lcom/github/mjdev/libaums/driver/scsi/commands/CommandStatusWrapper;", "cswBuffer", "Ljava/nio/ByteBuffer;", "lastBlockAddress", "outBuffer", "readCommand", "Lcom/github/mjdev/libaums/driver/scsi/commands/ScsiRead10;", "writeCommand", "Lcom/github/mjdev/libaums/driver/scsi/commands/ScsiWrite10;", "init", "", "read", "devOffset", "dest", "transferCommand", "", "command", "Lcom/github/mjdev/libaums/driver/scsi/commands/CommandBlockWrapper;", "inBuffer", "transferOneCommand", "write", "src", "Companion", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class ScsiBlockDevice implements BlockDeviceDriver {
    private static final int MAX_RECOVERY_ATTEMPTS = 20;
    private static final String TAG;
    private int blockSize;
    private final long blocks;
    private int cbwTagCounter;
    private final CommandStatusWrapper csw;
    private final ByteBuffer cswBuffer;
    private int lastBlockAddress;
    private final byte lun;
    private final ByteBuffer outBuffer;
    private final ScsiRead10 readCommand;
    private final UsbCommunication usbCommunication;
    private final ScsiWrite10 writeCommand;

    static {
        String simpleName = ScsiBlockDevice.class.getSimpleName();
        Intrinsics.f(simpleName, "ScsiBlockDevice::class.java.simpleName");
        TAG = simpleName;
    }

    public ScsiBlockDevice(@NotNull UsbCommunication usbCommunication, byte b7) {
        Intrinsics.k(usbCommunication, "usbCommunication");
        this.usbCommunication = usbCommunication;
        this.lun = b7;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(31);
        Intrinsics.f(byteBufferAllocate, "ByteBuffer.allocate(31)");
        this.outBuffer = byteBufferAllocate;
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(13);
        Intrinsics.f(byteBufferAllocate2, "ByteBuffer.allocate(CommandStatusWrapper.SIZE)");
        this.cswBuffer = byteBufferAllocate2;
        this.writeCommand = new ScsiWrite10(b7);
        this.readCommand = new ScsiRead10(b7);
        this.csw = new CommandStatusWrapper();
        this.blocks = this.lastBlockAddress;
    }

    private final boolean transferCommand(CommandBlockWrapper command, ByteBuffer inBuffer) throws InterruptedException, IOException {
        for (int i7 = 0; i7 <= 20; i7++) {
            try {
                return transferOneCommand(command, inBuffer);
            } catch (IOException e7) {
                Log.e(TAG, "Error transferring command; errno " + ErrNo.INSTANCE.getErrno() + ' ' + ErrNo.INSTANCE.getErrstr());
                int i8 = i7 % 2;
                if (i8 == 0) {
                    String str = TAG;
                    Log.d(str, "Reset bulk-only mass storage");
                    this.usbCommunication.bulkOnlyMassStorageReset();
                    Log.d(str, "Trying to clear halt on both endpoints");
                    UsbCommunication usbCommunication = this.usbCommunication;
                    usbCommunication.clearFeatureHalt(usbCommunication.getInEndpoint());
                    UsbCommunication usbCommunication2 = this.usbCommunication;
                    usbCommunication2.clearFeatureHalt(usbCommunication2.getOutEndpoint());
                } else if (i8 == 1) {
                    Log.d(TAG, "Trying to reset the device");
                    this.usbCommunication.resetRecovery();
                } else if (i7 == 20) {
                    Log.d(TAG, "Giving up");
                    throw e7;
                }
                Thread.sleep(500L);
            }
        }
        throw new IllegalStateException("This should never happen.");
    }

    private final boolean transferOneCommand(CommandBlockWrapper command, ByteBuffer inBuffer) throws IOException {
        byte[] bArrArray = this.outBuffer.array();
        Arrays.fill(bArrArray, (byte) 0);
        command.setDCbwTag(this.cbwTagCounter);
        this.cbwTagCounter++;
        this.outBuffer.clear();
        command.serialize(this.outBuffer);
        this.outBuffer.clear();
        if (this.usbCommunication.bulkOutTransfer(this.outBuffer) != bArrArray.length) {
            throw new IOException("Writing all bytes on command " + command + " failed!");
        }
        int dCbwDataTransferLength = command.getDCbwDataTransferLength();
        if (dCbwDataTransferLength > 0) {
            if (command.getDirection() == CommandBlockWrapper.Direction.IN) {
                int iBulkInTransfer = 0;
                do {
                    iBulkInTransfer += this.usbCommunication.bulkInTransfer(inBuffer);
                } while (iBulkInTransfer < dCbwDataTransferLength);
                if (iBulkInTransfer != dCbwDataTransferLength) {
                    throw new IOException("Unexpected command size (" + iBulkInTransfer + ") on response to " + command);
                }
            } else {
                int iBulkOutTransfer = 0;
                do {
                    iBulkOutTransfer += this.usbCommunication.bulkOutTransfer(inBuffer);
                } while (iBulkOutTransfer < dCbwDataTransferLength);
                if (iBulkOutTransfer != dCbwDataTransferLength) {
                    throw new IOException("Could not write all bytes: " + command);
                }
            }
        }
        this.cswBuffer.clear();
        if (this.usbCommunication.bulkInTransfer(this.cswBuffer) != 13) {
            throw new IOException("Unexpected command size while expecting csw");
        }
        this.cswBuffer.clear();
        this.csw.read(this.cswBuffer);
        if (this.csw.getBCswStatus() == 0) {
            if (this.csw.getDCswTag() == command.getDCbwTag()) {
                return this.csw.getBCswStatus() == 0;
            }
            throw new IOException("wrong csw tag!");
        }
        throw new IOException("Unsuccessful Csw status: " + ((int) this.csw.getBCswStatus()));
    }

    @Override // com.github.mjdev.libaums.driver.BlockDeviceDriver
    public int getBlockSize() {
        return this.blockSize;
    }

    @Override // com.github.mjdev.libaums.driver.BlockDeviceDriver
    public long getBlocks() {
        return this.blocks;
    }

    @Override // com.github.mjdev.libaums.driver.BlockDeviceDriver
    public void init() throws InterruptedException, IOException {
        ByteBuffer inBuffer = ByteBuffer.allocate(36);
        ScsiInquiry scsiInquiry = new ScsiInquiry((byte) inBuffer.array().length, this.lun);
        Intrinsics.f(inBuffer, "inBuffer");
        transferCommand(scsiInquiry, inBuffer);
        inBuffer.clear();
        ScsiInquiryResponse scsiInquiryResponse = ScsiInquiryResponse.INSTANCE.read(inBuffer);
        String str = TAG;
        Log.d(str, "inquiry response: " + scsiInquiryResponse);
        if (scsiInquiryResponse.getPeripheralQualifier() != 0 || scsiInquiryResponse.getPeripheralDeviceType() != 0) {
            throw new IOException("unsupported PeripheralQualifier or PeripheralDeviceType");
        }
        ScsiTestUnitReady scsiTestUnitReady = new ScsiTestUnitReady(this.lun);
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(0);
            Intrinsics.f(byteBufferAllocate, "ByteBuffer.allocate(0)");
            if (!transferCommand(scsiTestUnitReady, byteBufferAllocate)) {
                Log.e(str, "unit not ready!");
                throw new UnitNotReady();
            }
            ScsiReadCapacity scsiReadCapacity = new ScsiReadCapacity(this.lun);
            inBuffer.clear();
            transferCommand(scsiReadCapacity, inBuffer);
            inBuffer.clear();
            ScsiReadCapacityResponse scsiReadCapacityResponse = ScsiReadCapacityResponse.INSTANCE.read(inBuffer);
            this.blockSize = scsiReadCapacityResponse.getBlockLength();
            this.lastBlockAddress = scsiReadCapacityResponse.getLogicalBlockAddress();
            Log.i(str, "Block size: " + getBlockSize());
            Log.i(str, "Last block address: " + this.lastBlockAddress);
        } catch (IOException e7) {
            if (!m.w(e7.getMessage(), "Unsuccessful Csw status: 1", false, 2, null)) {
                throw e7;
            }
            throw new UnitNotReady();
        }
    }

    @Override // com.github.mjdev.libaums.driver.BlockDeviceDriver
    public synchronized void read(long devOffset, @NotNull ByteBuffer dest) throws IOException {
        Intrinsics.k(dest, "dest");
        if (!(dest.remaining() % getBlockSize() == 0)) {
            throw new IllegalArgumentException("dest.remaining() must be multiple of blockSize!".toString());
        }
        this.readCommand.init((int) devOffset, dest.remaining(), getBlockSize());
        transferCommand(this.readCommand, dest);
        dest.position(dest.limit());
    }

    @Override // com.github.mjdev.libaums.driver.BlockDeviceDriver
    public synchronized void write(long devOffset, @NotNull ByteBuffer src) throws IOException {
        Intrinsics.k(src, "src");
        if (!(src.remaining() % getBlockSize() == 0)) {
            throw new IllegalArgumentException("src.remaining() must be multiple of blockSize!".toString());
        }
        this.writeCommand.init((int) devOffset, src.remaining(), getBlockSize());
        transferCommand(this.writeCommand, src);
        src.position(src.limit());
    }
}
