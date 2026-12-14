package t3;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public abstract class i {
    private static boolean a(String str, String str2, boolean z6) {
        if (str == null) {
            return false;
        }
        return z6 ? str.toUpperCase(Locale.getDefault()).contains(str2.toUpperCase(Locale.getDefault())) : str.contains(str2);
    }

    public static List b() {
        ArrayList<NetworkInterface> arrayList;
        ArrayList arrayList2 = new ArrayList();
        try {
            arrayList = Collections.list(NetworkInterface.getNetworkInterfaces());
        } catch (SocketException e7) {
            e7.printStackTrace();
            arrayList = new ArrayList();
        }
        for (NetworkInterface networkInterface : arrayList) {
            String displayName = networkInterface.getDisplayName();
            for (InterfaceAddress interfaceAddress : networkInterface.getInterfaceAddresses()) {
                InetAddress address = interfaceAddress.getAddress();
                if (address.isLoopbackAddress() || address.isAnyLocalAddress() || !(address instanceof Inet4Address)) {
                    h.d("network name: " + displayName + " address: " + address);
                } else if (!c(displayName, "oem", true) && !c(displayName, "nm_", true) && !c(displayName, "tun", true) && !c(displayName, "qcom_", true) && !c(displayName, "dummy", true) && !c(displayName, "lo", true) && !c(displayName, "ifb", true) && !c(displayName, "sit", true) && !c(displayName, "usb", true) && !c(displayName, "tunl", true) && !c(displayName, "bond", true) && !c(displayName, "ccmni", true) && !a(displayName, "rmnet", true)) {
                    h.a("network name: " + displayName + " address: " + address + " --- valid");
                    q3.i.a aVar = new q3.i.a();
                    aVar.c(address.getHostAddress());
                    int networkPrefixLength = (-1) << (32 - interfaceAddress.getNetworkPrefixLength());
                    aVar.d((((byte) (((-16777216) & networkPrefixLength) >> 24)) & 255) + FileUtils.FILE_EXTENSION_SEPARATOR + (((byte) ((16711680 & networkPrefixLength) >> 16)) & 255) + FileUtils.FILE_EXTENSION_SEPARATOR + (((byte) ((65280 & networkPrefixLength) >> 8)) & 255) + FileUtils.FILE_EXTENSION_SEPARATOR + (((byte) (networkPrefixLength & 255)) & 255));
                    arrayList2.add(aVar);
                }
            }
        }
        return arrayList2;
    }

    private static boolean c(String str, String str2, boolean z6) {
        if (str == null) {
            return false;
        }
        return z6 ? str.toUpperCase(Locale.getDefault()).startsWith(str2.toUpperCase(Locale.getDefault())) : str.startsWith(str2);
    }
}
