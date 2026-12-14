package javax.jmdns.impl;

import com.mapbox.search.result.SearchAddress;
import i6.a;
import i6.b;
import java.util.EventListener;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.jmdns.ServiceEvent;
import javax.jmdns.ServiceInfo;
import javax.jmdns.ServiceListener;
import javax.jmdns.ServiceTypeListener;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public class ListenerStatus<T extends EventListener> {
    public static final boolean ASYNCHRONOUS = false;
    public static final boolean SYNCHRONOUS = true;
    private final T _listener;
    private final boolean _synch;

    public static class ServiceListenerStatus extends ListenerStatus<ServiceListener> {
        private static a logger = b.i(ServiceListenerStatus.class);
        private final ConcurrentMap<String, ServiceInfo> _addedServices;

        public ServiceListenerStatus(ServiceListener serviceListener, boolean z6) {
            super(serviceListener, z6);
            this._addedServices = new ConcurrentHashMap(32);
        }

        private static final boolean _sameInfo(ServiceInfo serviceInfo, ServiceInfo serviceInfo2) {
            if (serviceInfo == null || serviceInfo2 == null || !serviceInfo.equals(serviceInfo2)) {
                return false;
            }
            byte[] textBytes = serviceInfo.getTextBytes();
            byte[] textBytes2 = serviceInfo2.getTextBytes();
            if (textBytes.length != textBytes2.length) {
                return false;
            }
            for (int i7 = 0; i7 < textBytes.length; i7++) {
                if (textBytes[i7] != textBytes2[i7]) {
                    return false;
                }
            }
            return serviceInfo.hasSameAddresses(serviceInfo2);
        }

        void serviceAdded(ServiceEvent serviceEvent) {
            if (this._addedServices.putIfAbsent(serviceEvent.getName() + FileUtils.FILE_EXTENSION_SEPARATOR + serviceEvent.getType(), serviceEvent.getInfo().clone()) != null) {
                logger.l("Service Added called for a service already added: {}", serviceEvent);
                return;
            }
            getListener().serviceAdded(serviceEvent);
            ServiceInfo info = serviceEvent.getInfo();
            if (info == null || !info.hasData()) {
                return;
            }
            getListener().serviceResolved(serviceEvent);
        }

        void serviceRemoved(ServiceEvent serviceEvent) {
            String str = serviceEvent.getName() + FileUtils.FILE_EXTENSION_SEPARATOR + serviceEvent.getType();
            ConcurrentMap<String, ServiceInfo> concurrentMap = this._addedServices;
            if (concurrentMap.remove(str, concurrentMap.get(str))) {
                getListener().serviceRemoved(serviceEvent);
            } else {
                logger.l("Service Removed called for a service already removed: {}", serviceEvent);
            }
        }

        synchronized void serviceResolved(ServiceEvent serviceEvent) {
            try {
                ServiceInfo info = serviceEvent.getInfo();
                if (info == null || !info.hasData()) {
                    logger.j("Service Resolved called for an unresolved event: {}", serviceEvent);
                } else {
                    String str = serviceEvent.getName() + FileUtils.FILE_EXTENSION_SEPARATOR + serviceEvent.getType();
                    ServiceInfo serviceInfo = this._addedServices.get(str);
                    if (_sameInfo(info, serviceInfo)) {
                        logger.l("Service Resolved called for a service already resolved: {}", serviceEvent);
                    } else if (serviceInfo == null) {
                        if (this._addedServices.putIfAbsent(str, info.clone()) == null) {
                            getListener().serviceResolved(serviceEvent);
                        }
                    } else if (this._addedServices.replace(str, serviceInfo, info.clone())) {
                        getListener().serviceResolved(serviceEvent);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // javax.jmdns.impl.ListenerStatus
        public String toString() {
            StringBuilder sb = new StringBuilder(2048);
            sb.append("[Status for ");
            sb.append(getListener().toString());
            if (this._addedServices.isEmpty()) {
                sb.append(" no type event ");
            } else {
                sb.append(" (");
                Iterator<String> it = this._addedServices.keySet().iterator();
                while (it.hasNext()) {
                    sb.append(it.next() + SearchAddress.SEPARATOR);
                }
                sb.append(") ");
            }
            sb.append("]");
            return sb.toString();
        }
    }

    public static class ServiceTypeListenerStatus extends ListenerStatus<ServiceTypeListener> {
        private static a logger = b.i(ServiceTypeListenerStatus.class);
        private final ConcurrentMap<String, String> _addedTypes;

        public ServiceTypeListenerStatus(ServiceTypeListener serviceTypeListener, boolean z6) {
            super(serviceTypeListener, z6);
            this._addedTypes = new ConcurrentHashMap(32);
        }

        void serviceTypeAdded(ServiceEvent serviceEvent) {
            if (this._addedTypes.putIfAbsent(serviceEvent.getType(), serviceEvent.getType()) == null) {
                getListener().serviceTypeAdded(serviceEvent);
            } else {
                logger.v("Service Type Added called for a service type already added: {}", serviceEvent);
            }
        }

        void subTypeForServiceTypeAdded(ServiceEvent serviceEvent) {
            if (this._addedTypes.putIfAbsent(serviceEvent.getType(), serviceEvent.getType()) == null) {
                getListener().subTypeForServiceTypeAdded(serviceEvent);
            } else {
                logger.v("Service Sub Type Added called for a service sub type already added: {}", serviceEvent);
            }
        }

        @Override // javax.jmdns.impl.ListenerStatus
        public String toString() {
            StringBuilder sb = new StringBuilder(2048);
            sb.append("[Status for ");
            sb.append(getListener().toString());
            if (this._addedTypes.isEmpty()) {
                sb.append(" no type event ");
            } else {
                sb.append(" (");
                Iterator<String> it = this._addedTypes.keySet().iterator();
                while (it.hasNext()) {
                    sb.append(it.next() + SearchAddress.SEPARATOR);
                }
                sb.append(") ");
            }
            sb.append("]");
            return sb.toString();
        }
    }

    public ListenerStatus(T t6, boolean z6) {
        this._listener = t6;
        this._synch = z6;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ListenerStatus) && getListener().equals(((ListenerStatus) obj).getListener());
    }

    public T getListener() {
        return this._listener;
    }

    public int hashCode() {
        return getListener().hashCode();
    }

    public boolean isSynchronous() {
        return this._synch;
    }

    public String toString() {
        return "[Status for " + getListener().toString() + "]";
    }
}
