package com.huawei.hianalytics.mn.no.b;

import android.annotation.TargetApi;
import android.text.TextUtils;
import android.webkit.URLUtil;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Locale;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes5.dex */
public class rs {
    private static final String[] mn = {"e2f856b9f9a4fd4cb2795aeaf83268e4bff189aaec05d691ffde76e075b82648", "173cf86fe9894a0f70dadd09d4fd88c380836099d4939f8c3754361bdc16a32b", "b368b110e3b565fe97c91f786e11bc48754cc8e4e6f21d8a94a68ac6ad67aaaf", "db48223fd9e143f7e133c57f5d08a4e38549ce3ebd921fe3b4003c26e5e35bed", "4bdecdf772491e35c4e8b48f88aee22bae1311984f2e1da4dfad0b78ee7f5163", "3081a0adab3018d57165e6dd24074bdbac640f6dbe21a9e24d3474a87ebf38b8", "db53fcdc9ab71e9bdd4eab257fe1aba7989ad2b24fbe3a85dfef72ea1dd6bae2", "d80f18e8081b624cc64985f87f70118f1702985d2e10dbc985ee7be334fd3c7d", "5fed96c85bd58c58aadbd465c172a4c9a794d8eb2f86cbc7bcee6caf4c7a2c5f", "07ff9b7aeeff969173c45b285fe0fecdbaae244576ff7a2796a36f1c0c11adb4", "92974c6802419e4d18b5ec536cbfa167b8e8eff09ec4c8510a5b95750b1e0c82", "403f14ad2f0e5eb3c4f3a0bcd5c1592cc4492662ad53191c92905255d4990656", "4230baa077b401374d0fc012375047e79ea0790d58d095ef18d97d95470c738d"};

    private static String mn(String str, int i7) {
        if (TextUtils.isEmpty(str) || i7 <= 0) {
            com.huawei.hianalytics.mn.no.qr.mn.no("UriUtil", "url is null");
            return str;
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length < i7) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(strArrSplit[strArrSplit.length - i7]);
        for (int i8 = 1; i8 < i7; i8++) {
            stringBuffer.append(FileUtils.FILE_EXTENSION_SEPARATOR);
            stringBuffer.append(strArrSplit[(strArrSplit.length - i7) + i8]);
        }
        return stringBuffer.toString();
    }

    @TargetApi(9)
    public static String no(String str) {
        if (TextUtils.isEmpty(str)) {
            com.huawei.hianalytics.mn.no.qr.mn.no("UriUtil", "url is null");
            return str;
        }
        try {
            if (URLUtil.isNetworkUrl(str) && !str.toLowerCase(Locale.US).startsWith("http:")) {
                return new URI(str).getHost();
            }
            com.huawei.hianalytics.mn.no.qr.mn.pq("UriUtil", "url don't starts with https");
            return null;
        } catch (URISyntaxException e7) {
            com.huawei.hianalytics.mn.no.qr.mn.pq("UriUtil", "getHostByURI error : " + e7.getMessage());
            return null;
        }
    }

    public static boolean mn(String str) {
        if (com.huawei.hianalytics.mn.st.mn.mn.booleanValue()) {
            return true;
        }
        for (String str2 : mn) {
            if (mn(str, str2, 2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean mn(String str, String str2, int i7) {
        String string;
        StringBuilder sb;
        String strNo = no(str);
        if (TextUtils.isEmpty(strNo) || TextUtils.isEmpty(str2)) {
            string = "url or whitelistHash is null";
        } else {
            String strMn = mn(strNo, i7);
            if (!TextUtils.isEmpty(strMn)) {
                if (str2.equals(com.huawei.hianalytics.mn.no.mn.no.mn().mn(strNo))) {
                    return true;
                }
                if (!str2.equals(com.huawei.hianalytics.mn.no.mn.no.mn().mn(strMn))) {
                    return false;
                }
                try {
                    String strSubstring = strNo.substring(0, strNo.length() - strMn.length());
                    if (strSubstring.endsWith(FileUtils.FILE_EXTENSION_SEPARATOR)) {
                        return strSubstring.matches("^[A-Za-z0-9.-]+$");
                    }
                    return false;
                } catch (IndexOutOfBoundsException e7) {
                    e = e7;
                    sb = new StringBuilder("IndexOutOfBoundsException");
                    sb.append(e.getMessage());
                    string = sb.toString();
                    com.huawei.hianalytics.mn.no.qr.mn.pq("UriUtil", string);
                    return false;
                } catch (Exception e8) {
                    e = e8;
                    sb = new StringBuilder("Exception : ");
                    sb.append(e.getMessage());
                    string = sb.toString();
                    com.huawei.hianalytics.mn.no.qr.mn.pq("UriUtil", string);
                    return false;
                }
            }
            string = "get urlLastNStr is null";
        }
        com.huawei.hianalytics.mn.no.qr.mn.pq("UriUtil", string);
        return false;
    }
}
