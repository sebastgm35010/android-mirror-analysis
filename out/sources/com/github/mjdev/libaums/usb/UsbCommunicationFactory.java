package com.github.mjdev.libaums.usb;

import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0007\u0010\u0002\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/github/mjdev/libaums/usb/UsbCommunicationFactory;", "", "()V", "TAG", "", "underlyingUsbCommunication", "Lcom/github/mjdev/libaums/usb/UsbCommunicationFactory$UnderlyingUsbCommunication;", "underlyingUsbCommunication$annotations", "getUnderlyingUsbCommunication", "()Lcom/github/mjdev/libaums/usb/UsbCommunicationFactory$UnderlyingUsbCommunication;", "setUnderlyingUsbCommunication", "(Lcom/github/mjdev/libaums/usb/UsbCommunicationFactory$UnderlyingUsbCommunication;)V", "createUsbCommunication", "Lcom/github/mjdev/libaums/usb/UsbCommunication;", "usbManager", "Landroid/hardware/usb/UsbManager;", "usbDevice", "Landroid/hardware/usb/UsbDevice;", "usbInterface", "Landroid/hardware/usb/UsbInterface;", "outEndpoint", "Landroid/hardware/usb/UsbEndpoint;", "inEndpoint", "UnderlyingUsbCommunication", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class UsbCommunicationFactory {
    public static final UsbCommunicationFactory INSTANCE = new UsbCommunicationFactory();
    private static final String TAG;

    @NotNull
    private static UnderlyingUsbCommunication underlyingUsbCommunication;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/github/mjdev/libaums/usb/UsbCommunicationFactory$UnderlyingUsbCommunication;", "", "(Ljava/lang/String;I)V", "USB_REQUEST_ASYNC", "DEVICE_CONNECTION_SYNC", "libaums_release"}, k = 1, mv = {1, 1, 15})
    public enum UnderlyingUsbCommunication {
        USB_REQUEST_ASYNC,
        DEVICE_CONNECTION_SYNC
    }

    static {
        String simpleName = UsbCommunicationFactory.class.getSimpleName();
        Intrinsics.f(simpleName, "UsbCommunicationFactory::class.java.simpleName");
        TAG = simpleName;
        underlyingUsbCommunication = UnderlyingUsbCommunication.DEVICE_CONNECTION_SYNC;
    }

    private UsbCommunicationFactory() {
    }

    @NotNull
    public static final UnderlyingUsbCommunication getUnderlyingUsbCommunication() {
        return underlyingUsbCommunication;
    }

    public static final void setUnderlyingUsbCommunication(@NotNull UnderlyingUsbCommunication underlyingUsbCommunication2) {
        Intrinsics.k(underlyingUsbCommunication2, "<set-?>");
        underlyingUsbCommunication = underlyingUsbCommunication2;
    }

    @JvmStatic
    public static /* synthetic */ void underlyingUsbCommunication$annotations() {
    }

    @NotNull
    public final UsbCommunication createUsbCommunication(@NotNull UsbManager usbManager, @NotNull UsbDevice usbDevice, @NotNull UsbInterface usbInterface, @NotNull UsbEndpoint outEndpoint, @NotNull UsbEndpoint inEndpoint) {
        Intrinsics.k(usbManager, "usbManager");
        Intrinsics.k(usbDevice, "usbDevice");
        Intrinsics.k(usbInterface, "usbInterface");
        Intrinsics.k(outEndpoint, "outEndpoint");
        Intrinsics.k(inEndpoint, "inEndpoint");
        return underlyingUsbCommunication == UnderlyingUsbCommunication.DEVICE_CONNECTION_SYNC ? new JellyBeanMr2Communication(usbManager, usbDevice, usbInterface, outEndpoint, inEndpoint) : new UsbRequestCommunication(usbManager, usbDevice, usbInterface, outEndpoint, inEndpoint);
    }
}
