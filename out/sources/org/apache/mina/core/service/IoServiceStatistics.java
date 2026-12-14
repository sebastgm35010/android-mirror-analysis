package org.apache.mina.core.service;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes8.dex */
public class IoServiceStatistics {
    private double largestReadBytesThroughput;
    private double largestReadMessagesThroughput;
    private double largestWrittenBytesThroughput;
    private double largestWrittenMessagesThroughput;
    private long lastReadBytes;
    private long lastReadMessages;
    private long lastReadTime;
    private long lastThroughputCalculationTime;
    private long lastWriteTime;
    private long lastWrittenBytes;
    private long lastWrittenMessages;
    private long readBytes;
    private double readBytesThroughput;
    private long readMessages;
    private double readMessagesThroughput;
    private int scheduledWriteBytes;
    private int scheduledWriteMessages;
    private AbstractIoService service;
    private final AtomicInteger throughputCalculationInterval = new AtomicInteger(3);
    private final Lock throughputCalculationLock = new ReentrantLock();
    private long writtenBytes;
    private double writtenBytesThroughput;
    private long writtenMessages;
    private double writtenMessagesThroughput;

    public IoServiceStatistics(AbstractIoService abstractIoService) {
        this.service = abstractIoService;
    }

    private void resetThroughput() {
        if (this.service.getManagedSessionCount() == 0) {
            this.readBytesThroughput = 0.0d;
            this.writtenBytesThroughput = 0.0d;
            this.readMessagesThroughput = 0.0d;
            this.writtenMessagesThroughput = 0.0d;
        }
    }

    public final void decreaseScheduledWriteMessages() {
        this.throughputCalculationLock.lock();
        try {
            this.scheduledWriteMessages--;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final long getCumulativeManagedSessionCount() {
        return this.service.getListeners().getCumulativeManagedSessionCount();
    }

    public final int getLargestManagedSessionCount() {
        return this.service.getListeners().getLargestManagedSessionCount();
    }

    public final double getLargestReadBytesThroughput() {
        this.throughputCalculationLock.lock();
        try {
            return this.largestReadBytesThroughput;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final double getLargestReadMessagesThroughput() {
        this.throughputCalculationLock.lock();
        try {
            return this.largestReadMessagesThroughput;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final double getLargestWrittenBytesThroughput() {
        this.throughputCalculationLock.lock();
        try {
            return this.largestWrittenBytesThroughput;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final double getLargestWrittenMessagesThroughput() {
        this.throughputCalculationLock.lock();
        try {
            return this.largestWrittenMessagesThroughput;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final long getLastIoTime() {
        this.throughputCalculationLock.lock();
        try {
            return Math.max(this.lastReadTime, this.lastWriteTime);
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final long getLastReadTime() {
        this.throughputCalculationLock.lock();
        try {
            return this.lastReadTime;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final long getLastWriteTime() {
        this.throughputCalculationLock.lock();
        try {
            return this.lastWriteTime;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final long getReadBytes() {
        this.throughputCalculationLock.lock();
        try {
            return this.readBytes;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final double getReadBytesThroughput() {
        this.throughputCalculationLock.lock();
        try {
            resetThroughput();
            return this.readBytesThroughput;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final long getReadMessages() {
        this.throughputCalculationLock.lock();
        try {
            return this.readMessages;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final double getReadMessagesThroughput() {
        this.throughputCalculationLock.lock();
        try {
            resetThroughput();
            return this.readMessagesThroughput;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final int getScheduledWriteBytes() {
        this.throughputCalculationLock.lock();
        try {
            return this.scheduledWriteBytes;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final int getScheduledWriteMessages() {
        this.throughputCalculationLock.lock();
        try {
            return this.scheduledWriteMessages;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final int getThroughputCalculationInterval() {
        return this.throughputCalculationInterval.get();
    }

    public final long getThroughputCalculationIntervalInMillis() {
        return ((long) this.throughputCalculationInterval.get()) * 1000;
    }

    public final long getWrittenBytes() {
        this.throughputCalculationLock.lock();
        try {
            return this.writtenBytes;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final double getWrittenBytesThroughput() {
        this.throughputCalculationLock.lock();
        try {
            resetThroughput();
            return this.writtenBytesThroughput;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final long getWrittenMessages() {
        this.throughputCalculationLock.lock();
        try {
            return this.writtenMessages;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final double getWrittenMessagesThroughput() {
        this.throughputCalculationLock.lock();
        try {
            resetThroughput();
            return this.writtenMessagesThroughput;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final void increaseReadBytes(long j7, long j8) {
        this.throughputCalculationLock.lock();
        try {
            this.readBytes += j7;
            this.lastReadTime = j8;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final void increaseReadMessages(long j7) {
        this.throughputCalculationLock.lock();
        try {
            this.readMessages++;
            this.lastReadTime = j7;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final void increaseScheduledWriteBytes(int i7) {
        this.throughputCalculationLock.lock();
        try {
            this.scheduledWriteBytes += i7;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final void increaseScheduledWriteMessages() {
        this.throughputCalculationLock.lock();
        try {
            this.scheduledWriteMessages++;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final void increaseWrittenBytes(int i7, long j7) {
        this.throughputCalculationLock.lock();
        try {
            this.writtenBytes += (long) i7;
            this.lastWriteTime = j7;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final void increaseWrittenMessages(long j7) {
        this.throughputCalculationLock.lock();
        try {
            this.writtenMessages++;
            this.lastWriteTime = j7;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    protected final void setLastReadTime(long j7) {
        this.throughputCalculationLock.lock();
        try {
            this.lastReadTime = j7;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    protected void setLastThroughputCalculationTime(long j7) {
        this.throughputCalculationLock.lock();
        try {
            this.lastThroughputCalculationTime = j7;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    protected final void setLastWriteTime(long j7) {
        this.throughputCalculationLock.lock();
        try {
            this.lastWriteTime = j7;
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }

    public final void setThroughputCalculationInterval(int i7) {
        if (i7 >= 0) {
            this.throughputCalculationInterval.set(i7);
            return;
        }
        throw new IllegalArgumentException("throughputCalculationInterval: " + i7);
    }

    public void updateThroughput(long j7) {
        this.throughputCalculationLock.lock();
        try {
            int i7 = (int) (j7 - this.lastThroughputCalculationTime);
            long throughputCalculationIntervalInMillis = getThroughputCalculationIntervalInMillis();
            if (throughputCalculationIntervalInMillis != 0 && i7 >= throughputCalculationIntervalInMillis) {
                long j8 = this.readBytes;
                long j9 = this.writtenBytes;
                long j10 = this.readMessages;
                long j11 = this.writtenMessages;
                double d7 = i7;
                double d8 = ((j8 - this.lastReadBytes) * 1000.0d) / d7;
                this.readBytesThroughput = d8;
                double d9 = ((j9 - this.lastWrittenBytes) * 1000.0d) / d7;
                this.writtenBytesThroughput = d9;
                double d10 = ((j10 - this.lastReadMessages) * 1000.0d) / d7;
                this.readMessagesThroughput = d10;
                double d11 = ((j11 - this.lastWrittenMessages) * 1000.0d) / d7;
                this.writtenMessagesThroughput = d11;
                if (d8 > this.largestReadBytesThroughput) {
                    this.largestReadBytesThroughput = d8;
                }
                if (d9 > this.largestWrittenBytesThroughput) {
                    this.largestWrittenBytesThroughput = d9;
                }
                if (d10 > this.largestReadMessagesThroughput) {
                    this.largestReadMessagesThroughput = d10;
                }
                if (d11 > this.largestWrittenMessagesThroughput) {
                    this.largestWrittenMessagesThroughput = d11;
                }
                this.lastReadBytes = j8;
                this.lastWrittenBytes = j9;
                this.lastReadMessages = j10;
                this.lastWrittenMessages = j11;
                this.lastThroughputCalculationTime = j7;
            }
        } finally {
            this.throughputCalculationLock.unlock();
        }
    }
}
