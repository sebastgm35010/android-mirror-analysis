package com.github.mjdev.libaums.usb;

import android.hardware.usb.UsbEndpoint;
import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0012\n\u0002\b\u0004\bf\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bJ\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000bH&J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0003H&J8\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\tH&J\b\u0010\u001a\u001a\u00020\rH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\u001c"}, d2 = {"Lcom/github/mjdev/libaums/usb/UsbCommunication;", "Ljava/io/Closeable;", "inEndpoint", "Landroid/hardware/usb/UsbEndpoint;", "getInEndpoint", "()Landroid/hardware/usb/UsbEndpoint;", "outEndpoint", "getOutEndpoint", "bulkInTransfer", "", "dest", "Ljava/nio/ByteBuffer;", "bulkOnlyMassStorageReset", "", "bulkOutTransfer", "src", "clearFeatureHalt", "endpoint", "controlTransfer", "requestType", "request", EasyDriveProp.VALUE, "index", "buffer", "", "length", "resetRecovery", "Companion", "libaums_release"}, k = 1, mv = {1, 1, 15})
public interface UsbCommunication extends Closeable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int TRANSFER_TIMEOUT = 5000;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/github/mjdev/libaums/usb/UsbCommunication$Companion;", "", "()V", "TRANSFER_TIMEOUT", "", "libaums_release"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int TRANSFER_TIMEOUT = 5000;

        private Companion() {
        }
    }

    int bulkInTransfer(@NotNull ByteBuffer dest) throws IOException;

    void bulkOnlyMassStorageReset() throws IOException;

    int bulkOutTransfer(@NotNull ByteBuffer src) throws IOException;

    void clearFeatureHalt(@NotNull UsbEndpoint endpoint) throws IOException;

    int controlTransfer(int requestType, int request, int value, int index, @NotNull byte[] buffer, int length) throws IOException;

    @NotNull
    UsbEndpoint getInEndpoint();

    @NotNull
    UsbEndpoint getOutEndpoint();

    void resetRecovery() throws IOException;
}
