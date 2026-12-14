package org.apache.mina.core.session;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractIoSessionConfig implements IoSessionConfig {
    private int idleTimeForBoth;
    private int idleTimeForRead;
    private int idleTimeForWrite;
    private boolean useReadOperation;
    private int minReadBufferSize = 64;
    private int readBufferSize = 2048;
    private int maxReadBufferSize = 65536;
    private int writeTimeout = 60;
    private int throughputCalculationInterval = 3;

    protected AbstractIoSessionConfig() {
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public final int getBothIdleTime() {
        return getIdleTime(IdleStatus.BOTH_IDLE);
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public final long getBothIdleTimeInMillis() {
        return getIdleTimeInMillis(IdleStatus.BOTH_IDLE);
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public int getIdleTime(IdleStatus idleStatus) {
        if (idleStatus == IdleStatus.BOTH_IDLE) {
            return this.idleTimeForBoth;
        }
        if (idleStatus == IdleStatus.READER_IDLE) {
            return this.idleTimeForRead;
        }
        if (idleStatus == IdleStatus.WRITER_IDLE) {
            return this.idleTimeForWrite;
        }
        throw new IllegalArgumentException("Unknown idle status: " + idleStatus);
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public long getIdleTimeInMillis(IdleStatus idleStatus) {
        return ((long) getIdleTime(idleStatus)) * 1000;
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public int getMaxReadBufferSize() {
        return this.maxReadBufferSize;
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public int getMinReadBufferSize() {
        return this.minReadBufferSize;
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public int getReadBufferSize() {
        return this.readBufferSize;
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public final int getReaderIdleTime() {
        return getIdleTime(IdleStatus.READER_IDLE);
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public final long getReaderIdleTimeInMillis() {
        return getIdleTimeInMillis(IdleStatus.READER_IDLE);
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public int getThroughputCalculationInterval() {
        return this.throughputCalculationInterval;
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public long getThroughputCalculationIntervalInMillis() {
        return ((long) this.throughputCalculationInterval) * 1000;
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public int getWriteTimeout() {
        return this.writeTimeout;
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public long getWriteTimeoutInMillis() {
        return ((long) this.writeTimeout) * 1000;
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public final int getWriterIdleTime() {
        return getIdleTime(IdleStatus.WRITER_IDLE);
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public final long getWriterIdleTimeInMillis() {
        return getIdleTimeInMillis(IdleStatus.WRITER_IDLE);
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public boolean isUseReadOperation() {
        return this.useReadOperation;
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public void setAll(IoSessionConfig ioSessionConfig) {
        if (ioSessionConfig == null) {
            throw new IllegalArgumentException("config");
        }
        setReadBufferSize(ioSessionConfig.getReadBufferSize());
        setMinReadBufferSize(ioSessionConfig.getMinReadBufferSize());
        setMaxReadBufferSize(ioSessionConfig.getMaxReadBufferSize());
        IdleStatus idleStatus = IdleStatus.BOTH_IDLE;
        setIdleTime(idleStatus, ioSessionConfig.getIdleTime(idleStatus));
        IdleStatus idleStatus2 = IdleStatus.READER_IDLE;
        setIdleTime(idleStatus2, ioSessionConfig.getIdleTime(idleStatus2));
        IdleStatus idleStatus3 = IdleStatus.WRITER_IDLE;
        setIdleTime(idleStatus3, ioSessionConfig.getIdleTime(idleStatus3));
        setWriteTimeout(ioSessionConfig.getWriteTimeout());
        setUseReadOperation(ioSessionConfig.isUseReadOperation());
        setThroughputCalculationInterval(ioSessionConfig.getThroughputCalculationInterval());
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public void setBothIdleTime(int i7) {
        setIdleTime(IdleStatus.BOTH_IDLE, i7);
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public void setIdleTime(IdleStatus idleStatus, int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("Illegal idle time: " + i7);
        }
        if (idleStatus == IdleStatus.BOTH_IDLE) {
            this.idleTimeForBoth = i7;
            return;
        }
        if (idleStatus == IdleStatus.READER_IDLE) {
            this.idleTimeForRead = i7;
        } else {
            if (idleStatus == IdleStatus.WRITER_IDLE) {
                this.idleTimeForWrite = i7;
                return;
            }
            throw new IllegalArgumentException("Unknown idle status: " + idleStatus);
        }
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public void setMaxReadBufferSize(int i7) {
        if (i7 <= 0) {
            throw new IllegalArgumentException("maxReadBufferSize: " + i7 + " (expected: 1+)");
        }
        if (i7 >= this.minReadBufferSize) {
            this.maxReadBufferSize = i7;
            return;
        }
        throw new IllegalArgumentException("maxReadBufferSize: " + i7 + " (expected: greater than " + this.minReadBufferSize + ')');
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public void setMinReadBufferSize(int i7) {
        if (i7 <= 0) {
            throw new IllegalArgumentException("minReadBufferSize: " + i7 + " (expected: 1+)");
        }
        if (i7 <= this.maxReadBufferSize) {
            this.minReadBufferSize = i7;
            return;
        }
        throw new IllegalArgumentException("minReadBufferSize: " + i7 + " (expected: smaller than " + this.maxReadBufferSize + ')');
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public void setReadBufferSize(int i7) {
        if (i7 > 0) {
            this.readBufferSize = i7;
            return;
        }
        throw new IllegalArgumentException("readBufferSize: " + i7 + " (expected: 1+)");
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public void setReaderIdleTime(int i7) {
        setIdleTime(IdleStatus.READER_IDLE, i7);
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public void setThroughputCalculationInterval(int i7) {
        if (i7 >= 0) {
            this.throughputCalculationInterval = i7;
            return;
        }
        throw new IllegalArgumentException("throughputCalculationInterval: " + i7);
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public void setUseReadOperation(boolean z6) {
        this.useReadOperation = z6;
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public void setWriteTimeout(int i7) {
        if (i7 >= 0) {
            this.writeTimeout = i7;
            return;
        }
        throw new IllegalArgumentException("Illegal write timeout: " + i7);
    }

    @Override // org.apache.mina.core.session.IoSessionConfig
    public void setWriterIdleTime(int i7) {
        setIdleTime(IdleStatus.WRITER_IDLE, i7);
    }
}
