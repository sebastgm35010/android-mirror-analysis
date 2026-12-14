package javax.jmdns.impl;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.jmdns.ServiceInfo;

/* JADX INFO: loaded from: classes7.dex */
class ServiceTypeDecoder {
    private static final Pattern SUBTYPE_PATTERN = Pattern.compile("^((.*)\\._)?_?(.*)\\._sub\\._([^.]*)\\._([^.]*)\\.(.*)\\.?$");
    private static final Pattern PATTERN = Pattern.compile("^((.*)?\\._)?([^.]*)\\._([^.]*)\\.(.*)\\.?$");
    private static final Pattern TYPE_A_PATTERN = Pattern.compile("^([^.]*)\\.(.*)\\.?$");

    private ServiceTypeDecoder() {
    }

    static Map<ServiceInfo.Fields, String> decodeQualifiedNameMap(String str, String str2, String str3) {
        Map<ServiceInfo.Fields, String> mapDecodeQualifiedNameMapForType = decodeQualifiedNameMapForType(str);
        mapDecodeQualifiedNameMapForType.put(ServiceInfo.Fields.Instance, str2);
        mapDecodeQualifiedNameMapForType.put(ServiceInfo.Fields.Subtype, str3);
        return ServiceInfoImpl.checkQualifiedNameMap(mapDecodeQualifiedNameMapForType);
    }

    static Map<ServiceInfo.Fields, String> decodeQualifiedNameMapForType(String str) {
        String strSubstring;
        String strOriginalCase;
        String str2;
        String strOriginalCase2;
        String lowerCase = str.toLowerCase();
        String strOriginalCase3 = "";
        if (lowerCase.contains("in-addr.arpa") || lowerCase.contains("ip6.arpa")) {
            int iIndexOf = lowerCase.contains("in-addr.arpa") ? lowerCase.indexOf("in-addr.arpa") : lowerCase.indexOf("ip6.arpa");
            String strRemoveSeparators = ServiceInfoImpl.removeSeparators(str.substring(0, iIndexOf));
            strSubstring = str.substring(iIndexOf);
            lowerCase = "";
            strOriginalCase = lowerCase;
            strOriginalCase3 = strRemoveSeparators;
            str2 = strOriginalCase;
        } else {
            Matcher matcher = SUBTYPE_PATTERN.matcher(lowerCase);
            if (matcher.matches()) {
                strOriginalCase3 = originalCase(str, matcher, 2);
                String strOriginalCase4 = originalCase(str, matcher, 3);
                strOriginalCase2 = originalCase(str, matcher, 4);
                strOriginalCase = originalCase(str, matcher, 5);
                strSubstring = originalCase(str, matcher, 6);
                str2 = strOriginalCase4;
            } else {
                Matcher matcher2 = PATTERN.matcher(lowerCase);
                if (matcher2.matches()) {
                    String strOriginalCase5 = originalCase(str, matcher2, 2);
                    strOriginalCase2 = originalCase(str, matcher2, 3);
                    String strOriginalCase6 = originalCase(str, matcher2, 4);
                    strSubstring = originalCase(str, matcher2, 5);
                    str2 = "";
                    strOriginalCase = strOriginalCase6;
                    strOriginalCase3 = strOriginalCase5;
                } else {
                    Matcher matcher3 = TYPE_A_PATTERN.matcher(lowerCase);
                    if (matcher3.matches()) {
                        String strOriginalCase7 = originalCase(str, matcher3, 1);
                        strSubstring = originalCase(str, matcher3, 2);
                        str2 = "";
                        strOriginalCase = str2;
                        strOriginalCase3 = strOriginalCase7;
                        lowerCase = strOriginalCase;
                    } else {
                        strSubstring = "";
                        str2 = strSubstring;
                        strOriginalCase = str2;
                    }
                }
            }
            lowerCase = strOriginalCase2;
        }
        return ServiceInfoImpl.createQualifiedMap(strOriginalCase3, ServiceInfoImpl.removeSeparators(lowerCase), strOriginalCase, ServiceInfoImpl.removeSeparators(strSubstring), str2);
    }

    private static String originalCase(String str, Matcher matcher, int i7) {
        if (matcher.start(i7) == -1 || str == null) {
            return "";
        }
        int iStart = matcher.start(i7);
        int iEnd = matcher.end(i7);
        return (iStart < 0 || iStart > str.length() || iEnd < 0 || iEnd > str.length()) ? "" : str.substring(matcher.start(i7), matcher.end(i7));
    }
}
