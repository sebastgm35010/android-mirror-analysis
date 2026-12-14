package org.apache.ftpserver.listener.nio;

import java.net.InetAddress;
import java.util.Iterator;
import java.util.List;
import org.apache.ftpserver.DataConnectionConfiguration;
import org.apache.ftpserver.ipfilter.IpFilterType;
import org.apache.ftpserver.ipfilter.RemoteIpFilter;
import org.apache.ftpserver.ipfilter.SessionFilter;
import org.apache.ftpserver.listener.Listener;
import org.apache.ftpserver.ssl.SslConfiguration;
import org.apache.mina.filter.firewall.Subnet;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractListener implements Listener {
    private final List<InetAddress> blockedAddresses;
    private final List<Subnet> blockedSubnets;
    private final DataConnectionConfiguration dataConnectionConfig;
    private final int idleTimeout;
    private final boolean implicitSsl;
    private int port;
    private final String serverAddress;
    private final SessionFilter sessionFilter;
    private final SslConfiguration ssl;

    @Deprecated
    public AbstractListener(String str, int i7, boolean z6, SslConfiguration sslConfiguration, DataConnectionConfiguration dataConnectionConfiguration, int i8, List<InetAddress> list, List<Subnet> list2) {
        this.serverAddress = str;
        this.port = i7;
        this.implicitSsl = z6;
        this.dataConnectionConfig = dataConnectionConfiguration;
        this.ssl = sslConfiguration;
        this.idleTimeout = i8;
        this.sessionFilter = createBlackListFilter(list, list2);
        this.blockedAddresses = list;
        this.blockedSubnets = list2;
    }

    private static SessionFilter createBlackListFilter(List<InetAddress> list, List<Subnet> list2) {
        if (list == null && list2 == null) {
            return null;
        }
        RemoteIpFilter remoteIpFilter = new RemoteIpFilter(IpFilterType.DENY);
        if (list2 != null) {
            remoteIpFilter.addAll(list2);
        }
        if (list != null) {
            Iterator<InetAddress> it = list.iterator();
            while (it.hasNext()) {
                remoteIpFilter.add(new Subnet(it.next(), 32));
            }
        }
        return remoteIpFilter;
    }

    @Override // org.apache.ftpserver.listener.Listener
    public List<InetAddress> getBlockedAddresses() {
        return this.blockedAddresses;
    }

    @Override // org.apache.ftpserver.listener.Listener
    public List<Subnet> getBlockedSubnets() {
        return this.blockedSubnets;
    }

    @Override // org.apache.ftpserver.listener.Listener
    public DataConnectionConfiguration getDataConnectionConfiguration() {
        return this.dataConnectionConfig;
    }

    @Override // org.apache.ftpserver.listener.Listener
    public int getIdleTimeout() {
        return this.idleTimeout;
    }

    @Override // org.apache.ftpserver.listener.Listener
    public int getPort() {
        return this.port;
    }

    @Override // org.apache.ftpserver.listener.Listener
    public String getServerAddress() {
        return this.serverAddress;
    }

    @Override // org.apache.ftpserver.listener.Listener
    public SessionFilter getSessionFilter() {
        return this.sessionFilter;
    }

    @Override // org.apache.ftpserver.listener.Listener
    public SslConfiguration getSslConfiguration() {
        return this.ssl;
    }

    @Override // org.apache.ftpserver.listener.Listener
    public boolean isImplicitSsl() {
        return this.implicitSsl;
    }

    protected void setPort(int i7) {
        this.port = i7;
    }

    public AbstractListener(String str, int i7, boolean z6, SslConfiguration sslConfiguration, DataConnectionConfiguration dataConnectionConfiguration, int i8, SessionFilter sessionFilter) {
        this.serverAddress = str;
        this.port = i7;
        this.implicitSsl = z6;
        this.dataConnectionConfig = dataConnectionConfiguration;
        this.ssl = sslConfiguration;
        this.idleTimeout = i8;
        this.sessionFilter = sessionFilter;
        this.blockedAddresses = null;
        this.blockedSubnets = null;
    }
}
