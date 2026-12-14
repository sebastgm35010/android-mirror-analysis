package rx.internal.schedulers;

import java.util.concurrent.TimeUnit;
import rx.Scheduler;
import rx.Subscription;
import rx.functions.Action0;
import rx.internal.subscriptions.SequentialSubscription;

/* JADX INFO: loaded from: classes8.dex */
public final class SchedulePeriodicHelper {
    public static final long CLOCK_DRIFT_TOLERANCE_NANOS = TimeUnit.MINUTES.toNanos(Long.getLong("rx.scheduler.drift-tolerance", 15).longValue());

    public interface NowNanoSupplier {
        long nowNanos();
    }

    private SchedulePeriodicHelper() {
        throw new IllegalStateException("No instances!");
    }

    public static Subscription schedulePeriodically(Scheduler.Worker worker, Action0 action0, long j7, long j8, TimeUnit timeUnit, NowNanoSupplier nowNanoSupplier) {
        long nanos = timeUnit.toNanos(j8);
        long jNowNanos = nowNanoSupplier != null ? nowNanoSupplier.nowNanos() : TimeUnit.MILLISECONDS.toNanos(worker.now());
        long nanos2 = timeUnit.toNanos(j7) + jNowNanos;
        SequentialSubscription sequentialSubscription = new SequentialSubscription();
        SequentialSubscription sequentialSubscription2 = new SequentialSubscription(sequentialSubscription);
        sequentialSubscription.replace(worker.schedule(new Action0(jNowNanos, nanos2, action0, sequentialSubscription2, nowNanoSupplier, worker, nanos) { // from class: rx.internal.schedulers.SchedulePeriodicHelper.1
            long count;
            long lastNowNanos;
            long startInNanos;
            final /* synthetic */ Action0 val$action;
            final /* synthetic */ long val$firstNowNanos;
            final /* synthetic */ long val$firstStartInNanos;
            final /* synthetic */ SequentialSubscription val$mas;
            final /* synthetic */ NowNanoSupplier val$nowNanoSupplier;
            final /* synthetic */ long val$periodInNanos;
            final /* synthetic */ Scheduler.Worker val$worker;

            {
                this.val$firstNowNanos = jNowNanos;
                this.val$firstStartInNanos = nanos2;
                this.val$action = action0;
                this.val$mas = sequentialSubscription2;
                this.val$nowNanoSupplier = nowNanoSupplier;
                this.val$worker = worker;
                this.val$periodInNanos = nanos;
                this.lastNowNanos = jNowNanos;
                this.startInNanos = nanos2;
            }

            /* JADX WARN: Code duplicated, block: B:14:0x0041  */
            @Override // rx.functions.Action0
            public void call() {
                long j9;
                this.val$action.call();
                if (this.val$mas.isUnsubscribed()) {
                    return;
                }
                NowNanoSupplier nowNanoSupplier2 = this.val$nowNanoSupplier;
                long jNowNanos2 = nowNanoSupplier2 != null ? nowNanoSupplier2.nowNanos() : TimeUnit.MILLISECONDS.toNanos(this.val$worker.now());
                long j10 = SchedulePeriodicHelper.CLOCK_DRIFT_TOLERANCE_NANOS;
                long j11 = jNowNanos2 + j10;
                long j12 = this.lastNowNanos;
                if (j11 >= j12) {
                    long j13 = this.val$periodInNanos;
                    if (jNowNanos2 >= j12 + j13 + j10) {
                        long j14 = this.val$periodInNanos;
                        long j15 = jNowNanos2 + j14;
                        long j16 = this.count + 1;
                        this.count = j16;
                        this.startInNanos = j15 - (j14 * j16);
                        j9 = j15;
                    } else {
                        long j17 = this.startInNanos;
                        long j18 = this.count + 1;
                        this.count = j18;
                        j9 = j17 + (j18 * j13);
                    }
                } else {
                    long j19 = this.val$periodInNanos;
                    long j110 = jNowNanos2 + j19;
                    long j111 = this.count + 1;
                    this.count = j111;
                    this.startInNanos = j110 - (j19 * j111);
                    j9 = j110;
                }
                this.lastNowNanos = jNowNanos2;
                this.val$mas.replace(this.val$worker.schedule(this, j9 - jNowNanos2, TimeUnit.NANOSECONDS));
            }
        }, j7, timeUnit));
        return sequentialSubscription2;
    }
}
