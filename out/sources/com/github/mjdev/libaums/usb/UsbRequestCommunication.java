package com.github.mjdev.libaums.usb;

import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import android.hardware.usb.UsbRequest;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0010H\u0016J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0010H\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/github/mjdev/libaums/usb/UsbRequestCommunication;", "Lcom/github/mjdev/libaums/usb/AndroidUsbCommunication;", "usbManager", "Landroid/hardware/usb/UsbManager;", "usbDevice", "Landroid/hardware/usb/UsbDevice;", "usbInterface", "Landroid/hardware/usb/UsbInterface;", "outEndpoint", "Landroid/hardware/usb/UsbEndpoint;", "inEndpoint", "(Landroid/hardware/usb/UsbManager;Landroid/hardware/usb/UsbDevice;Landroid/hardware/usb/UsbInterface;Landroid/hardware/usb/UsbEndpoint;Landroid/hardware/usb/UsbEndpoint;)V", "inRequest", "Landroid/hardware/usb/UsbRequest;", "outRequest", "workaroundBuffer", "Ljava/nio/ByteBuffer;", "kotlin.jvm.PlatformType", "bulkInTransfer", "", "dest", "bulkOutTransfer", "src", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class UsbRequestCommunication extends AndroidUsbCommunication {
    private final UsbRequest inRequest;
    private final UsbRequest outRequest;
    private final ByteBuffer workaroundBuffer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UsbRequestCommunication(@NotNull UsbManager usbManager, @NotNull UsbDevice usbDevice, @NotNull UsbInterface usbInterface, @NotNull UsbEndpoint outEndpoint, @NotNull UsbEndpoint inEndpoint) {
        super(usbManager, usbDevice, usbInterface, outEndpoint, inEndpoint);
        Intrinsics.k(usbManager, "usbManager");
        Intrinsics.k(usbDevice, "usbDevice");
        Intrinsics.k(usbInterface, "usbInterface");
        Intrinsics.k(outEndpoint, "outEndpoint");
        Intrinsics.k(inEndpoint, "inEndpoint");
        UsbRequest usbRequest = new UsbRequest();
        usbRequest.initialize(getDeviceConnection(), outEndpoint);
        this.outRequest = usbRequest;
        UsbRequest usbRequest2 = new UsbRequest();
        usbRequest2.initialize(getDeviceConnection(), inEndpoint);
        this.inRequest = usbRequest2;
        this.workaroundBuffer = ByteBuffer.allocate(131072);
    }

    @Override // com.github.mjdev.libaums.usb.UsbCommunication
    public synchronized int bulkInTransfer(@NotNull ByteBuffer dest) throws IOException {
        try {
            Intrinsics.k(dest, "dest");
            int iRemaining = dest.remaining();
            this.workaroundBuffer.clear();
            this.workaroundBuffer.limit(iRemaining);
            if (!this.inRequest.queue(this.workaroundBuffer, iRemaining)) {
                throw new IOException("Error queueing request.");
            }
            UsbDeviceConnection deviceConnection = getDeviceConnection();
            if (deviceConnection == null) {
                Intrinsics.v();
            }
            UsbRequest usbRequestRequestWait = deviceConnection.requestWait();
            if (usbRequestRequestWait != this.inRequest) {
                throw new IOException("requestWait failed! Request: " + usbRequestRequestWait);
            }
            this.workaroundBuffer.flip();
            dest.put(this.workaroundBuffer);
        } catch (Throwable th) {
            throw th;
        }
        return this.workaroundBuffer.limit();
    }

    @Override // com.github.mjdev.libaums.usb.UsbCommunication
    public synchronized int bulkOutTransfer(@NotNull ByteBuffer src) throws IOException {
        try {
            Intrinsics.k(src, "src");
            int iRemaining = src.remaining();
            int iPosition = src.position();
            this.workaroundBuffer.clear();
            this.workaroundBuffer.put(src);
            if (!this.outRequest.queue(this.workaroundBuffer, iRemaining)) {
                throw new IOException("Error queueing request.");
            }
            UsbDeviceConnection deviceConnection = getDeviceConnection();
            if (deviceConnection == null) {
                Intrinsics.v();
            }
            UsbRequest usbRequestRequestWait = deviceConnection.requestWait();
            if (usbRequestRequestWait != this.outRequest) {
                throw new IOException("requestWait failed! Request: " + usbRequestRequestWait);
            }
            src.position(iPosition + this.workaroundBuffer.position());
        } catch (Throwable th) {
            throw th;
        }
        return this.workaroundBuffer.position();
    }
}
