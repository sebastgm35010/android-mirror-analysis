package net.easyconn.carman.mirror.vm;

import android.text.TextUtils;
import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.FileDownloadListener;
import com.liulishuo.filedownloader.FileDownloader;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.util.HashMap;
import java.util.Map;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map f56090a;

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f56091a = new a();
    }

    public static a c() {
        return b.f56091a;
    }

    protected boolean a(BaseDownloadTask baseDownloadTask) {
        L.d("BaseDownloadManager", "continueDownload: " + baseDownloadTask.getUrl());
        if (baseDownloadTask.isRunning()) {
            L.w("BaseDownloadManager", "continueDownload: skip when task is running");
            return false;
        }
        if (baseDownloadTask.getListener() == null) {
            L.w("BaseDownloadManager", "continueDownload: skip when task not start");
            return false;
        }
        if (baseDownloadTask.isUsing()) {
            baseDownloadTask.reuse();
        }
        baseDownloadTask.start();
        return true;
    }

    protected BaseDownloadTask b(String str, String str2) {
        L.d("BaseDownloadManager", "getDownloadTask: url=" + str + " ,savePath=" + str2);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            L.e("BaseDownloadManager", "download: invalid input params, return!");
            return null;
        }
        int iGenerateId = FileDownloadUtils.generateId(str, str2);
        BaseDownloadTask baseDownloadTask = (BaseDownloadTask) this.f56090a.get(Integer.valueOf(iGenerateId));
        if (baseDownloadTask != null) {
            return baseDownloadTask;
        }
        BaseDownloadTask path = FileDownloader.getImpl().create(str).setPath(str2);
        this.f56090a.put(Integer.valueOf(iGenerateId), path);
        return path;
    }

    protected int d(BaseDownloadTask baseDownloadTask) {
        int smallFileSoFarBytes = baseDownloadTask.isUsing() ? baseDownloadTask.getSmallFileSoFarBytes() : (int) FileDownloader.getImpl().getSoFar(baseDownloadTask.getId());
        L.d("BaseDownloadManager", "getSmallFileSoFarBytes: " + smallFileSoFarBytes);
        return smallFileSoFarBytes;
    }

    protected int e(BaseDownloadTask baseDownloadTask) {
        int smallFileTotalBytes = baseDownloadTask.isUsing() ? baseDownloadTask.getSmallFileTotalBytes() : (int) FileDownloader.getImpl().getTotal(baseDownloadTask.getId());
        L.d("BaseDownloadManager", "getSmallFileTotalBytes: " + smallFileTotalBytes);
        return smallFileTotalBytes;
    }

    protected byte f(BaseDownloadTask baseDownloadTask) {
        byte status = baseDownloadTask.isUsing() ? baseDownloadTask.getStatus() : FileDownloader.getImpl().getStatus(baseDownloadTask.getId(), baseDownloadTask.getPath());
        L.d("BaseDownloadManager", "getStatus: status=" + ((int) status));
        return status;
    }

    protected boolean g(BaseDownloadTask baseDownloadTask) {
        boolean zPause = baseDownloadTask.pause();
        L.d("BaseDownloadManager", "pauseDownload: result=" + zPause + " ,url=" + baseDownloadTask.getUrl());
        return zPause;
    }

    protected boolean h(BaseDownloadTask baseDownloadTask, Object obj, FileDownloadListener fileDownloadListener) {
        L.d("BaseDownloadManager", "startDownload: " + baseDownloadTask.getUrl());
        baseDownloadTask.setAutoRetryTimes(1).setListener(fileDownloadListener).setTag(obj);
        return a(baseDownloadTask);
    }

    private a() {
        this.f56090a = new HashMap();
        FileDownloader.setup(net.easyconn.carman.common.base.x.a());
        L.d("BaseDownloadManager", "BaseDownloadManager: construct: FileDownloader.setup");
        FileDownloader.getImpl().bindService();
    }
}
