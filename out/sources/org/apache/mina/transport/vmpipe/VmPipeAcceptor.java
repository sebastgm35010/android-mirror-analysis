package org.apache.mina.transport.vmpipe;

import java.io.IOException;
import java.net.SocketAddress;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import org.apache.mina.core.future.IoFuture;
import org.apache.mina.core.service.AbstractIoAcceptor;
import org.apache.mina.core.service.TransportMetadata;
import org.apache.mina.core.session.IdleStatusChecker;
import org.apache.mina.core.session.IoSession;

/* JADX INFO: loaded from: classes8.dex */
public final class VmPipeAcceptor extends AbstractIoAcceptor {
    static final Map<VmPipeAddress, VmPipe> boundHandlers = new HashMap();
    private IdleStatusChecker idleChecker;

    public VmPipeAcceptor() {
        this(null);
    }

    @Override // org.apache.mina.core.service.AbstractIoAcceptor
    protected Set<SocketAddress> bindInternal(List<? extends SocketAddress> list) throws IOException {
        HashSet<SocketAddress> hashSet = new HashSet();
        synchronized (boundHandlers) {
            try {
                Iterator<? extends SocketAddress> it = list.iterator();
                while (it.hasNext()) {
                    VmPipeAddress vmPipeAddress = (VmPipeAddress) it.next();
                    if (vmPipeAddress == null || vmPipeAddress.getPort() == 0) {
                        int i7 = 10000;
                        while (true) {
                            if (i7 >= Integer.MAX_VALUE) {
                                vmPipeAddress = null;
                                break;
                            }
                            VmPipeAddress vmPipeAddress2 = new VmPipeAddress(i7);
                            if (!boundHandlers.containsKey(vmPipeAddress2) && !hashSet.contains(vmPipeAddress2)) {
                                vmPipeAddress = vmPipeAddress2;
                                break;
                            }
                            i7++;
                        }
                        if (vmPipeAddress == null) {
                            throw new IOException("No port available.");
                        }
                    } else {
                        if (vmPipeAddress.getPort() < 0) {
                            throw new IOException("Bind port number must be 0 or above.");
                        }
                        if (boundHandlers.containsKey(vmPipeAddress)) {
                            throw new IOException("Address already bound: " + vmPipeAddress);
                        }
                    }
                    hashSet.add(vmPipeAddress);
                }
                for (SocketAddress socketAddress : hashSet) {
                    VmPipeAddress vmPipeAddress3 = (VmPipeAddress) socketAddress;
                    Map<VmPipeAddress, VmPipe> map = boundHandlers;
                    if (map.containsKey(vmPipeAddress3)) {
                        Iterator it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            boundHandlers.remove((SocketAddress) it2.next());
                        }
                        throw new IOException("Duplicate local address: " + socketAddress);
                    }
                    map.put(vmPipeAddress3, new VmPipe(this, vmPipeAddress3, getHandler(), getListeners()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hashSet;
    }

    @Override // org.apache.mina.core.service.AbstractIoService
    protected void dispose0() throws Exception {
        this.idleChecker.getNotifyingTask().cancel();
        unbind();
    }

    void doFinishSessionInitialization(IoSession ioSession, IoFuture ioFuture) {
        initSession(ioSession, ioFuture, null);
    }

    @Override // org.apache.mina.core.service.IoService
    public TransportMetadata getTransportMetadata() {
        return VmPipeSession.METADATA;
    }

    @Override // org.apache.mina.core.service.IoAcceptor
    public IoSession newSession(SocketAddress socketAddress, SocketAddress socketAddress2) {
        throw new UnsupportedOperationException();
    }

    public void setDefaultLocalAddress(VmPipeAddress vmPipeAddress) {
        super.setDefaultLocalAddress((SocketAddress) vmPipeAddress);
    }

    @Override // org.apache.mina.core.service.AbstractIoAcceptor
    protected void unbind0(List<? extends SocketAddress> list) {
        synchronized (boundHandlers) {
            try {
                Iterator<? extends SocketAddress> it = list.iterator();
                while (it.hasNext()) {
                    boundHandlers.remove(it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public VmPipeAcceptor(Executor executor) {
        super(new DefaultVmPipeSessionConfig(), executor);
        IdleStatusChecker idleStatusChecker = new IdleStatusChecker();
        this.idleChecker = idleStatusChecker;
        executeWorker(idleStatusChecker.getNotifyingTask(), "idleStatusChecker");
    }

    @Override // org.apache.mina.core.service.AbstractIoAcceptor, org.apache.mina.core.service.IoAcceptor
    public VmPipeAddress getDefaultLocalAddress() {
        return (VmPipeAddress) super.getDefaultLocalAddress();
    }

    @Override // org.apache.mina.core.service.AbstractIoAcceptor, org.apache.mina.core.service.IoAcceptor
    public VmPipeAddress getLocalAddress() {
        return (VmPipeAddress) super.getLocalAddress();
    }

    @Override // org.apache.mina.core.service.IoService
    public VmPipeSessionConfig getSessionConfig() {
        return (VmPipeSessionConfig) this.sessionConfig;
    }
}
