package javax.jmdns.impl;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.maps.android.BuildConfig;
import com.umeng.analytics.pro.bc;
import i6.a;
import i6.b;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import javax.jmdns.ServiceEvent;
import javax.jmdns.ServiceInfo;
import javax.jmdns.impl.constants.DNSConstants;
import javax.jmdns.impl.constants.DNSRecordClass;
import javax.jmdns.impl.constants.DNSRecordType;
import javax.jmdns.impl.util.ByteWrangler;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DNSRecord extends DNSEntry {
    private static a logger = b.i(DNSRecord.class);
    private long _created;
    private int _isStaleAndShouldBeRefreshedPercentage;
    private final int _randomStaleRefreshOffset;
    private InetAddress _source;
    private int _ttl;

    public static class HostInformation extends DNSRecord {
        String _cpu;
        String _os;

        public HostInformation(String str, DNSRecordClass dNSRecordClass, boolean z6, int i7, String str2, String str3) {
            super(str, DNSRecordType.TYPE_HINFO, dNSRecordClass, z6, i7);
            this._cpu = str2;
            this._os = str3;
        }

        @Override // javax.jmdns.impl.DNSRecord
        DNSOutgoing addAnswer(JmDNSImpl jmDNSImpl, DNSIncoming dNSIncoming, InetAddress inetAddress, int i7, DNSOutgoing dNSOutgoing) throws IOException {
            return dNSOutgoing;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public ServiceEvent getServiceEvent(JmDNSImpl jmDNSImpl) {
            ServiceInfo serviceInfo = getServiceInfo(false);
            ((ServiceInfoImpl) serviceInfo).setDns(jmDNSImpl);
            return new ServiceEventImpl(jmDNSImpl, serviceInfo.getType(), serviceInfo.getName(), serviceInfo);
        }

        @Override // javax.jmdns.impl.DNSRecord
        public ServiceInfo getServiceInfo(boolean z6) {
            HashMap map = new HashMap(2);
            map.put(bc.f46042w, this._cpu);
            map.put("os", this._os);
            return new ServiceInfoImpl(getQualifiedNameMap(), 0, 0, 0, z6, map);
        }

        @Override // javax.jmdns.impl.DNSRecord
        boolean handleQuery(JmDNSImpl jmDNSImpl, long j7) {
            return false;
        }

        @Override // javax.jmdns.impl.DNSRecord
        boolean handleResponse(JmDNSImpl jmDNSImpl) {
            return false;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean isSingleValued() {
            return true;
        }

        @Override // javax.jmdns.impl.DNSRecord
        boolean sameValue(DNSRecord dNSRecord) {
            if (!(dNSRecord instanceof HostInformation)) {
                return false;
            }
            HostInformation hostInformation = (HostInformation) dNSRecord;
            String str = this._cpu;
            if (str != null || hostInformation._cpu == null) {
                return (this._os != null || hostInformation._os == null) && str.equals(hostInformation._cpu) && this._os.equals(hostInformation._os);
            }
            return false;
        }

        @Override // javax.jmdns.impl.DNSRecord, javax.jmdns.impl.DNSEntry
        protected void toString(StringBuilder sb) {
            super.toString(sb);
            sb.append(" cpu: '");
            sb.append(this._cpu);
            sb.append("' os: '");
            sb.append(this._os);
            sb.append('\'');
        }

        @Override // javax.jmdns.impl.DNSRecord
        void write(DNSOutgoing.MessageOutputStream messageOutputStream) {
            String str = this._cpu + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this._os;
            messageOutputStream.writeUTF(str, 0, str.length());
        }
    }

    public static class IPv4Address extends Address {
        IPv4Address(String str, DNSRecordClass dNSRecordClass, boolean z6, int i7, InetAddress inetAddress) {
            super(str, DNSRecordType.TYPE_A, dNSRecordClass, z6, i7, inetAddress);
        }

        @Override // javax.jmdns.impl.DNSRecord.Address, javax.jmdns.impl.DNSRecord
        public ServiceInfo getServiceInfo(boolean z6) {
            ServiceInfoImpl serviceInfoImpl = (ServiceInfoImpl) super.getServiceInfo(z6);
            serviceInfoImpl.addAddress((Inet4Address) this._addr);
            return serviceInfoImpl;
        }

        @Override // javax.jmdns.impl.DNSRecord
        void write(DNSOutgoing.MessageOutputStream messageOutputStream) {
            InetAddress inetAddress = this._addr;
            if (inetAddress != null) {
                byte[] address = inetAddress.getAddress();
                if (!(this._addr instanceof Inet4Address)) {
                    byte[] bArr = new byte[4];
                    System.arraycopy(address, 12, bArr, 0, 4);
                    address = bArr;
                }
                messageOutputStream.writeBytes(address, 0, address.length);
            }
        }

        IPv4Address(String str, DNSRecordClass dNSRecordClass, boolean z6, int i7, byte[] bArr) {
            super(str, DNSRecordType.TYPE_A, dNSRecordClass, z6, i7, bArr);
        }
    }

    public static class IPv6Address extends Address {
        IPv6Address(String str, DNSRecordClass dNSRecordClass, boolean z6, int i7, InetAddress inetAddress) {
            super(str, DNSRecordType.TYPE_AAAA, dNSRecordClass, z6, i7, inetAddress);
        }

        @Override // javax.jmdns.impl.DNSRecord.Address, javax.jmdns.impl.DNSRecord
        public ServiceInfo getServiceInfo(boolean z6) {
            ServiceInfoImpl serviceInfoImpl = (ServiceInfoImpl) super.getServiceInfo(z6);
            serviceInfoImpl.addAddress((Inet6Address) this._addr);
            return serviceInfoImpl;
        }

        @Override // javax.jmdns.impl.DNSRecord
        void write(DNSOutgoing.MessageOutputStream messageOutputStream) {
            InetAddress inetAddress = this._addr;
            if (inetAddress != null) {
                byte[] address = inetAddress.getAddress();
                if (this._addr instanceof Inet4Address) {
                    byte[] bArr = new byte[16];
                    for (int i7 = 0; i7 < 16; i7++) {
                        if (i7 < 11) {
                            bArr[i7] = address[i7 - 12];
                        } else {
                            bArr[i7] = 0;
                        }
                    }
                    address = bArr;
                }
                messageOutputStream.writeBytes(address, 0, address.length);
            }
        }

        IPv6Address(String str, DNSRecordClass dNSRecordClass, boolean z6, int i7, byte[] bArr) {
            super(str, DNSRecordType.TYPE_AAAA, dNSRecordClass, z6, i7, bArr);
        }
    }

    public static class Pointer extends DNSRecord {
        private final String _alias;

        public Pointer(String str, DNSRecordClass dNSRecordClass, boolean z6, int i7, String str2) {
            super(str, DNSRecordType.TYPE_PTR, dNSRecordClass, z6, i7);
            this._alias = str2;
        }

        @Override // javax.jmdns.impl.DNSRecord
        DNSOutgoing addAnswer(JmDNSImpl jmDNSImpl, DNSIncoming dNSIncoming, InetAddress inetAddress, int i7, DNSOutgoing dNSOutgoing) throws IOException {
            return dNSOutgoing;
        }

        String getAlias() {
            return this._alias;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public ServiceEvent getServiceEvent(JmDNSImpl jmDNSImpl) {
            ServiceInfo serviceInfo = getServiceInfo(false);
            ((ServiceInfoImpl) serviceInfo).setDns(jmDNSImpl);
            String type = serviceInfo.getType();
            return new ServiceEventImpl(jmDNSImpl, type, JmDNSImpl.toUnqualifiedName(type, getAlias()), serviceInfo);
        }

        @Override // javax.jmdns.impl.DNSRecord
        public ServiceInfo getServiceInfo(boolean z6) {
            if (isServicesDiscoveryMetaQuery()) {
                return new ServiceInfoImpl(ServiceTypeDecoder.decodeQualifiedNameMapForType(getAlias()), 0, 0, 0, z6, (byte[]) null);
            }
            if (isReverseLookup()) {
                return new ServiceInfoImpl(getQualifiedNameMap(), 0, 0, 0, z6, (byte[]) null);
            }
            if (isDomainDiscoveryQuery()) {
                return new ServiceInfoImpl(getQualifiedNameMap(), 0, 0, 0, z6, (byte[]) null);
            }
            Map<ServiceInfo.Fields, String> mapDecodeQualifiedNameMapForType = ServiceTypeDecoder.decodeQualifiedNameMapForType(getAlias());
            ServiceInfo.Fields fields = ServiceInfo.Fields.Subtype;
            mapDecodeQualifiedNameMapForType.put(fields, getQualifiedNameMap().get(fields));
            return new ServiceInfoImpl(mapDecodeQualifiedNameMapForType, 0, 0, 0, z6, getAlias());
        }

        @Override // javax.jmdns.impl.DNSRecord
        boolean handleQuery(JmDNSImpl jmDNSImpl, long j7) {
            return false;
        }

        @Override // javax.jmdns.impl.DNSRecord
        boolean handleResponse(JmDNSImpl jmDNSImpl) {
            return false;
        }

        @Override // javax.jmdns.impl.DNSEntry
        public boolean isSameEntry(DNSEntry dNSEntry) {
            return super.isSameEntry(dNSEntry) && (dNSEntry instanceof Pointer) && sameValue((Pointer) dNSEntry);
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean isSingleValued() {
            return false;
        }

        @Override // javax.jmdns.impl.DNSRecord
        boolean sameValue(DNSRecord dNSRecord) {
            if (!(dNSRecord instanceof Pointer)) {
                return false;
            }
            Pointer pointer = (Pointer) dNSRecord;
            String str = this._alias;
            if (str != null || pointer._alias == null) {
                return str.equals(pointer._alias);
            }
            return false;
        }

        @Override // javax.jmdns.impl.DNSRecord, javax.jmdns.impl.DNSEntry
        protected void toString(StringBuilder sb) {
            super.toString(sb);
            sb.append(" alias: '");
            String str = this._alias;
            sb.append(str != null ? str.toString() : BuildConfig.TRAVIS);
            sb.append('\'');
        }

        @Override // javax.jmdns.impl.DNSRecord
        void write(DNSOutgoing.MessageOutputStream messageOutputStream) {
            messageOutputStream.writeName(this._alias);
        }
    }

    public static class Service extends DNSRecord {
        private final int _port;
        private final int _priority;
        private final String _server;
        private final int _weight;

        public Service(String str, DNSRecordClass dNSRecordClass, boolean z6, int i7, int i8, int i9, int i10, String str2) {
            super(str, DNSRecordType.TYPE_SRV, dNSRecordClass, z6, i7);
            this._priority = i8;
            this._weight = i9;
            this._port = i10;
            this._server = str2;
        }

        @Override // javax.jmdns.impl.DNSRecord
        DNSOutgoing addAnswer(JmDNSImpl jmDNSImpl, DNSIncoming dNSIncoming, InetAddress inetAddress, int i7, DNSOutgoing dNSOutgoing) throws IOException {
            ServiceInfoImpl serviceInfoImpl = (ServiceInfoImpl) jmDNSImpl.getServices().get(getKey());
            if (serviceInfoImpl != null) {
                if ((this._port == serviceInfoImpl.getPort()) != this._server.equals(jmDNSImpl.getLocalHost().getName())) {
                    return jmDNSImpl.addAnswer(dNSIncoming, inetAddress, i7, dNSOutgoing, new Service(serviceInfoImpl.getQualifiedName(), DNSRecordClass.CLASS_IN, true, DNSConstants.DNS_TTL, serviceInfoImpl.getPriority(), serviceInfoImpl.getWeight(), serviceInfoImpl.getPort(), jmDNSImpl.getLocalHost().getName()));
                }
            }
            return dNSOutgoing;
        }

        public int getPort() {
            return this._port;
        }

        public int getPriority() {
            return this._priority;
        }

        String getServer() {
            return this._server;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public ServiceEvent getServiceEvent(JmDNSImpl jmDNSImpl) {
            ServiceInfo serviceInfo = getServiceInfo(false);
            ((ServiceInfoImpl) serviceInfo).setDns(jmDNSImpl);
            return new ServiceEventImpl(jmDNSImpl, serviceInfo.getType(), serviceInfo.getName(), serviceInfo);
        }

        @Override // javax.jmdns.impl.DNSRecord
        public ServiceInfo getServiceInfo(boolean z6) {
            return new ServiceInfoImpl(getQualifiedNameMap(), this._port, this._weight, this._priority, z6, this._server);
        }

        public int getWeight() {
            return this._weight;
        }

        @Override // javax.jmdns.impl.DNSRecord
        boolean handleQuery(JmDNSImpl jmDNSImpl, long j7) {
            ServiceInfoImpl serviceInfoImpl = (ServiceInfoImpl) jmDNSImpl.getServices().get(getKey());
            if (serviceInfoImpl != null && ((serviceInfoImpl.isAnnouncing() || serviceInfoImpl.isAnnounced()) && (this._port != serviceInfoImpl.getPort() || !this._server.equalsIgnoreCase(jmDNSImpl.getLocalHost().getName())))) {
                DNSRecord.logger.l("handleQuery() Conflicting probe detected from: {}", getRecordSource());
                Service service = new Service(serviceInfoImpl.getQualifiedName(), DNSRecordClass.CLASS_IN, true, DNSConstants.DNS_TTL, serviceInfoImpl.getPriority(), serviceInfoImpl.getWeight(), serviceInfoImpl.getPort(), jmDNSImpl.getLocalHost().getName());
                try {
                    if (jmDNSImpl.getInetAddress().equals(getRecordSource())) {
                        DNSRecord.logger.d("Got conflicting probe from ourselves\nincoming: {}\nlocal   : {}", toString(), service.toString());
                    }
                } catch (IOException e7) {
                    DNSRecord.logger.f("IOException", e7);
                }
                int iCompareTo = compareTo(service);
                if (iCompareTo == 0) {
                    DNSRecord.logger.debug("handleQuery() Ignoring a identical service query");
                    return false;
                }
                if (serviceInfoImpl.isProbing() && iCompareTo > 0) {
                    String lowerCase = serviceInfoImpl.getQualifiedName().toLowerCase();
                    serviceInfoImpl.setName(NameRegister.Factory.getRegistry().incrementName(jmDNSImpl.getLocalHost().getInetAddress(), serviceInfoImpl.getName(), NameRegister.NameType.SERVICE));
                    jmDNSImpl.getServices().remove(lowerCase);
                    jmDNSImpl.getServices().put(serviceInfoImpl.getQualifiedName().toLowerCase(), serviceInfoImpl);
                    DNSRecord.logger.l("handleQuery() Lost tie break: new unique name chosen:{}", serviceInfoImpl.getName());
                    serviceInfoImpl.revertState();
                    return true;
                }
            }
            return false;
        }

        @Override // javax.jmdns.impl.DNSRecord
        boolean handleResponse(JmDNSImpl jmDNSImpl) {
            ServiceInfoImpl serviceInfoImpl = (ServiceInfoImpl) jmDNSImpl.getServices().get(getKey());
            if (serviceInfoImpl == null) {
                return false;
            }
            if (this._port == serviceInfoImpl.getPort() && this._server.equalsIgnoreCase(jmDNSImpl.getLocalHost().getName())) {
                return false;
            }
            DNSRecord.logger.debug("handleResponse() Denial detected");
            if (serviceInfoImpl.isProbing()) {
                String lowerCase = serviceInfoImpl.getQualifiedName().toLowerCase();
                serviceInfoImpl.setName(NameRegister.Factory.getRegistry().incrementName(jmDNSImpl.getLocalHost().getInetAddress(), serviceInfoImpl.getName(), NameRegister.NameType.SERVICE));
                jmDNSImpl.getServices().remove(lowerCase);
                jmDNSImpl.getServices().put(serviceInfoImpl.getQualifiedName().toLowerCase(), serviceInfoImpl);
                DNSRecord.logger.l("handleResponse() New unique name chose:{}", serviceInfoImpl.getName());
            }
            serviceInfoImpl.revertState();
            return true;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean isSingleValued() {
            return true;
        }

        @Override // javax.jmdns.impl.DNSRecord
        boolean sameValue(DNSRecord dNSRecord) {
            if (!(dNSRecord instanceof Service)) {
                return false;
            }
            Service service = (Service) dNSRecord;
            return this._priority == service._priority && this._weight == service._weight && this._port == service._port && this._server.equals(service._server);
        }

        @Override // javax.jmdns.impl.DNSEntry
        protected void toByteArray(DataOutputStream dataOutputStream) throws IOException {
            super.toByteArray(dataOutputStream);
            dataOutputStream.writeShort(this._priority);
            dataOutputStream.writeShort(this._weight);
            dataOutputStream.writeShort(this._port);
            try {
                dataOutputStream.write(this._server.getBytes("UTF-8"));
            } catch (UnsupportedEncodingException unused) {
            }
        }

        @Override // javax.jmdns.impl.DNSRecord, javax.jmdns.impl.DNSEntry
        protected void toString(StringBuilder sb) {
            super.toString(sb);
            sb.append(" server: '");
            sb.append(this._server);
            sb.append(':');
            sb.append(this._port);
            sb.append('\'');
        }

        @Override // javax.jmdns.impl.DNSRecord
        void write(DNSOutgoing.MessageOutputStream messageOutputStream) {
            messageOutputStream.writeShort(this._priority);
            messageOutputStream.writeShort(this._weight);
            messageOutputStream.writeShort(this._port);
            if (DNSIncoming.USE_DOMAIN_NAME_FORMAT_FOR_SRV_TARGET) {
                messageOutputStream.writeName(this._server);
                return;
            }
            String str = this._server;
            messageOutputStream.writeUTF(str, 0, str.length());
            messageOutputStream.writeByte(0);
        }
    }

    public static class Text extends DNSRecord {
        private final byte[] _text;

        public Text(String str, DNSRecordClass dNSRecordClass, boolean z6, int i7, byte[] bArr) {
            super(str, DNSRecordType.TYPE_TXT, dNSRecordClass, z6, i7);
            this._text = (bArr == null || bArr.length <= 0) ? ByteWrangler.EMPTY_TXT : bArr;
        }

        @Override // javax.jmdns.impl.DNSRecord
        DNSOutgoing addAnswer(JmDNSImpl jmDNSImpl, DNSIncoming dNSIncoming, InetAddress inetAddress, int i7, DNSOutgoing dNSOutgoing) throws IOException {
            return dNSOutgoing;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public ServiceEvent getServiceEvent(JmDNSImpl jmDNSImpl) {
            ServiceInfo serviceInfo = getServiceInfo(false);
            ((ServiceInfoImpl) serviceInfo).setDns(jmDNSImpl);
            return new ServiceEventImpl(jmDNSImpl, serviceInfo.getType(), serviceInfo.getName(), serviceInfo);
        }

        @Override // javax.jmdns.impl.DNSRecord
        public ServiceInfo getServiceInfo(boolean z6) {
            return new ServiceInfoImpl(getQualifiedNameMap(), 0, 0, 0, z6, this._text);
        }

        byte[] getText() {
            return this._text;
        }

        @Override // javax.jmdns.impl.DNSRecord
        boolean handleQuery(JmDNSImpl jmDNSImpl, long j7) {
            return false;
        }

        @Override // javax.jmdns.impl.DNSRecord
        boolean handleResponse(JmDNSImpl jmDNSImpl) {
            return false;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean isSingleValued() {
            return true;
        }

        @Override // javax.jmdns.impl.DNSRecord
        boolean sameValue(DNSRecord dNSRecord) {
            if (!(dNSRecord instanceof Text)) {
                return false;
            }
            Text text = (Text) dNSRecord;
            byte[] bArr = this._text;
            if ((bArr == null && text._text != null) || text._text.length != bArr.length) {
                return false;
            }
            int length = bArr.length;
            while (true) {
                int i7 = length - 1;
                if (length <= 0) {
                    return true;
                }
                if (text._text[i7] != this._text[i7]) {
                    return false;
                }
                length = i7;
            }
        }

        @Override // javax.jmdns.impl.DNSRecord, javax.jmdns.impl.DNSEntry
        protected void toString(StringBuilder sb) {
            super.toString(sb);
            sb.append(" text: '");
            String utf = ByteWrangler.readUTF(this._text);
            if (utf != null) {
                if (20 < utf.length()) {
                    sb.append((CharSequence) utf, 0, 17);
                    sb.append("...");
                } else {
                    sb.append(utf);
                }
            }
            sb.append('\'');
        }

        @Override // javax.jmdns.impl.DNSRecord
        void write(DNSOutgoing.MessageOutputStream messageOutputStream) {
            byte[] bArr = this._text;
            messageOutputStream.writeBytes(bArr, 0, bArr.length);
        }
    }

    DNSRecord(String str, DNSRecordType dNSRecordType, DNSRecordClass dNSRecordClass, boolean z6, int i7) {
        super(str, dNSRecordType, dNSRecordClass, z6);
        this._ttl = i7;
        this._created = System.currentTimeMillis();
        int iNextInt = new Random().nextInt(3);
        this._randomStaleRefreshOffset = iNextInt;
        this._isStaleAndShouldBeRefreshedPercentage = iNextInt + 80;
    }

    abstract DNSOutgoing addAnswer(JmDNSImpl jmDNSImpl, DNSIncoming dNSIncoming, InetAddress inetAddress, int i7, DNSOutgoing dNSOutgoing) throws IOException;

    @Override // javax.jmdns.impl.DNSEntry
    public boolean equals(Object obj) {
        return (obj instanceof DNSRecord) && super.equals(obj) && sameValue((DNSRecord) obj);
    }

    public long getCreated() {
        return this._created;
    }

    long getExpirationTime(int i7) {
        return this._created + (((long) i7) * ((long) this._ttl) * 10);
    }

    public InetAddress getRecordSource() {
        return this._source;
    }

    int getRemainingTTL(long j7) {
        return (int) Math.max(0L, (getExpirationTime(100) - j7) / 1000);
    }

    public abstract ServiceEvent getServiceEvent(JmDNSImpl jmDNSImpl);

    public ServiceInfo getServiceInfo() {
        return getServiceInfo(false);
    }

    public abstract ServiceInfo getServiceInfo(boolean z6);

    public int getTTL() {
        return this._ttl;
    }

    abstract boolean handleQuery(JmDNSImpl jmDNSImpl, long j7);

    abstract boolean handleResponse(JmDNSImpl jmDNSImpl);

    public void incrementRefreshPercentage() {
        int i7 = this._isStaleAndShouldBeRefreshedPercentage + 5;
        this._isStaleAndShouldBeRefreshedPercentage = i7;
        if (i7 > 100) {
            this._isStaleAndShouldBeRefreshedPercentage = 100;
        }
    }

    @Override // javax.jmdns.impl.DNSEntry
    public boolean isExpired(long j7) {
        return getExpirationTime(100) <= j7;
    }

    public abstract boolean isSingleValued();

    @Override // javax.jmdns.impl.DNSEntry
    public boolean isStale(long j7) {
        return getExpirationTime(50) <= j7;
    }

    public boolean isStaleAndShouldBeRefreshed(long j7) {
        return getExpirationTime(this._isStaleAndShouldBeRefreshedPercentage) <= j7;
    }

    void resetTTL(DNSRecord dNSRecord) {
        this._created = dNSRecord._created;
        this._ttl = dNSRecord._ttl;
        this._isStaleAndShouldBeRefreshedPercentage = this._randomStaleRefreshOffset + 80;
    }

    boolean sameType(DNSRecord dNSRecord) {
        return getRecordType() == dNSRecord.getRecordType();
    }

    abstract boolean sameValue(DNSRecord dNSRecord);

    public void setRecordSource(InetAddress inetAddress) {
        this._source = inetAddress;
    }

    public void setTTL(int i7) {
        this._ttl = i7;
    }

    void setWillExpireSoon(long j7) {
        this._created = j7;
        this._ttl = 1;
    }

    boolean suppressedBy(DNSIncoming dNSIncoming) {
        try {
            Iterator<DNSRecord> it = dNSIncoming.getAllAnswers().iterator();
            while (it.hasNext()) {
                if (suppressedBy(it.next())) {
                    return true;
                }
            }
            return false;
        } catch (ArrayIndexOutOfBoundsException e7) {
            logger.f("suppressedBy() message " + dNSIncoming + " exception ", e7);
            return false;
        }
    }

    @Override // javax.jmdns.impl.DNSEntry
    protected void toString(StringBuilder sb) {
        super.toString(sb);
        int remainingTTL = getRemainingTTL(System.currentTimeMillis());
        sb.append(" ttl: '");
        sb.append(remainingTTL);
        sb.append('/');
        sb.append(this._ttl);
        sb.append('\'');
    }

    abstract void write(DNSOutgoing.MessageOutputStream messageOutputStream);

    public static abstract class Address extends DNSRecord {
        private static a logger1 = b.i(Address.class);
        InetAddress _addr;

        protected Address(String str, DNSRecordType dNSRecordType, DNSRecordClass dNSRecordClass, boolean z6, int i7, InetAddress inetAddress) {
            super(str, dNSRecordType, dNSRecordClass, z6, i7);
            this._addr = inetAddress;
        }

        @Override // javax.jmdns.impl.DNSRecord
        DNSOutgoing addAnswer(JmDNSImpl jmDNSImpl, DNSIncoming dNSIncoming, InetAddress inetAddress, int i7, DNSOutgoing dNSOutgoing) throws IOException {
            return dNSOutgoing;
        }

        InetAddress getAddress() {
            return this._addr;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public ServiceEvent getServiceEvent(JmDNSImpl jmDNSImpl) {
            ServiceInfo serviceInfo = getServiceInfo(false);
            ((ServiceInfoImpl) serviceInfo).setDns(jmDNSImpl);
            return new ServiceEventImpl(jmDNSImpl, serviceInfo.getType(), serviceInfo.getName(), serviceInfo);
        }

        @Override // javax.jmdns.impl.DNSRecord
        public ServiceInfo getServiceInfo(boolean z6) {
            return new ServiceInfoImpl(getQualifiedNameMap(), 0, 0, 0, z6, (byte[]) null);
        }

        @Override // javax.jmdns.impl.DNSRecord
        boolean handleQuery(JmDNSImpl jmDNSImpl, long j7) {
            Address dNSAddressRecord;
            if (!jmDNSImpl.getLocalHost().conflictWithRecord(this) || (dNSAddressRecord = jmDNSImpl.getLocalHost().getDNSAddressRecord(getRecordType(), isUnique(), DNSConstants.DNS_TTL)) == null) {
                return false;
            }
            int iCompareTo = compareTo(dNSAddressRecord);
            if (iCompareTo == 0) {
                logger1.debug("handleQuery() Ignoring an identical address query");
                return false;
            }
            logger1.debug("handleQuery() Conflicting query detected.");
            if (jmDNSImpl.isProbing() && iCompareTo > 0) {
                jmDNSImpl.getLocalHost().incrementHostName();
                jmDNSImpl.getCache().clear();
                Iterator<ServiceInfo> it = jmDNSImpl.getServices().values().iterator();
                while (it.hasNext()) {
                    ((ServiceInfoImpl) it.next()).revertState();
                }
            }
            jmDNSImpl.revertState();
            return true;
        }

        @Override // javax.jmdns.impl.DNSRecord
        boolean handleResponse(JmDNSImpl jmDNSImpl) {
            if (!jmDNSImpl.getLocalHost().conflictWithRecord(this)) {
                return false;
            }
            logger1.debug("handleResponse() Denial detected");
            if (jmDNSImpl.isProbing()) {
                jmDNSImpl.getLocalHost().incrementHostName();
                jmDNSImpl.getCache().clear();
                Iterator<ServiceInfo> it = jmDNSImpl.getServices().values().iterator();
                while (it.hasNext()) {
                    ((ServiceInfoImpl) it.next()).revertState();
                }
            }
            jmDNSImpl.revertState();
            return true;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean isSingleValued() {
            return false;
        }

        boolean same(DNSRecord dNSRecord) {
            return (dNSRecord instanceof Address) && sameName(dNSRecord) && sameValue(dNSRecord);
        }

        boolean sameName(DNSRecord dNSRecord) {
            return getName().equalsIgnoreCase(dNSRecord.getName());
        }

        @Override // javax.jmdns.impl.DNSRecord
        boolean sameValue(DNSRecord dNSRecord) {
            try {
                if (!(dNSRecord instanceof Address)) {
                    return false;
                }
                Address address = (Address) dNSRecord;
                if (getAddress() != null || address.getAddress() == null) {
                    return getAddress().equals(address.getAddress());
                }
                return false;
            } catch (Exception e7) {
                logger1.e("Failed to compare addresses of DNSRecords", e7);
                return false;
            }
        }

        @Override // javax.jmdns.impl.DNSEntry
        protected void toByteArray(DataOutputStream dataOutputStream) throws IOException {
            super.toByteArray(dataOutputStream);
            for (byte b7 : getAddress().getAddress()) {
                dataOutputStream.writeByte(b7);
            }
        }

        @Override // javax.jmdns.impl.DNSRecord, javax.jmdns.impl.DNSEntry
        protected void toString(StringBuilder sb) {
            super.toString(sb);
            sb.append(" address: '");
            sb.append(getAddress() != null ? getAddress().getHostAddress() : BuildConfig.TRAVIS);
            sb.append('\'');
        }

        protected Address(String str, DNSRecordType dNSRecordType, DNSRecordClass dNSRecordClass, boolean z6, int i7, byte[] bArr) {
            super(str, dNSRecordType, dNSRecordClass, z6, i7);
            try {
                this._addr = InetAddress.getByAddress(bArr);
            } catch (UnknownHostException e7) {
                logger1.f("Address() exception ", e7);
            }
        }
    }

    boolean suppressedBy(DNSRecord dNSRecord) {
        return equals(dNSRecord) && dNSRecord._ttl > this._ttl / 2;
    }
}
