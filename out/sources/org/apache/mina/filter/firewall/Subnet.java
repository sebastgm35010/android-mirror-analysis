package org.apache.mina.filter.firewall;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;

/* JADX INFO: loaded from: classes8.dex */
public class Subnet {
    private static final int BYTE_MASK = 255;
    private static final int IP_MASK_V4 = Integer.MIN_VALUE;
    private static final long IP_MASK_V6 = Long.MIN_VALUE;
    private InetAddress subnet;
    private int subnetInt;
    private long subnetLong;
    private long subnetMask;
    private int suffix;

    public Subnet(InetAddress inetAddress, int i7) {
        if (inetAddress == null) {
            throw new IllegalArgumentException("Subnet address can not be null");
        }
        boolean z6 = inetAddress instanceof Inet4Address;
        if (!z6 && !(inetAddress instanceof Inet6Address)) {
            throw new IllegalArgumentException("Only IPv4 and IPV6 supported");
        }
        if (z6) {
            if (i7 < 0 || i7 > 32) {
                throw new IllegalArgumentException("Mask has to be an integer between 0 and 32 for an IPV4 address");
            }
            this.subnet = inetAddress;
            this.subnetInt = toInt(inetAddress);
            this.suffix = i7;
            this.subnetMask = Integer.MIN_VALUE >> (i7 - 1);
            return;
        }
        if (i7 < 0 || i7 > 128) {
            throw new IllegalArgumentException("Mask has to be an integer between 0 and 128 for an IPV6 address");
        }
        this.subnet = inetAddress;
        this.subnetLong = toLong(inetAddress);
        this.suffix = i7;
        this.subnetMask = (-9223372036854775808) >> (i7 - 1);
    }

    private int toInt(InetAddress inetAddress) {
        int i7 = 0;
        for (byte b7 : inetAddress.getAddress()) {
            i7 = (i7 << 8) | (b7 & 255);
        }
        return i7;
    }

    private long toLong(InetAddress inetAddress) {
        long j7 = 0;
        for (byte b7 : inetAddress.getAddress()) {
            j7 = (j7 << 8) | ((long) (b7 & 255));
        }
        return j7;
    }

    private long toSubnet(InetAddress inetAddress) {
        return inetAddress instanceof Inet4Address ? toInt(inetAddress) & ((int) this.subnetMask) : toLong(inetAddress) & this.subnetMask;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Subnet)) {
            return false;
        }
        Subnet subnet = (Subnet) obj;
        return subnet.subnetInt == this.subnetInt && subnet.suffix == this.suffix;
    }

    public boolean inSubnet(InetAddress inetAddress) {
        if (inetAddress.isAnyLocalAddress()) {
            return true;
        }
        if (inetAddress instanceof Inet4Address) {
            return ((int) toSubnet(inetAddress)) == this.subnetInt;
        }
        return toSubnet(inetAddress) == this.subnetLong;
    }

    public String toString() {
        return this.subnet.getHostAddress() + "/" + this.suffix;
    }
}
