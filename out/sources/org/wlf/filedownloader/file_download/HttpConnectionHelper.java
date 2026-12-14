package org.wlf.filedownloader.file_download;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.common.net.HttpHeaders;
import com.huawei.hms.framework.common.ContainerUtils;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.json.JSONObject;
import org.wlf.filedownloader.base.WLFLog;
import org.wlf.filedownloader.util.CollectionUtil;
import org.wlf.filedownloader.util.MapUtil;
import org.wlf.filedownloader.util.UrlUtil;

/* JADX INFO: loaded from: classes8.dex */
public class HttpConnectionHelper {
    private static final String TAG = "HttpConnectionHelper";

    @Nullable
    public static HttpURLConnection createDetectConnection(String str, int i7, String str2, String str3, Map<String, String> map) throws Exception {
        RequestParam requestParam = new RequestParam(str, i7, str2);
        requestParam.setRequestMethod(str3);
        requestParam.setHeaders(map);
        return createHttpUrlConnection(requestParam);
    }

    @Nullable
    public static HttpURLConnection createDownloadFileConnection(RequestParam requestParam) throws Exception {
        return createHttpUrlConnection(requestParam);
    }

    @Nullable
    private static HttpURLConnection createHttpUrlConnection(@Nullable RequestParam requestParam) throws Exception {
        HttpURLConnection httpURLConnection;
        if (requestParam == null) {
            return null;
        }
        String str = TAG;
        WLFLog.d(str, "headBuffer，createHttpUrlConnection，parameters:" + requestParam.toString());
        String aSCIIEncodedUrl = UrlUtil.getASCIIEncodedUrl(requestParam.mUrl, requestParam.mCharset);
        if (TextUtils.isEmpty(aSCIIEncodedUrl)) {
            throw new IllegalAccessException("URL Illegal !");
        }
        URL url = new URL(aSCIIEncodedUrl);
        if (aSCIIEncodedUrl.toLowerCase().startsWith("https")) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
            initTrustSSL(httpsURLConnection);
            httpURLConnection = httpsURLConnection;
        } else {
            httpURLConnection = (HttpURLConnection) url.openConnection();
        }
        httpURLConnection.setConnectTimeout(requestParam.mConnectTimeout);
        httpURLConnection.setReadTimeout(requestParam.mConnectTimeout);
        httpURLConnection.setRequestMethod(requestParam.mRequestMethod);
        httpURLConnection.setInstanceFollowRedirects(false);
        if (!MapUtil.isEmpty(requestParam.mHeaders)) {
            Set<String> setKeySet = requestParam.mHeaders.keySet();
            WLFLog.i(str, "自定义头信息大小：" + setKeySet.size());
            for (String str2 : setKeySet) {
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = (String) requestParam.mHeaders.get(str2);
                    httpURLConnection.setRequestProperty(str2, str3);
                    WLFLog.i(TAG, "添加自定义头信息，url：" + url + "，key：" + str2 + "，value：" + str3);
                }
            }
        }
        httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT_ENCODING, "identity");
        if (!TextUtils.isEmpty(requestParam.mCharset)) {
            httpURLConnection.setRequestProperty("Charset", requestParam.mCharset);
        }
        if (requestParam.mRangeStartPos > 0) {
            if (requestParam.mRangeEndPos <= 0 || requestParam.mRangeEndPos <= requestParam.mRangeStartPos) {
                httpURLConnection.setRequestProperty(HttpHeaders.RANGE, "bytes=" + requestParam.mRangeStartPos + "-");
            } else {
                httpURLConnection.setRequestProperty(HttpHeaders.RANGE, "bytes=" + requestParam.mRangeStartPos + "-" + requestParam.mRangeEndPos);
            }
            if (!TextUtils.isEmpty(requestParam.mETag)) {
                httpURLConnection.setRequestProperty(HttpHeaders.IF_RANGE, requestParam.mETag);
            } else if (!TextUtils.isEmpty(requestParam.mLastModified)) {
                httpURLConnection.setRequestProperty(HttpHeaders.IF_RANGE, requestParam.mLastModified);
            }
        }
        httpURLConnection.connect();
        return httpURLConnection;
    }

    private static String getFileNameFromCommonServerResponseHeader(Map<String, List<String>> map) {
        MapUtil.isEmpty(map);
        return null;
    }

    private static String getFileNameFromPhpServerResponseHeader(@NonNull Map<String, List<String>> map) {
        int iLastIndexOf;
        if (MapUtil.isEmpty(map)) {
            return null;
        }
        List<String> list = map.get(HttpHeaders.CONTENT_DISPOSITION);
        if (CollectionUtil.isEmpty(list)) {
            return null;
        }
        for (String str : list) {
            if (!TextUtils.isEmpty(str) && str.contains("filename=") && (iLastIndexOf = str.lastIndexOf(ContainerUtils.KEY_VALUE_DELIMITER)) != -1) {
                return str.substring(iLastIndexOf + 1, str.length());
            }
        }
        return null;
    }

    public static String getFileNameFromResponseHeader(@NonNull Map<String, List<String>> map) {
        if (MapUtil.isEmpty(map)) {
            return null;
        }
        String fileNameFromCommonServerResponseHeader = getFileNameFromCommonServerResponseHeader(map);
        return !TextUtils.isEmpty(fileNameFromCommonServerResponseHeader) ? fileNameFromCommonServerResponseHeader : getFileNameFromPhpServerResponseHeader(map);
    }

    private static long getFileSizeFromCommonServerResponseHeader(@NonNull Map<String, List<String>> map) {
        if (MapUtil.isEmpty(map)) {
            return -1L;
        }
        List<String> list = map.get(HttpHeaders.CONTENT_LENGTH);
        if (CollectionUtil.isEmpty(list)) {
            return -1L;
        }
        String str = list.get(0);
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e7) {
            WLFLog.e(TAG, e7);
            return -1L;
        }
    }

    private static long getFileSizeFromPhpServerResponseHeader(@NonNull Map<String, List<String>> map) {
        if (MapUtil.isEmpty(map)) {
            return -1L;
        }
        List<String> list = map.get("Accept-Length");
        if (CollectionUtil.isEmpty(list)) {
            return -1L;
        }
        String str = list.get(0);
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e7) {
            WLFLog.e(TAG, e7);
            return -1L;
        }
    }

    public static long getFileSizeFromResponseHeader(@NonNull Map<String, List<String>> map) {
        if (MapUtil.isEmpty(map)) {
            return -1L;
        }
        long fileSizeFromCommonServerResponseHeader = getFileSizeFromCommonServerResponseHeader(map);
        return fileSizeFromCommonServerResponseHeader <= 0 ? getFileSizeFromPhpServerResponseHeader(map) : fileSizeFromCommonServerResponseHeader;
    }

    public static String getLastModifiedFromResponseHeader(@NonNull Map<String, List<String>> map) {
        if (MapUtil.isEmpty(map)) {
            return null;
        }
        List<String> list = map.get(HttpHeaders.LAST_MODIFIED);
        if (CollectionUtil.isEmpty(list)) {
            return null;
        }
        return list.get(0);
    }

    public static String getStringHeaders(@NonNull Map<String, List<String>> map) {
        try {
            if (MapUtil.isEmpty(map)) {
                return null;
            }
            return new JSONObject(getWritableMap(map)).toString();
        } catch (Exception e7) {
            WLFLog.e(TAG, e7);
            return null;
        }
    }

    @NonNull
    private static Map<String, ArrayList<String>> getWritableMap(@NonNull Map<String, ? extends List<String>> map) {
        TreeMap treeMap = new TreeMap();
        for (String str : map.keySet()) {
            if (str != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<String> it = map.get(str).iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                treeMap.put(str, arrayList);
            }
        }
        return treeMap;
    }

    private static void initTrustSSL(HttpsURLConnection httpsURLConnection) {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{new X509TrustManager() { // from class: org.wlf.filedownloader.file_download.HttpConnectionHelper.1
                @Override // javax.net.ssl.X509TrustManager
                public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
                }

                @Override // javax.net.ssl.X509TrustManager
                public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
                }

                @Override // javax.net.ssl.X509TrustManager
                @Nullable
                public X509Certificate[] getAcceptedIssuers() {
                    return null;
                }
            }}, new SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
            HttpsURLConnection.setDefaultHostnameVerifier(new HostnameVerifier() { // from class: org.wlf.filedownloader.file_download.HttpConnectionHelper.2
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str, SSLSession sSLSession) {
                    return true;
                }
            });
        } catch (Exception e7) {
            WLFLog.e(TAG, e7);
        }
    }

    public static class RequestParam {
        private String mCharset;
        private int mConnectTimeout;
        private String mETag;

        @Nullable
        private Map<String, String> mHeaders;
        private String mLastModified;
        private long mRangeEndPos;
        private long mRangeStartPos;
        private String mRequestMethod;
        private String mUrl;

        public RequestParam(String str, int i7, String str2) {
            this.mRangeStartPos = -1L;
            this.mRangeEndPos = -1L;
            this.mRequestMethod = "GET";
            this.mUrl = str;
            this.mConnectTimeout = i7;
            this.mCharset = str2;
        }

        public void setHeaders(@Nullable Map<String, String> map) {
            if (map == null) {
                return;
            }
            this.mHeaders = map;
        }

        public void setRequestMethod(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.mRequestMethod = str;
        }

        public void setUrl(String str) {
            this.mUrl = str;
        }

        @NonNull
        public String toString() {
            return "RequestParam{mUrl='" + this.mUrl + "', mConnectTimeout=" + this.mConnectTimeout + ", mCharset='" + this.mCharset + "', mRangeStartPos=" + this.mRangeStartPos + ", mRangeEndPos=" + this.mRangeEndPos + ", mETag='" + this.mETag + "', mLastModified='" + this.mLastModified + "', mRequestMethod='" + this.mRequestMethod + "', mHeaders=" + this.mHeaders + '}';
        }

        public RequestParam(String str, int i7, String str2, long j7, long j8, String str3, String str4) {
            this.mRequestMethod = "GET";
            this.mUrl = str;
            this.mConnectTimeout = i7;
            this.mCharset = str2;
            this.mRangeStartPos = j7;
            this.mRangeEndPos = j8;
            this.mETag = str3;
            this.mLastModified = str4;
        }
    }
}
