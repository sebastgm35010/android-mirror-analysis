package com.liulishuo.filedownloader.services;

import android.content.Context;
import com.liulishuo.filedownloader.PauseAllMarker;
import com.liulishuo.filedownloader.i.IFileDownloadIPCService;
import com.liulishuo.filedownloader.util.FileDownloadHelper;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadProperties;
import com.liulishuo.filedownloader.util.FileDownloadUtils;

/* JADX INFO: loaded from: classes5.dex */
public class SharedMainProcessManager {
    private static volatile SharedMainProcessManager INSTANCE;
    private IFileDownloadServiceHandler handler;
    private Context mContext;
    private PauseAllMarker pauseAllMarker;

    private SharedMainProcessManager(Context context) {
        this.mContext = context;
    }

    public static SharedMainProcessManager getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (SharedMainProcessManager.class) {
                try {
                    if (INSTANCE == null) {
                        INSTANCE = new SharedMainProcessManager(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return INSTANCE;
    }

    public void onCreate() {
        FileDownloadLog.d(SharedMainProcessManager.class, "onCreate()", new Object[0]);
        FileDownloadHelper.holdContext(this.mContext);
        try {
            FileDownloadUtils.setMinProgressStep(FileDownloadProperties.getImpl().downloadMinProgressStep);
            FileDownloadUtils.setMinProgressTime(FileDownloadProperties.getImpl().downloadMinProgressTime);
        } catch (IllegalAccessException e7) {
            e7.printStackTrace();
        }
        this.handler = new FDServiceSharedHandler(new FileDownloadManager());
        PauseAllMarker.clearMarker();
        PauseAllMarker pauseAllMarker = new PauseAllMarker((IFileDownloadIPCService) this.handler);
        this.pauseAllMarker = pauseAllMarker;
        pauseAllMarker.startPauseAllLooperCheck();
        this.handler.onStartCommand(null, 0, 0);
    }

    public void onDestroy() {
        FileDownloadLog.d(SharedMainProcessManager.class, "onDestroy()", new Object[0]);
        this.pauseAllMarker.stopPauseAllLooperCheck();
    }
}
