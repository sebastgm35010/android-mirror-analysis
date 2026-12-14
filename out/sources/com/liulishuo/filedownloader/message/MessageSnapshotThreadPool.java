package com.liulishuo.filedownloader.message;

import com.liulishuo.filedownloader.util.FileDownloadExecutors;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public class MessageSnapshotThreadPool {
    private final List<FlowSingleExecutor> executorList = new ArrayList();
    private final MessageSnapshotFlow.MessageReceiver receiver;

    public class FlowSingleExecutor {
        private final List<Integer> enQueueTaskIdList = new ArrayList();
        private final Executor mExecutor;

        public FlowSingleExecutor(int i7) {
            this.mExecutor = FileDownloadExecutors.newDefaultThreadPool(1, "Flow-" + i7);
        }

        public void enqueue(int i7) {
            this.enQueueTaskIdList.add(Integer.valueOf(i7));
        }

        public void execute(final MessageSnapshot messageSnapshot) {
            this.mExecutor.execute(new Runnable() { // from class: com.liulishuo.filedownloader.message.MessageSnapshotThreadPool.FlowSingleExecutor.1
                @Override // java.lang.Runnable
                public void run() {
                    MessageSnapshotThreadPool.this.receiver.receive(messageSnapshot);
                    FlowSingleExecutor.this.enQueueTaskIdList.remove(Integer.valueOf(messageSnapshot.getId()));
                }
            });
        }
    }

    MessageSnapshotThreadPool(int i7, MessageSnapshotFlow.MessageReceiver messageReceiver) {
        this.receiver = messageReceiver;
        for (int i8 = 0; i8 < i7; i8++) {
            this.executorList.add(new FlowSingleExecutor(i8));
        }
    }

    public void execute(MessageSnapshot messageSnapshot) {
        FlowSingleExecutor flowSingleExecutor = null;
        try {
            synchronized (this.executorList) {
                try {
                    int id = messageSnapshot.getId();
                    for (FlowSingleExecutor flowSingleExecutor2 : this.executorList) {
                        if (flowSingleExecutor2.enQueueTaskIdList.contains(Integer.valueOf(id))) {
                            flowSingleExecutor = flowSingleExecutor2;
                            break;
                        }
                    }
                    if (flowSingleExecutor == null) {
                        int size = 0;
                        for (FlowSingleExecutor flowSingleExecutor3 : this.executorList) {
                            if (flowSingleExecutor3.enQueueTaskIdList.size() <= 0) {
                                flowSingleExecutor = flowSingleExecutor3;
                                break;
                            } else if (size == 0 || flowSingleExecutor3.enQueueTaskIdList.size() < size) {
                                size = flowSingleExecutor3.enQueueTaskIdList.size();
                                flowSingleExecutor = flowSingleExecutor3;
                            }
                        }
                    }
                    flowSingleExecutor.enqueue(id);
                } catch (Throwable th) {
                    throw th;
                }
            }
            flowSingleExecutor.execute(messageSnapshot);
        } catch (Throwable th2) {
            flowSingleExecutor.execute(messageSnapshot);
            throw th2;
        }
    }
}
