package org.apache.ftpserver;

import i6.a;
import i6.b;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.Set;
import org.apache.ftpserver.impl.DefaultDataConnectionConfiguration;
import org.apache.ftpserver.impl.PassivePorts;
import org.apache.ftpserver.ssl.SslConfiguration;

/* JADX INFO: loaded from: classes8.dex */
public class DataConnectionConfigurationFactory {
    private String activeLocalAddress;
    private boolean implicitSsl;
    private String passiveAddress;
    private String passiveExternalAddress;
    private SslConfiguration ssl;
    private a log = b.i(DataConnectionConfigurationFactory.class);
    private int idleTime = 300;
    private boolean activeEnabled = true;
    private int activeLocalPort = 0;
    private boolean activeIpCheck = false;
    private PassivePorts passivePorts = new PassivePorts((Set<Integer>) Collections.emptySet(), true);
    private boolean passiveIpCheck = false;

    private void checkValidAddresses() {
        try {
            InetAddress.getByName(this.passiveAddress);
            InetAddress.getByName(this.passiveExternalAddress);
        } catch (UnknownHostException e7) {
            throw new FtpServerConfigurationException("Unknown host", e7);
        }
    }

    public DataConnectionConfiguration createDataConnectionConfiguration() {
        checkValidAddresses();
        return new DefaultDataConnectionConfiguration(this.idleTime, this.ssl, this.activeEnabled, this.activeIpCheck, this.activeLocalAddress, this.activeLocalPort, this.passiveAddress, this.passivePorts, this.passiveExternalAddress, this.passiveIpCheck, this.implicitSsl);
    }

    public String getActiveLocalAddress() {
        return this.activeLocalAddress;
    }

    public int getActiveLocalPort() {
        return this.activeLocalPort;
    }

    public int getIdleTime() {
        return this.idleTime;
    }

    public String getPassiveAddress() {
        return this.passiveAddress;
    }

    public String getPassiveExternalAddress() {
        return this.passiveExternalAddress;
    }

    public String getPassivePorts() {
        return this.passivePorts.toString();
    }

    public SslConfiguration getSslConfiguration() {
        return this.ssl;
    }

    public boolean isActiveEnabled() {
        return this.activeEnabled;
    }

    public boolean isActiveIpCheck() {
        return this.activeIpCheck;
    }

    public boolean isImplicitSsl() {
        return this.implicitSsl;
    }

    public boolean isPassiveIpCheck() {
        return this.passiveIpCheck;
    }

    public synchronized void releasePassivePort(int i7) {
        this.passivePorts.releasePort(i7);
        notify();
    }

    public synchronized int requestPassivePort() {
        int iReserveNextPort;
        Thread threadCurrentThread = Thread.currentThread();
        int i7 = 2;
        iReserveNextPort = -1;
        while (iReserveNextPort == -1) {
            i7--;
            if (i7 < 0 || threadCurrentThread.isInterrupted()) {
                break;
            }
            iReserveNextPort = this.passivePorts.reserveNextPort();
            if (iReserveNextPort == -1) {
                try {
                    this.log.n("We're waiting for a passive port, might be stuck");
                    wait();
                } catch (InterruptedException unused) {
                }
            }
        }
        return iReserveNextPort;
    }

    public void setActiveEnabled(boolean z6) {
        this.activeEnabled = z6;
    }

    public void setActiveIpCheck(boolean z6) {
        this.activeIpCheck = z6;
    }

    public void setActiveLocalAddress(String str) {
        this.activeLocalAddress = str;
    }

    public void setActiveLocalPort(int i7) {
        this.activeLocalPort = i7;
    }

    public void setIdleTime(int i7) {
        this.idleTime = i7;
    }

    public void setImplicitSsl(boolean z6) {
        this.implicitSsl = z6;
    }

    public void setPassiveAddress(String str) {
        this.passiveAddress = str;
    }

    public void setPassiveExternalAddress(String str) {
        this.passiveExternalAddress = str;
    }

    public void setPassiveIpCheck(boolean z6) {
        this.passiveIpCheck = z6;
    }

    public void setPassivePorts(String str) {
        this.passivePorts = new PassivePorts(str, true);
    }

    public void setSslConfiguration(SslConfiguration sslConfiguration) {
        this.ssl = sslConfiguration;
    }
}
