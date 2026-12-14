package org.apache.mina.core.service;

import com.mapbox.search.result.SearchAddress;
import java.io.IOException;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import org.apache.mina.core.RuntimeIoException;
import org.apache.mina.core.session.IoSessionConfig;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractIoAcceptor extends AbstractIoService implements IoAcceptor {
    protected final Object bindLock;
    private final Set<SocketAddress> boundAddresses;
    private final List<SocketAddress> defaultLocalAddresses;
    private boolean disconnectOnUnbind;
    private final List<SocketAddress> unmodifiableDefaultLocalAddresses;

    public static class AcceptorOperationFuture extends AbstractIoService.ServiceOperationFuture {
        private final List<SocketAddress> localAddresses;

        public AcceptorOperationFuture(List<? extends SocketAddress> list) {
            this.localAddresses = new ArrayList(list);
        }

        public final List<SocketAddress> getLocalAddresses() {
            return Collections.unmodifiableList(this.localAddresses);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("Acceptor operation : ");
            List<SocketAddress> list = this.localAddresses;
            if (list != null) {
                boolean z6 = true;
                for (SocketAddress socketAddress : list) {
                    if (z6) {
                        z6 = false;
                    } else {
                        sb.append(SearchAddress.SEPARATOR);
                    }
                    sb.append(socketAddress);
                }
            }
            return sb.toString();
        }
    }

    protected AbstractIoAcceptor(IoSessionConfig ioSessionConfig, Executor executor) {
        super(ioSessionConfig, executor);
        ArrayList arrayList = new ArrayList();
        this.defaultLocalAddresses = arrayList;
        this.unmodifiableDefaultLocalAddresses = Collections.unmodifiableList(arrayList);
        this.boundAddresses = new HashSet();
        this.disconnectOnUnbind = true;
        this.bindLock = new Object();
        arrayList.add(null);
    }

    private void checkAddressType(SocketAddress socketAddress) {
        if (socketAddress == null || getTransportMetadata().getAddressType().isAssignableFrom(socketAddress.getClass())) {
            return;
        }
        throw new IllegalArgumentException("localAddress type: " + socketAddress.getClass().getSimpleName() + " (expected: " + getTransportMetadata().getAddressType().getSimpleName() + ")");
    }

    @Override // org.apache.mina.core.service.IoAcceptor
    public final void bind() throws IOException {
        bind(getDefaultLocalAddresses());
    }

    protected abstract Set<SocketAddress> bindInternal(List<? extends SocketAddress> list) throws Exception;

    @Override // org.apache.mina.core.service.IoAcceptor
    public SocketAddress getDefaultLocalAddress() {
        if (this.defaultLocalAddresses.isEmpty()) {
            return null;
        }
        return this.defaultLocalAddresses.iterator().next();
    }

    @Override // org.apache.mina.core.service.IoAcceptor
    public final List<SocketAddress> getDefaultLocalAddresses() {
        return this.unmodifiableDefaultLocalAddresses;
    }

    @Override // org.apache.mina.core.service.IoAcceptor
    public SocketAddress getLocalAddress() {
        Set<SocketAddress> localAddresses = getLocalAddresses();
        if (localAddresses.isEmpty()) {
            return null;
        }
        return localAddresses.iterator().next();
    }

    @Override // org.apache.mina.core.service.IoAcceptor
    public final Set<SocketAddress> getLocalAddresses() {
        HashSet hashSet = new HashSet();
        synchronized (this.boundAddresses) {
            hashSet.addAll(this.boundAddresses);
        }
        return hashSet;
    }

    @Override // org.apache.mina.core.service.IoAcceptor
    public final boolean isCloseOnDeactivation() {
        return this.disconnectOnUnbind;
    }

    @Override // org.apache.mina.core.service.IoAcceptor
    public final void setCloseOnDeactivation(boolean z6) {
        this.disconnectOnUnbind = z6;
    }

    @Override // org.apache.mina.core.service.IoAcceptor
    public final void setDefaultLocalAddress(SocketAddress socketAddress) {
        setDefaultLocalAddresses(socketAddress, new SocketAddress[0]);
    }

    @Override // org.apache.mina.core.service.IoAcceptor
    public final void setDefaultLocalAddresses(List<? extends SocketAddress> list) {
        if (list == null) {
            throw new IllegalArgumentException("localAddresses");
        }
        setDefaultLocalAddresses((Iterable<? extends SocketAddress>) list);
    }

    public String toString() {
        String str;
        TransportMetadata transportMetadata = getTransportMetadata();
        StringBuilder sb = new StringBuilder();
        sb.append('(');
        sb.append(transportMetadata.getProviderName());
        sb.append(' ');
        sb.append(transportMetadata.getName());
        sb.append(" acceptor: ");
        if (isActive()) {
            str = "localAddress(es): " + getLocalAddresses() + ", managedSessionCount: " + getManagedSessionCount();
        } else {
            str = "not bound";
        }
        sb.append(str);
        sb.append(')');
        return sb.toString();
    }

    @Override // org.apache.mina.core.service.IoAcceptor
    public final void unbind() {
        unbind(getLocalAddresses());
    }

    protected abstract void unbind0(List<? extends SocketAddress> list) throws Exception;

    @Override // org.apache.mina.core.service.IoAcceptor
    public final void bind(SocketAddress socketAddress) throws IOException {
        if (socketAddress == null) {
            throw new IllegalArgumentException("localAddress");
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(socketAddress);
        bind(arrayList);
    }

    @Override // org.apache.mina.core.service.IoAcceptor
    public final void unbind(SocketAddress socketAddress) {
        if (socketAddress == null) {
            throw new IllegalArgumentException("localAddress");
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(socketAddress);
        unbind(arrayList);
    }

    @Override // org.apache.mina.core.service.IoAcceptor
    public final void setDefaultLocalAddresses(Iterable<? extends SocketAddress> iterable) {
        if (iterable != null) {
            synchronized (this.bindLock) {
                synchronized (this.boundAddresses) {
                    try {
                        if (this.boundAddresses.isEmpty()) {
                            ArrayList arrayList = new ArrayList();
                            for (SocketAddress socketAddress : iterable) {
                                checkAddressType(socketAddress);
                                arrayList.add(socketAddress);
                            }
                            if (!arrayList.isEmpty()) {
                                this.defaultLocalAddresses.clear();
                                this.defaultLocalAddresses.addAll(arrayList);
                            } else {
                                throw new IllegalArgumentException("empty localAddresses");
                            }
                        } else {
                            throw new IllegalStateException("localAddress can't be set while the acceptor is bound.");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return;
        }
        throw new IllegalArgumentException("localAddresses");
    }

    @Override // org.apache.mina.core.service.IoAcceptor
    public final void bind(SocketAddress... socketAddressArr) throws IOException {
        if (socketAddressArr != null && socketAddressArr.length != 0) {
            ArrayList arrayList = new ArrayList(2);
            for (SocketAddress socketAddress : socketAddressArr) {
                arrayList.add(socketAddress);
            }
            bind(arrayList);
            return;
        }
        bind(getDefaultLocalAddresses());
    }

    @Override // org.apache.mina.core.service.IoAcceptor
    public final void unbind(SocketAddress socketAddress, SocketAddress... socketAddressArr) {
        if (socketAddress == null) {
            throw new IllegalArgumentException("firstLocalAddress");
        }
        if (socketAddressArr != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(socketAddress);
            Collections.addAll(arrayList, socketAddressArr);
            unbind(arrayList);
            return;
        }
        throw new IllegalArgumentException("otherLocalAddresses");
    }

    @Override // org.apache.mina.core.service.IoAcceptor
    public final void bind(SocketAddress socketAddress, SocketAddress... socketAddressArr) throws IOException {
        if (socketAddress == null) {
            bind(getDefaultLocalAddresses());
        }
        if (socketAddressArr != null && socketAddressArr.length != 0) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(socketAddress);
            for (SocketAddress socketAddress2 : socketAddressArr) {
                arrayList.add(socketAddress2);
            }
            bind(arrayList);
            return;
        }
        bind(getDefaultLocalAddresses());
    }

    @Override // org.apache.mina.core.service.IoAcceptor
    public final void unbind(Iterable<? extends SocketAddress> iterable) {
        if (iterable != null) {
            synchronized (this.bindLock) {
                synchronized (this.boundAddresses) {
                    if (this.boundAddresses.isEmpty()) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    boolean z6 = false;
                    int i7 = 0;
                    for (SocketAddress socketAddress : iterable) {
                        i7++;
                        if (socketAddress != null && this.boundAddresses.contains(socketAddress)) {
                            arrayList.add(socketAddress);
                        }
                    }
                    if (i7 != 0) {
                        if (!arrayList.isEmpty()) {
                            try {
                                unbind0(arrayList);
                                this.boundAddresses.removeAll(arrayList);
                                if (this.boundAddresses.isEmpty()) {
                                    z6 = true;
                                }
                            } catch (RuntimeException e7) {
                                throw e7;
                            } catch (Exception e8) {
                                throw new RuntimeIoException("Failed to unbind from: " + getLocalAddresses(), e8);
                            }
                        }
                        if (z6) {
                            getListeners().fireServiceDeactivated();
                            return;
                        }
                        return;
                    }
                    throw new IllegalArgumentException("localAddresses is empty.");
                }
            }
        }
        throw new IllegalArgumentException("localAddresses");
    }

    @Override // org.apache.mina.core.service.IoAcceptor
    public final void bind(Iterable<? extends SocketAddress> iterable) throws IOException {
        boolean zIsEmpty;
        if (isDisposing()) {
            throw new IllegalStateException("The Accpetor disposed is being disposed.");
        }
        if (iterable != null) {
            ArrayList arrayList = new ArrayList();
            for (SocketAddress socketAddress : iterable) {
                checkAddressType(socketAddress);
                arrayList.add(socketAddress);
            }
            if (!arrayList.isEmpty()) {
                synchronized (this.bindLock) {
                    synchronized (this.boundAddresses) {
                        zIsEmpty = this.boundAddresses.isEmpty();
                    }
                    if (getHandler() != null) {
                        try {
                            try {
                                try {
                                    Set<SocketAddress> setBindInternal = bindInternal(arrayList);
                                    synchronized (this.boundAddresses) {
                                        try {
                                            this.boundAddresses.addAll(setBindInternal);
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                } catch (Exception e7) {
                                    throw new RuntimeIoException("Failed to bind to: " + getLocalAddresses(), e7);
                                }
                            } catch (IOException e8) {
                                throw e8;
                            }
                        } catch (RuntimeException e9) {
                            throw e9;
                        }
                    } else {
                        throw new IllegalStateException("handler is not set.");
                    }
                }
                if (zIsEmpty) {
                    getListeners().fireServiceActivated();
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("localAddresses is empty.");
        }
        throw new IllegalArgumentException("localAddresses");
    }

    @Override // org.apache.mina.core.service.IoAcceptor
    public final void setDefaultLocalAddresses(SocketAddress socketAddress, SocketAddress... socketAddressArr) {
        if (socketAddressArr == null) {
            socketAddressArr = new SocketAddress[0];
        }
        ArrayList arrayList = new ArrayList(socketAddressArr.length + 1);
        arrayList.add(socketAddress);
        for (SocketAddress socketAddress2 : socketAddressArr) {
            arrayList.add(socketAddress2);
        }
        setDefaultLocalAddresses((Iterable<? extends SocketAddress>) arrayList);
    }
}
