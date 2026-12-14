package org.apache.ftpserver.ipfilter;

/* JADX INFO: loaded from: classes8.dex */
public enum IpFilterType {
    ALLOW,
    DENY;

    public static IpFilterType parse(String str) {
        for (IpFilterType ipFilterType : values()) {
            if (ipFilterType.name().equalsIgnoreCase(str)) {
                return ipFilterType;
            }
        }
        throw new IllegalArgumentException("Invalid IpFilterType: " + str);
    }
}
