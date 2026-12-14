package org.wlf.filedownloader.file_download;

import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.wlf.filedownloader.DownloadFileInfo;
import org.wlf.filedownloader.base.FailReason;
import org.wlf.filedownloader.base.WLFLog;
import org.wlf.filedownloader.file_download.base.DownloadRecorder;
import org.wlf.filedownloader.listener.OnDetectBigUrlFileListener;
import org.wlf.filedownloader.listener.OnDetectUrlFileListener;
import org.wlf.filedownloader.util.UrlUtil;

/* JADX INFO: loaded from: classes8.dex */
class DetectUrlFileTask implements Runnable {
    private static final String DEFAULT_CHARSET = "UTF-8";
    private static final int DEFAULT_CONNECT_TIMEOUT = 15000;
    private static final String DEFAULT_REQUEST_METHOD = "GET";
    private static final int MAX_REDIRECT_TIMES = 5;
    private static final String TAG = "DetectUrlFileTask";
    private ExecutorService mCloseConnectionEngine;
    private DetectUrlFileCacher mDetectUrlFileCacher;
    private DownloadRecorder mDownloadRecorder;
    private String mDownloadSaveDir;
    private Map<String, String> mHeaders;
    private OnDetectBigUrlFileListener mOnDetectBigUrlFileListener;
    private String mUrl;
    private int mConnectTimeout = 15000;
    private String mRequestMethod = "GET";
    private boolean mIsForceDetect = false;

    public DetectUrlFileTask(String str, String str2, DetectUrlFileCacher detectUrlFileCacher, DownloadRecorder downloadRecorder) {
        this.mUrl = str;
        this.mDownloadSaveDir = str2;
        this.mDetectUrlFileCacher = detectUrlFileCacher;
        this.mDownloadRecorder = downloadRecorder;
    }

    private boolean notifyDetectNewDownloadFile(String str, String str2, long j7) {
        OnDetectBigUrlFileListener onDetectBigUrlFileListener = this.mOnDetectBigUrlFileListener;
        if (onDetectBigUrlFileListener == null) {
            return true;
        }
        OnDetectBigUrlFileListener.MainThreadHelper.onDetectNewDownloadFile(this.mUrl, str, str2, j7, onDetectBigUrlFileListener);
        return true;
    }

    private boolean notifyDetectUrlFileExist() {
        WLFLog.d(TAG, "notifyDetectUrlFileExist，url：" + this.mUrl);
        OnDetectBigUrlFileListener onDetectBigUrlFileListener = this.mOnDetectBigUrlFileListener;
        if (onDetectBigUrlFileListener == null) {
            return true;
        }
        OnDetectBigUrlFileListener.MainThreadHelper.onDetectUrlFileExist(this.mUrl, onDetectBigUrlFileListener);
        return true;
    }

    private boolean notifyDetectUrlFileFailed(OnDetectBigUrlFileListener.DetectBigUrlFileFailReason detectBigUrlFileFailReason) {
        WLFLog.d(TAG, "notifyDetectUrlFileFailed，url：" + this.mUrl);
        OnDetectBigUrlFileListener onDetectBigUrlFileListener = this.mOnDetectBigUrlFileListener;
        if (onDetectBigUrlFileListener == null) {
            return true;
        }
        OnDetectBigUrlFileListener.MainThreadHelper.onDetectUrlFileFailed(this.mUrl, detectBigUrlFileFailReason, onDetectBigUrlFileListener);
        return true;
    }

    public void enableForceDetect() {
        this.mIsForceDetect = true;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0221  */
    /* JADX WARN: Code duplicated, block: B:108:0x022b  */
    /* JADX WARN: Code duplicated, block: B:109:0x022f  */
    /* JADX WARN: Code duplicated, block: B:115:0x023e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0240  */
    /* JADX WARN: Code duplicated, block: B:121:0x0262  */
    /* JADX WARN: Code duplicated, block: B:122:0x0266  */
    /* JADX WARN: Code duplicated, block: B:134:0x029e  */
    /* JADX WARN: Code duplicated, block: B:138:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:139:0x02af  */
    /* JADX WARN: Code duplicated, block: B:141:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:145:0x02be A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:151:0x02e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:159:0x01e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00df A[Catch: all -> 0x00a9, Exception -> 0x00ae, TRY_LEAVE, TryCatch #10 {Exception -> 0x00ae, all -> 0x00a9, blocks: (B:40:0x008b, B:43:0x0096, B:48:0x00b2, B:50:0x00df, B:63:0x010c, B:67:0x0137, B:68:0x015c, B:69:0x0169, B:71:0x0177, B:76:0x0189, B:78:0x01a8, B:81:0x01b6, B:73:0x017e, B:75:0x0184), top: B:165:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:60:0x0106  */
    /* JADX WARN: Code duplicated, block: B:62:0x010a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x010c A[Catch: all -> 0x00a9, Exception -> 0x00ae, TRY_ENTER, TryCatch #10 {Exception -> 0x00ae, all -> 0x00a9, blocks: (B:40:0x008b, B:43:0x0096, B:48:0x00b2, B:50:0x00df, B:63:0x010c, B:67:0x0137, B:68:0x015c, B:69:0x0169, B:71:0x0177, B:76:0x0189, B:78:0x01a8, B:81:0x01b6, B:73:0x017e, B:75:0x0184), top: B:165:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0133  */
    /* JADX WARN: Code duplicated, block: B:67:0x0137 A[Catch: all -> 0x00a9, Exception -> 0x00ae, TryCatch #10 {Exception -> 0x00ae, all -> 0x00a9, blocks: (B:40:0x008b, B:43:0x0096, B:48:0x00b2, B:50:0x00df, B:63:0x010c, B:67:0x0137, B:68:0x015c, B:69:0x0169, B:71:0x0177, B:76:0x0189, B:78:0x01a8, B:81:0x01b6, B:73:0x017e, B:75:0x0184), top: B:165:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:68:0x015c A[Catch: all -> 0x00a9, Exception -> 0x00ae, TryCatch #10 {Exception -> 0x00ae, all -> 0x00a9, blocks: (B:40:0x008b, B:43:0x0096, B:48:0x00b2, B:50:0x00df, B:63:0x010c, B:67:0x0137, B:68:0x015c, B:69:0x0169, B:71:0x0177, B:76:0x0189, B:78:0x01a8, B:81:0x01b6, B:73:0x017e, B:75:0x0184), top: B:165:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0169 A[Catch: all -> 0x00a9, Exception -> 0x00ae, TryCatch #10 {Exception -> 0x00ae, all -> 0x00a9, blocks: (B:40:0x008b, B:43:0x0096, B:48:0x00b2, B:50:0x00df, B:63:0x010c, B:67:0x0137, B:68:0x015c, B:69:0x0169, B:71:0x0177, B:76:0x0189, B:78:0x01a8, B:81:0x01b6, B:73:0x017e, B:75:0x0184), top: B:165:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0177 A[Catch: all -> 0x00a9, Exception -> 0x00ae, TryCatch #10 {Exception -> 0x00ae, all -> 0x00a9, blocks: (B:40:0x008b, B:43:0x0096, B:48:0x00b2, B:50:0x00df, B:63:0x010c, B:67:0x0137, B:68:0x015c, B:69:0x0169, B:71:0x0177, B:76:0x0189, B:78:0x01a8, B:81:0x01b6, B:73:0x017e, B:75:0x0184), top: B:165:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:73:0x017e A[Catch: all -> 0x00a9, Exception -> 0x00ae, TryCatch #10 {Exception -> 0x00ae, all -> 0x00a9, blocks: (B:40:0x008b, B:43:0x0096, B:48:0x00b2, B:50:0x00df, B:63:0x010c, B:67:0x0137, B:68:0x015c, B:69:0x0169, B:71:0x0177, B:76:0x0189, B:78:0x01a8, B:81:0x01b6, B:73:0x017e, B:75:0x0184), top: B:165:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0184 A[Catch: all -> 0x00a9, Exception -> 0x00ae, TryCatch #10 {Exception -> 0x00ae, all -> 0x00a9, blocks: (B:40:0x008b, B:43:0x0096, B:48:0x00b2, B:50:0x00df, B:63:0x010c, B:67:0x0137, B:68:0x015c, B:69:0x0169, B:71:0x0177, B:76:0x0189, B:78:0x01a8, B:81:0x01b6, B:73:0x017e, B:75:0x0184), top: B:165:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01a8 A[Catch: all -> 0x00a9, Exception -> 0x00ae, TryCatch #10 {Exception -> 0x00ae, all -> 0x00a9, blocks: (B:40:0x008b, B:43:0x0096, B:48:0x00b2, B:50:0x00df, B:63:0x010c, B:67:0x0137, B:68:0x015c, B:69:0x0169, B:71:0x0177, B:76:0x0189, B:78:0x01a8, B:81:0x01b6, B:73:0x017e, B:75:0x0184), top: B:165:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01b6 A[Catch: all -> 0x00a9, Exception -> 0x00ae, TRY_LEAVE, TryCatch #10 {Exception -> 0x00ae, all -> 0x00a9, blocks: (B:40:0x008b, B:43:0x0096, B:48:0x00b2, B:50:0x00df, B:63:0x010c, B:67:0x0137, B:68:0x015c, B:69:0x0169, B:71:0x0177, B:76:0x0189, B:78:0x01a8, B:81:0x01b6, B:73:0x017e, B:75:0x0184), top: B:165:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:97:0x020c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x020e  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x010c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x0137, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    @Override // java.lang.Runnable
    public void run() throws Throwable {
        Throwable th;
        DownloadFileInfo downloadFile;
        DetectUrlFileInfo detectUrlFileInfo;
        ?? r8;
        ?? CreateDetectConnection;
        CloseConnectionTask closeConnectionTask;
        ExecutorService executorService;
        OnDetectUrlFileListener.DetectUrlFileFailReason detectUrlFileFailReason;
        CloseConnectionTask closeConnectionTask2;
        ExecutorService executorService2;
        String str;
        OnDetectUrlFileListener.DetectUrlFileFailReason detectUrlFileFailReason2;
        CloseConnectionTask closeConnectionTask3;
        ExecutorService executorService3;
        int responseCode;
        String fileNameFromResponseHeader;
        String str2;
        String headerField;
        String headerField2;
        String lastModifiedFromResponseHeader;
        long contentLength;
        long j7;
        CloseConnectionTask closeConnectionTask4;
        ExecutorService executorService4;
        OnDetectUrlFileListener.DetectUrlFileFailReason detectUrlFileFailReason3;
        CloseConnectionTask closeConnectionTask5;
        ExecutorService executorService5;
        boolean zNotifyDetectNewDownloadFile = false;
        OnDetectUrlFileListener.DetectUrlFileFailReason detectUrlFileFailReason4 = null;
        try {
            if (!UrlUtil.isUrl(this.mUrl)) {
                OnDetectUrlFileListener.DetectUrlFileFailReason detectUrlFileFailReason5 = new OnDetectUrlFileListener.DetectUrlFileFailReason(this.mUrl, "url illegal !", OnDetectBigUrlFileListener.DetectBigUrlFileFailReason.TYPE_URL_ILLEGAL);
                CloseConnectionTask closeConnectionTask6 = new CloseConnectionTask(null, null);
                ExecutorService executorService6 = this.mCloseConnectionEngine;
                if (executorService6 != null) {
                    executorService6.execute(closeConnectionTask6);
                } else {
                    closeConnectionTask6.run();
                }
                notifyDetectUrlFileFailed(detectUrlFileFailReason5);
                return;
            }
            downloadFile = this.mDownloadRecorder.getDownloadFile(this.mUrl);
            if (downloadFile != null) {
                try {
                    if (!this.mIsForceDetect) {
                        CloseConnectionTask closeConnectionTask7 = new CloseConnectionTask(null, null);
                        ExecutorService executorService7 = this.mCloseConnectionEngine;
                        if (executorService7 != null) {
                            executorService7.execute(closeConnectionTask7);
                        } else {
                            closeConnectionTask7.run();
                        }
                        if (this.mIsForceDetect ? false : notifyDetectUrlFileExist()) {
                            return;
                        }
                        notifyDetectUrlFileFailed(new OnDetectUrlFileListener.DetectUrlFileFailReason(this.mUrl, "the file need to download may not access !", FailReason.TYPE_UNKNOWN));
                        return;
                    }
                } catch (Exception e7) {
                    e = e7;
                    detectUrlFileInfo = null;
                    CreateDetectConnection = detectUrlFileInfo;
                } catch (Throwable th2) {
                    th = th2;
                    detectUrlFileInfo = null;
                    r8 = detectUrlFileInfo;
                    closeConnectionTask = new CloseConnectionTask(r8, null);
                    executorService = this.mCloseConnectionEngine;
                    if (executorService != null) {
                        executorService.execute(closeConnectionTask);
                    } else {
                        closeConnectionTask.run();
                    }
                    if (downloadFile != null) {
                        zNotifyDetectNewDownloadFile = notifyDetectUrlFileExist();
                    }
                    if (!zNotifyDetectNewDownloadFile) {
                        try {
                            this.mDownloadRecorder.resetDownloadFile(this.mUrl, true);
                            zNotifyDetectNewDownloadFile = notifyDetectNewDownloadFile(detectUrlFileInfo.getFileName(), detectUrlFileInfo.getFileDir(), detectUrlFileInfo.getFileSizeLong());
                        } catch (Exception e8) {
                            WLFLog.e(TAG, e8);
                            detectUrlFileFailReason4 = new OnDetectUrlFileListener.DetectUrlFileFailReason(this.mUrl, e8);
                        }
                    }
                    if (zNotifyDetectNewDownloadFile) {
                        throw th;
                    }
                    if (detectUrlFileFailReason4 == null) {
                        detectUrlFileFailReason4 = new OnDetectUrlFileListener.DetectUrlFileFailReason(this.mUrl, "the file need to download may not access !", FailReason.TYPE_UNKNOWN);
                    }
                    notifyDetectUrlFileFailed(detectUrlFileFailReason4);
                    throw th;
                }
            }
            String headerField3 = this.mUrl;
            CreateDetectConnection = HttpConnectionHelper.createDetectConnection(headerField3, this.mConnectTimeout, "UTF-8", this.mRequestMethod, this.mHeaders);
            int i7 = 0;
            CreateDetectConnection = CreateDetectConnection;
            if (CreateDetectConnection == 0) {
                str = TAG;
                WLFLog.d(str, str + ".run check file，redirectCount：" + i7 + "，MAX_REDIRECT_TIMES ：5，url：" + this.mUrl);
                if (i7 > 5) {
                    detectUrlFileFailReason3 = new OnDetectUrlFileListener.DetectUrlFileFailReason(this.mUrl, "over max redirect:5!", OnDetectBigUrlFileListener.DetectBigUrlFileFailReason.TYPE_URL_OVER_REDIRECT_COUNT);
                    closeConnectionTask5 = new CloseConnectionTask(CreateDetectConnection, null);
                    executorService5 = this.mCloseConnectionEngine;
                    if (executorService5 != null) {
                        executorService5.execute(closeConnectionTask5);
                    } else {
                        closeConnectionTask5.run();
                    }
                    if (downloadFile != null) {
                        zNotifyDetectNewDownloadFile = notifyDetectUrlFileExist();
                    }
                    if (zNotifyDetectNewDownloadFile) {
                        return;
                    }
                    notifyDetectUrlFileFailed(detectUrlFileFailReason3);
                    return;
                }
                if (CreateDetectConnection != 0) {
                    WLFLog.i(str, str + ".run Response Headers:" + HttpConnectionHelper.getStringHeaders(CreateDetectConnection.getHeaderFields()));
                    responseCode = CreateDetectConnection.getResponseCode();
                    if (responseCode != 200) {
                        fileNameFromResponseHeader = HttpConnectionHelper.getFileNameFromResponseHeader(CreateDetectConnection.getHeaderFields());
                        if (TextUtils.isEmpty(fileNameFromResponseHeader)) {
                            fileNameFromResponseHeader = UrlUtil.getFileNameByUrl(headerField3, "UTF-8");
                        } else if (UrlUtil.isEncoded(fileNameFromResponseHeader, "UTF-8")) {
                            fileNameFromResponseHeader = UrlUtil.decode(fileNameFromResponseHeader, "UTF-8");
                        }
                        str2 = fileNameFromResponseHeader;
                        headerField = CreateDetectConnection.getHeaderField(HttpHeaders.ETAG);
                        headerField2 = CreateDetectConnection.getHeaderField(HttpHeaders.ACCEPT_RANGES);
                        lastModifiedFromResponseHeader = HttpConnectionHelper.getLastModifiedFromResponseHeader(CreateDetectConnection.getHeaderFields());
                        contentLength = CreateDetectConnection.getContentLength();
                        if (contentLength <= 0) {
                            contentLength = HttpConnectionHelper.getFileSizeFromResponseHeader(CreateDetectConnection.getHeaderFields());
                        }
                        j7 = contentLength;
                        if (j7 > 0) {
                            detectUrlFileInfo = new DetectUrlFileInfo(this.mUrl, j7, headerField, lastModifiedFromResponseHeader, headerField2, this.mDownloadSaveDir, str2);
                            this.mDetectUrlFileCacher.addOrUpdateDetectUrlFile(detectUrlFileInfo);
                            closeConnectionTask4 = new CloseConnectionTask(CreateDetectConnection, null);
                            executorService4 = this.mCloseConnectionEngine;
                            if (executorService4 != null) {
                                executorService4.execute(closeConnectionTask4);
                            } else {
                                closeConnectionTask4.run();
                            }
                            if (downloadFile != null) {
                                zNotifyDetectNewDownloadFile = notifyDetectUrlFileExist();
                            }
                            if (!zNotifyDetectNewDownloadFile) {
                                this.mDownloadRecorder.resetDownloadFile(this.mUrl, true);
                                zNotifyDetectNewDownloadFile = notifyDetectNewDownloadFile(detectUrlFileInfo.getFileName(), detectUrlFileInfo.getFileDir(), detectUrlFileInfo.getFileSizeLong());
                            }
                            if (zNotifyDetectNewDownloadFile) {
                                return;
                            }
                            if (detectUrlFileFailReason4 == null) {
                                detectUrlFileFailReason4 = new OnDetectUrlFileListener.DetectUrlFileFailReason(this.mUrl, "the file need to download may not access !", FailReason.TYPE_UNKNOWN);
                            }
                            notifyDetectUrlFileFailed(detectUrlFileFailReason4);
                            return;
                        }
                        detectUrlFileFailReason2 = null;
                    } else if (responseCode != 404) {
                        detectUrlFileFailReason2 = new OnDetectUrlFileListener.DetectUrlFileFailReason(this.mUrl, "ResponseCode:" + CreateDetectConnection.getResponseCode() + " error, can not read data !", OnDetectBigUrlFileListener.DetectBigUrlFileFailReason.TYPE_BAD_HTTP_RESPONSE_CODE);
                    } else {
                        detectUrlFileFailReason2 = new OnDetectUrlFileListener.DetectUrlFileFailReason(this.mUrl, "url file does not exist !", OnDetectBigUrlFileListener.DetectBigUrlFileFailReason.TYPE_HTTP_FILE_NOT_EXIST);
                    }
                } else {
                    detectUrlFileFailReason2 = null;
                }
                closeConnectionTask3 = new CloseConnectionTask(CreateDetectConnection, null);
                executorService3 = this.mCloseConnectionEngine;
                if (executorService3 != null) {
                    executorService3.execute(closeConnectionTask3);
                } else {
                    closeConnectionTask3.run();
                }
                if (downloadFile != null) {
                    zNotifyDetectNewDownloadFile = notifyDetectUrlFileExist();
                }
                if (zNotifyDetectNewDownloadFile) {
                    return;
                }
                if (detectUrlFileFailReason2 == null) {
                    detectUrlFileFailReason2 = new OnDetectUrlFileListener.DetectUrlFileFailReason(this.mUrl, "the file need to download may not access !", FailReason.TYPE_UNKNOWN);
                }
                notifyDetectUrlFileFailed(detectUrlFileFailReason2);
                return;
            }
            while (CreateDetectConnection != 0) {
                try {
                    if (CreateDetectConnection.getResponseCode() / 100 != 3 || i7 >= 5) {
                        break;
                    }
                    headerField3 = CreateDetectConnection.getHeaderField(HttpHeaders.LOCATION);
                    i7++;
                    CreateDetectConnection = HttpConnectionHelper.createDetectConnection(headerField3, this.mConnectTimeout, "UTF-8", this.mRequestMethod, this.mHeaders);
                } catch (Exception e9) {
                    e = e9;
                    detectUrlFileInfo = null;
                } catch (Throwable th3) {
                    th = th3;
                    detectUrlFileInfo = null;
                    r8 = CreateDetectConnection;
                    closeConnectionTask = new CloseConnectionTask(r8, null);
                    executorService = this.mCloseConnectionEngine;
                    if (executorService != null) {
                        executorService.execute(closeConnectionTask);
                    } else {
                        closeConnectionTask.run();
                    }
                    if (downloadFile != null) {
                        zNotifyDetectNewDownloadFile = notifyDetectUrlFileExist();
                    }
                    if (!zNotifyDetectNewDownloadFile) {
                        this.mDownloadRecorder.resetDownloadFile(this.mUrl, true);
                        zNotifyDetectNewDownloadFile = notifyDetectNewDownloadFile(detectUrlFileInfo.getFileName(), detectUrlFileInfo.getFileDir(), detectUrlFileInfo.getFileSizeLong());
                    }
                    if (zNotifyDetectNewDownloadFile) {
                        throw th;
                    }
                    if (detectUrlFileFailReason4 == null) {
                        detectUrlFileFailReason4 = new OnDetectUrlFileListener.DetectUrlFileFailReason(this.mUrl, "the file need to download may not access !", FailReason.TYPE_UNKNOWN);
                    }
                    notifyDetectUrlFileFailed(detectUrlFileFailReason4);
                    throw th;
                }
            }
            str = TAG;
            WLFLog.d(str, str + ".run check file，redirectCount：" + i7 + "，MAX_REDIRECT_TIMES ：5，url：" + this.mUrl);
            if (i7 > 5) {
                detectUrlFileFailReason3 = new OnDetectUrlFileListener.DetectUrlFileFailReason(this.mUrl, "over max redirect:5!", OnDetectBigUrlFileListener.DetectBigUrlFileFailReason.TYPE_URL_OVER_REDIRECT_COUNT);
                closeConnectionTask5 = new CloseConnectionTask(CreateDetectConnection, null);
                executorService5 = this.mCloseConnectionEngine;
                if (executorService5 != null) {
                    executorService5.execute(closeConnectionTask5);
                } else {
                    closeConnectionTask5.run();
                }
                if (downloadFile != null && !this.mIsForceDetect) {
                    zNotifyDetectNewDownloadFile = notifyDetectUrlFileExist();
                }
                if (zNotifyDetectNewDownloadFile) {
                    notifyDetectUrlFileFailed(detectUrlFileFailReason3);
                    return;
                }
                return;
            }
            if (CreateDetectConnection != 0) {
                WLFLog.i(str, str + ".run Response Headers:" + HttpConnectionHelper.getStringHeaders(CreateDetectConnection.getHeaderFields()));
                responseCode = CreateDetectConnection.getResponseCode();
                if (responseCode != 200) {
                    fileNameFromResponseHeader = HttpConnectionHelper.getFileNameFromResponseHeader(CreateDetectConnection.getHeaderFields());
                    if (TextUtils.isEmpty(fileNameFromResponseHeader)) {
                        fileNameFromResponseHeader = UrlUtil.getFileNameByUrl(headerField3, "UTF-8");
                    } else if (UrlUtil.isEncoded(fileNameFromResponseHeader, "UTF-8")) {
                        fileNameFromResponseHeader = UrlUtil.decode(fileNameFromResponseHeader, "UTF-8");
                    }
                    str2 = fileNameFromResponseHeader;
                    headerField = CreateDetectConnection.getHeaderField(HttpHeaders.ETAG);
                    headerField2 = CreateDetectConnection.getHeaderField(HttpHeaders.ACCEPT_RANGES);
                    lastModifiedFromResponseHeader = HttpConnectionHelper.getLastModifiedFromResponseHeader(CreateDetectConnection.getHeaderFields());
                    contentLength = CreateDetectConnection.getContentLength();
                    if (contentLength <= 0) {
                        contentLength = HttpConnectionHelper.getFileSizeFromResponseHeader(CreateDetectConnection.getHeaderFields());
                    }
                    j7 = contentLength;
                    if (j7 > 0) {
                        detectUrlFileInfo = new DetectUrlFileInfo(this.mUrl, j7, headerField, lastModifiedFromResponseHeader, headerField2, this.mDownloadSaveDir, str2);
                        try {
                            try {
                                this.mDetectUrlFileCacher.addOrUpdateDetectUrlFile(detectUrlFileInfo);
                                closeConnectionTask4 = new CloseConnectionTask(CreateDetectConnection, null);
                                executorService4 = this.mCloseConnectionEngine;
                                if (executorService4 != null) {
                                    executorService4.execute(closeConnectionTask4);
                                } else {
                                    closeConnectionTask4.run();
                                }
                                if (downloadFile != null && !this.mIsForceDetect) {
                                    zNotifyDetectNewDownloadFile = notifyDetectUrlFileExist();
                                }
                                if (!zNotifyDetectNewDownloadFile) {
                                    try {
                                        this.mDownloadRecorder.resetDownloadFile(this.mUrl, true);
                                        zNotifyDetectNewDownloadFile = notifyDetectNewDownloadFile(detectUrlFileInfo.getFileName(), detectUrlFileInfo.getFileDir(), detectUrlFileInfo.getFileSizeLong());
                                    } catch (Exception e10) {
                                        WLFLog.e(TAG, e10);
                                        detectUrlFileFailReason4 = new OnDetectUrlFileListener.DetectUrlFileFailReason(this.mUrl, e10);
                                    }
                                }
                                if (zNotifyDetectNewDownloadFile) {
                                    if (detectUrlFileFailReason4 == null) {
                                        detectUrlFileFailReason4 = new OnDetectUrlFileListener.DetectUrlFileFailReason(this.mUrl, "the file need to download may not access !", FailReason.TYPE_UNKNOWN);
                                    }
                                    notifyDetectUrlFileFailed(detectUrlFileFailReason4);
                                    return;
                                }
                                return;
                            } catch (Exception e11) {
                                e = e11;
                                WLFLog.e(TAG, e);
                                detectUrlFileFailReason = new OnDetectUrlFileListener.DetectUrlFileFailReason(this.mUrl, e);
                                closeConnectionTask2 = new CloseConnectionTask(CreateDetectConnection, null);
                                executorService2 = this.mCloseConnectionEngine;
                                if (executorService2 != null) {
                                    executorService2.execute(closeConnectionTask2);
                                } else {
                                    closeConnectionTask2.run();
                                }
                                if (downloadFile != null) {
                                    zNotifyDetectNewDownloadFile = notifyDetectUrlFileExist();
                                }
                                if (!zNotifyDetectNewDownloadFile) {
                                    try {
                                        this.mDownloadRecorder.resetDownloadFile(this.mUrl, true);
                                        zNotifyDetectNewDownloadFile = notifyDetectNewDownloadFile(detectUrlFileInfo.getFileName(), detectUrlFileInfo.getFileDir(), detectUrlFileInfo.getFileSizeLong());
                                    } catch (Exception e12) {
                                        WLFLog.e(TAG, e12);
                                        detectUrlFileFailReason = new OnDetectUrlFileListener.DetectUrlFileFailReason(this.mUrl, e12);
                                    }
                                }
                                if (zNotifyDetectNewDownloadFile) {
                                }
                                notifyDetectUrlFileFailed(detectUrlFileFailReason);
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            r8 = CreateDetectConnection;
                            closeConnectionTask = new CloseConnectionTask(r8, null);
                            executorService = this.mCloseConnectionEngine;
                            if (executorService != null) {
                                executorService.execute(closeConnectionTask);
                            } else {
                                closeConnectionTask.run();
                            }
                            if (downloadFile != null && !this.mIsForceDetect) {
                                zNotifyDetectNewDownloadFile = notifyDetectUrlFileExist();
                            }
                            if (!zNotifyDetectNewDownloadFile && detectUrlFileInfo != null) {
                                this.mDownloadRecorder.resetDownloadFile(this.mUrl, true);
                                zNotifyDetectNewDownloadFile = notifyDetectNewDownloadFile(detectUrlFileInfo.getFileName(), detectUrlFileInfo.getFileDir(), detectUrlFileInfo.getFileSizeLong());
                            }
                            if (zNotifyDetectNewDownloadFile) {
                                throw th;
                            }
                            if (detectUrlFileFailReason4 == null) {
                                detectUrlFileFailReason4 = new OnDetectUrlFileListener.DetectUrlFileFailReason(this.mUrl, "the file need to download may not access !", FailReason.TYPE_UNKNOWN);
                            }
                            notifyDetectUrlFileFailed(detectUrlFileFailReason4);
                            throw th;
                        }
                    }
                    detectUrlFileFailReason2 = null;
                } else if (responseCode != 404) {
                    detectUrlFileFailReason2 = new OnDetectUrlFileListener.DetectUrlFileFailReason(this.mUrl, "ResponseCode:" + CreateDetectConnection.getResponseCode() + " error, can not read data !", OnDetectBigUrlFileListener.DetectBigUrlFileFailReason.TYPE_BAD_HTTP_RESPONSE_CODE);
                } else {
                    detectUrlFileFailReason2 = new OnDetectUrlFileListener.DetectUrlFileFailReason(this.mUrl, "url file does not exist !", OnDetectBigUrlFileListener.DetectBigUrlFileFailReason.TYPE_HTTP_FILE_NOT_EXIST);
                }
            } else {
                detectUrlFileFailReason2 = null;
            }
            closeConnectionTask3 = new CloseConnectionTask(CreateDetectConnection, null);
            executorService3 = this.mCloseConnectionEngine;
            if (executorService3 != null) {
                executorService3.execute(closeConnectionTask3);
            } else {
                closeConnectionTask3.run();
            }
            if (downloadFile != null && !this.mIsForceDetect) {
                zNotifyDetectNewDownloadFile = notifyDetectUrlFileExist();
            }
            if (zNotifyDetectNewDownloadFile) {
                if (detectUrlFileFailReason2 == null) {
                    detectUrlFileFailReason2 = new OnDetectUrlFileListener.DetectUrlFileFailReason(this.mUrl, "the file need to download may not access !", FailReason.TYPE_UNKNOWN);
                }
                notifyDetectUrlFileFailed(detectUrlFileFailReason2);
                return;
            }
            return;
            WLFLog.e(TAG, e);
            detectUrlFileFailReason = new OnDetectUrlFileListener.DetectUrlFileFailReason(this.mUrl, e);
            closeConnectionTask2 = new CloseConnectionTask(CreateDetectConnection, null);
            executorService2 = this.mCloseConnectionEngine;
            if (executorService2 != null) {
                executorService2.execute(closeConnectionTask2);
            } else {
                closeConnectionTask2.run();
            }
            if (downloadFile != null && !this.mIsForceDetect) {
                zNotifyDetectNewDownloadFile = notifyDetectUrlFileExist();
            }
            if (!zNotifyDetectNewDownloadFile && detectUrlFileInfo != null) {
                this.mDownloadRecorder.resetDownloadFile(this.mUrl, true);
                zNotifyDetectNewDownloadFile = notifyDetectNewDownloadFile(detectUrlFileInfo.getFileName(), detectUrlFileInfo.getFileDir(), detectUrlFileInfo.getFileSizeLong());
            }
            if (zNotifyDetectNewDownloadFile) {
                notifyDetectUrlFileFailed(detectUrlFileFailReason);
            }
        } catch (Exception e13) {
            e = e13;
            downloadFile = null;
            detectUrlFileInfo = null;
        } catch (Throwable th5) {
            th = th5;
            downloadFile = null;
            detectUrlFileInfo = null;
        }
    }

    public void setCloseConnectionEngine(ExecutorService executorService) {
        this.mCloseConnectionEngine = executorService;
    }

    public void setConnectTimeout(int i7) {
        this.mConnectTimeout = i7;
    }

    public void setHeaders(Map<String, String> map) {
        this.mHeaders = map;
    }

    public void setOnDetectBigUrlFileListener(OnDetectBigUrlFileListener onDetectBigUrlFileListener) {
        this.mOnDetectBigUrlFileListener = onDetectBigUrlFileListener;
    }

    public void setRequestMethod(String str) {
        this.mRequestMethod = str;
    }
}
