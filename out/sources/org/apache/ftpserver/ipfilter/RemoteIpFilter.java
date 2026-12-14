package org.apache.ftpserver.ipfilter;

import i6.a;
import i6.b;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.Collection;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArraySet;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.filter.firewall.Subnet;

/* JADX INFO: loaded from: classes8.dex */
public class RemoteIpFilter extends CopyOnWriteArraySet<Subnet> implements SessionFilter {
    private static final long serialVersionUID = 4887092372700628783L;
    a LOGGER;
    private IpFilterType type;

    /* JADX INFO: renamed from: org.apache.ftpserver.ipfilter.RemoteIpFilter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$ftpserver$ipfilter$IpFilterType;

        static {
            int[] iArr = new int[IpFilterType.values().length];
            $SwitchMap$org$apache$ftpserver$ipfilter$IpFilterType = iArr;
            try {
                iArr[IpFilterType.ALLOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$ftpserver$ipfilter$IpFilterType[IpFilterType.DENY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public RemoteIpFilter(IpFilterType ipFilterType) {
        this(ipFilterType, new HashSet(0));
    }

    @Override // org.apache.ftpserver.ipfilter.SessionFilter
    public boolean accept(IoSession ioSession) {
        InetAddress address = ((InetSocketAddress) ioSession.getRemoteAddress()).getAddress();
        int i7 = AnonymousClass1.$SwitchMap$org$apache$ftpserver$ipfilter$IpFilterType[this.type.ordinal()];
        if (i7 == 1) {
            for (Subnet subnet : this) {
                if (subnet.inSubnet(address)) {
                    if (this.LOGGER.q()) {
                        this.LOGGER.t("Allowing connection from {} because it matches with the whitelist subnet {}", address, subnet);
                    }
                    return true;
                }
            }
            if (this.LOGGER.q()) {
                this.LOGGER.t("Denying connection from {} because it does not match any of the whitelist subnets", address);
            }
            return false;
        }
        if (i7 != 2) {
            throw new RuntimeException("Unknown or unimplemented filter type: " + this.type);
        }
        if (isEmpty()) {
            if (this.LOGGER.q()) {
                this.LOGGER.t("Allowing connection from {} because blacklist is empty", address);
            }
            return true;
        }
        for (Subnet subnet2 : this) {
            if (subnet2.inSubnet(address)) {
                if (this.LOGGER.q()) {
                    this.LOGGER.t("Denying connection from {} because it matches with the blacklist subnet {}", address, subnet2);
                }
                return false;
            }
        }
        if (this.LOGGER.q()) {
            this.LOGGER.t("Allowing connection from {} because it does not match any of the blacklist subnets", address);
        }
        return true;
    }

    public boolean add(String str) throws NumberFormatException, UnknownHostException {
        if (str.trim().length() >= 1) {
            String[] strArrSplit = str.split("/");
            return strArrSplit.length == 2 ? add(new Subnet(InetAddress.getByName(strArrSplit[0]), Integer.parseInt(strArrSplit[1]))) : add(new Subnet(InetAddress.getByName(strArrSplit[0]), 32));
        }
        throw new IllegalArgumentException("Invalid IP Address or Subnet: " + str);
    }

    public IpFilterType getType() {
        return this.type;
    }

    public void setType(IpFilterType ipFilterType) {
        this.type = ipFilterType;
    }

    public RemoteIpFilter(IpFilterType ipFilterType, Collection<? extends Subnet> collection) {
        super(collection);
        this.LOGGER = b.i(RemoteIpFilter.class);
        this.type = ipFilterType;
    }

    public RemoteIpFilter(IpFilterType ipFilterType, String str) throws NumberFormatException, UnknownHostException {
        this.LOGGER = b.i(RemoteIpFilter.class);
        this.type = ipFilterType;
        if (str != null) {
            for (String str2 : str.split("[\\s,]+")) {
                if (str2.trim().length() > 0) {
                    add(str2);
                }
            }
        }
        if (this.LOGGER.q()) {
            this.LOGGER.a("Created DefaultIpFilter of type {} with the subnets {}", ipFilterType, this);
        }
    }
}
