package z4;

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.MirrorCheckedDialog;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.ftp.a0;
import net.easyconn.carman.common.ftp.p;
import net.easyconn.carman.common.ftp.y;
import net.easyconn.carman.common.httpapi.model.CheckUpdateOtaUpdateData;
import net.easyconn.carman.j;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.SpUtil;
import org.wlf.filedownloader.DownloadConfiguration;
import org.wlf.filedownloader.DownloadFileInfo;
import org.wlf.filedownloader.FileDownloader;
import org.wlf.filedownloader.file_download.base.OnStopFileDownloadTaskListener;
import org.wlf.filedownloader.listener.OnDeleteDownloadFileListener;
import org.wlf.filedownloader.listener.OnDetectBigUrlFileListener;
import org.wlf.filedownloader.listener.OnDownloadFileChangeListener;
import org.wlf.filedownloader.listener.OnFileDownloadStatusListener;
import org.wlf.filedownloader.listener.OnRetryableFileDownloadStatusListener;

/* JADX INFO: loaded from: classes8.dex */
public class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static e f60901d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InterfaceC0385e f60902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final OnDownloadFileChangeListener f60903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final OnRetryableFileDownloadStatusListener f60904c;

    class a implements OnDetectBigUrlFileListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f60905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ File f60906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CheckUpdateOtaUpdateData f60907c;

        a(File file, File file2, CheckUpdateOtaUpdateData checkUpdateOtaUpdateData) {
            this.f60905a = file;
            this.f60906b = file2;
            this.f60907c = checkUpdateOtaUpdateData;
        }

        @Override // org.wlf.filedownloader.listener.OnDetectBigUrlFileListener
        public void onDetectNewDownloadFile(String str, String str2, String str3, long j7) {
            L.d("OtaDownloadManager", "onDetectNewDownloadFile() url: " + str);
            FileDownloader.createAndStart(str, this.f60905a.getAbsolutePath(), this.f60906b.getName(), new DownloadConfiguration.Builder().configRetryDownloadTimes(0).build());
        }

        @Override // org.wlf.filedownloader.listener.OnDetectBigUrlFileListener
        public void onDetectUrlFileExist(String str) {
            L.d("OtaDownloadManager", "onDetectUrlFileExist() url: " + str);
            e.this.g(this.f60907c);
        }

        @Override // org.wlf.filedownloader.listener.OnDetectBigUrlFileListener
        public void onDetectUrlFileFailed(String str, OnDetectBigUrlFileListener.DetectBigUrlFileFailReason detectBigUrlFileFailReason) {
            L.d("OtaDownloadManager", "onDetectUrlFileFailed() url: " + str + " failReason: " + detectBigUrlFileFailReason);
        }
    }

    class b extends MirrorCheckedDialog.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f60909a;

        b(Runnable runnable) {
            this.f60909a = runnable;
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorCheckedDialog.e
        public void onCancelClick(boolean z6) {
            if (e.this.f60902a != null) {
                e.this.f60902a.r();
            }
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorCheckedDialog.e
        public void onEnterClick(boolean z6) {
            if (z6) {
                SpUtil.put(x.a(), "KEY_SHOW_MOBILE_DIALOG", Boolean.FALSE);
            }
            this.f60909a.run();
        }
    }

    class d implements OnRetryableFileDownloadStatusListener {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(CheckUpdateOtaUpdateData checkUpdateOtaUpdateData, File file, DownloadFileInfo downloadFileInfo, boolean z6) {
            if (!z6) {
                if (file.delete()) {
                    L.d("OtaDownloadManager", "md5 verify error downloadFile: " + file);
                }
                L.w("OtaDownloadManager", "onFileDownloadStatusCompleted() delete fileInfo because md5 different");
                FileDownloader.delete(downloadFileInfo.getUrl(), true, (OnDeleteDownloadFileListener) null);
                if (e.this.f60902a != null) {
                    e.this.f60902a.p(downloadFileInfo.getFileName(), OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_SAVE_FILE_NOT_EXIST, "MD5校验错误");
                    return;
                }
                return;
            }
            File fileF = p.F(checkUpdateOtaUpdateData);
            File fileG = p.G(checkUpdateOtaUpdateData);
            if (fileF.exists() && fileG.exists()) {
                if (e.this.f60902a != null) {
                    e.this.f60902a.h(file.getName());
                    p.E().C(x.a(), checkUpdateOtaUpdateData);
                    return;
                }
                return;
            }
            L.w("OtaDownloadManager", "onFileDownloadStatusCompleted() delete fileInfo because downloadIconFile or downloadMd5 not exist " + downloadFileInfo);
            FileDownloader.delete(downloadFileInfo.getUrl(), true, (OnDeleteDownloadFileListener) null);
            if (e.this.f60902a != null) {
                e.this.f60902a.p(downloadFileInfo.getFileName(), OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_SAVE_FILE_NOT_EXIST, "icon md5 file not exist");
            }
        }

        @Override // org.wlf.filedownloader.listener.OnFileDownloadStatusListener
        public void onFileDownloadStatusCompleted(final DownloadFileInfo downloadFileInfo) {
            L.d("OtaDownloadManager", "onFileDownloadStatusCompleted() mDownloadListener: " + e.this.f60902a + " downloadFileInfo: " + downloadFileInfo);
            if (downloadFileInfo != null) {
                final CheckUpdateOtaUpdateData checkUpdateOtaUpdateDataM = p.E().M(downloadFileInfo.getFileName());
                if (checkUpdateOtaUpdateDataM != null) {
                    final File fileH = p.H(checkUpdateOtaUpdateDataM);
                    y.n(fileH, checkUpdateOtaUpdateDataM.getPkgMd5(), new a0() { // from class: z4.f
                        @Override // net.easyconn.carman.common.ftp.a0
                        public final void a(boolean z6) {
                            this.f60913a.b(checkUpdateOtaUpdateDataM, fileH, downloadFileInfo, z6);
                        }
                    });
                    return;
                }
                L.w("OtaDownloadManager", "onFileDownloadStatusCompleted() delete fileInfo because file not exist " + downloadFileInfo);
                FileDownloader.delete(downloadFileInfo.getUrl(), true, (OnDeleteDownloadFileListener) null);
                if (e.this.f60902a != null) {
                    e.this.f60902a.p(downloadFileInfo.getFileName(), OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_SAVE_FILE_NOT_EXIST, "下载的文件未找到");
                }
            }
        }

        @Override // org.wlf.filedownloader.listener.OnFileDownloadStatusListener
        public void onFileDownloadStatusDownloading(DownloadFileInfo downloadFileInfo, float f7, long j7) {
            double dL = e.l(downloadFileInfo);
            L.d("OtaDownloadManager", "onFileDownloadStatusDownloading() progress: " + dL + " downloadFileInfo: " + downloadFileInfo);
            if (e.this.f60902a != null) {
                e.this.f60902a.f(downloadFileInfo.getFileName(), dL);
            }
        }

        @Override // org.wlf.filedownloader.listener.OnFileDownloadStatusListener
        public void onFileDownloadStatusFailed(String str, DownloadFileInfo downloadFileInfo, OnFileDownloadStatusListener.FileDownloadStatusFailReason fileDownloadStatusFailReason) {
            L.d("OtaDownloadManager", "onFileDownloadStatusFailed() " + downloadFileInfo + " failReason: " + fileDownloadStatusFailReason);
            if (e.this.f60902a != null) {
                if (OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_SAVE_FILE_NOT_EXIST.equalsIgnoreCase(fileDownloadStatusFailReason.getType())) {
                    L.w("OtaDownloadManager", "onFileDownloadStatusFailed() delete fileInfo because file not exist " + downloadFileInfo);
                    FileDownloader.delete(str, true, (OnDeleteDownloadFileListener) null);
                }
                e.this.f60902a.p(downloadFileInfo.getFileName(), fileDownloadStatusFailReason.getType(), fileDownloadStatusFailReason.getMessage());
            }
        }

        @Override // org.wlf.filedownloader.listener.OnFileDownloadStatusListener
        public void onFileDownloadStatusPaused(DownloadFileInfo downloadFileInfo) {
            L.d("OtaDownloadManager", "onFileDownloadStatusPaused() " + downloadFileInfo);
            if (e.this.f60902a != null) {
                e.this.f60902a.c(downloadFileInfo.getFileName());
            }
        }

        @Override // org.wlf.filedownloader.listener.OnFileDownloadStatusListener
        public void onFileDownloadStatusPrepared(DownloadFileInfo downloadFileInfo) {
            L.d("OtaDownloadManager", "onFileDownloadStatusPrepared() " + downloadFileInfo);
            if (e.this.f60902a != null) {
                e.this.f60902a.d(downloadFileInfo.getFileName());
            }
        }

        @Override // org.wlf.filedownloader.listener.OnFileDownloadStatusListener
        public void onFileDownloadStatusPreparing(DownloadFileInfo downloadFileInfo) {
            L.d("OtaDownloadManager", "onFileDownloadStatusPreparing() " + downloadFileInfo);
        }

        @Override // org.wlf.filedownloader.listener.OnRetryableFileDownloadStatusListener
        public void onFileDownloadStatusRetrying(DownloadFileInfo downloadFileInfo, int i7) {
            L.d("OtaDownloadManager", "onFileDownloadStatusRetrying() " + downloadFileInfo + " retryTimes: " + i7);
        }

        @Override // org.wlf.filedownloader.listener.OnFileDownloadStatusListener
        public void onFileDownloadStatusWaiting(DownloadFileInfo downloadFileInfo) {
            L.d("OtaDownloadManager", "onFileDownloadStatusWaiting() " + downloadFileInfo);
            if (e.this.f60902a != null) {
                e.this.f60902a.g(downloadFileInfo.getFileName());
            }
        }
    }

    /* JADX INFO: renamed from: z4.e$e, reason: collision with other inner class name */
    public interface InterfaceC0385e {
        void c(String str);

        void d(String str);

        void f(String str, double d7);

        void g(String str);

        void h(String str);

        boolean m();

        void p(String str, String str2, String str3);

        void r();

        void s(String str);
    }

    private e() {
        c cVar = new c();
        this.f60903b = cVar;
        d dVar = new d();
        this.f60904c = dVar;
        boolean zIsInit = FileDownloader.isInit();
        L.d("OtaDownloadManager", "OtaDownloadManager new instance FileDownloader isInit: " + zIsInit);
        if (zIsInit) {
            FileDownloader.registerDownloadStatusListener(dVar);
            FileDownloader.registerDownloadFileChangeListener(cVar);
        }
    }

    private synchronized void h(final CheckUpdateOtaUpdateData checkUpdateOtaUpdateData, boolean z6) {
        try {
            Runnable runnable = new Runnable() { // from class: z4.b
                @Override // java.lang.Runnable
                public final void run() {
                    e.m(checkUpdateOtaUpdateData);
                }
            };
            if (z6) {
                u(runnable);
            } else {
                runnable.run();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void j(final CheckUpdateOtaUpdateData checkUpdateOtaUpdateData, final boolean z6) {
        L.d("OtaDownloadManager", "download() downloadListener: " + this.f60902a + " data: " + checkUpdateOtaUpdateData + " verifyMobileDialog: " + z6);
        final String pkgPath = checkUpdateOtaUpdateData.getPkgPath();
        String pkgMd5 = checkUpdateOtaUpdateData.getPkgMd5();
        final File fileL = p.L();
        final File fileH = p.H(checkUpdateOtaUpdateData);
        y.n(fileH, pkgMd5, new a0() { // from class: z4.a
            @Override // net.easyconn.carman.common.ftp.a0
            public final void a(boolean z7) {
                this.f60887a.p(checkUpdateOtaUpdateData, fileH, pkgPath, fileL, z6, z7);
            }
        });
    }

    public static synchronized e k() {
        try {
            if (f60901d == null) {
                synchronized (e.class) {
                    try {
                        if (f60901d == null) {
                            f60901d = new e();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f60901d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double l(DownloadFileInfo downloadFileInfo) {
        return (downloadFileInfo.getDownloadedSizeLong() * 100.0d) / downloadFileInfo.getFileSizeLong();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m(CheckUpdateOtaUpdateData checkUpdateOtaUpdateData) {
        FileDownloader.start(checkUpdateOtaUpdateData.getPkgPath(), p.H(checkUpdateOtaUpdateData).getAbsolutePath());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(CheckUpdateOtaUpdateData checkUpdateOtaUpdateData) {
        v(checkUpdateOtaUpdateData);
        t(checkUpdateOtaUpdateData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(final CheckUpdateOtaUpdateData checkUpdateOtaUpdateData, String str, File file, File file2) {
        j.s(new Runnable() { // from class: z4.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f60899b.n(checkUpdateOtaUpdateData);
            }
        });
        FileDownloader.detect(str, new a(file, file2, checkUpdateOtaUpdateData));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(final CheckUpdateOtaUpdateData checkUpdateOtaUpdateData, final File file, final String str, final File file2, boolean z6, boolean z7) {
        if (z7) {
            InterfaceC0385e interfaceC0385e = this.f60902a;
            if (interfaceC0385e != null) {
                interfaceC0385e.h(checkUpdateOtaUpdateData.getPkgPath());
                return;
            }
            return;
        }
        if (file.exists() && file.delete()) {
            L.d("OtaDownloadManager", "downloadFile delete existFile " + file.getAbsolutePath());
        }
        Runnable runnable = new Runnable() { // from class: z4.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f60894b.o(checkUpdateOtaUpdateData, str, file2, file);
            }
        };
        if (z6) {
            u(runnable);
        } else {
            runnable.run();
        }
    }

    private synchronized void t(CheckUpdateOtaUpdateData checkUpdateOtaUpdateData) {
        try {
            File fileF = p.F(checkUpdateOtaUpdateData);
            if (fileF.exists()) {
                L.d("OtaDownloadManager", "verifyDownloadIcon() icon file exist");
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            URL url = new URL(checkUpdateOtaUpdateData.getIcon());
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            if (httpURLConnection.getResponseCode() == 200) {
                InputStream inputStream = httpURLConnection.getInputStream();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(fileF);
                    try {
                        byte[] bArr = new byte[2048];
                        while (true) {
                            int i7 = inputStream.read(bArr);
                            if (i7 == -1) {
                                break;
                            } else {
                                fileOutputStream.write(bArr, 0, i7);
                            }
                        }
                        fileOutputStream.flush();
                        inputStream.close();
                        fileOutputStream.close();
                        L.d("OtaDownloadManager", "verifyDownloadIcon() url: " + url + " downloadIconFile: " + fileF.getAbsolutePath() + " cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                    } catch (Throwable th) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Exception e7) {
                    L.e("OtaDownloadManager", e7);
                }
            }
        } catch (Exception e8) {
            L.e("OtaDownloadManager", e8);
        }
    }

    private void u(Runnable runnable) {
        if (!NetUtils.isOpenNetWork(x.a())) {
            L.d("OtaDownloadManager", " checkNetwork return");
            InterfaceC0385e interfaceC0385e = this.f60902a;
            if (interfaceC0385e != null) {
                if (interfaceC0385e.m()) {
                    v.e(R.string.stander_network_avoid);
                    return;
                } else {
                    v.l(R.string.stander_network_avoid);
                    return;
                }
            }
            return;
        }
        if (!NetUtils.isMobileNetwork(x.a())) {
            L.w("OtaDownloadManager", "verifyShowMobileDialog() not mobileNetwork");
            runnable.run();
            return;
        }
        if (!SpUtil.getBoolean(x.a(), "KEY_SHOW_MOBILE_DIALOG", true)) {
            L.w("OtaDownloadManager", "verifyShowMobileDialog() not needShow");
            runnable.run();
            return;
        }
        InterfaceC0385e interfaceC0385e2 = this.f60902a;
        if (interfaceC0385e2 == null) {
            L.e("OtaDownloadManager", "verifyShowMobileDialog() mDownloadListener is null");
            runnable.run();
            return;
        }
        MirrorCheckedDialog mirrorCheckedDialog = interfaceC0385e2.m() ? (MirrorCheckedDialog) net.easyconn.carman.common.base.mirror.d.d(MirrorCheckedDialog.class) : (MirrorCheckedDialog) net.easyconn.carman.common.base.mirror.d.f(MirrorCheckedDialog.class);
        if (mirrorCheckedDialog != null) {
            mirrorCheckedDialog.setCancelable(false);
            mirrorCheckedDialog.setCanceledOnTouchOutside(false);
            mirrorCheckedDialog.setTitle(R.string.ota_mobile_dialog_title);
            mirrorCheckedDialog.setContent(R.string.ota_mobile_dialog_content);
            mirrorCheckedDialog.setEnterText(R.string.ota_status_continue);
            mirrorCheckedDialog.setCancelText(R.string.ec_usb_cancel);
            mirrorCheckedDialog.setActionListener(new b(runnable));
            mirrorCheckedDialog.show();
        }
    }

    private synchronized void v(CheckUpdateOtaUpdateData checkUpdateOtaUpdateData) {
        String pkgMd5 = checkUpdateOtaUpdateData.getPkgMd5();
        File fileG = p.G(checkUpdateOtaUpdateData);
        String strM = y.m(fileG);
        if (strM.length() <= 0 || !strM.equalsIgnoreCase(pkgMd5)) {
            y.p(fileG, pkgMd5);
        } else {
            L.d("OtaDownloadManager", "verifyWriteMd5() md5 file exist");
        }
    }

    public void g(CheckUpdateOtaUpdateData checkUpdateOtaUpdateData) {
        h(checkUpdateOtaUpdateData, true);
    }

    public void i(CheckUpdateOtaUpdateData checkUpdateOtaUpdateData) {
        j(checkUpdateOtaUpdateData, true);
    }

    public void q(CheckUpdateOtaUpdateData checkUpdateOtaUpdateData, OnStopFileDownloadTaskListener onStopFileDownloadTaskListener) {
        L.d("OtaDownloadManager", "pause() data: " + checkUpdateOtaUpdateData);
        DownloadFileInfo downloadFileBySavePath = FileDownloader.getDownloadFileBySavePath(p.H(checkUpdateOtaUpdateData).getAbsolutePath());
        if (downloadFileBySavePath != null) {
            FileDownloader.pause(downloadFileBySavePath.getUrl(), onStopFileDownloadTaskListener);
        }
    }

    public void r(InterfaceC0385e interfaceC0385e) {
        this.f60902a = interfaceC0385e;
    }

    public final List s(List... listArr) {
        ArrayList arrayList = new ArrayList();
        for (List<CheckUpdateOtaUpdateData> list : listArr) {
            for (CheckUpdateOtaUpdateData checkUpdateOtaUpdateData : list) {
                DownloadFileInfo downloadFile = FileDownloader.getDownloadFile(checkUpdateOtaUpdateData.getPkgPath());
                L.d("OtaDownloadManager", "syncDownloadStatus() getDownloadFile() fileInfo: " + downloadFile + " remoteData: " + checkUpdateOtaUpdateData);
                if (downloadFile == null) {
                    String absolutePath = p.H(checkUpdateOtaUpdateData).getAbsolutePath();
                    DownloadFileInfo downloadFileBySavePath = FileDownloader.getDownloadFileBySavePath(absolutePath);
                    L.d("OtaDownloadManager", "syncDownloadStatus() getDownloadFileBySavePath() fileInfo: " + downloadFileBySavePath + " remoteData: " + checkUpdateOtaUpdateData + " savePath: " + absolutePath);
                    downloadFile = downloadFileBySavePath;
                }
                if (downloadFile != null) {
                    int status = downloadFile.getStatus();
                    if (status != 1) {
                        switch (status) {
                            case 4:
                                checkUpdateOtaUpdateData.setStatus(3);
                                checkUpdateOtaUpdateData.setProgress(l(downloadFile));
                                break;
                            case 5:
                            case 8:
                                checkUpdateOtaUpdateData.setStatus(5);
                                break;
                            case 6:
                            case 7:
                                checkUpdateOtaUpdateData.setStatus(4);
                                checkUpdateOtaUpdateData.setProgress(l(downloadFile));
                                break;
                        }
                    } else {
                        checkUpdateOtaUpdateData.setStatus(2);
                    }
                    if (checkUpdateOtaUpdateData.getStatus() == 4 || checkUpdateOtaUpdateData.getStatus() == 3) {
                        String tempFilePath = downloadFile.getTempFilePath();
                        if (!TextUtils.isEmpty(tempFilePath) && !new File(tempFilePath).exists()) {
                            checkUpdateOtaUpdateData.setStatus(1);
                            L.w("OtaDownloadManager", "syncDownloadStatus() delete fileInfo because tempFile not exist " + downloadFile);
                            FileDownloader.delete(downloadFile.getUrl(), true, (OnDeleteDownloadFileListener) null);
                        }
                    } else if (checkUpdateOtaUpdateData.getStatus() == 5) {
                        if (!p.H(checkUpdateOtaUpdateData).exists()) {
                            checkUpdateOtaUpdateData.setStatus(1);
                            L.w("OtaDownloadManager", "syncDownloadStatus() delete fileInfo because downloadPkgFile not exist " + downloadFile);
                            FileDownloader.delete(downloadFile.getUrl(), true, (OnDeleteDownloadFileListener) null);
                        } else if (!p.G(checkUpdateOtaUpdateData).exists()) {
                            checkUpdateOtaUpdateData.setStatus(1);
                            L.w("OtaDownloadManager", "syncDownloadStatus() delete fileInfo because downloadMd5File not exist " + downloadFile);
                            FileDownloader.delete(downloadFile.getUrl(), true, (OnDeleteDownloadFileListener) null);
                        } else if (!p.F(checkUpdateOtaUpdateData).exists()) {
                            checkUpdateOtaUpdateData.setStatus(1);
                            L.w("OtaDownloadManager", "syncDownloadStatus() delete fileInfo because downloadIconFile not exist " + downloadFile);
                            FileDownloader.delete(downloadFile.getUrl(), true, (OnDeleteDownloadFileListener) null);
                        }
                    }
                }
                arrayList.add(checkUpdateOtaUpdateData);
            }
        }
        return arrayList;
    }

    class c implements OnDownloadFileChangeListener {
        c() {
        }

        @Override // org.wlf.filedownloader.listener.OnDownloadFileChangeListener
        public void onDownloadFileDeleted(DownloadFileInfo downloadFileInfo) {
            L.d("OtaDownloadManager", "onDownloadFileDeleted() downloadFileInfo: " + downloadFileInfo);
            if (e.this.f60902a == null || downloadFileInfo == null) {
                return;
            }
            e.this.f60902a.s(downloadFileInfo.getFileName());
        }

        @Override // org.wlf.filedownloader.listener.OnDownloadFileChangeListener
        public void onDownloadFileCreated(DownloadFileInfo downloadFileInfo) {
        }

        @Override // org.wlf.filedownloader.listener.OnDownloadFileChangeListener
        public void onDownloadFileUpdated(DownloadFileInfo downloadFileInfo, OnDownloadFileChangeListener.Type type) {
        }
    }
}
