package com.github.mjdev.libaums.usb;

import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016¨\u0006\u0012"}, d2 = {"Lcom/github/mjdev/libaums/usb/HoneyCombMr1Communication;", "Lcom/github/mjdev/libaums/usb/AndroidUsbCommunication;", "usbManager", "Landroid/hardware/usb/UsbManager;", "usbDevice", "Landroid/hardware/usb/UsbDevice;", "usbInterface", "Landroid/hardware/usb/UsbInterface;", "outEndpoint", "Landroid/hardware/usb/UsbEndpoint;", "inEndpoint", "(Landroid/hardware/usb/UsbManager;Landroid/hardware/usb/UsbDevice;Landroid/hardware/usb/UsbInterface;Landroid/hardware/usb/UsbEndpoint;Landroid/hardware/usb/UsbEndpoint;)V", "bulkInTransfer", "", "dest", "Ljava/nio/ByteBuffer;", "bulkOutTransfer", "src", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class HoneyCombMr1Communication extends AndroidUsbCommunication {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HoneyCombMr1Communication(@NotNull UsbManager usbManager, @NotNull UsbDevice usbDevice, @NotNull UsbInterface usbInterface, @NotNull UsbEndpoint outEndpoint, @NotNull UsbEndpoint inEndpoint) {
        super(usbManager, usbDevice, usbInterface, outEndpoint, inEndpoint);
        Intrinsics.k(usbManager, "usbManager");
        Intrinsics.k(usbDevice, "usbDevice");
        Intrinsics.k(usbInterface, "usbInterface");
        Intrinsics.k(outEndpoint, "outEndpoint");
        Intrinsics.k(inEndpoint, "inEndpoint");
    }

    @Override // com.github.mjdev.libaums.usb.UsbCommunication
    public int bulkInTransfer(@NotNull ByteBuffer dest) throws IOException {
        Intrinsics.k(dest, "dest");
        int iPosition = dest.position();
        if (iPosition == 0) {
            UsbDeviceConnection deviceConnection = getDeviceConnection();
            if (deviceConnection == null) {
                Intrinsics.v();
            }
            int iBulkTransfer = deviceConnection.bulkTransfer(getInEndpoint(), dest.array(), dest.remaining(), 5000);
            if (iBulkTransfer == -1) {
                throw new IOException("Could read from to device, result == -1");
            }
            dest.position(dest.position() + iBulkTransfer);
            return iBulkTransfer;
        }
        byte[] bArr = new byte[dest.remaining()];
        UsbDeviceConnection deviceConnection2 = getDeviceConnection();
        if (deviceConnection2 == null) {
            Intrinsics.v();
        }
        int iBulkTransfer2 = deviceConnection2.bulkTransfer(getInEndpoint(), bArr, dest.remaining(), 5000);
        if (iBulkTransfer2 == -1) {
            throw new IOException("Could not read from device, result == -1");
        }
        System.arraycopy(bArr, 0, dest.array(), iPosition, iBulkTransfer2);
        dest.position(dest.position() + iBulkTransfer2);
        return iBulkTransfer2;
    }

    @Override // com.github.mjdev.libaums.usb.UsbCommunication
    public int bulkOutTransfer(@NotNull ByteBuffer src) throws IOException {
        Intrinsics.k(src, "src");
        int iPosition = src.position();
        if (iPosition == 0) {
            UsbDeviceConnection deviceConnection = getDeviceConnection();
            if (deviceConnection == null) {
                Intrinsics.v();
            }
            int iBulkTransfer = deviceConnection.bulkTransfer(getOutEndpoint(), src.array(), src.remaining(), 5000);
            if (iBulkTransfer == -1) {
                throw new IOException("Could not write to device, result == -1");
            }
            src.position(src.position() + iBulkTransfer);
            return iBulkTransfer;
        }
        byte[] bArr = new byte[src.remaining()];
        System.arraycopy(src.array(), iPosition, bArr, 0, src.remaining());
        UsbDeviceConnection deviceConnection2 = getDeviceConnection();
        if (deviceConnection2 == null) {
            Intrinsics.v();
        }
        int iBulkTransfer2 = deviceConnection2.bulkTransfer(getOutEndpoint(), bArr, src.remaining(), 5000);
        if (iBulkTransfer2 == -1) {
            throw new IOException("Could not write to device, result == -1");
        }
        src.position(src.position() + iBulkTransfer2);
        return iBulkTransfer2;
    }
}
