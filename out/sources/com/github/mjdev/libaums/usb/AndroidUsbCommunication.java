package com.github.mjdev.libaums.usb;

import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import android.util.Log;
import com.github.mjdev.libaums.ErrNo;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\t\b \u0018\u0000 /2\u00020\u0001:\u0001/B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bJ\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\tH\u0016J\u0019\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001eH\u0082 J\b\u0010\u001f\u001a\u00020\u0019H\u0016J\b\u0010 \u001a\u00020\u0019H\u0002J8\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001eH\u0016J\b\u0010)\u001a\u00020\u0019H\u0002J\b\u0010*\u001a\u00020\u0019H\u0002J\b\u0010+\u001a\u00020\u0019H\u0002J\b\u0010,\u001a\u00020\u0019H\u0016J\u0011\u0010-\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001eH\u0082 J\b\u0010.\u001a\u00020\u0019H\u0002R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\n\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/github/mjdev/libaums/usb/AndroidUsbCommunication;", "Lcom/github/mjdev/libaums/usb/UsbCommunication;", "usbManager", "Landroid/hardware/usb/UsbManager;", "usbDevice", "Landroid/hardware/usb/UsbDevice;", "usbInterface", "Landroid/hardware/usb/UsbInterface;", "outEndpoint", "Landroid/hardware/usb/UsbEndpoint;", "inEndpoint", "(Landroid/hardware/usb/UsbManager;Landroid/hardware/usb/UsbDevice;Landroid/hardware/usb/UsbInterface;Landroid/hardware/usb/UsbEndpoint;Landroid/hardware/usb/UsbEndpoint;)V", "deviceConnection", "Landroid/hardware/usb/UsbDeviceConnection;", "getDeviceConnection", "()Landroid/hardware/usb/UsbDeviceConnection;", "setDeviceConnection", "(Landroid/hardware/usb/UsbDeviceConnection;)V", "getInEndpoint", "()Landroid/hardware/usb/UsbEndpoint;", "isClosed", "", "isNativeInited", "getOutEndpoint", "bulkOnlyMassStorageReset", "", "clearFeatureHalt", "endpoint", "clearHaltNative", "fd", "", "close", "closeUsbConnection", "controlTransfer", "requestType", "request", EasyDriveProp.VALUE, "index", "buffer", "", "length", "initNativeLibrary", "initUsbConnection", "nativeReset", "resetRecovery", "resetUsbDeviceNative", "softReset", "Companion", "libaums_release"}, k = 1, mv = {1, 1, 15})
public abstract class AndroidUsbCommunication implements UsbCommunication {
    private static final String TAG;

    @Nullable
    private UsbDeviceConnection deviceConnection;

    @NotNull
    private final UsbEndpoint inEndpoint;
    private boolean isClosed;
    private boolean isNativeInited;

    @NotNull
    private final UsbEndpoint outEndpoint;
    private final UsbDevice usbDevice;
    private final UsbInterface usbInterface;
    private final UsbManager usbManager;

    static {
        String simpleName = AndroidUsbCommunication.class.getSimpleName();
        Intrinsics.f(simpleName, "AndroidUsbCommunication::class.java.simpleName");
        TAG = simpleName;
    }

    public AndroidUsbCommunication(@NotNull UsbManager usbManager, @NotNull UsbDevice usbDevice, @NotNull UsbInterface usbInterface, @NotNull UsbEndpoint outEndpoint, @NotNull UsbEndpoint inEndpoint) throws IOException {
        Intrinsics.k(usbManager, "usbManager");
        Intrinsics.k(usbDevice, "usbDevice");
        Intrinsics.k(usbInterface, "usbInterface");
        Intrinsics.k(outEndpoint, "outEndpoint");
        Intrinsics.k(inEndpoint, "inEndpoint");
        this.usbManager = usbManager;
        this.usbDevice = usbDevice;
        this.usbInterface = usbInterface;
        this.outEndpoint = outEndpoint;
        this.inEndpoint = inEndpoint;
        initNativeLibrary();
        initUsbConnection();
    }

    private final native boolean clearHaltNative(int fd, int endpoint);

    private final void closeUsbConnection() {
        UsbDeviceConnection usbDeviceConnection = this.deviceConnection;
        if (usbDeviceConnection == null) {
            return;
        }
        if (usbDeviceConnection == null) {
            Intrinsics.v();
        }
        if (!usbDeviceConnection.releaseInterface(this.usbInterface)) {
            Log.e(TAG, "could not release interface!");
        }
        UsbDeviceConnection usbDeviceConnection2 = this.deviceConnection;
        if (usbDeviceConnection2 == null) {
            Intrinsics.v();
        }
        usbDeviceConnection2.close();
    }

    private final void initNativeLibrary() {
        try {
            System.loadLibrary("usb-lib");
            this.isNativeInited = true;
        } catch (UnsatisfiedLinkError e7) {
            this.isNativeInited = false;
            Log.e(TAG, "could not load usb-lib", e7);
        }
    }

    private final void initUsbConnection() throws IOException {
        if (this.isClosed) {
            return;
        }
        Log.d(TAG, "setup device");
        UsbDeviceConnection usbDeviceConnectionOpenDevice = this.usbManager.openDevice(this.usbDevice);
        if (usbDeviceConnectionOpenDevice == null) {
            throw new IOException("deviceConnection is null!");
        }
        this.deviceConnection = usbDeviceConnectionOpenDevice;
        if (!usbDeviceConnectionOpenDevice.claimInterface(this.usbInterface, true)) {
            throw new IOException("could not claim interface!");
        }
    }

    private final void nativeReset() throws IOException {
        String str = TAG;
        Log.d(str, "Performing native reset");
        UsbDeviceConnection usbDeviceConnection = this.deviceConnection;
        if (usbDeviceConnection == null) {
            Intrinsics.v();
        }
        if (!usbDeviceConnection.releaseInterface(this.usbInterface)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Failed to release interface, errno: ");
            ErrNo errNo = ErrNo.INSTANCE;
            sb.append(errNo.getErrno());
            sb.append(' ');
            sb.append(errNo.getErrstr());
            Log.w(str, sb.toString());
        }
        UsbDeviceConnection usbDeviceConnection2 = this.deviceConnection;
        if (usbDeviceConnection2 == null) {
            Intrinsics.v();
        }
        if (!resetUsbDeviceNative(usbDeviceConnection2.getFileDescriptor())) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ioctl failed! errno ");
            ErrNo errNo2 = ErrNo.INSTANCE;
            sb2.append(errNo2.getErrno());
            sb2.append(' ');
            sb2.append(errNo2.getErrstr());
            Log.w(str, sb2.toString());
            Log.w(str, "USB device will likely require new discovery and permissions");
        }
        UsbDeviceConnection usbDeviceConnection3 = this.deviceConnection;
        if (usbDeviceConnection3 == null) {
            Intrinsics.v();
        }
        if (usbDeviceConnection3.claimInterface(this.usbInterface, true)) {
            return;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Could not claim interface, errno: ");
        ErrNo errNo3 = ErrNo.INSTANCE;
        sb3.append(errNo3.getErrno());
        sb3.append(' ');
        sb3.append(errNo3.getErrstr());
        throw new IOException(sb3.toString());
    }

    private final native boolean resetUsbDeviceNative(int fd);

    private final void softReset() throws InterruptedException, IOException {
        bulkOnlyMassStorageReset();
        Thread.sleep(2000L);
        clearFeatureHalt(getInEndpoint());
        Thread.sleep(2000L);
        clearFeatureHalt(getOutEndpoint());
        Thread.sleep(2000L);
    }

    @Override // com.github.mjdev.libaums.usb.UsbCommunication
    public void bulkOnlyMassStorageReset() throws IOException {
        Log.w(TAG, "sending bulk only mass storage request");
        if (controlTransfer(33, 255, 0, this.usbInterface.getId(), new byte[2], 0) == -1) {
            throw new IOException("bulk only mass storage reset failed!");
        }
    }

    @Override // com.github.mjdev.libaums.usb.UsbCommunication
    public void clearFeatureHalt(@NotNull UsbEndpoint endpoint) {
        Intrinsics.k(endpoint, "endpoint");
        String str = TAG;
        Log.w(str, "Clearing halt on endpoint " + endpoint + " (direction " + endpoint.getDirection() + ')');
        UsbDeviceConnection usbDeviceConnection = this.deviceConnection;
        if (usbDeviceConnection == null) {
            Intrinsics.v();
        }
        if (clearHaltNative(usbDeviceConnection.getFileDescriptor(), endpoint.getAddress())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Clear halt failed: errno ");
        ErrNo errNo = ErrNo.INSTANCE;
        sb.append(errNo.getErrno());
        sb.append(' ');
        sb.append(errNo.getErrstr());
        Log.e(str, sb.toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Log.d(TAG, "close device");
        closeUsbConnection();
        this.isClosed = true;
    }

    @Override // com.github.mjdev.libaums.usb.UsbCommunication
    public int controlTransfer(int requestType, int request, int value, int index, @NotNull byte[] buffer, int length) {
        Intrinsics.k(buffer, "buffer");
        UsbDeviceConnection usbDeviceConnection = this.deviceConnection;
        if (usbDeviceConnection == null) {
            Intrinsics.v();
        }
        return usbDeviceConnection.controlTransfer(requestType, request, value, index, buffer, length, 5000);
    }

    @Nullable
    public final UsbDeviceConnection getDeviceConnection() {
        return this.deviceConnection;
    }

    @Override // com.github.mjdev.libaums.usb.UsbCommunication
    @NotNull
    public UsbEndpoint getInEndpoint() {
        return this.inEndpoint;
    }

    @Override // com.github.mjdev.libaums.usb.UsbCommunication
    @NotNull
    public UsbEndpoint getOutEndpoint() {
        return this.outEndpoint;
    }

    @Override // com.github.mjdev.libaums.usb.UsbCommunication
    public void resetRecovery() throws InterruptedException, IOException {
        if (this.isNativeInited) {
            nativeReset();
        } else {
            softReset();
        }
    }

    public final void setDeviceConnection(@Nullable UsbDeviceConnection usbDeviceConnection) {
        this.deviceConnection = usbDeviceConnection;
    }
}
