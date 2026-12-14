package org.wlf.filedownloader.file_download.http_downloader;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.common.net.HttpHeaders;
import java.net.HttpURLConnection;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.wlf.filedownloader.base.FailReason;
import org.wlf.filedownloader.base.WLFLog;
import org.wlf.filedownloader.file_download.CloseConnectionTask;
import org.wlf.filedownloader.file_download.HttpConnectionHelper;
import org.wlf.filedownloader.file_download.base.HttpFailReason;
import org.wlf.filedownloader.file_download.file_saver.FileSaver;

/* JADX INFO: loaded from: classes8.dex */
public class HttpDownloader implements Download {
    private static final int CONNECT_TIMEOUT = 15000;
    private static final String DEFAULT_CHARSET = "UTF-8";
    private static final String DEFAULT_REQUEST_METHOD = "GET";
    private static final int MAX_REDIRECT_TIMES = 5;
    private static final String TAG = "HttpDownloader";
    private String mAcceptRangeType;
    private ExecutorService mCloseConnectionEngine;
    private String mETag;
    private Map<String, String> mHeaders;
    private String mLastModified;
    private OnHttpDownloadListener mOnHttpDownloadListener;
    private OnRangeChangeListener mOnRangeChangeListener;
    private Range mRange;
    private String mUrl;
    private int mConnectTimeout = 15000;

    @NonNull
    private String mCharset = "UTF-8";
    private String mRequestMethod = "GET";

    public static class HttpDownloadException extends HttpFailReason {
        public static final String TYPE_REDIRECT_COUNT_OVER_LIMITS = HttpDownloadException.class.getName() + "_TYPE_REDIRECT_COUNT_OVER_LIMITS";
        public static final String TYPE_RESOURCES_SIZE_ILLEGAL = HttpDownloadException.class.getName() + "_TYPE_RESOURCES_SIZE_ILLEGAL";
        public static final String TYPE_ETAG_CHANGED = HttpDownloadException.class.getName() + "_TYPE_ETAG_CHANGED";
        public static final String TYPE_CONTENT_RANGE_VALIDATE_FAIL = HttpDownloadException.class.getName() + "_TYPE_CONTENT_RANGE_VALIDATE_FAIL";
        public static final String TYPE_RESPONSE_CODE_ERROR = HttpDownloadException.class.getName() + "_TYPE_RESPONSE_CODE_ERROR";

        public HttpDownloadException(String str, String str2, String str3) {
            super(str, str2, str3);
        }

        @Override // org.wlf.filedownloader.base.FailReason
        protected void onInitTypeWithFailReason(@Nullable FailReason failReason) {
            super.onInitTypeWithFailReason(failReason);
            if (failReason != null && (failReason instanceof FileSaver.FileSaveException)) {
                String type = ((FileSaver.FileSaveException) failReason).getType();
                if (FileSaver.FileSaveException.TYPE_FILE_CAN_NOT_STORAGE.equals(type) || FileSaver.FileSaveException.TYPE_RENAME_TEMP_FILE_ERROR.equals(type) || FileSaver.FileSaveException.TYPE_SAVER_HAS_BEEN_STOPPED.equals(type)) {
                    return;
                }
                FileSaver.FileSaveException.TYPE_TEMP_FILE_DOES_NOT_EXIST.equals(type);
            }
        }

        public HttpDownloadException(String str, Throwable th) {
            super(str, th);
        }
    }

    public interface OnHttpDownloadListener {
        void onDownloadConnected(ContentLengthInputStream contentLengthInputStream, long j7);
    }

    public interface OnRangeChangeListener {
        boolean onRangeChanged(Range range, Range range2);
    }

    public HttpDownloader(String str, Range range, String str2, String str3, String str4) {
        this.mUrl = str;
        this.mRange = range;
        this.mAcceptRangeType = str2;
        this.mETag = str3;
        this.mLastModified = str4;
    }

    private void notifyDownloadConnected(ContentLengthInputStream contentLengthInputStream, long j7) {
        OnHttpDownloadListener onHttpDownloadListener = this.mOnHttpDownloadListener;
        if (onHttpDownloadListener != null) {
            onHttpDownloadListener.onDownloadConnected(contentLengthInputStream, j7);
        }
    }

    private boolean notifyRangeChanged(Range range, Range range2) {
        OnRangeChangeListener onRangeChangeListener = this.mOnRangeChangeListener;
        if (onRangeChangeListener != null) {
            return onRangeChangeListener.onRangeChanged(range, range2);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x02bb A[Catch: all -> 0x02c4, Exception -> 0x02c7, TryCatch #20 {Exception -> 0x02c7, all -> 0x02c4, blocks: (B:118:0x02a8, B:120:0x02bb, B:127:0x02ca, B:128:0x02d1), top: B:189:0x02a8 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x02da  */
    /* JADX WARN: Code duplicated, block: B:138:0x032c  */
    /* JADX WARN: Code duplicated, block: B:139:0x0330  */
    /* JADX WARN: Code duplicated, block: B:171:0x03b0 A[Catch: all -> 0x03b3, TryCatch #14 {all -> 0x03b3, blocks: (B:169:0x03a7, B:171:0x03b0, B:172:0x03b2, B:175:0x03b7, B:176:0x03bc), top: B:183:0x03a7 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x03b7 A[Catch: all -> 0x03b3, TryCatch #14 {all -> 0x03b3, blocks: (B:169:0x03a7, B:171:0x03b0, B:172:0x03b2, B:175:0x03b7, B:176:0x03bc), top: B:183:0x03a7 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:180:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:193:0x028a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v48 */
    /* JADX WARN: Type inference failed for: r6v49 */
    /* JADX WARN: Type inference failed for: r6v52 */
    /* JADX WARN: Type inference failed for: r6v53 */
    /* JADX WARN: Type inference failed for: r6v54 */
    /* JADX WARN: Type inference failed for: r6v55 */
    /* JADX WARN: Type inference failed for: r6v56 */
    /* JADX WARN: Type inference failed for: r6v57 */
    /* JADX WARN: Type inference failed for: r6v58 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // org.wlf.filedownloader.file_download.http_downloader.Download
    public void download() throws Throwable {
        ?? r6;
        String str;
        ContentLengthInputStream contentLengthInputStream;
        HttpURLConnection httpURLConnectionCreateDownloadFileConnection;
        ?? r7;
        ContentLengthInputStream contentLengthInputStream2;
        CloseConnectionTask closeConnectionTask;
        ExecutorService executorService;
        ?? r8;
        ?? r9;
        ?? r10;
        ?? r11;
        long j7;
        String str2;
        String str3;
        String str4;
        long j8;
        String str5;
        Range range;
        String headerField;
        CloseConnectionTask closeConnectionTask2;
        ExecutorService executorService2;
        String str6 = this.mUrl;
        try {
            int i7 = this.mConnectTimeout;
            String str7 = this.mCharset;
            Range range2 = this.mRange;
            str = str6;
            HttpConnectionHelper.RequestParam requestParam = new HttpConnectionHelper.RequestParam(str, i7, str7, range2.startPos, range2.endPos, this.mETag, this.mLastModified);
            requestParam.setRequestMethod(this.mRequestMethod);
            requestParam.setHeaders(this.mHeaders);
            httpURLConnectionCreateDownloadFileConnection = HttpConnectionHelper.createDownloadFileConnection(requestParam);
            int i8 = 0;
            while (httpURLConnectionCreateDownloadFileConnection != null) {
                try {
                    if (httpURLConnectionCreateDownloadFileConnection.getResponseCode() / 100 != 3 || i8 >= 5) {
                        break;
                    }
                    requestParam.setUrl(httpURLConnectionCreateDownloadFileConnection.getHeaderField(HttpHeaders.LOCATION));
                    httpURLConnectionCreateDownloadFileConnection = HttpConnectionHelper.createDownloadFileConnection(requestParam);
                    i8++;
                } catch (Exception e7) {
                    e = e7;
                    r11 = ".download 5 download complete，exception:";
                    str = "，url：";
                    httpURLConnectionCreateDownloadFileConnection = httpURLConnectionCreateDownloadFileConnection;
                    r7 = r11;
                    contentLengthInputStream2 = null;
                    r8 = r7;
                    try {
                        WLFLog.e(TAG, e);
                        if (!(e instanceof HttpDownloadException)) {
                            throw new HttpDownloadException(str6, e);
                        }
                        throw ((HttpDownloadException) e);
                    } catch (Throwable th) {
                        th = th;
                        contentLengthInputStream = contentLengthInputStream2;
                        r6 = r8;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r10 = ".download 5 download complete，exception:";
                    str = "，url：";
                    httpURLConnectionCreateDownloadFileConnection = httpURLConnectionCreateDownloadFileConnection;
                    r9 = r10;
                    contentLengthInputStream = null;
                    r6 = r9;
                    closeConnectionTask = new CloseConnectionTask(httpURLConnectionCreateDownloadFileConnection, contentLengthInputStream);
                    executorService = this.mCloseConnectionEngine;
                    if (executorService != null) {
                        executorService.execute(closeConnectionTask);
                    } else {
                        closeConnectionTask.run();
                    }
                    String str8 = TAG;
                    WLFLog.d(str8, str8 + r6 + true + str + str6);
                    throw th;
                }
            }
            String str9 = TAG;
            WLFLog.d(str9, str9 + ".download 1 ，redirect Times:" + i8 + ", MAX_REDIRECT_TIMES:5，url：" + str6);
            try {
                if (i8 > 5) {
                    throw new HttpDownloadException(str6, "over max redirect:5!", HttpDownloadException.TYPE_REDIRECT_COUNT_OVER_LIMITS);
                }
                if (httpURLConnectionCreateDownloadFileConnection == null) {
                    throw new HttpDownloadException(str6, "the connection is null:5!", FailReason.TYPE_NULL_POINTER);
                }
                WLFLog.i(str9, str9 + ".download Response Headers:" + HttpConnectionHelper.getStringHeaders(httpURLConnectionCreateDownloadFileConnection.getHeaderFields()));
                int responseCode = httpURLConnectionCreateDownloadFileConnection.getResponseCode();
                if (responseCode != 200 && responseCode != 206) {
                    throw new HttpDownloadException(str6, "ResponseCode:" + responseCode + " error,can not read server data!", HttpDownloadException.TYPE_RESPONSE_CODE_ERROR);
                }
                long contentLength = httpURLConnectionCreateDownloadFileConnection.getContentLength();
                if (contentLength <= 0) {
                    contentLength = HttpConnectionHelper.getFileSizeFromResponseHeader(httpURLConnectionCreateDownloadFileConnection.getHeaderFields());
                }
                WLFLog.d(str9, str9 + ".download 2、response contentLength：" + contentLength + "，request range：" + this.mRange.toString() + "，url：" + str6);
                if (contentLength <= 0) {
                    throw new HttpDownloadException(str6, "content length illegal,get url file failed!", HttpDownloadException.TYPE_RESOURCES_SIZE_ILLEGAL);
                }
                String str10 = ".download 3、response eTag：";
                if (responseCode != 200) {
                    j7 = contentLength;
                    str2 = "eTag is not equal,please delete the old one then re-download!";
                    if (responseCode == 206) {
                        try {
                            if (!TextUtils.isEmpty(this.mETag)) {
                                String headerField2 = httpURLConnectionCreateDownloadFileConnection.getHeaderField(HttpHeaders.ETAG);
                                WLFLog.d(str9, str9 + ".download 3、response eTag：" + headerField2 + "，request eTag：" + this.mETag + "，url：" + str6);
                                if (TextUtils.isEmpty(headerField2) || !this.mETag.equals(headerField2)) {
                                    throw new HttpDownloadException(str6, str2, HttpDownloadException.TYPE_ETAG_CHANGED);
                                }
                            }
                            try {
                                if (!Range.isLegal(this.mRange) || ((range = this.mRange) != null && range.getLength() > j7)) {
                                    j8 = j7;
                                    Range range3 = new Range(0L, j8);
                                    if (!notifyRangeChanged(this.mRange, range3)) {
                                        throw new HttpDownloadException(str6, "contentRange validate failed!", HttpDownloadException.TYPE_CONTENT_RANGE_VALIDATE_FAIL);
                                    }
                                    str5 = ".download 5 download complete，exception:";
                                    str4 = "，url：";
                                    try {
                                        this.mRange = new Range(range3.startPos, range3.endPos);
                                    } catch (Exception e8) {
                                        e = e8;
                                        str3 = str5;
                                        str = str4;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        str3 = str5;
                                        str = str4;
                                        r9 = str3;
                                        contentLengthInputStream = null;
                                        r6 = r9;
                                        closeConnectionTask = new CloseConnectionTask(httpURLConnectionCreateDownloadFileConnection, contentLengthInputStream);
                                        executorService = this.mCloseConnectionEngine;
                                        if (executorService != null) {
                                            executorService.execute(closeConnectionTask);
                                        } else {
                                            closeConnectionTask.run();
                                        }
                                        String str11 = TAG;
                                        WLFLog.d(str11, str11 + r6 + true + str + str6);
                                        throw th;
                                    }
                                    str = str4;
                                    r7 = str3;
                                    contentLengthInputStream2 = null;
                                    r8 = r7;
                                    WLFLog.e(TAG, e);
                                    if (!(e instanceof HttpDownloadException)) {
                                        throw new HttpDownloadException(str6, e);
                                    }
                                    throw ((HttpDownloadException) e);
                                }
                                str5 = ".download 5 download complete，exception:";
                                str4 = "，url：";
                                j8 = j7;
                                if (this.mRange != null && !TextUtils.isEmpty(this.mAcceptRangeType)) {
                                    ContentRangeInfo contentRangeInfo = ContentRangeInfo.getContentRangeInfo(httpURLConnectionCreateDownloadFileConnection.getHeaderField(HttpHeaders.CONTENT_RANGE));
                                    if (contentRangeInfo != null) {
                                        str3 = str5;
                                        Range range4 = new Range(contentRangeInfo.startPos, contentRangeInfo.endPos);
                                        if (this.mRange.equals(range4) && this.mAcceptRangeType.equals(contentRangeInfo.contentType) && range4.getLength() == j8) {
                                        }
                                    }
                                    throw new HttpDownloadException(str6, "contentRange validate failed!", HttpDownloadException.TYPE_CONTENT_RANGE_VALIDATE_FAIL);
                                }
                                str3 = str5;
                            } catch (Exception e9) {
                                e = e9;
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            str3 = ".download 5 download complete，exception:";
                            str4 = "，url：";
                        } catch (Throwable th5) {
                            th = th5;
                            str3 = ".download 5 download complete，exception:";
                            str4 = "，url：";
                        }
                    } else {
                        str3 = ".download 5 download complete，exception:";
                        str4 = "，url：";
                        str10 = ".download 3、response eTag：";
                        j8 = j7;
                    }
                    if (!TextUtils.isEmpty(this.mETag)) {
                        headerField = httpURLConnectionCreateDownloadFileConnection.getHeaderField(HttpHeaders.ETAG);
                        StringBuilder sb = new StringBuilder();
                        sb.append(str9);
                        sb.append(str10);
                        sb.append(headerField);
                        sb.append("，request eTag：");
                        sb.append(this.mETag);
                        str = str4;
                        sb.append(str);
                        sb.append(str6);
                        WLFLog.d(str9, sb.toString());
                        if (!TextUtils.isEmpty(headerField)) {
                        }
                        throw new HttpDownloadException(str6, str2, HttpDownloadException.TYPE_ETAG_CHANGED);
                    }
                    str = str4;
                    contentLengthInputStream = new ContentLengthInputStream(httpURLConnectionCreateDownloadFileConnection.getInputStream(), j8);
                    WLFLog.d(str9, str9 + ".download 4、response content length：" + j8 + "，response stream available：" + contentLengthInputStream.available() + "，response range：" + this.mRange.toString() + str + str6);
                    notifyDownloadConnected(contentLengthInputStream, this.mRange.startPos);
                    closeConnectionTask2 = new CloseConnectionTask(httpURLConnectionCreateDownloadFileConnection, contentLengthInputStream);
                    executorService2 = this.mCloseConnectionEngine;
                    if (executorService2 != null) {
                        executorService2.execute(closeConnectionTask2);
                    } else {
                        closeConnectionTask2.run();
                    }
                    WLFLog.d(str9, str9 + str3 + false + str + str6);
                    return;
                }
                if (Range.isLegal(this.mRange)) {
                    Range range5 = this.mRange;
                    try {
                        try {
                            try {
                                if (range5 != null) {
                                    str2 = "eTag is not equal,please delete the old one then re-download!";
                                    if (range5.startPos != 0 || range5.getLength() != contentLength) {
                                    }
                                    if (!TextUtils.isEmpty(this.mETag)) {
                                        try {
                                            headerField = httpURLConnectionCreateDownloadFileConnection.getHeaderField(HttpHeaders.ETAG);
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(str9);
                                            sb2.append(str10);
                                            sb2.append(headerField);
                                            sb2.append("，request eTag：");
                                            sb2.append(this.mETag);
                                            str = str4;
                                            try {
                                                sb2.append(str);
                                                sb2.append(str6);
                                                WLFLog.d(str9, sb2.toString());
                                                if (!TextUtils.isEmpty(headerField) || !this.mETag.equals(headerField)) {
                                                    throw new HttpDownloadException(str6, str2, HttpDownloadException.TYPE_ETAG_CHANGED);
                                                }
                                            } catch (Exception e11) {
                                                e = e11;
                                                r7 = str3;
                                                contentLengthInputStream2 = null;
                                                r8 = r7;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                r9 = str3;
                                                contentLengthInputStream = null;
                                                r6 = r9;
                                            }
                                        } catch (Exception e12) {
                                            e = e12;
                                            str = str4;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            str = str4;
                                        }
                                        WLFLog.e(TAG, e);
                                        if (!(e instanceof HttpDownloadException)) {
                                            throw new HttpDownloadException(str6, e);
                                        }
                                        throw ((HttpDownloadException) e);
                                    }
                                    str = str4;
                                    contentLengthInputStream = new ContentLengthInputStream(httpURLConnectionCreateDownloadFileConnection.getInputStream(), j8);
                                    WLFLog.d(str9, str9 + ".download 4、response content length：" + j8 + "，response stream available：" + contentLengthInputStream.available() + "，response range：" + this.mRange.toString() + str + str6);
                                    notifyDownloadConnected(contentLengthInputStream, this.mRange.startPos);
                                    closeConnectionTask2 = new CloseConnectionTask(httpURLConnectionCreateDownloadFileConnection, contentLengthInputStream);
                                    executorService2 = this.mCloseConnectionEngine;
                                    if (executorService2 != null) {
                                        executorService2.execute(closeConnectionTask2);
                                    } else {
                                        closeConnectionTask2.run();
                                    }
                                    WLFLog.d(str9, str9 + str3 + false + str + str6);
                                    return;
                                }
                                str2 = "eTag is not equal,please delete the old one then re-download!";
                                WLFLog.d(str9, str9 + ".download 4、response content length：" + j8 + "，response stream available：" + contentLengthInputStream.available() + "，response range：" + this.mRange.toString() + str + str6);
                                notifyDownloadConnected(contentLengthInputStream, this.mRange.startPos);
                                closeConnectionTask2 = new CloseConnectionTask(httpURLConnectionCreateDownloadFileConnection, contentLengthInputStream);
                                executorService2 = this.mCloseConnectionEngine;
                                if (executorService2 != null) {
                                    executorService2.execute(closeConnectionTask2);
                                } else {
                                    closeConnectionTask2.run();
                                }
                                WLFLog.d(str9, str9 + str3 + false + str + str6);
                                return;
                            } catch (Exception e13) {
                                e = e13;
                                r8 = str3;
                                contentLengthInputStream2 = contentLengthInputStream;
                                httpURLConnectionCreateDownloadFileConnection = httpURLConnectionCreateDownloadFileConnection;
                            } catch (Throwable th8) {
                                th = th8;
                                r6 = str3;
                                httpURLConnectionCreateDownloadFileConnection = httpURLConnectionCreateDownloadFileConnection;
                            }
                            contentLengthInputStream = new ContentLengthInputStream(httpURLConnectionCreateDownloadFileConnection.getInputStream(), j8);
                        } catch (Exception e14) {
                            e = e14;
                            r11 = str3;
                            httpURLConnectionCreateDownloadFileConnection = httpURLConnectionCreateDownloadFileConnection;
                            r7 = r11;
                            contentLengthInputStream2 = null;
                            r8 = r7;
                        } catch (Throwable th9) {
                            th = th9;
                            r10 = str3;
                            httpURLConnectionCreateDownloadFileConnection = httpURLConnectionCreateDownloadFileConnection;
                            r9 = r10;
                            contentLengthInputStream = null;
                            r6 = r9;
                        }
                        if (!TextUtils.isEmpty(this.mETag)) {
                            headerField = httpURLConnectionCreateDownloadFileConnection.getHeaderField(HttpHeaders.ETAG);
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(str9);
                            sb3.append(str10);
                            sb3.append(headerField);
                            sb3.append("，request eTag：");
                            sb3.append(this.mETag);
                            str = str4;
                            sb3.append(str);
                            sb3.append(str6);
                            WLFLog.d(str9, sb3.toString());
                            if (!TextUtils.isEmpty(headerField)) {
                            }
                            throw new HttpDownloadException(str6, str2, HttpDownloadException.TYPE_ETAG_CHANGED);
                        }
                        str = str4;
                    } catch (Exception e15) {
                        e = e15;
                        str = str4;
                    } catch (Throwable th10) {
                        th = th10;
                        str = str4;
                    }
                    this.mRange = new Range(0L, contentLength);
                    str3 = ".download 5 download complete，exception:";
                    str4 = "，url：";
                    str10 = ".download 3、response eTag：";
                    j8 = contentLength;
                } else {
                    str2 = "eTag is not equal,please delete the old one then re-download!";
                }
                Range range6 = new Range(0L, contentLength);
                if (!notifyRangeChanged(this.mRange, range6)) {
                    throw new HttpDownloadException(str6, "contentRange validate failed!", HttpDownloadException.TYPE_CONTENT_RANGE_VALIDATE_FAIL);
                }
                j7 = contentLength;
                this.mRange = new Range(range6.startPos, range6.endPos);
                str3 = ".download 5 download complete，exception:";
                str4 = "，url：";
                str10 = ".download 3、response eTag：";
                j8 = j7;
                if (!TextUtils.isEmpty(this.mETag)) {
                    headerField = httpURLConnectionCreateDownloadFileConnection.getHeaderField(HttpHeaders.ETAG);
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(str9);
                    sb4.append(str10);
                    sb4.append(headerField);
                    sb4.append("，request eTag：");
                    sb4.append(this.mETag);
                    str = str4;
                    sb4.append(str);
                    sb4.append(str6);
                    WLFLog.d(str9, sb4.toString());
                    if (!TextUtils.isEmpty(headerField)) {
                    }
                    throw new HttpDownloadException(str6, str2, HttpDownloadException.TYPE_ETAG_CHANGED);
                }
                str = str4;
                contentLengthInputStream = new ContentLengthInputStream(httpURLConnectionCreateDownloadFileConnection.getInputStream(), j8);
                WLFLog.d(str9, str9 + ".download 4、response content length：" + j8 + "，response stream available：" + contentLengthInputStream.available() + "，response range：" + this.mRange.toString() + str + str6);
                notifyDownloadConnected(contentLengthInputStream, this.mRange.startPos);
                closeConnectionTask2 = new CloseConnectionTask(httpURLConnectionCreateDownloadFileConnection, contentLengthInputStream);
                executorService2 = this.mCloseConnectionEngine;
                if (executorService2 != null) {
                    executorService2.execute(closeConnectionTask2);
                } else {
                    closeConnectionTask2.run();
                }
                WLFLog.d(str9, str9 + str3 + false + str + str6);
                return;
                closeConnectionTask = new CloseConnectionTask(httpURLConnectionCreateDownloadFileConnection, contentLengthInputStream);
                executorService = this.mCloseConnectionEngine;
                if (executorService != null) {
                    executorService.execute(closeConnectionTask);
                } else {
                    closeConnectionTask.run();
                }
                String str12 = TAG;
                WLFLog.d(str12, str12 + r6 + true + str + str6);
                throw th;
            } catch (Exception e16) {
                e = e16;
                r11 = i8;
            } catch (Throwable th11) {
                th = th11;
                r10 = i8;
            }
        } catch (Exception e17) {
            e = e17;
            r7 = ".download 5 download complete，exception:";
            str = "，url：";
            httpURLConnectionCreateDownloadFileConnection = null;
        } catch (Throwable th12) {
            th = th12;
            r6 = ".download 5 download complete，exception:";
            str = "，url：";
            contentLengthInputStream = null;
            httpURLConnectionCreateDownloadFileConnection = null;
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

    public void setOnHttpDownloadListener(OnHttpDownloadListener onHttpDownloadListener) {
        this.mOnHttpDownloadListener = onHttpDownloadListener;
    }

    public void setOnRangeChangeListener(OnRangeChangeListener onRangeChangeListener) {
        this.mOnRangeChangeListener = onRangeChangeListener;
    }

    public void setRequestMethod(String str) {
        this.mRequestMethod = str;
    }
}
