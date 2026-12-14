package com.github.mjdev.libaums;

import android.content.Context;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import android.util.Log;
import com.github.mjdev.libaums.driver.BlockDeviceDriver;
import com.github.mjdev.libaums.driver.BlockDeviceDriverFactory;
import com.github.mjdev.libaums.driver.scsi.UnitNotReady;
import com.github.mjdev.libaums.partition.Partition;
import com.github.mjdev.libaums.partition.PartitionTable;
import com.github.mjdev.libaums.partition.PartitionTableEntry;
import com.github.mjdev.libaums.partition.PartitionTableFactory;
import com.github.mjdev.libaums.usb.UsbCommunication;
import com.github.mjdev.libaums.usb.UsbCommunicationFactory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \"2\u00020\u0001:\u0001\"B/\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bJ\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u001aJ\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020\u001aH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/github/mjdev/libaums/UsbMassStorageDevice;", "", "usbManager", "Landroid/hardware/usb/UsbManager;", "usbDevice", "Landroid/hardware/usb/UsbDevice;", "usbInterface", "Landroid/hardware/usb/UsbInterface;", "inEndpoint", "Landroid/hardware/usb/UsbEndpoint;", "outEndpoint", "(Landroid/hardware/usb/UsbManager;Landroid/hardware/usb/UsbDevice;Landroid/hardware/usb/UsbInterface;Landroid/hardware/usb/UsbEndpoint;Landroid/hardware/usb/UsbEndpoint;)V", "inited", "", "partitions", "", "Lcom/github/mjdev/libaums/partition/Partition;", "getPartitions", "()Ljava/util/List;", "setPartitions", "(Ljava/util/List;)V", "usbCommunication", "Lcom/github/mjdev/libaums/usb/UsbCommunication;", "getUsbDevice", "()Landroid/hardware/usb/UsbDevice;", "close", "", "init", "initPartitions", "partitionTable", "Lcom/github/mjdev/libaums/partition/PartitionTable;", "blockDevice", "Lcom/github/mjdev/libaums/driver/BlockDeviceDriver;", "setupDevice", "Companion", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class UsbMassStorageDevice {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int INTERFACE_PROTOCOL = 80;
    private static final int INTERFACE_SUBCLASS = 6;
    private static final String TAG;
    private final UsbEndpoint inEndpoint;
    private boolean inited;
    private final UsbEndpoint outEndpoint;

    @NotNull
    public List<Partition> partitions;
    private UsbCommunication usbCommunication;

    @NotNull
    private final UsbDevice usbDevice;
    private final UsbInterface usbInterface;
    private final UsbManager usbManager;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\rJ\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\u000e*\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/github/mjdev/libaums/UsbMassStorageDevice$Companion;", "", "()V", "INTERFACE_PROTOCOL", "", "INTERFACE_SUBCLASS", "TAG", "", "getMassStorageDevices", "", "Lcom/github/mjdev/libaums/UsbMassStorageDevice;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)[Lcom/github/mjdev/libaums/UsbMassStorageDevice;", "", "Landroid/hardware/usb/UsbDevice;", "libaums_release"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final List<UsbMassStorageDevice> getMassStorageDevices(@NotNull UsbDevice getMassStorageDevices, @NotNull Context context) {
            Intrinsics.k(getMassStorageDevices, "$this$getMassStorageDevices");
            Intrinsics.k(context, "context");
            Object systemService = context.getSystemService("usb");
            if (systemService == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.hardware.usb.UsbManager");
            }
            UsbManager usbManager = (UsbManager) systemService;
            IntRange intRangeT = d.t(0, getMassStorageDevices.getInterfaceCount());
            ArrayList arrayList = new ArrayList(g.v(intRangeT, 10));
            Iterator<Integer> it = intRangeT.iterator();
            while (it.hasNext()) {
                arrayList.add(getMassStorageDevices.getInterface(((IntIterator) it).nextInt()));
            }
            ArrayList<UsbInterface> arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                UsbInterface it2 = (UsbInterface) obj;
                Intrinsics.f(it2, "it");
                if (it2.getInterfaceClass() == 8 && it2.getInterfaceSubclass() == 6 && it2.getInterfaceProtocol() == 80) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(g.v(arrayList2, 10));
            for (UsbInterface usbInterface : arrayList2) {
                Log.i(UsbMassStorageDevice.TAG, "Found usb interface: " + usbInterface);
                Intrinsics.f(usbInterface, "usbInterface");
                int endpointCount = usbInterface.getEndpointCount();
                if (endpointCount != 2) {
                    Log.w(UsbMassStorageDevice.TAG, "Interface endpoint count != 2");
                }
                UsbMassStorageDevice usbMassStorageDevice = null;
                UsbEndpoint usbEndpoint = null;
                UsbEndpoint usbEndpoint2 = null;
                for (int i7 = 0; i7 < endpointCount; i7++) {
                    UsbEndpoint endpoint = usbInterface.getEndpoint(i7);
                    Log.i(UsbMassStorageDevice.TAG, "Found usb endpoint: " + endpoint);
                    Intrinsics.f(endpoint, "endpoint");
                    if (endpoint.getType() == 2) {
                        if (endpoint.getDirection() == 0) {
                            usbEndpoint2 = endpoint;
                        } else {
                            usbEndpoint = endpoint;
                        }
                    }
                }
                if (usbEndpoint2 == null || usbEndpoint == null) {
                    String str = UsbMassStorageDevice.TAG;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Not all needed endpoints found. In: ");
                    sb.append(usbEndpoint2 != null);
                    sb.append(", Out: ");
                    sb.append(usbEndpoint2 != null);
                    Log.e(str, sb.toString());
                } else {
                    usbMassStorageDevice = new UsbMassStorageDevice(usbManager, getMassStorageDevices, usbInterface, usbEndpoint, usbEndpoint2, null);
                }
                arrayList3.add(usbMassStorageDevice);
            }
            return CollectionsKt___CollectionsKt.d0(arrayList3);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final UsbMassStorageDevice[] getMassStorageDevices(@NotNull Context context) {
            Intrinsics.k(context, "context");
            Object systemService = context.getSystemService("usb");
            if (systemService != null) {
                HashMap<String, UsbDevice> deviceList = ((UsbManager) systemService).getDeviceList();
                Intrinsics.f(deviceList, "usbManager.deviceList");
                ArrayList arrayList = new ArrayList(deviceList.size());
                for (Map.Entry<String, UsbDevice> entry : deviceList.entrySet()) {
                    UsbDevice device = entry.getValue();
                    Log.i(UsbMassStorageDevice.TAG, "found usb device: " + entry);
                    Companion companion = UsbMassStorageDevice.INSTANCE;
                    Intrinsics.f(device, "device");
                    arrayList.add(companion.getMassStorageDevices(device, context));
                }
                List listX = g.x(arrayList);
                if (listX != null) {
                    Object[] array = listX.toArray(new UsbMassStorageDevice[0]);
                    if (array != null) {
                        return (UsbMassStorageDevice[]) array;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                throw new TypeCastException("null cannot be cast to non-null type java.util.Collection<T>");
            }
            throw new TypeCastException("null cannot be cast to non-null type android.hardware.usb.UsbManager");
        }
    }

    static {
        String simpleName = UsbMassStorageDevice.class.getSimpleName();
        Intrinsics.f(simpleName, "UsbMassStorageDevice::class.java.simpleName");
        TAG = simpleName;
    }

    public /* synthetic */ UsbMassStorageDevice(UsbManager usbManager, UsbDevice usbDevice, UsbInterface usbInterface, UsbEndpoint usbEndpoint, UsbEndpoint usbEndpoint2, DefaultConstructorMarker defaultConstructorMarker) {
        this(usbManager, usbDevice, usbInterface, usbEndpoint, usbEndpoint2);
    }

    @JvmStatic
    @NotNull
    public static final List<UsbMassStorageDevice> getMassStorageDevices(@NotNull UsbDevice usbDevice, @NotNull Context context) {
        return INSTANCE.getMassStorageDevices(usbDevice, context);
    }

    private final List<Partition> initPartitions(PartitionTable partitionTable, BlockDeviceDriver blockDevice) throws IOException {
        List<PartitionTableEntry> partitionTableEntries = partitionTable.getPartitionTableEntries();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = partitionTableEntries.iterator();
        while (it.hasNext()) {
            Partition partitionCreatePartition = Partition.INSTANCE.createPartition((PartitionTableEntry) it.next(), blockDevice);
            if (partitionCreatePartition != null) {
                arrayList.add(partitionCreatePartition);
            }
        }
        return arrayList;
    }

    private final void setupDevice() throws IOException {
        List<Partition> listInitPartitions;
        UsbCommunication usbCommunicationCreateUsbCommunication = UsbCommunicationFactory.INSTANCE.createUsbCommunication(this.usbManager, this.usbDevice, this.usbInterface, this.outEndpoint, this.inEndpoint);
        this.usbCommunication = usbCommunicationCreateUsbCommunication;
        byte[] bArr = new byte[1];
        if (usbCommunicationCreateUsbCommunication == null) {
            Intrinsics.B("usbCommunication");
        }
        usbCommunicationCreateUsbCommunication.controlTransfer(161, 254, 0, this.usbInterface.getId(), bArr, 1);
        Log.i(TAG, "MAX LUN " + ((int) bArr[0]));
        IntRange intRange = new IntRange(0, bArr[0]);
        ArrayList<BlockDeviceDriver> arrayList = new ArrayList(g.v(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            BlockDeviceDriverFactory blockDeviceDriverFactory = BlockDeviceDriverFactory.INSTANCE;
            UsbCommunication usbCommunication = this.usbCommunication;
            if (usbCommunication == null) {
                Intrinsics.B("usbCommunication");
            }
            arrayList.add(blockDeviceDriverFactory.createBlockDevice(usbCommunication, (byte) iNextInt));
        }
        ArrayList arrayList2 = new ArrayList();
        for (BlockDeviceDriver blockDeviceDriver : arrayList) {
            try {
                blockDeviceDriver.init();
                listInitPartitions = initPartitions(PartitionTableFactory.INSTANCE.createPartitionTable(blockDeviceDriver), blockDeviceDriver);
            } catch (UnitNotReady e7) {
                if (bArr[0] == ((byte) 0)) {
                    throw e7;
                }
                listInitPartitions = null;
            }
            if (listInitPartitions != null) {
                arrayList2.add(listInitPartitions);
            }
        }
        this.partitions = g.x(arrayList2);
    }

    public final void close() throws IOException {
        UsbCommunication usbCommunication = this.usbCommunication;
        if (usbCommunication == null) {
            Intrinsics.B("usbCommunication");
        }
        usbCommunication.close();
        this.inited = false;
    }

    @NotNull
    public final List<Partition> getPartitions() {
        List<Partition> list = this.partitions;
        if (list == null) {
            Intrinsics.B("partitions");
        }
        return list;
    }

    @NotNull
    public final UsbDevice getUsbDevice() {
        return this.usbDevice;
    }

    public final void init() throws IOException {
        if (this.usbManager.hasPermission(this.usbDevice)) {
            setupDevice();
            this.inited = true;
        } else {
            throw new IllegalStateException("Missing permission to access usb device: " + this.usbDevice);
        }
    }

    public final void setPartitions(@NotNull List<Partition> list) {
        Intrinsics.k(list, "<set-?>");
        this.partitions = list;
    }

    private UsbMassStorageDevice(UsbManager usbManager, UsbDevice usbDevice, UsbInterface usbInterface, UsbEndpoint usbEndpoint, UsbEndpoint usbEndpoint2) {
        this.usbManager = usbManager;
        this.usbDevice = usbDevice;
        this.usbInterface = usbInterface;
        this.inEndpoint = usbEndpoint;
        this.outEndpoint = usbEndpoint2;
    }

    @JvmStatic
    @NotNull
    public static final UsbMassStorageDevice[] getMassStorageDevices(@NotNull Context context) {
        return INSTANCE.getMassStorageDevices(context);
    }
}
