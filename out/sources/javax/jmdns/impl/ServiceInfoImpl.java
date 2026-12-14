package javax.jmdns.impl;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.maps.android.BuildConfig;
import com.huawei.hms.framework.common.ContainerUtils;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import i6.a;
import i6.b;
import java.io.IOException;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import javax.jmdns.ServiceInfo;
import javax.jmdns.impl.constants.DNSRecordClass;
import javax.jmdns.impl.constants.DNSRecordType;
import javax.jmdns.impl.constants.DNSState;
import javax.jmdns.impl.tasks.DNSTask;
import javax.jmdns.impl.util.ByteWrangler;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public class ServiceInfoImpl extends ServiceInfo implements DNSListener, DNSStatefulObject {
    private static a logger = b.i(ServiceInfoImpl.class);
    private String _application;
    private Delegate _delegate;
    private String _domain;
    private final Set<Inet4Address> _ipv4Addresses;
    private final Set<Inet6Address> _ipv6Addresses;
    private transient String _key;
    private String _name;
    private boolean _needTextAnnouncing;
    private boolean _persistent;
    private int _port;
    private int _priority;
    private Map<String, byte[]> _props;
    private String _protocol;
    private String _server;
    private final ServiceInfoState _state;
    private String _subtype;
    private byte[] _text;
    private int _weight;

    /* JADX INFO: renamed from: javax.jmdns.impl.ServiceInfoImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$javax$jmdns$impl$constants$DNSRecordType;

        static {
            int[] iArr = new int[DNSRecordType.values().length];
            $SwitchMap$javax$jmdns$impl$constants$DNSRecordType = iArr;
            try {
                iArr[DNSRecordType.TYPE_A.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_AAAA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_SRV.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_TXT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_PTR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public interface Delegate {
        void textValueUpdated(ServiceInfo serviceInfo, byte[] bArr);
    }

    private static final class ServiceInfoState extends DNSStatefulObject.DefaultImplementation {
        private static final long serialVersionUID = 1104131034952196820L;
        private final ServiceInfoImpl _info;

        public ServiceInfoState(ServiceInfoImpl serviceInfoImpl) {
            this._info = serviceInfoImpl;
        }

        @Override // javax.jmdns.impl.DNSStatefulObject.DefaultImplementation
        public void setDns(JmDNSImpl jmDNSImpl) {
            super.setDns(jmDNSImpl);
        }

        @Override // javax.jmdns.impl.DNSStatefulObject.DefaultImplementation
        protected void setTask(DNSTask dNSTask) {
            super.setTask(dNSTask);
            if (this._task == null && this._info.needTextAnnouncing()) {
                lock();
                try {
                    if (this._task == null && this._info.needTextAnnouncing()) {
                        if (this._state.isAnnounced()) {
                            setState(DNSState.ANNOUNCING_1);
                            if (getDns() != null) {
                                getDns().startAnnouncer();
                            }
                        }
                        this._info.setNeedTextAnnouncing(false);
                    }
                } finally {
                    unlock();
                }
            }
        }
    }

    public ServiceInfoImpl(String str, String str2, String str3, int i7, int i8, int i9, boolean z6, String str4) {
        this(ServiceTypeDecoder.decodeQualifiedNameMap(str, str2, str3), i7, i8, i9, z6, (byte[]) null);
        try {
            this._text = ByteWrangler.encodeText(str4);
            this._server = str4;
        } catch (IOException e7) {
            throw new RuntimeException("Unexpected exception: " + e7);
        }
    }

    protected static Map<ServiceInfo.Fields, String> checkQualifiedNameMap(Map<ServiceInfo.Fields, String> map) {
        EnumMap enumMap = new EnumMap(ServiceInfo.Fields.class);
        ServiceInfo.Fields fields = ServiceInfo.Fields.Domain;
        boolean zContainsKey = map.containsKey(fields);
        String str = ImagesContract.LOCAL;
        String str2 = zContainsKey ? map.get(fields) : ImagesContract.LOCAL;
        if (str2 != null && str2.length() != 0) {
            str = str2;
        }
        enumMap.put(fields, removeSeparators(str));
        ServiceInfo.Fields fields2 = ServiceInfo.Fields.Protocol;
        String str3 = "tcp";
        String str4 = map.containsKey(fields2) ? map.get(fields2) : "tcp";
        if (str4 != null && str4.length() != 0) {
            str3 = str4;
        }
        enumMap.put(fields2, removeSeparators(str3));
        ServiceInfo.Fields fields3 = ServiceInfo.Fields.Application;
        String str5 = "";
        String str6 = map.containsKey(fields3) ? map.get(fields3) : "";
        if (str6 == null || str6.length() == 0) {
            str6 = "";
        }
        enumMap.put(fields3, removeSeparators(str6));
        ServiceInfo.Fields fields4 = ServiceInfo.Fields.Instance;
        String str7 = map.containsKey(fields4) ? map.get(fields4) : "";
        if (str7 == null || str7.length() == 0) {
            str7 = "";
        }
        enumMap.put(fields4, removeSeparators(str7));
        ServiceInfo.Fields fields5 = ServiceInfo.Fields.Subtype;
        String str8 = map.containsKey(fields5) ? map.get(fields5) : "";
        if (str8 != null && str8.length() != 0) {
            str5 = str8;
        }
        enumMap.put(fields5, removeSeparators(str5));
        return enumMap;
    }

    static Map<ServiceInfo.Fields, String> createQualifiedMap(String str, String str2, String str3, String str4, String str5) {
        EnumMap enumMap = new EnumMap(ServiceInfo.Fields.class);
        enumMap.put(ServiceInfo.Fields.Instance, str);
        enumMap.put(ServiceInfo.Fields.Application, str2);
        enumMap.put(ServiceInfo.Fields.Protocol, str3);
        enumMap.put(ServiceInfo.Fields.Domain, str4);
        enumMap.put(ServiceInfo.Fields.Subtype, str5);
        return enumMap;
    }

    private boolean handleExpiredRecord(DNSRecord dNSRecord) {
        int i7 = AnonymousClass1.$SwitchMap$javax$jmdns$impl$constants$DNSRecordType[dNSRecord.getRecordType().ordinal()];
        if (i7 != 1 && i7 != 2) {
            logger.v("Unhandled expired record: {}", dNSRecord);
            return false;
        }
        if (!dNSRecord.getName().equalsIgnoreCase(getServer())) {
            return false;
        }
        DNSRecord.Address address = (DNSRecord.Address) dNSRecord;
        if (DNSRecordType.TYPE_A.equals(dNSRecord.getRecordType())) {
            Inet4Address inet4Address = (Inet4Address) address.getAddress();
            if (this._ipv4Addresses.remove(inet4Address)) {
                logger.l("Removed expired IPv4: {}", inet4Address);
                return true;
            }
            logger.l("Expired IPv4 not in this service: {}", inet4Address);
            return false;
        }
        Inet6Address inet6Address = (Inet6Address) address.getAddress();
        if (this._ipv6Addresses.remove(inet6Address)) {
            logger.l("Removed expired IPv6: {}", inet6Address);
            return true;
        }
        logger.l("Expired IPv6 not in this service: {}", inet6Address);
        return false;
    }

    private boolean handleUpdateRecord(DNSCache dNSCache, long j7, DNSRecord dNSRecord) {
        int i7 = AnonymousClass1.$SwitchMap$javax$jmdns$impl$constants$DNSRecordType[dNSRecord.getRecordType().ordinal()];
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 != 3) {
                    if (i7 != 4) {
                        if (i7 == 5 && getSubtype().length() == 0 && dNSRecord.getSubtype().length() != 0) {
                            this._subtype = dNSRecord.getSubtype();
                            return true;
                        }
                    } else if (dNSRecord.getName().equalsIgnoreCase(getQualifiedName())) {
                        this._text = ((DNSRecord.Text) dNSRecord).getText();
                        this._props = null;
                        return true;
                    }
                } else if (dNSRecord.getName().equalsIgnoreCase(getQualifiedName())) {
                    DNSRecord.Service service = (DNSRecord.Service) dNSRecord;
                    String str = this._server;
                    boolean z6 = str == null || !str.equalsIgnoreCase(service.getServer());
                    this._server = service.getServer();
                    this._port = service.getPort();
                    this._weight = service.getWeight();
                    this._priority = service.getPriority();
                    if (!z6) {
                        return true;
                    }
                    this._ipv4Addresses.clear();
                    this._ipv6Addresses.clear();
                    Iterator<? extends DNSEntry> it = dNSCache.getDNSEntryList(this._server, DNSRecordType.TYPE_A, DNSRecordClass.CLASS_IN).iterator();
                    while (it.hasNext()) {
                        updateRecord(dNSCache, j7, it.next());
                    }
                    Iterator<? extends DNSEntry> it2 = dNSCache.getDNSEntryList(this._server, DNSRecordType.TYPE_AAAA, DNSRecordClass.CLASS_IN).iterator();
                    while (it2.hasNext()) {
                        updateRecord(dNSCache, j7, it2.next());
                    }
                }
            } else if (dNSRecord.getName().equalsIgnoreCase(getServer())) {
                DNSRecord.Address address = (DNSRecord.Address) dNSRecord;
                if (address.getAddress() instanceof Inet6Address) {
                    if (this._ipv6Addresses.add((Inet6Address) address.getAddress())) {
                        return true;
                    }
                }
            }
        } else if (dNSRecord.getName().equalsIgnoreCase(getServer())) {
            DNSRecord.Address address2 = (DNSRecord.Address) dNSRecord;
            if (address2.getAddress() instanceof Inet4Address) {
                if (this._ipv4Addresses.add((Inet4Address) address2.getAddress())) {
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean hasInetAddress() {
        return this._ipv4Addresses.size() > 0 || this._ipv6Addresses.size() > 0;
    }

    static String removeSeparators(String str) {
        if (str == null) {
            return "";
        }
        String strTrim = str.trim();
        if (strTrim.startsWith(FileUtils.FILE_EXTENSION_SEPARATOR)) {
            strTrim = strTrim.substring(1);
        }
        if (strTrim.startsWith("_")) {
            strTrim = strTrim.substring(1);
        }
        return strTrim.endsWith(FileUtils.FILE_EXTENSION_SEPARATOR) ? strTrim.substring(0, strTrim.length() - 1) : strTrim;
    }

    void _setText(byte[] bArr) {
        this._text = bArr;
        this._props = null;
    }

    void addAddress(Inet4Address inet4Address) {
        this._ipv4Addresses.add(inet4Address);
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean advanceState(DNSTask dNSTask) {
        return this._state.advanceState(dNSTask);
    }

    public Collection<DNSRecord> answers(DNSRecordClass dNSRecordClass, boolean z6, int i7, HostInfo hostInfo) {
        ArrayList arrayList = new ArrayList();
        if (dNSRecordClass == DNSRecordClass.CLASS_ANY || dNSRecordClass == DNSRecordClass.CLASS_IN) {
            if (getSubtype().length() > 0) {
                arrayList.add(new DNSRecord.Pointer(getTypeWithSubtype(), DNSRecordClass.CLASS_IN, false, i7, getQualifiedName()));
            }
            String type = getType();
            DNSRecordClass dNSRecordClass2 = DNSRecordClass.CLASS_IN;
            arrayList.add(new DNSRecord.Pointer(type, dNSRecordClass2, false, i7, getQualifiedName()));
            arrayList.add(new DNSRecord.Service(getQualifiedName(), dNSRecordClass2, z6, i7, this._priority, this._weight, this._port, hostInfo.getName()));
            arrayList.add(new DNSRecord.Text(getQualifiedName(), dNSRecordClass2, z6, i7, getTextBytes()));
        }
        return arrayList;
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public void associateWithTask(DNSTask dNSTask, DNSState dNSState) {
        this._state.associateWithTask(dNSTask, dNSState);
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean cancelState() {
        return this._state.cancelState();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean closeState() {
        return this._state.closeState();
    }

    public boolean equals(Object obj) {
        return (obj instanceof ServiceInfoImpl) && getQualifiedName().equals(((ServiceInfoImpl) obj).getQualifiedName());
    }

    @Override // javax.jmdns.ServiceInfo
    @Deprecated
    public InetAddress getAddress() {
        return getInetAddress();
    }

    @Override // javax.jmdns.ServiceInfo
    public String getApplication() {
        String str = this._application;
        return str != null ? str : "";
    }

    Delegate getDelegate() {
        return this._delegate;
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public JmDNSImpl getDns() {
        return this._state.getDns();
    }

    @Override // javax.jmdns.ServiceInfo
    public String getDomain() {
        String str = this._domain;
        return str != null ? str : ImagesContract.LOCAL;
    }

    @Override // javax.jmdns.ServiceInfo
    @Deprecated
    public String getHostAddress() {
        String[] hostAddresses = getHostAddresses();
        return hostAddresses.length > 0 ? hostAddresses[0] : "";
    }

    @Override // javax.jmdns.ServiceInfo
    public String[] getHostAddresses() {
        Inet4Address[] inet4Addresses = getInet4Addresses();
        Inet6Address[] inet6Addresses = getInet6Addresses();
        String[] strArr = new String[inet4Addresses.length + inet6Addresses.length];
        for (int i7 = 0; i7 < inet4Addresses.length; i7++) {
            strArr[i7] = inet4Addresses[i7].getHostAddress();
        }
        for (int i8 = 0; i8 < inet6Addresses.length; i8++) {
            strArr[inet4Addresses.length + i8] = "[" + inet6Addresses[i8].getHostAddress() + "]";
        }
        return strArr;
    }

    @Override // javax.jmdns.ServiceInfo
    @Deprecated
    public Inet4Address getInet4Address() {
        Inet4Address[] inet4Addresses = getInet4Addresses();
        if (inet4Addresses.length > 0) {
            return inet4Addresses[0];
        }
        return null;
    }

    @Override // javax.jmdns.ServiceInfo
    public Inet4Address[] getInet4Addresses() {
        Set<Inet4Address> set = this._ipv4Addresses;
        return (Inet4Address[]) set.toArray(new Inet4Address[set.size()]);
    }

    @Override // javax.jmdns.ServiceInfo
    @Deprecated
    public Inet6Address getInet6Address() {
        Inet6Address[] inet6Addresses = getInet6Addresses();
        if (inet6Addresses.length > 0) {
            return inet6Addresses[0];
        }
        return null;
    }

    @Override // javax.jmdns.ServiceInfo
    public Inet6Address[] getInet6Addresses() {
        Set<Inet6Address> set = this._ipv6Addresses;
        return (Inet6Address[]) set.toArray(new Inet6Address[set.size()]);
    }

    @Override // javax.jmdns.ServiceInfo
    @Deprecated
    public InetAddress getInetAddress() {
        InetAddress[] inetAddresses = getInetAddresses();
        if (inetAddresses.length > 0) {
            return inetAddresses[0];
        }
        return null;
    }

    @Override // javax.jmdns.ServiceInfo
    public InetAddress[] getInetAddresses() {
        ArrayList arrayList = new ArrayList(this._ipv4Addresses.size() + this._ipv6Addresses.size());
        arrayList.addAll(this._ipv4Addresses);
        arrayList.addAll(this._ipv6Addresses);
        return (InetAddress[]) arrayList.toArray(new InetAddress[arrayList.size()]);
    }

    @Override // javax.jmdns.ServiceInfo
    public String getKey() {
        if (this._key == null) {
            this._key = getQualifiedName().toLowerCase();
        }
        return this._key;
    }

    @Override // javax.jmdns.ServiceInfo
    public String getName() {
        String str = this._name;
        return str != null ? str : "";
    }

    @Override // javax.jmdns.ServiceInfo
    public String getNiceTextString() {
        StringBuilder sb = new StringBuilder();
        int length = getTextBytes().length;
        for (int i7 = 0; i7 < length; i7++) {
            if (i7 >= 200) {
                sb.append("...");
                break;
            }
            int i8 = getTextBytes()[i7] & 255;
            if (i8 < 32 || i8 > 127) {
                sb.append("\\0");
                sb.append(Integer.toString(i8, 8));
            } else {
                sb.append((char) i8);
            }
        }
        return sb.toString();
    }

    @Override // javax.jmdns.ServiceInfo
    public int getPort() {
        return this._port;
    }

    @Override // javax.jmdns.ServiceInfo
    public int getPriority() {
        return this._priority;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0028  */
    /* JADX WARN: Code duplicated, block: B:18:0x0029 A[Catch: all -> 0x0018, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x000b, B:8:0x0010, B:14:0x0022, B:13:0x001b, B:15:0x0024, B:18:0x0029), top: B:25:0x0001, inners: #0 }] */
    synchronized Map<String, byte[]> getProperties() {
        Map<String, byte[]> mapEmptyMap;
        if (this._props != null || getTextBytes() == null) {
            mapEmptyMap = this._props;
            if (mapEmptyMap != null) {
                mapEmptyMap = Collections.emptyMap();
            }
        } else {
            Hashtable hashtable = new Hashtable();
            try {
                ByteWrangler.readProperties(hashtable, getTextBytes());
            } catch (Exception e7) {
                logger.f("Malformed TXT Field ", e7);
            }
            this._props = hashtable;
            mapEmptyMap = this._props;
            if (mapEmptyMap != null) {
                mapEmptyMap = Collections.emptyMap();
            }
        }
        throw th;
        return mapEmptyMap;
    }

    @Override // javax.jmdns.ServiceInfo
    public synchronized byte[] getPropertyBytes(String str) {
        return getProperties().get(str);
    }

    @Override // javax.jmdns.ServiceInfo
    public Enumeration<String> getPropertyNames() {
        Map<String, byte[]> properties = getProperties();
        return new Vector(properties != null ? properties.keySet() : Collections.emptySet()).elements();
    }

    @Override // javax.jmdns.ServiceInfo
    public synchronized String getPropertyString(String str) {
        byte[] bArr = getProperties().get(str);
        if (bArr == null) {
            return null;
        }
        if (bArr == ByteWrangler.NO_VALUE) {
            return "true";
        }
        return ByteWrangler.readUTF(bArr, 0, bArr.length);
    }

    @Override // javax.jmdns.ServiceInfo
    public String getProtocol() {
        String str = this._protocol;
        return str != null ? str : "tcp";
    }

    @Override // javax.jmdns.ServiceInfo
    public String getQualifiedName() {
        String str;
        String str2;
        String domain = getDomain();
        String protocol = getProtocol();
        String application = getApplication();
        String name = getName();
        StringBuilder sb = new StringBuilder();
        String str3 = "";
        if (name.length() > 0) {
            str = name + FileUtils.FILE_EXTENSION_SEPARATOR;
        } else {
            str = "";
        }
        sb.append(str);
        if (application.length() > 0) {
            str2 = "_" + application + FileUtils.FILE_EXTENSION_SEPARATOR;
        } else {
            str2 = "";
        }
        sb.append(str2);
        if (protocol.length() > 0) {
            str3 = "_" + protocol + FileUtils.FILE_EXTENSION_SEPARATOR;
        }
        sb.append(str3);
        sb.append(domain);
        sb.append(FileUtils.FILE_EXTENSION_SEPARATOR);
        return sb.toString();
    }

    @Override // javax.jmdns.ServiceInfo
    public Map<ServiceInfo.Fields, String> getQualifiedNameMap() {
        EnumMap enumMap = new EnumMap(ServiceInfo.Fields.class);
        enumMap.put(ServiceInfo.Fields.Domain, getDomain());
        enumMap.put(ServiceInfo.Fields.Protocol, getProtocol());
        enumMap.put(ServiceInfo.Fields.Application, getApplication());
        enumMap.put(ServiceInfo.Fields.Instance, getName());
        enumMap.put(ServiceInfo.Fields.Subtype, getSubtype());
        return enumMap;
    }

    @Override // javax.jmdns.ServiceInfo
    public String getServer() {
        String str = this._server;
        return str != null ? str : "";
    }

    @Override // javax.jmdns.ServiceInfo
    public String getSubtype() {
        String str = this._subtype;
        return str != null ? str : "";
    }

    @Override // javax.jmdns.ServiceInfo
    public byte[] getTextBytes() {
        byte[] bArr = this._text;
        return (bArr == null || bArr.length <= 0) ? ByteWrangler.EMPTY_TXT : bArr;
    }

    @Override // javax.jmdns.ServiceInfo
    @Deprecated
    public String getTextString() {
        Iterator<Map.Entry<String, byte[]>> it = getProperties().entrySet().iterator();
        if (!it.hasNext()) {
            return "";
        }
        Map.Entry<String, byte[]> next = it.next();
        byte[] value = next.getValue();
        if (value == null || value.length <= 0) {
            return next.getKey();
        }
        return next.getKey() + ContainerUtils.KEY_VALUE_DELIMITER + ByteWrangler.readUTF(value);
    }

    @Override // javax.jmdns.ServiceInfo
    public String getType() {
        String str;
        String domain = getDomain();
        String protocol = getProtocol();
        String application = getApplication();
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (application.length() > 0) {
            str = "_" + application + FileUtils.FILE_EXTENSION_SEPARATOR;
        } else {
            str = "";
        }
        sb.append(str);
        if (protocol.length() > 0) {
            str2 = "_" + protocol + FileUtils.FILE_EXTENSION_SEPARATOR;
        }
        sb.append(str2);
        sb.append(domain);
        sb.append(FileUtils.FILE_EXTENSION_SEPARATOR);
        return sb.toString();
    }

    @Override // javax.jmdns.ServiceInfo
    public String getTypeWithSubtype() {
        String str;
        String subtype = getSubtype();
        StringBuilder sb = new StringBuilder();
        if (subtype.length() > 0) {
            str = "_" + subtype + "._sub.";
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(getType());
        return sb.toString();
    }

    @Override // javax.jmdns.ServiceInfo
    @Deprecated
    public String getURL() {
        return getURL("http");
    }

    @Override // javax.jmdns.ServiceInfo
    public String[] getURLs() {
        return getURLs("http");
    }

    @Override // javax.jmdns.ServiceInfo
    public int getWeight() {
        return this._weight;
    }

    @Override // javax.jmdns.ServiceInfo
    public synchronized boolean hasData() {
        return hasServer() && hasInetAddress() && getTextBytes() != null && getTextBytes().length > 0;
    }

    @Override // javax.jmdns.ServiceInfo
    public boolean hasSameAddresses(ServiceInfo serviceInfo) {
        if (serviceInfo == null) {
            return false;
        }
        if (serviceInfo instanceof ServiceInfoImpl) {
            ServiceInfoImpl serviceInfoImpl = (ServiceInfoImpl) serviceInfo;
            return this._ipv4Addresses.size() == serviceInfoImpl._ipv4Addresses.size() && this._ipv6Addresses.size() == serviceInfoImpl._ipv6Addresses.size() && this._ipv4Addresses.equals(serviceInfoImpl._ipv4Addresses) && this._ipv6Addresses.equals(serviceInfoImpl._ipv6Addresses);
        }
        InetAddress[] inetAddresses = getInetAddresses();
        InetAddress[] inetAddresses2 = serviceInfo.getInetAddresses();
        return inetAddresses.length == inetAddresses2.length && new HashSet(Arrays.asList(inetAddresses)).equals(new HashSet(Arrays.asList(inetAddresses2)));
    }

    @Override // javax.jmdns.ServiceInfo
    public boolean hasServer() {
        return this._server != null;
    }

    public int hashCode() {
        return getQualifiedName().hashCode();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isAnnounced() {
        return this._state.isAnnounced();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isAnnouncing() {
        return this._state.isAnnouncing();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isAssociatedWithTask(DNSTask dNSTask, DNSState dNSState) {
        return this._state.isAssociatedWithTask(dNSTask, dNSState);
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isCanceled() {
        return this._state.isCanceled();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isCanceling() {
        return this._state.isCanceling();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isClosed() {
        return this._state.isClosed();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isClosing() {
        return this._state.isClosing();
    }

    @Override // javax.jmdns.ServiceInfo
    public boolean isPersistent() {
        return this._persistent;
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isProbing() {
        return this._state.isProbing();
    }

    public boolean needTextAnnouncing() {
        return this._needTextAnnouncing;
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean recoverState() {
        return this._state.recoverState();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public void removeAssociationWithTask(DNSTask dNSTask) {
        this._state.removeAssociationWithTask(dNSTask);
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean revertState() {
        return this._state.revertState();
    }

    void setDelegate(Delegate delegate) {
        this._delegate = delegate;
    }

    public void setDns(JmDNSImpl jmDNSImpl) {
        this._state.setDns(jmDNSImpl);
    }

    void setName(String str) {
        this._name = str;
        this._key = null;
    }

    public void setNeedTextAnnouncing(boolean z6) {
        this._needTextAnnouncing = z6;
        if (z6) {
            this._state.setTask(null);
        }
    }

    void setServer(String str) {
        this._server = str;
    }

    @Override // javax.jmdns.ServiceInfo
    public void setText(byte[] bArr) throws IllegalStateException {
        synchronized (this) {
            this._text = bArr;
            this._props = null;
            setNeedTextAnnouncing(true);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        sb.append(getClass().getSimpleName());
        sb.append('@');
        sb.append(System.identityHashCode(this));
        sb.append(" name: '");
        if (getName().length() > 0) {
            sb.append(getName());
            sb.append('.');
        }
        sb.append(getTypeWithSubtype());
        sb.append("' address: '");
        InetAddress[] inetAddresses = getInetAddresses();
        if (inetAddresses.length > 0) {
            for (InetAddress inetAddress : inetAddresses) {
                sb.append(inetAddress);
                sb.append(':');
                sb.append(getPort());
                sb.append(' ');
            }
        } else {
            sb.append("(null):");
            sb.append(getPort());
        }
        sb.append("' status: '");
        sb.append(this._state.toString());
        sb.append(isPersistent() ? "' is persistent," : "',");
        if (hasData()) {
            sb.append(" has data");
        } else {
            sb.append(" has NO data");
        }
        if (getTextBytes().length > 0) {
            Map<String, byte[]> properties = getProperties();
            if (properties.isEmpty()) {
                sb.append(", empty");
            } else {
                for (Map.Entry<String, byte[]> entry : properties.entrySet()) {
                    String utf = ByteWrangler.readUTF(entry.getValue());
                    sb.append("\n\t");
                    sb.append(entry.getKey());
                    sb.append(": ");
                    sb.append(utf);
                }
            }
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // javax.jmdns.impl.DNSListener
    public void updateRecord(DNSCache dNSCache, long j7, DNSEntry dNSEntry) {
        if (!(dNSEntry instanceof DNSRecord)) {
            logger.v("DNSEntry is not of type 'DNSRecord' but of type {}", dNSEntry == null ? BuildConfig.TRAVIS : dNSEntry.getClass().getSimpleName());
            return;
        }
        DNSRecord dNSRecord = (DNSRecord) dNSEntry;
        if (dNSRecord.isExpired(j7) ? handleExpiredRecord(dNSRecord) : handleUpdateRecord(dNSCache, j7, dNSRecord)) {
            JmDNSImpl dns = getDns();
            if (dns == null) {
                logger.debug("JmDNS not available.");
                return;
            }
            if (hasData()) {
                dns.handleServiceResolved(new ServiceEventImpl(dns, getType(), getName(), clone()));
            }
            synchronized (this) {
                notifyAll();
            }
        }
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean waitForAnnounced(long j7) {
        return this._state.waitForAnnounced(j7);
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean waitForCanceled(long j7) {
        return this._state.waitForCanceled(j7);
    }

    void addAddress(Inet6Address inet6Address) {
        this._ipv6Addresses.add(inet6Address);
    }

    @Override // javax.jmdns.ServiceInfo
    @Deprecated
    public String getURL(String str) {
        String[] uRLs = getURLs(str);
        if (uRLs.length > 0) {
            return uRLs[0];
        }
        return str + "://null:" + getPort();
    }

    @Override // javax.jmdns.ServiceInfo
    public String[] getURLs(String str) {
        InetAddress[] inetAddresses = getInetAddresses();
        ArrayList arrayList = new ArrayList(inetAddresses.length);
        for (InetAddress inetAddress : inetAddresses) {
            String hostAddress = inetAddress.getHostAddress();
            if (inetAddress instanceof Inet6Address) {
                hostAddress = "[" + hostAddress + "]";
            }
            String string = str + "://" + hostAddress + ":" + getPort();
            String propertyString = getPropertyString(FileDownloadModel.PATH);
            if (propertyString != null) {
                if (propertyString.indexOf("://") >= 0) {
                    string = propertyString;
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(string);
                    if (!propertyString.startsWith("/")) {
                        propertyString = "/" + propertyString;
                    }
                    sb.append(propertyString);
                    string = sb.toString();
                }
            }
            arrayList.add(string);
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    @Override // javax.jmdns.ServiceInfo
    public ServiceInfoImpl clone() {
        ServiceInfoImpl serviceInfoImpl = new ServiceInfoImpl(getQualifiedNameMap(), this._port, this._weight, this._priority, this._persistent, this._text);
        serviceInfoImpl.setServer(this._server);
        for (Inet6Address inet6Address : getInet6Addresses()) {
            serviceInfoImpl._ipv6Addresses.add(inet6Address);
        }
        for (Inet4Address inet4Address : getInet4Addresses()) {
            serviceInfoImpl._ipv4Addresses.add(inet4Address);
        }
        return serviceInfoImpl;
    }

    public ServiceInfoImpl(String str, String str2, String str3, int i7, int i8, int i9, boolean z6, Map<String, ?> map) {
        this(ServiceTypeDecoder.decodeQualifiedNameMap(str, str2, str3), i7, i8, i9, z6, ByteWrangler.textFromProperties(map));
    }

    public ServiceInfoImpl(String str, String str2, String str3, int i7, int i8, int i9, boolean z6, byte[] bArr) {
        this(ServiceTypeDecoder.decodeQualifiedNameMap(str, str2, str3), i7, i8, i9, z6, bArr);
    }

    @Override // javax.jmdns.ServiceInfo
    public void setText(Map<String, ?> map) throws IllegalStateException {
        setText(ByteWrangler.textFromProperties(map));
    }

    public ServiceInfoImpl(Map<ServiceInfo.Fields, String> map, int i7, int i8, int i9, boolean z6, Map<String, ?> map2) {
        this(map, i7, i8, i9, z6, ByteWrangler.textFromProperties(map2));
    }

    ServiceInfoImpl(Map<ServiceInfo.Fields, String> map, int i7, int i8, int i9, boolean z6, String str) {
        this(map, i7, i8, i9, z6, (byte[]) null);
        try {
            this._text = ByteWrangler.encodeText(str);
            this._server = str;
        } catch (IOException e7) {
            throw new RuntimeException("Unexpected exception: " + e7);
        }
    }

    ServiceInfoImpl(Map<ServiceInfo.Fields, String> map, int i7, int i8, int i9, boolean z6, byte[] bArr) {
        Map<ServiceInfo.Fields, String> mapCheckQualifiedNameMap = checkQualifiedNameMap(map);
        this._domain = mapCheckQualifiedNameMap.get(ServiceInfo.Fields.Domain);
        this._protocol = mapCheckQualifiedNameMap.get(ServiceInfo.Fields.Protocol);
        this._application = mapCheckQualifiedNameMap.get(ServiceInfo.Fields.Application);
        this._name = mapCheckQualifiedNameMap.get(ServiceInfo.Fields.Instance);
        this._subtype = mapCheckQualifiedNameMap.get(ServiceInfo.Fields.Subtype);
        this._port = i7;
        this._weight = i8;
        this._priority = i9;
        this._text = bArr;
        setNeedTextAnnouncing(false);
        this._state = new ServiceInfoState(this);
        this._persistent = z6;
        this._ipv4Addresses = Collections.synchronizedSet(new LinkedHashSet());
        this._ipv6Addresses = Collections.synchronizedSet(new LinkedHashSet());
    }

    ServiceInfoImpl(ServiceInfo serviceInfo) {
        this._ipv4Addresses = Collections.synchronizedSet(new LinkedHashSet());
        this._ipv6Addresses = Collections.synchronizedSet(new LinkedHashSet());
        if (serviceInfo != null) {
            this._domain = serviceInfo.getDomain();
            this._protocol = serviceInfo.getProtocol();
            this._application = serviceInfo.getApplication();
            this._name = serviceInfo.getName();
            this._subtype = serviceInfo.getSubtype();
            this._port = serviceInfo.getPort();
            this._weight = serviceInfo.getWeight();
            this._priority = serviceInfo.getPriority();
            this._text = serviceInfo.getTextBytes();
            this._persistent = serviceInfo.isPersistent();
            for (Inet6Address inet6Address : serviceInfo.getInet6Addresses()) {
                this._ipv6Addresses.add(inet6Address);
            }
            for (Inet4Address inet4Address : serviceInfo.getInet4Addresses()) {
                this._ipv4Addresses.add(inet4Address);
            }
        }
        this._state = new ServiceInfoState(this);
    }
}
