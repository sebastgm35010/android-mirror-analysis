package org.apache.mina.proxy.handlers.socks;

import java.net.InetSocketAddress;
import org.apache.mina.proxy.handlers.ProxyRequest;

/* JADX INFO: loaded from: classes8.dex */
public class SocksProxyRequest extends ProxyRequest {
    private byte commandCode;
    private String host;
    private String password;
    private int port;
    private byte protocolVersion;
    private String serviceKerberosName;
    private String userName;

    public SocksProxyRequest(byte b7, byte b8, InetSocketAddress inetSocketAddress, String str) {
        super(inetSocketAddress);
        this.protocolVersion = b7;
        this.commandCode = b8;
        this.userName = str;
    }

    public byte getCommandCode() {
        return this.commandCode;
    }

    public final synchronized String getHost() {
        InetSocketAddress endpointAddress;
        try {
            if (this.host == null && (endpointAddress = getEndpointAddress()) != null && !endpointAddress.isUnresolved()) {
                this.host = getEndpointAddress().getHostName();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.host;
    }

    public byte[] getIpAddress() {
        return getEndpointAddress() == null ? SocksProxyConstants.FAKE_IP : getEndpointAddress().getAddress().getAddress();
    }

    public String getPassword() {
        return this.password;
    }

    public byte[] getPort() {
        byte[] bArr = new byte[2];
        int port = getEndpointAddress() == null ? this.port : getEndpointAddress().getPort();
        bArr[1] = (byte) port;
        bArr[0] = (byte) (port >> 8);
        return bArr;
    }

    public byte getProtocolVersion() {
        return this.protocolVersion;
    }

    public String getServiceKerberosName() {
        return this.serviceKerberosName;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setServiceKerberosName(String str) {
        this.serviceKerberosName = str;
    }

    public SocksProxyRequest(byte b7, String str, int i7, String str2) {
        this.protocolVersion = (byte) 4;
        this.commandCode = b7;
        this.userName = str2;
        this.host = str;
        this.port = i7;
    }
}
