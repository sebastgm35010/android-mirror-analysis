package io.grpc.internal;

import com.google.common.base.Preconditions;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes7.dex */
@ThreadSafe
public final class AtomicBackoff {
    private static final Logger log = Logger.getLogger(AtomicBackoff.class.getName());
    private final String name;
    private final AtomicLong value;

    @ThreadSafe
    public final class State {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final long savedValue;

        public void backoff() {
            long j7 = this.savedValue;
            long jMax = Math.max(2 * j7, j7);
            if (AtomicBackoff.this.value.compareAndSet(this.savedValue, jMax)) {
                AtomicBackoff.log.log(Level.WARNING, "Increased {0} to {1}", new Object[]{AtomicBackoff.this.name, Long.valueOf(jMax)});
            }
        }

        public long get() {
            return this.savedValue;
        }

        private State(long j7) {
            this.savedValue = j7;
        }
    }

    public AtomicBackoff(String str, long j7) {
        AtomicLong atomicLong = new AtomicLong();
        this.value = atomicLong;
        Preconditions.checkArgument(j7 > 0, "value must be positive");
        this.name = str;
        atomicLong.set(j7);
    }

    public State getState() {
        return new State(this.value.get());
    }
}
