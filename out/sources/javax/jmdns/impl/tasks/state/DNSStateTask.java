package javax.jmdns.impl.tasks.state;

import i6.a;
import i6.b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.jmdns.ServiceInfo;
import javax.jmdns.impl.DNSOutgoing;
import javax.jmdns.impl.DNSStatefulObject;
import javax.jmdns.impl.JmDNSImpl;
import javax.jmdns.impl.ServiceInfoImpl;
import javax.jmdns.impl.constants.DNSConstants;
import javax.jmdns.impl.constants.DNSState;
import javax.jmdns.impl.tasks.DNSTask;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DNSStateTask extends DNSTask {
    private DNSState _taskState;
    private final int _ttl;
    static a logger = b.i(DNSStateTask.class);
    private static int _defaultTTL = DNSConstants.DNS_TTL;

    public DNSStateTask(JmDNSImpl jmDNSImpl, int i7) {
        super(jmDNSImpl);
        this._taskState = null;
        this._ttl = i7;
    }

    public static int defaultTTL() {
        return _defaultTTL;
    }

    public static void setDefaultTTL(int i7) {
        _defaultTTL = i7;
    }

    protected void advanceObjectsState(List<DNSStatefulObject> list) {
        if (list != null) {
            for (DNSStatefulObject dNSStatefulObject : list) {
                synchronized (dNSStatefulObject) {
                    dNSStatefulObject.advanceState(this);
                }
            }
        }
    }

    protected abstract void advanceTask();

    protected void associate(DNSState dNSState) {
        synchronized (getDns()) {
            getDns().associateWithTask(this, dNSState);
        }
        Iterator<ServiceInfo> it = getDns().getServices().values().iterator();
        while (it.hasNext()) {
            ((ServiceInfoImpl) it.next()).associateWithTask(this, dNSState);
        }
    }

    protected abstract DNSOutgoing buildOutgoingForDNS(DNSOutgoing dNSOutgoing) throws IOException;

    protected abstract DNSOutgoing buildOutgoingForInfo(ServiceInfoImpl serviceInfoImpl, DNSOutgoing dNSOutgoing) throws IOException;

    protected abstract boolean checkRunCondition();

    protected abstract DNSOutgoing createOugoing();

    public int getTTL() {
        return this._ttl;
    }

    public abstract String getTaskDescription();

    protected DNSState getTaskState() {
        return this._taskState;
    }

    protected abstract void recoverTask(Throwable th);

    protected void removeAssociation() {
        synchronized (getDns()) {
            getDns().removeAssociationWithTask(this);
        }
        Iterator<ServiceInfo> it = getDns().getServices().values().iterator();
        while (it.hasNext()) {
            ((ServiceInfoImpl) it.next()).removeAssociationWithTask(this);
        }
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        DNSOutgoing dNSOutgoingCreateOugoing = createOugoing();
        try {
            if (!checkRunCondition()) {
                cancel();
                return;
            }
            List<DNSStatefulObject> arrayList = new ArrayList<>();
            synchronized (getDns()) {
                try {
                    if (getDns().isAssociatedWithTask(this, getTaskState())) {
                        logger.t("{}.run() JmDNS {} {}", getName(), getTaskDescription(), getDns().getName());
                        arrayList.add(getDns());
                        dNSOutgoingCreateOugoing = buildOutgoingForDNS(dNSOutgoingCreateOugoing);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator<ServiceInfo> it = getDns().getServices().values().iterator();
            while (it.hasNext()) {
                ServiceInfoImpl serviceInfoImpl = (ServiceInfoImpl) it.next();
                synchronized (serviceInfoImpl) {
                    try {
                        if (serviceInfoImpl.isAssociatedWithTask(this, getTaskState())) {
                            logger.t("{}.run() JmDNS {} {}", getName(), getTaskDescription(), serviceInfoImpl.getQualifiedName());
                            arrayList.add(serviceInfoImpl);
                            dNSOutgoingCreateOugoing = buildOutgoingForInfo(serviceInfoImpl, dNSOutgoingCreateOugoing);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            if (dNSOutgoingCreateOugoing.isEmpty()) {
                advanceObjectsState(arrayList);
                cancel();
            } else {
                logger.t("{}.run() JmDNS {} #{}", getName(), getTaskDescription(), getTaskState());
                getDns().send(dNSOutgoingCreateOugoing);
                advanceObjectsState(arrayList);
                advanceTask();
            }
        } catch (Throwable th3) {
            logger.d("{}.run() exception ", getName(), th3);
            recoverTask(th3);
        }
    }

    protected void setTaskState(DNSState dNSState) {
        this._taskState = dNSState;
    }
}
