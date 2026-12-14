package org.apache.mina.proxy.utils;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.security.sasl.AuthenticationException;
import javax.security.sasl.SaslException;

/* JADX INFO: loaded from: classes8.dex */
public class StringUtilities {
    public static void addValueToHeader(Map<String, List<String>> map, String str, String str2, boolean z6) {
        List<String> arrayList = map.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>(1);
            map.put(str, arrayList);
        }
        if (z6 && arrayList.size() == 1) {
            arrayList.set(0, str2);
        } else {
            arrayList.add(str2);
        }
    }

    public static void copyDirective(HashMap<String, String> map, StringBuilder sb, String str) {
        String str2 = map.get(str);
        if (str2 != null) {
            sb.append(str);
            sb.append(" = \"");
            sb.append(str2);
            sb.append("\", ");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.security.sasl.SaslException */
    private static void extractDirective(HashMap<String, String> map, String str, String str2) throws SaslException {
        if (map.get(str) == null) {
            map.put(str, str2);
            return;
        }
        throw new SaslException("Peer sent more than one " + str + " directive");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.security.sasl.AuthenticationException */
    public static String getDirectiveValue(HashMap<String, String> map, String str, boolean z6) throws AuthenticationException {
        String str2 = map.get(str);
        if (str2 != null) {
            return str2;
        }
        if (!z6) {
            return "";
        }
        throw new AuthenticationException("\"" + str + "\" mandatory directive is missing");
    }

    public static String getSingleValuedHeader(Map<String, List<String>> map, String str) {
        List<String> list = map.get(str);
        if (list == null) {
            return null;
        }
        if (list.size() <= 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("Header with key [\"" + str + "\"] isn't single valued !");
    }

    public static boolean isLws(byte b7) {
        return b7 == 9 || b7 == 10 || b7 == 13 || b7 == 32;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.security.sasl.SaslException */
    public static HashMap<String, String> parseDirectives(byte[] bArr) throws SaslException {
        HashMap<String, String> map = new HashMap<>();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(10);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(10);
        int iSkipLws = skipLws(bArr, 0);
        while (true) {
            boolean z6 = false;
            boolean z7 = false;
            boolean z8 = true;
            while (iSkipLws < bArr.length) {
                byte b7 = bArr[iSkipLws];
                if (!z8) {
                    if (z6) {
                        if (b7 == 92) {
                            int i7 = iSkipLws + 1;
                            if (i7 >= bArr.length) {
                                throw new SaslException("Unmatched quote found for directive: " + byteArrayOutputStream.toString() + " with value: " + byteArrayOutputStream2.toString());
                            }
                            byteArrayOutputStream2.write(bArr[i7]);
                            iSkipLws += 2;
                        } else if (b7 == 34) {
                            iSkipLws++;
                            z6 = false;
                            z7 = true;
                        } else {
                            byteArrayOutputStream2.write(b7);
                        }
                    } else if (isLws(b7) || b7 == 44) {
                        extractDirective(map, byteArrayOutputStream.toString(), byteArrayOutputStream2.toString());
                        byteArrayOutputStream.reset();
                        byteArrayOutputStream2.reset();
                        iSkipLws = skipLws(bArr, iSkipLws + 1);
                    } else {
                        if (z7) {
                            throw new SaslException("Expecting comma or linear whitespace after quoted string: \"" + byteArrayOutputStream2.toString() + "\"");
                        }
                        byteArrayOutputStream2.write(b7);
                    }
                    iSkipLws++;
                } else if (b7 == 44) {
                    if (byteArrayOutputStream.size() != 0) {
                        throw new SaslException("Directive key contains a ',':" + byteArrayOutputStream);
                    }
                    iSkipLws = skipLws(bArr, iSkipLws + 1);
                } else if (b7 == 61) {
                    if (byteArrayOutputStream.size() == 0) {
                        throw new SaslException("Empty directive key");
                    }
                    iSkipLws = skipLws(bArr, iSkipLws + 1);
                    if (iSkipLws >= bArr.length) {
                        throw new SaslException("Valueless directive found: " + byteArrayOutputStream.toString());
                    }
                    if (bArr[iSkipLws] == 34) {
                        iSkipLws++;
                        z8 = false;
                        z6 = true;
                    } else {
                        z8 = false;
                    }
                } else if (isLws(b7)) {
                    iSkipLws = skipLws(bArr, iSkipLws + 1);
                    if (iSkipLws >= bArr.length) {
                        throw new SaslException("'=' expected after key: " + byteArrayOutputStream.toString());
                    }
                    if (bArr[iSkipLws] != 61) {
                        throw new SaslException("'=' expected after key: " + byteArrayOutputStream.toString());
                    }
                } else {
                    byteArrayOutputStream.write(b7);
                    iSkipLws++;
                }
            }
            if (!z6) {
                if (byteArrayOutputStream.size() > 0) {
                    extractDirective(map, byteArrayOutputStream.toString(), byteArrayOutputStream2.toString());
                }
                return map;
            }
            throw new SaslException("Unmatched quote found for directive: " + byteArrayOutputStream.toString() + " with value: " + byteArrayOutputStream2.toString());
        }
    }

    private static int skipLws(byte[] bArr, int i7) {
        while (i7 < bArr.length) {
            if (!isLws(bArr[i7])) {
                return i7;
            }
            i7++;
        }
        return i7;
    }

    public static String stringTo8859_1(String str) throws UnsupportedEncodingException {
        return str == null ? "" : new String(str.getBytes("UTF8"), "8859_1");
    }

    public static String copyDirective(HashMap<String, String> map, HashMap<String, String> map2, String str) {
        String str2 = map.get(str);
        if (str2 != null) {
            map2.put(str, str2);
        }
        return str2;
    }
}
