package com.liulishuo.filedownloader;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface IQueuesHandler {
    boolean contain(int i7);

    void freezeAllSerialQueues();

    int serialQueueSize();

    boolean startQueueParallel(FileDownloadListener fileDownloadListener);

    boolean startQueueSerial(FileDownloadListener fileDownloadListener);

    void unFreezeSerialQueues(List<Integer> list);
}
