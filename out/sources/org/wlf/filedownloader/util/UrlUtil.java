package org.wlf.filedownloader.util;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.ContainerUtils;
import j$.net.URLDecoder;
import j$.net.URLEncoder;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import net.easyconn.carman.utils.FileUtils;
import org.wlf.filedownloader.base.WLFLog;

/* JADX INFO: loaded from: classes8.dex */
public class UrlUtil {
    private static final EncodeInfo FRAGMENT_SPLIT;
    private static final EncodeInfo SPACE_SPLIT;
    private static final EncodeInfo[] SPECIAL_CHARACTER_ENCODER_MAP;
    static String TAG = "UrlUtil";

    private static class EncodeInfo {
        public final String encoded;
        public final String needEncode;

        public EncodeInfo(String str, String str2) {
            this.needEncode = str;
            this.encoded = str2;
        }
    }

    static {
        EncodeInfo encodeInfo = new EncodeInfo("#", "%23");
        FRAGMENT_SPLIT = encodeInfo;
        EncodeInfo encodeInfo2 = new EncodeInfo("+", "%20");
        SPACE_SPLIT = encodeInfo2;
        SPECIAL_CHARACTER_ENCODER_MAP = new EncodeInfo[]{encodeInfo2, encodeInfo, new EncodeInfo("/", "%2F"), new EncodeInfo("?", "%3F"), new EncodeInfo("%", "%25"), new EncodeInfo(ContainerUtils.FIELD_DELIMITER, "%26"), new EncodeInfo(ContainerUtils.KEY_VALUE_DELIMITER, "%3D")};
    }

    public static String decode(String str, String str2) {
        try {
            return URLDecoder.decode(str, str2);
        } catch (UnsupportedEncodingException e7) {
            WLFLog.e(TAG, e7);
            return null;
        }
    }

    @Nullable
    public static String getASCIIEncodedUrl(String str, String str2) {
        return getEncodedUrl(str, str2, false, false);
    }

    private static String getEncodedFile(@NonNull String str, @NonNull String str2, String str3, String str4, @NonNull EncodeInfo[] encodeInfoArr) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            String[] strArrSplit = str.split("/");
            if (!ArrayUtil.isEmpty(strArrSplit)) {
                for (int i7 = 0; i7 < strArrSplit.length; i7++) {
                    String str5 = strArrSplit[i7];
                    if (i7 != 0) {
                        stringBuffer.append("/");
                    }
                    if (!TextUtils.isEmpty(str5)) {
                        if (isEncoded(str5, str4)) {
                            stringBuffer.append(str5);
                        } else {
                            String strEncode = URLEncoder.encode(str5, str4);
                            if (!TextUtils.isEmpty(strEncode)) {
                                if (!ArrayUtil.isEmpty(encodeInfoArr)) {
                                    for (EncodeInfo encodeInfo : encodeInfoArr) {
                                        if (encodeInfo != null && !TextUtils.isEmpty(encodeInfo.needEncode) && !TextUtils.isEmpty(encodeInfo.encoded) && !TextUtils.isEmpty(strEncode) && strEncode.contains(encodeInfo.encoded)) {
                                            strEncode = strEncode.replace(encodeInfo.encoded, encodeInfo.needEncode);
                                        }
                                    }
                                }
                                stringBuffer.append(strEncode);
                            }
                        }
                    }
                }
            } else if (isEncoded(str, str4)) {
                stringBuffer.append(str);
            } else {
                String strEncode2 = URLEncoder.encode(str, str4);
                if (!TextUtils.isEmpty(strEncode2)) {
                    if (!ArrayUtil.isEmpty(encodeInfoArr)) {
                        for (EncodeInfo encodeInfo2 : encodeInfoArr) {
                            if (encodeInfo2 != null && !TextUtils.isEmpty(encodeInfo2.needEncode) && !TextUtils.isEmpty(encodeInfo2.encoded) && !TextUtils.isEmpty(strEncode2) && strEncode2.contains(encodeInfo2.encoded)) {
                                strEncode2 = strEncode2.replace(encodeInfo2.encoded, encodeInfo2.needEncode);
                            }
                        }
                    }
                    stringBuffer.append(strEncode2);
                }
            }
            if (!TextUtils.isEmpty(str2)) {
                if (str2.contains("\\?") || str2.contains(ContainerUtils.FIELD_DELIMITER)) {
                    stringBuffer.append("?");
                }
                String[] strArrSplit2 = str2.split(ContainerUtils.FIELD_DELIMITER);
                if (!ArrayUtil.isEmpty(strArrSplit2)) {
                    for (int i8 = 0; i8 < strArrSplit2.length; i8++) {
                        String str6 = strArrSplit2[i8];
                        if (i8 != 0) {
                            stringBuffer.append(ContainerUtils.FIELD_DELIMITER);
                        }
                        if (!TextUtils.isEmpty(str6)) {
                            String[] strArrSplit3 = str6.split(ContainerUtils.KEY_VALUE_DELIMITER);
                            if (!ArrayUtil.isEmpty(strArrSplit3) && strArrSplit3.length >= 2) {
                                String strEncode3 = strArrSplit3[0];
                                String strEncode4 = strArrSplit3[1];
                                if (!TextUtils.isEmpty(strEncode3) && !TextUtils.isEmpty(strEncode4)) {
                                    if (!isEncoded(strEncode3, str4)) {
                                        strEncode3 = URLEncoder.encode(strEncode3, str4);
                                        if (!ArrayUtil.isEmpty(encodeInfoArr)) {
                                            for (EncodeInfo encodeInfo3 : encodeInfoArr) {
                                                if (encodeInfo3 != null && !TextUtils.isEmpty(encodeInfo3.needEncode) && !TextUtils.isEmpty(encodeInfo3.encoded) && !TextUtils.isEmpty(strEncode3) && strEncode3.contains(encodeInfo3.encoded)) {
                                                    strEncode3 = strEncode3.replace(encodeInfo3.encoded, encodeInfo3.needEncode);
                                                }
                                            }
                                        }
                                    }
                                    if (!isEncoded(strEncode4, str4)) {
                                        strEncode4 = URLEncoder.encode(strEncode4, str4);
                                        if (!ArrayUtil.isEmpty(encodeInfoArr)) {
                                            for (EncodeInfo encodeInfo4 : encodeInfoArr) {
                                                if (encodeInfo4 != null && !TextUtils.isEmpty(encodeInfo4.needEncode) && !TextUtils.isEmpty(encodeInfo4.encoded) && !TextUtils.isEmpty(strEncode4) && strEncode4.contains(encodeInfo4.encoded)) {
                                                    strEncode4 = strEncode4.replace(encodeInfo4.encoded, encodeInfo4.needEncode);
                                                }
                                            }
                                        }
                                    }
                                    stringBuffer.append(strEncode3);
                                    stringBuffer.append(ContainerUtils.KEY_VALUE_DELIMITER);
                                    stringBuffer.append(strEncode4);
                                }
                            } else if (isEncoded(str6, str4)) {
                                stringBuffer.append(str6);
                            } else {
                                String strEncode5 = URLEncoder.encode(str6, str4);
                                if (!TextUtils.isEmpty(strEncode5)) {
                                    if (!ArrayUtil.isEmpty(encodeInfoArr)) {
                                        for (EncodeInfo encodeInfo5 : encodeInfoArr) {
                                            if (encodeInfo5 != null && !TextUtils.isEmpty(encodeInfo5.needEncode) && !TextUtils.isEmpty(encodeInfo5.encoded) && !TextUtils.isEmpty(strEncode5) && strEncode5.contains(encodeInfo5.encoded)) {
                                                strEncode5 = strEncode5.replace(encodeInfo5.encoded, encodeInfo5.needEncode);
                                            }
                                        }
                                    }
                                    stringBuffer.append(strEncode5);
                                }
                            }
                        }
                    }
                } else if (isEncoded(str2, str4)) {
                    stringBuffer.append(str2);
                } else {
                    String strEncode6 = URLEncoder.encode(str2, str4);
                    if (!TextUtils.isEmpty(strEncode6)) {
                        if (!ArrayUtil.isEmpty(encodeInfoArr)) {
                            for (EncodeInfo encodeInfo6 : encodeInfoArr) {
                                if (encodeInfo6 != null && !TextUtils.isEmpty(encodeInfo6.needEncode) && !TextUtils.isEmpty(encodeInfo6.encoded) && !TextUtils.isEmpty(strEncode6) && strEncode6.contains(encodeInfo6.encoded)) {
                                    strEncode6 = strEncode6.replace(encodeInfo6.encoded, encodeInfo6.needEncode);
                                }
                            }
                        }
                        stringBuffer.append(strEncode6);
                    }
                }
            }
            if (!TextUtils.isEmpty(str3)) {
                if (isEncoded(str2, str4)) {
                    stringBuffer.append("#");
                    stringBuffer.append(str3);
                } else {
                    String strEncode7 = URLEncoder.encode(str3, str4);
                    if (!TextUtils.isEmpty(strEncode7)) {
                        stringBuffer.append("#");
                        stringBuffer.append(strEncode7);
                    }
                }
            }
        } catch (UnsupportedEncodingException e7) {
            WLFLog.e(TAG, e7);
        }
        return stringBuffer.toString();
    }

    private static String getEncodedHost(@NonNull String str, String str2, String str3, @NonNull EncodeInfo[] encodeInfoArr) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            String[] strArrSplit = str.split(FileUtils.FILE_EXTENSION_SEPARATOR);
            if (!ArrayUtil.isEmpty(strArrSplit)) {
                for (int i7 = 0; i7 < strArrSplit.length; i7++) {
                    String str4 = strArrSplit[i7];
                    if (i7 != 0) {
                        stringBuffer.append(FileUtils.FILE_EXTENSION_SEPARATOR);
                    }
                    if (!TextUtils.isEmpty(str4)) {
                        if (isEncoded(str4, str3)) {
                            stringBuffer.append(str4);
                        } else {
                            String strEncode = URLEncoder.encode(str4, str3);
                            if (!TextUtils.isEmpty(strEncode)) {
                                if (!ArrayUtil.isEmpty(encodeInfoArr)) {
                                    for (EncodeInfo encodeInfo : encodeInfoArr) {
                                        if (encodeInfo != null && !TextUtils.isEmpty(encodeInfo.needEncode) && !TextUtils.isEmpty(encodeInfo.encoded) && !TextUtils.isEmpty(strEncode) && strEncode.contains(encodeInfo.encoded)) {
                                            strEncode = strEncode.replace(encodeInfo.encoded, encodeInfo.needEncode);
                                        }
                                    }
                                }
                                stringBuffer.append(strEncode);
                            }
                        }
                    }
                }
            } else if (isEncoded(str, str3)) {
                stringBuffer.append(str);
            } else {
                String strEncode2 = URLEncoder.encode(str, str3);
                if (!TextUtils.isEmpty(strEncode2)) {
                    if (!ArrayUtil.isEmpty(encodeInfoArr)) {
                        for (EncodeInfo encodeInfo2 : encodeInfoArr) {
                            if (encodeInfo2 != null && !TextUtils.isEmpty(encodeInfo2.needEncode) && !TextUtils.isEmpty(encodeInfo2.encoded) && !TextUtils.isEmpty(strEncode2) && strEncode2.contains(encodeInfo2.encoded)) {
                                strEncode2 = strEncode2.replace(encodeInfo2.encoded, encodeInfo2.needEncode);
                            }
                        }
                    }
                    stringBuffer.append(strEncode2);
                }
            }
            if (!TextUtils.isEmpty(str2)) {
                stringBuffer.append("@");
                stringBuffer.append(str2);
            }
        } catch (UnsupportedEncodingException e7) {
            WLFLog.e(TAG, e7);
        }
        return stringBuffer.toString();
    }

    public static String getEncodedUrl(String str, String str2, boolean z6, boolean z7) {
        String strReplaceAll = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            URL url = new URL(str.trim());
            String protocol = url.getProtocol();
            String host = url.getHost();
            String userInfo = url.getUserInfo();
            EncodeInfo[] encodeInfoArr = SPECIAL_CHARACTER_ENCODER_MAP;
            String encodedHost = getEncodedHost(host, userInfo, str2, encodeInfoArr);
            int port = url.getPort();
            url.getFile();
            strReplaceAll = new URL(protocol, encodedHost, port, getEncodedFile(url.getPath(), url.getQuery(), url.getRef(), str2, encodeInfoArr)).toString();
        } catch (Exception e7) {
            WLFLog.e(TAG, e7);
        }
        if (strReplaceAll != null) {
            EncodeInfo encodeInfo = SPACE_SPLIT;
            if (strReplaceAll.contains(encodeInfo.needEncode) && !z7) {
                strReplaceAll = strReplaceAll.replaceAll("\\\\" + encodeInfo.needEncode, encodeInfo.encoded);
            }
        }
        if (strReplaceAll == null) {
            return strReplaceAll;
        }
        EncodeInfo encodeInfo2 = FRAGMENT_SPLIT;
        return (!strReplaceAll.contains(encodeInfo2.needEncode) || z6) ? strReplaceAll : strReplaceAll.replaceAll(encodeInfo2.needEncode, encodeInfo2.encoded);
    }

    public static String getFileNameByUrl(String str, String str2) {
        String strSubstring = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strTrim = str.trim();
        try {
            if (strTrim.contains("/")) {
                strSubstring = strTrim.substring(strTrim.lastIndexOf(47) + 1);
                if (strSubstring.contains("?")) {
                    strSubstring = strSubstring.substring(0, strSubstring.indexOf(63));
                }
            }
        } catch (Exception e7) {
            WLFLog.e(TAG, e7);
        }
        if (!TextUtils.isEmpty(strSubstring) && isEncoded(strSubstring, str2)) {
            String strDecode = decode(strSubstring, str2);
            if (!TextUtils.isEmpty(strDecode)) {
                strSubstring = strDecode;
            }
        }
        return !TextUtils.isEmpty(strSubstring) ? strSubstring : strTrim;
    }

    public static boolean isEncoded(@NonNull String str, String str2) {
        String strDecode;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (EncodeInfo encodeInfo : SPECIAL_CHARACTER_ENCODER_MAP) {
            if (encodeInfo != null && str.contains(encodeInfo.needEncode)) {
                return false;
            }
        }
        try {
            strDecode = URLDecoder.decode(str, str2);
        } catch (UnsupportedEncodingException e7) {
            WLFLog.e(TAG, e7);
            strDecode = null;
        }
        return strDecode == null || !strDecode.equalsIgnoreCase(str);
    }

    public static boolean isUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return !TextUtils.isEmpty(getASCIIEncodedUrl(str, "UTF-8"));
    }
}
