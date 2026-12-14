package org.apache.ftpserver.util;

import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class StringUtils {
    public static final String formatHtml(String str, boolean z6, boolean z7, boolean z8) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = str.charAt(i7);
            if (cCharAt != '\n') {
                if (cCharAt != '\r') {
                    if (cCharAt != '\"') {
                        if (cCharAt == '&') {
                            sb.append("&amp;");
                        } else if (cCharAt != '<') {
                            if (cCharAt != '>') {
                                sb.append(cCharAt);
                            } else if (z7) {
                                sb.append("&gt;");
                            } else {
                                sb.append(cCharAt);
                            }
                        } else if (z7) {
                            sb.append("&lt;");
                        } else {
                            sb.append(cCharAt);
                        }
                    } else if (z8) {
                        sb.append("&quot;");
                    } else {
                        sb.append(cCharAt);
                    }
                }
            } else if (!z6) {
                sb.append(cCharAt);
            } else if (z7) {
                sb.append("&lt;br&gt;");
            } else {
                sb.append("<br>");
            }
        }
        return sb.toString();
    }

    public static final String pad(String str, char c7, boolean z6, int i7) {
        int length = str.length();
        if (length >= i7) {
            return str;
        }
        int i8 = i7 - length;
        StringBuilder sb = new StringBuilder(i8);
        for (int i9 = 0; i9 < i8; i9++) {
            sb.append(c7);
        }
        if (z6) {
            return str + sb.toString();
        }
        return sb.toString() + str;
    }

    public static final String replaceString(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = 0;
        while (true) {
            int iIndexOf = str.indexOf(str2, length);
            if (iIndexOf == -1) {
                sb.append(str.substring(length));
                return sb.toString();
            }
            sb.append(str.substring(length, iIndexOf));
            sb.append(str3);
            length = str2.length() + iIndexOf;
        }
    }

    public static final byte[] toByteArray(String str) {
        int length = str.length() >> 1;
        byte[] bArr = new byte[length];
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = i7 << 1;
            bArr[i7] = (byte) Integer.parseInt(str.substring(i8, i8 + 2), 16);
        }
        return bArr;
    }

    public static final String toHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length << 1);
        for (byte b7 : bArr) {
            String hexString = Integer.toHexString(b7 & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString().toUpperCase();
    }

    public static final String replaceString(String str, Object[] objArr) {
        int iIndexOf;
        int iIndexOf2 = str.indexOf(123, 0);
        if (iIndexOf2 == -1 || (iIndexOf = str.indexOf(125, 0)) == -1 || iIndexOf2 > iIndexOf) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str.substring(0, iIndexOf2));
        while (true) {
            sb.append(objArr[Integer.parseInt(str.substring(iIndexOf2 + 1, iIndexOf))]);
            int i7 = iIndexOf + 1;
            iIndexOf2 = str.indexOf(123, i7);
            if (iIndexOf2 == -1) {
                sb.append(str.substring(i7));
                break;
            }
            int iIndexOf3 = str.indexOf(125, i7);
            if (iIndexOf3 != -1 && iIndexOf2 <= iIndexOf3) {
                sb.append(str.substring(i7, iIndexOf2));
                iIndexOf = iIndexOf3;
            } else {
                sb.append(str.substring(i7));
                break;
            }
        }
        return sb.toString();
    }

    public static final String replaceString(String str, Map<String, Object> map) {
        int iIndexOf;
        int i7;
        int iIndexOf2 = str.indexOf(123, 0);
        if (iIndexOf2 == -1 || (iIndexOf = str.indexOf(125, 0)) == -1 || iIndexOf2 > iIndexOf) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str.substring(0, iIndexOf2));
        while (true) {
            Object obj = map.get(str.substring(iIndexOf2 + 1, iIndexOf));
            if (obj != null) {
                sb.append(obj);
            }
            i7 = iIndexOf + 1;
            iIndexOf2 = str.indexOf(123, i7);
            if (iIndexOf2 == -1) {
                sb.append(str.substring(i7));
            } else {
                int iIndexOf3 = str.indexOf(125, i7);
                if (iIndexOf3 == -1 || iIndexOf2 > iIndexOf3) {
                    break;
                }
                sb.append(str.substring(i7, iIndexOf2));
                iIndexOf = iIndexOf3;
            }
            return sb.toString();
        }
        sb.append(str.substring(i7));
        return sb.toString();
    }
}
