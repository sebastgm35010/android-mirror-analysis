package com.github.mjdev.libaums.driver;

import com.github.mjdev.libaums.driver.scsi.ScsiBlockDevice;
import com.github.mjdev.libaums.usb.UsbCommunication;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/github/mjdev/libaums/driver/BlockDeviceDriverFactory;", "", "()V", "createBlockDevice", "Lcom/github/mjdev/libaums/driver/BlockDeviceDriver;", "usbCommunication", "Lcom/github/mjdev/libaums/usb/UsbCommunication;", "lun", "", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class BlockDeviceDriverFactory {
    public static final BlockDeviceDriverFactory INSTANCE = new BlockDeviceDriverFactory();

    private BlockDeviceDriverFactory() {
    }

    @NotNull
    public final BlockDeviceDriver createBlockDevice(@NotNull UsbCommunication usbCommunication, byte lun) {
        Intrinsics.k(usbCommunication, "usbCommunication");
        return new ScsiBlockDevice(usbCommunication, lun);
    }
}
