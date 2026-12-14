package org.apache.mina.core.session;

/* JADX INFO: loaded from: classes8.dex */
public interface IoSessionConfig {
    int getBothIdleTime();

    long getBothIdleTimeInMillis();

    int getIdleTime(IdleStatus idleStatus);

    long getIdleTimeInMillis(IdleStatus idleStatus);

    int getMaxReadBufferSize();

    int getMinReadBufferSize();

    int getReadBufferSize();

    int getReaderIdleTime();

    long getReaderIdleTimeInMillis();

    int getThroughputCalculationInterval();

    long getThroughputCalculationIntervalInMillis();

    int getWriteTimeout();

    long getWriteTimeoutInMillis();

    int getWriterIdleTime();

    long getWriterIdleTimeInMillis();

    boolean isUseReadOperation();

    void setAll(IoSessionConfig ioSessionConfig);

    void setBothIdleTime(int i7);

    void setIdleTime(IdleStatus idleStatus, int i7);

    void setMaxReadBufferSize(int i7);

    void setMinReadBufferSize(int i7);

    void setReadBufferSize(int i7);

    void setReaderIdleTime(int i7);

    void setThroughputCalculationInterval(int i7);

    void setUseReadOperation(boolean z6);

    void setWriteTimeout(int i7);

    void setWriterIdleTime(int i7);
}
