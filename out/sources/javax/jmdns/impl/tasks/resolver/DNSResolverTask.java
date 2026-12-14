package javax.jmdns.impl.tasks.resolver;

import i6.a;
import i6.b;
import java.io.IOException;
import java.util.Timer;
import javax.jmdns.impl.DNSOutgoing;
import javax.jmdns.impl.JmDNSImpl;
import javax.jmdns.impl.tasks.DNSTask;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DNSResolverTask extends DNSTask {
    private static a logger = b.i(DNSResolverTask.class);
    protected int _count;

    public DNSResolverTask(JmDNSImpl jmDNSImpl) {
        super(jmDNSImpl);
        this._count = 0;
    }

    protected abstract DNSOutgoing addAnswers(DNSOutgoing dNSOutgoing) throws IOException;

    protected abstract DNSOutgoing addQuestions(DNSOutgoing dNSOutgoing) throws IOException;

    protected abstract String description();

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        try {
            if (!getDns().isCanceling() && !getDns().isCanceled()) {
                int i7 = this._count;
                this._count = i7 + 1;
                if (i7 >= 3) {
                    cancel();
                    return;
                }
                logger.a("{}.run() JmDNS {}", getName(), description());
                DNSOutgoing dNSOutgoingAddQuestions = addQuestions(new DNSOutgoing(0));
                if (getDns().isAnnounced()) {
                    dNSOutgoingAddQuestions = addAnswers(dNSOutgoingAddQuestions);
                }
                if (dNSOutgoingAddQuestions.isEmpty()) {
                    return;
                }
                getDns().send(dNSOutgoingAddQuestions);
                return;
            }
            cancel();
        } catch (Throwable th) {
            logger.d("{}.run() exception ", getName(), th);
            getDns().recover();
        }
    }

    @Override // javax.jmdns.impl.tasks.DNSTask
    public void start(Timer timer) {
        if (getDns().isCanceling() || getDns().isCanceled()) {
            return;
        }
        timer.schedule(this, 225L, 225L);
    }

    @Override // javax.jmdns.impl.tasks.DNSTask
    public String toString() {
        return super.toString() + " count: " + this._count;
    }
}
