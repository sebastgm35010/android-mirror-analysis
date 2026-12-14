package t1;

import android.bluetooth.BluetoothDevice;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import net.easyconn.carman.bluetooth.bean.IDevice;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List f60198a = Arrays.asList(UUID.fromString("00001c00-d102-11e1-9b23-00025b01aab2"), UUID.fromString("0000474d-0000-1000-8000-00805f9b34fb"), UUID.fromString("00001c00-d102-11e1-9b23-000efb0000c3"), UUID.fromString("0000474e-0000-1000-8000-00805f9b34fb"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f60199b = Collections.singletonList(UUID.fromString("0000ffb0-0000-1000-8000-00805f9b34fb"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List f60200c = Collections.singletonList(UUID.fromString("0000fff0-0000-1000-8000-00805f9b34fb"));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List f60201d = Arrays.asList(65028, 64962);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final List f60202e = Arrays.asList(76);

    private static String a(byte b7) {
        String hexString = Integer.toHexString(b7 & 255);
        if (hexString.length() >= 2) {
            return hexString.toUpperCase();
        }
        return "0" + hexString.toUpperCase();
    }

    private static String b(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b7 : bArr) {
            sb.append(a(b7));
        }
        return sb.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:39:0x00bb A[Catch: Exception -> 0x004d, LOOP:2: B:37:0x00b5->B:39:0x00bb, LOOP_END, TryCatch #0 {Exception -> 0x004d, blocks: (B:3:0x0003, B:4:0x0017, B:6:0x001e, B:9:0x0028, B:12:0x0031, B:14:0x0039, B:17:0x0050, B:62:0x014a, B:68:0x015b, B:70:0x0161, B:65:0x0152, B:30:0x008b, B:32:0x0092, B:34:0x00ab, B:36:0x00b1, B:29:0x0087, B:37:0x00b5, B:39:0x00bb, B:40:0x00c9, B:42:0x00cf, B:43:0x00e4, B:45:0x00ea, B:56:0x0124, B:26:0x0072, B:47:0x00f2, B:49:0x00fe, B:51:0x0104, B:54:0x0110), top: B:74:0x0003, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00cf A[Catch: Exception -> 0x004d, LOOP:3: B:40:0x00c9->B:42:0x00cf, LOOP_END, TryCatch #0 {Exception -> 0x004d, blocks: (B:3:0x0003, B:4:0x0017, B:6:0x001e, B:9:0x0028, B:12:0x0031, B:14:0x0039, B:17:0x0050, B:62:0x014a, B:68:0x015b, B:70:0x0161, B:65:0x0152, B:30:0x008b, B:32:0x0092, B:34:0x00ab, B:36:0x00b1, B:29:0x0087, B:37:0x00b5, B:39:0x00bb, B:40:0x00c9, B:42:0x00cf, B:43:0x00e4, B:45:0x00ea, B:56:0x0124, B:26:0x0072, B:47:0x00f2, B:49:0x00fe, B:51:0x0104, B:54:0x0110), top: B:74:0x0003, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0150  */
    /* JADX WARN: Code duplicated, block: B:65:0x0152 A[Catch: Exception -> 0x004d, TryCatch #0 {Exception -> 0x004d, blocks: (B:3:0x0003, B:4:0x0017, B:6:0x001e, B:9:0x0028, B:12:0x0031, B:14:0x0039, B:17:0x0050, B:62:0x014a, B:68:0x015b, B:70:0x0161, B:65:0x0152, B:30:0x008b, B:32:0x0092, B:34:0x00ab, B:36:0x00b1, B:29:0x0087, B:37:0x00b5, B:39:0x00bb, B:40:0x00c9, B:42:0x00cf, B:43:0x00e4, B:45:0x00ea, B:56:0x0124, B:26:0x0072, B:47:0x00f2, B:49:0x00fe, B:51:0x0104, B:54:0x0110), top: B:74:0x0003, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:91:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:? A[SYNTHETIC] */
    public static IDevice c(BluetoothDevice bluetoothDevice, byte[] bArr) {
        byte[] bArr2;
        String name;
        byte b7;
        try {
            String address = bluetoothDevice.getAddress();
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            String strTrim = "";
            UUID uuidFromString = null;
            byte[] bArr3 = null;
            UUID uuid = null;
            while (true) {
                if (byteBufferOrder.remaining() >= 2 && (b7 = byteBufferOrder.get()) > 0) {
                    byte b8 = byteBufferOrder.get();
                    int i7 = b7 - 1;
                    if (i7 > 0) {
                        if (byteBufferOrder.remaining() < i7) {
                            w1.b.a("ScanParser", String.format("scanData format failure mac:%s adv_data:%s", address, b(bArr)));
                        } else {
                            byte[] bArr4 = new byte[i7];
                            byteBufferOrder.get(bArr4);
                            ByteBuffer byteBufferOrder2 = ByteBuffer.wrap(bArr4).order(ByteOrder.LITTLE_ENDIAN);
                            if (b8 == -1) {
                                if (byteBufferOrder2.remaining() >= 2) {
                                    try {
                                        if (f60202e.contains(Integer.valueOf(byteBufferOrder2.getShort() & 65535))) {
                                            while (byteBufferOrder2.remaining() >= 2) {
                                                byte b9 = byteBufferOrder2.get();
                                                byte b10 = byteBufferOrder2.get();
                                                if (b9 == 2 && b10 >= 16) {
                                                    byteBufferOrder2.order(ByteOrder.BIG_ENDIAN);
                                                    uuid = new UUID(byteBufferOrder2.getLong(), byteBufferOrder2.getLong());
                                                }
                                            }
                                        }
                                    } catch (Exception unused) {
                                        w1.b.h("ScanParser", "device: " + bluetoothDevice + " parse manufacturer error");
                                    }
                                    bArr3 = bArr4;
                                } else {
                                    bArr3 = bArr4;
                                }
                                return null;
                            }
                            if (b8 == 20) {
                                while (byteBufferOrder2.remaining() >= 2) {
                                    uuidFromString = UUID.fromString(String.format("%08x-0000-1000-8000-00805f9b34fb", Short.valueOf(byteBufferOrder2.getShort())));
                                }
                            } else if (b8 != 21) {
                                switch (b8) {
                                    case 1:
                                        if (byteBufferOrder2.remaining() > 0) {
                                            byteBufferOrder2.get();
                                        }
                                        break;
                                    case 2:
                                    case 3:
                                        while (byteBufferOrder2.remaining() >= 2) {
                                            uuidFromString = UUID.fromString(String.format("%08x-0000-1000-8000-00805f9b34fb", Short.valueOf(byteBufferOrder2.getShort())));
                                        }
                                        break;
                                    case 4:
                                    case 5:
                                        while (byteBufferOrder2.remaining() >= 4) {
                                            uuidFromString = UUID.fromString(String.format("%08x-0000-1000-8000-00805f9b34fb", Integer.valueOf(byteBufferOrder2.getInt())));
                                        }
                                        break;
                                    case 6:
                                    case 7:
                                        while (byteBufferOrder2.remaining() >= 16) {
                                            uuidFromString = new UUID(byteBufferOrder2.getLong(), byteBufferOrder2.getLong());
                                        }
                                        break;
                                    case 8:
                                    case 9:
                                        try {
                                            strTrim = new String(byteBufferOrder2.array(), StandardCharsets.UTF_8).trim();
                                        } catch (Exception e7) {
                                            w1.b.c("ScanParser", e7);
                                        }
                                        break;
                                    default:
                                        break;
                                }
                            } else {
                                while (byteBufferOrder2.remaining() >= 16) {
                                    uuidFromString = new UUID(byteBufferOrder2.getLong(), byteBufferOrder2.getLong());
                                }
                            }
                            return null;
                            if (uuid != null) {
                                bArr2 = bArr3;
                                if (strTrim.length() > 0) {
                                    name = strTrim;
                                } else {
                                    name = bluetoothDevice.getName();
                                }
                                if (uuid != null && name != null && name.length() > 0) {
                                    return new IDevice(IDevice.b.NONE, bluetoothDevice, name, address, uuid, bArr2);
                                }
                                return null;
                            }
                        }
                    }
                }
                uuid = uuidFromString;
                bArr2 = bArr3;
                if (strTrim.length() > 0) {
                    name = strTrim;
                } else {
                    name = bluetoothDevice.getName();
                }
                if (uuid != null) {
                    return new IDevice(IDevice.b.NONE, bluetoothDevice, name, address, uuid, bArr2);
                }
                return null;
            }
        } catch (Exception e8) {
            w1.b.c("ScanParser", e8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:74:0x017b  */
    public static IDevice d(BluetoothDevice bluetoothDevice, byte[] bArr) {
        boolean z6;
        IDevice iDevice;
        byte b7;
        try {
            String address = bluetoothDevice.getAddress();
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            String strTrim = "";
            byte[] bArr2 = null;
            UUID uuidFromString = null;
            while (true) {
                z6 = false;
                while (true) {
                    if (byteBufferOrder.remaining() >= 2 && (b7 = byteBufferOrder.get()) > 0) {
                        byte b8 = byteBufferOrder.get();
                        int i7 = b7 - 1;
                        if (i7 > 0) {
                            if (byteBufferOrder.remaining() < i7) {
                                w1.b.a("ScanParser", String.format("scanData format failure mac:%s adv_data:%s", address, b(bArr)));
                            } else {
                                byte[] bArr3 = new byte[i7];
                                byteBufferOrder.get(bArr3);
                                ByteBuffer byteBufferOrder2 = ByteBuffer.wrap(bArr3).order(ByteOrder.LITTLE_ENDIAN);
                                if (b8 == -1) {
                                    bArr2 = bArr3;
                                } else if (b8 != 25) {
                                    if (b8 != 20) {
                                        if (b8 != 21) {
                                            switch (b8) {
                                                case 1:
                                                    if (byteBufferOrder2.remaining() > 0) {
                                                        byteBufferOrder2.get();
                                                    }
                                                    break;
                                                case 2:
                                                case 3:
                                                    break;
                                                case 4:
                                                case 5:
                                                    while (byteBufferOrder2.remaining() >= 4) {
                                                        uuidFromString = UUID.fromString(String.format("%08x-0000-1000-8000-00805f9b34fb", Integer.valueOf(byteBufferOrder2.getInt())));
                                                    }
                                                    break;
                                                case 6:
                                                case 7:
                                                    break;
                                                case 8:
                                                case 9:
                                                    try {
                                                        strTrim = new String(byteBufferOrder2.array(), StandardCharsets.UTF_8).trim();
                                                    } catch (Exception e7) {
                                                        w1.b.c("ScanParser", e7);
                                                    }
                                                    break;
                                                default:
                                                    break;
                                            }
                                        }
                                        while (byteBufferOrder2.remaining() >= 16) {
                                            uuidFromString = new UUID(byteBufferOrder2.getLong(), byteBufferOrder2.getLong());
                                        }
                                    }
                                    while (byteBufferOrder2.remaining() >= 2) {
                                        uuidFromString = UUID.fromString(String.format("%08x-0000-1000-8000-00805f9b34fb", Short.valueOf(byteBufferOrder2.getShort())));
                                    }
                                } else if (byteBufferOrder2.remaining() < 2) {
                                    continue;
                                } else if (byteBufferOrder2.getShort() != 512) {
                                    z6 = true;
                                }
                            }
                            w1.b.c("ScanParser", e);
                            return null;
                        }
                    }
                }
            }
            String name = strTrim.length() > 0 ? strTrim : bluetoothDevice.getName();
            if (name == null || name.length() <= 0) {
                iDevice = null;
            } else {
                if (name.startsWith("JDY-")) {
                    iDevice = new IDevice(IDevice.b.WRC1S, bluetoothDevice, strTrim, address, uuidFromString, bArr2);
                } else if (uuidFromString != null) {
                    if (!f60198a.contains(uuidFromString)) {
                        iDevice = null;
                    } else if ("YLFKmini".equals(strTrim)) {
                        iDevice = new IDevice(IDevice.b.MINI, bluetoothDevice, strTrim, address, uuidFromString, bArr2);
                    } else {
                        iDevice = "Ylfk".equals(strTrim) ? new IDevice(IDevice.b.WRC1S, bluetoothDevice, strTrim, address, uuidFromString, bArr2) : new IDevice(IDevice.b.WRC1S, bluetoothDevice, strTrim, address, uuidFromString, bArr2);
                    }
                } else if (strTrim.equals("TrlinkTag")) {
                    iDevice = new IDevice(IDevice.b.WRC1S, bluetoothDevice, strTrim, address, uuidFromString, bArr2);
                } else {
                    iDevice = null;
                }
                if (iDevice != null) {
                    iDevice.f53960o0 = z6;
                }
            }
            if (iDevice == null) {
                w1.b.g("ScanParser", String.format("find address:%s name:%s uuid:%s", address, strTrim, uuidFromString));
            }
            return iDevice;
        } catch (Exception e8) {
            w1.b.c("ScanParser", e8);
            return null;
        }
    }
}
