package org.apache.ftpserver.util;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes8.dex */
public class SocketAddressEncoder {
    private static int convertAndValidateNumber(String str) {
        int i7 = Integer.parseInt(str);
        if (i7 < 0) {
            throw new IllegalArgumentException("Token can not be less than 0");
        }
        if (i7 <= 255) {
            return i7;
        }
        throw new IllegalArgumentException("Token can not be larger than 255");
    }

    public static InetSocketAddress decode(String str) throws UnknownHostException {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
        if (stringTokenizer.countTokens() != 6) {
            throw new IllegalInetAddressException("Illegal amount of tokens");
        }
        StringBuilder sb = new StringBuilder();
        try {
            sb.append(convertAndValidateNumber(stringTokenizer.nextToken()));
            sb.append('.');
            sb.append(convertAndValidateNumber(stringTokenizer.nextToken()));
            sb.append('.');
            sb.append(convertAndValidateNumber(stringTokenizer.nextToken()));
            sb.append('.');
            sb.append(convertAndValidateNumber(stringTokenizer.nextToken()));
            try {
                return new InetSocketAddress(InetAddress.getByName(sb.toString()), convertAndValidateNumber(stringTokenizer.nextToken()) | (convertAndValidateNumber(stringTokenizer.nextToken()) << 8));
            } catch (IllegalArgumentException unused) {
                throw new IllegalPortException("Invalid data port: " + str);
            }
        } catch (IllegalArgumentException e7) {
            throw new IllegalInetAddressException(e7.getMessage());
        }
    }

    public static String encode(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        int port = inetSocketAddress.getPort();
        return address.getHostAddress().replace('.', ',') + ',' + (port >> 8) + ',' + (port & 255);
    }
}
