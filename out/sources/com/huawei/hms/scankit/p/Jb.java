package com.huawei.hms.scankit.p;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.ml.scan.HmsScan;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class Jb extends Fb {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f44040g = Pattern.compile("\r?\n[ \t]");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f44041h = Pattern.compile(ContainerUtils.KEY_VALUE_DELIMITER);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f44042i = Pattern.compile(";");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f44043j = Pattern.compile("(?<!\\\\);+");

    static List<List<String>> a(CharSequence charSequence, String str, boolean z6, boolean z7) {
        ArrayList arrayList;
        int i7;
        String str2;
        int iIndexOf;
        int i8;
        String strReplaceAll;
        int length = str.length();
        int i9 = 0;
        int i10 = 0;
        ArrayList arrayList2 = null;
        while (i10 < length) {
            Matcher matcher = Pattern.compile("(?:^|\n)" + ((Object) charSequence) + "(?:;([^:\n(?![ |\t])]*))?:").matcher(str);
            if (i10 > 0) {
                i10--;
            }
            if (!matcher.find(i10)) {
                break;
            }
            int iEnd = matcher.end(i9);
            String strGroup = matcher.group(1);
            if (strGroup != null) {
                String[] strArrSplit = f44042i.split(strGroup);
                int length2 = strArrSplit.length;
                int i11 = i9;
                i7 = i11;
                arrayList = null;
                str2 = null;
                while (i11 < length2) {
                    String str3 = strArrSplit[i11];
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    arrayList.add(str3);
                    String[] strArrSplit2 = f44041h.split(str3, 2);
                    if (strArrSplit2.length > 1) {
                        String str4 = strArrSplit2[i9];
                        String str5 = strArrSplit2[1];
                        if ("ENCODING".equalsIgnoreCase(str4) && "QUOTED-PRINTABLE".equalsIgnoreCase(str5)) {
                            i7 = 1;
                        } else if ("CHARSET".equalsIgnoreCase(str4)) {
                            str2 = str5;
                        } else {
                            "VALUE".equalsIgnoreCase(str4);
                        }
                    }
                    i11++;
                    i9 = 0;
                }
            } else {
                arrayList = null;
                i7 = 0;
                str2 = null;
            }
            int i12 = iEnd;
            while (true) {
                iIndexOf = str.indexOf(10, i12);
                if (iIndexOf < 0) {
                    break;
                }
                if (iIndexOf < str.length() - 1) {
                    int i13 = iIndexOf + 1;
                    if (str.charAt(i13) == ' ' || str.charAt(i13) == '\t') {
                        i12 = iIndexOf + 2;
                    }
                }
                if (i7 == 0 || !(a(iIndexOf, 1, str) || a(iIndexOf, 2, str))) {
                    break;
                }
                i12 = iIndexOf + 1;
            }
            if (iIndexOf < 0) {
                i10 = length;
                i9 = 0;
            } else {
                if (iIndexOf <= iEnd) {
                    i8 = 0;
                } else {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                    }
                    if (iIndexOf >= 1 && str.charAt(iIndexOf - 1) == '\r') {
                        iIndexOf--;
                    }
                    String strSubstring = str.substring(iEnd, iIndexOf);
                    if (z6) {
                        strSubstring = strSubstring.trim();
                    }
                    if (i7 != 0) {
                        strReplaceAll = a((CharSequence) strSubstring, str2);
                        if (z7) {
                            strReplaceAll = f44043j.matcher(strReplaceAll).replaceAll(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).trim();
                        }
                    } else {
                        if (z7) {
                            strSubstring = f44043j.matcher(strSubstring).replaceAll(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).trim();
                        }
                        strReplaceAll = f44040g.matcher(strSubstring).replaceAll("");
                    }
                    if (arrayList == null) {
                        ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(strReplaceAll);
                        arrayList2.add(arrayList3);
                        i8 = 0;
                    } else {
                        i8 = 0;
                        arrayList.add(0, strReplaceAll);
                        arrayList2.add(arrayList);
                    }
                }
                i9 = i8;
                i10 = iIndexOf + 1;
            }
        }
        return arrayList2;
    }

    private static HmsScan.TelPhoneNumber[] c(String[] strArr, String[] strArr2) {
        if (strArr.length != strArr2.length) {
            return new HmsScan.TelPhoneNumber[0];
        }
        HmsScan.TelPhoneNumber[] telPhoneNumberArr = new HmsScan.TelPhoneNumber[strArr.length];
        for (int i7 = 0; i7 < strArr.length; i7++) {
            int i8 = HmsScan.TelPhoneNumber.OTHER_USE_TYPE;
            HmsScan.TelPhoneNumber telPhoneNumber = new HmsScan.TelPhoneNumber(i8, strArr2[i7]);
            String str = strArr[i7];
            if (str != null) {
                if (str.equals("WORK")) {
                    telPhoneNumber.useType = HmsScan.TelPhoneNumber.OFFICE_USE_TYPE;
                } else if (strArr[i7].equals("HOME")) {
                    telPhoneNumber.useType = HmsScan.TelPhoneNumber.RESIDENTIAL_USE_TYPE;
                } else if (strArr[i7].equals("CELL")) {
                    telPhoneNumber.useType = HmsScan.TelPhoneNumber.CELLPHONE_NUMBER_USE_TYPE;
                } else if (strArr[i7].equals(DirectionsCriteria.AMENITY_TYPE_FAX)) {
                    telPhoneNumber.useType = HmsScan.TelPhoneNumber.FAX_USE_TYPE;
                } else {
                    telPhoneNumber.useType = i8;
                }
            }
            telPhoneNumberArr[i7] = telPhoneNumber;
        }
        return telPhoneNumberArr;
    }

    @Override // com.huawei.hms.scankit.p.Fb
    public HmsScan b(com.huawei.hms.scankit.aiscan.common.x xVar) {
        String strA = Fb.a(xVar);
        if (!strA.startsWith("BEGIN:VCARD")) {
            return null;
        }
        String str = strA + "\n";
        String strB = b((CharSequence) "N", str, true, false);
        if (strB == null || strB.isEmpty() || strB.split(";").length == 0) {
            return null;
        }
        String strB2 = b((CharSequence) "FN", str, true, false);
        if (strB2 == null || strB2.isEmpty()) {
            strB2 = c(strB);
        }
        String str2 = strB2;
        List<List<String>> listA = a((CharSequence) "TEL", str, true, false);
        List<List<String>> listA2 = a((CharSequence) "EMAIL", str, true, false);
        List<List<String>> listA3 = a((CharSequence) "ADR", str, true, true);
        return new HmsScan(xVar.i(), Fb.a(xVar.b()), str2, HmsScan.CONTACT_DETAIL_FORM, xVar.g(), Fb.a(xVar.h()), null, new com.huawei.hms.scankit.F(new HmsScan.ContactDetail(a(strB, str2), b((CharSequence) "TITLE", str, true, false), b((CharSequence) "ORG", str, true, true), c(b(listA), a(listA)), b(b(listA2), a(listA2)), a(b(listA3), a(listA3)), a(a((CharSequence) "URL", str, true, false)), null)));
    }

    private static String c(String str) {
        int iIndexOf;
        if (str == null || str.isEmpty()) {
            return null;
        }
        String[] strArr = new String[5];
        int i7 = 0;
        int i8 = 0;
        while (i7 < 4 && (iIndexOf = str.indexOf(59, i8)) >= 0) {
            strArr[i7] = str.substring(i8, iIndexOf);
            i7++;
            i8 = iIndexOf + 1;
        }
        strArr[i7] = str.substring(i8);
        StringBuilder sb = new StringBuilder(100);
        a(strArr, 3, sb);
        a(strArr, 1, sb);
        a(strArr, 2, sb);
        a(strArr, 0, sb);
        a(strArr, 4, sb);
        return sb.toString().trim();
    }

    private static String b(CharSequence charSequence, String str, boolean z6, boolean z7) {
        List<List<String>> listA = a(charSequence, str, z6, z7);
        String str2 = "";
        if (listA != null && !listA.isEmpty()) {
            for (List<String> list : listA) {
                if (list.get(0) != null && !list.get(0).isEmpty()) {
                    str2 = list.get(0);
                }
            }
        }
        return str2;
    }

    private static String[] b(Collection<List<String>> collection) {
        String strSubstring;
        if (collection != null && !collection.isEmpty()) {
            ArrayList arrayList = new ArrayList(collection.size());
            for (List<String> list : collection) {
                String str = list.get(0);
                if (str != null && !str.isEmpty()) {
                    int i7 = 1;
                    while (true) {
                        if (i7 >= list.size()) {
                            strSubstring = null;
                            break;
                        }
                        strSubstring = list.get(i7);
                        int iIndexOf = strSubstring.indexOf(61);
                        if (iIndexOf < 0) {
                            break;
                        }
                        if ("TYPE".equals(strSubstring.substring(0, iIndexOf))) {
                            strSubstring = strSubstring.substring(iIndexOf + 1);
                            break;
                        }
                        i7++;
                    }
                    arrayList.add(strSubstring);
                }
            }
            return (String[]) arrayList.toArray(Fb.f44007f);
        }
        return new String[0];
    }

    private static String a(CharSequence charSequence, String str) {
        char cCharAt;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i7 = 0;
        while (i7 < length) {
            char cCharAt2 = charSequence.charAt(i7);
            if (cCharAt2 != '\n' && cCharAt2 != '\r') {
                if (cCharAt2 != '=') {
                    a(byteArrayOutputStream, str, sb);
                    sb.append(cCharAt2);
                } else if (i7 < length - 2 && (cCharAt = charSequence.charAt(i7 + 1)) != '\r' && cCharAt != '\n') {
                    i7 += 2;
                    char cCharAt3 = charSequence.charAt(i7);
                    int iA = Fb.a(cCharAt);
                    int iA2 = Fb.a(cCharAt3);
                    if (iA >= 0 && iA2 >= 0) {
                        byteArrayOutputStream.write((iA << 4) + iA2);
                    }
                }
            }
            i7++;
        }
        a(byteArrayOutputStream, str, sb);
        return sb.toString();
    }

    private static HmsScan.EmailContent[] b(String[] strArr, String[] strArr2) {
        if (strArr.length != strArr2.length) {
            return new HmsScan.EmailContent[0];
        }
        HmsScan.EmailContent[] emailContentArr = new HmsScan.EmailContent[strArr.length];
        for (int i7 = 0; i7 < strArr.length; i7++) {
            HmsScan.EmailContent emailContent = new HmsScan.EmailContent(strArr2[i7], "", "", HmsScan.EmailContent.OTHER_USE_TYPE);
            String str = strArr[i7];
            if (str != null) {
                if (str.equals("WORK")) {
                    emailContent.addressType = HmsScan.EmailContent.OFFICE_USE_TYPE;
                } else if (strArr[i7].equals("HOME")) {
                    emailContent.addressType = HmsScan.TelPhoneNumber.RESIDENTIAL_USE_TYPE;
                }
            }
            emailContentArr[i7] = emailContent;
        }
        return emailContentArr;
    }

    private static void a(ByteArrayOutputStream byteArrayOutputStream, String str, StringBuilder sb) {
        String str2;
        if (byteArrayOutputStream.size() > 0) {
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (str == null) {
                str2 = new String(byteArray, StandardCharsets.UTF_8);
            } else {
                try {
                    str2 = new String(byteArray, str);
                } catch (UnsupportedEncodingException unused) {
                    str2 = new String(byteArray, StandardCharsets.UTF_8);
                }
            }
            byteArrayOutputStream.reset();
            sb.append(str2);
        }
    }

    private static String[] a(Collection<List<String>> collection) {
        if (collection != null && !collection.isEmpty()) {
            ArrayList arrayList = new ArrayList(collection.size());
            Iterator<List<String>> it = collection.iterator();
            while (it.hasNext()) {
                String str = it.next().get(0);
                if (str != null && !str.isEmpty()) {
                    arrayList.add(str);
                }
            }
            return (String[]) arrayList.toArray(Fb.f44007f);
        }
        return new String[0];
    }

    private static HmsScan.PeopleName a(String str, String str2) {
        HmsScan.PeopleName peopleName = new HmsScan.PeopleName("", "", "", "", "", "", "");
        if (str != null) {
            String[] strArrSplit = str.split(";");
            if (strArrSplit.length > 0) {
                peopleName.familyName = strArrSplit[0];
            }
            if (strArrSplit.length > 1) {
                peopleName.givenName = strArrSplit[1];
            }
            if (strArrSplit.length > 2) {
                peopleName.middleName = strArrSplit[2];
            }
            if (strArrSplit.length > 3) {
                peopleName.namePrefix = strArrSplit[3];
            }
            if (strArrSplit.length > 4) {
                peopleName.nameSuffix = strArrSplit[4];
            }
        }
        if (str2 != null) {
            peopleName.fullName = str2;
        }
        return peopleName;
    }

    private static HmsScan.AddressInfo[] a(String[] strArr, String[] strArr2) {
        if (strArr.length != strArr2.length) {
            return new HmsScan.AddressInfo[0];
        }
        HmsScan.AddressInfo[] addressInfoArr = new HmsScan.AddressInfo[strArr.length];
        for (int i7 = 0; i7 < strArr.length; i7++) {
            HmsScan.AddressInfo addressInfo = new HmsScan.AddressInfo(new String[]{strArr2[i7]}, HmsScan.AddressInfo.OTHER_USE_TYPE);
            String str = strArr[i7];
            if (str != null) {
                if (str.equals("WORK")) {
                    addressInfo.addressType = HmsScan.AddressInfo.OFFICE_TYPE;
                } else if (strArr[i7].equals("HOME")) {
                    addressInfo.addressType = HmsScan.AddressInfo.RESIDENTIAL_USE_TYPE;
                }
            }
            addressInfoArr[i7] = addressInfo;
        }
        return addressInfoArr;
    }

    private static void a(String[] strArr, int i7, StringBuilder sb) {
        String str = strArr[i7];
        if (str == null || str.isEmpty()) {
            return;
        }
        if (sb.length() > 0) {
            sb.append(' ');
        }
        sb.append(strArr[i7]);
    }

    private static boolean a(int i7, int i8, String str) {
        return i7 >= i8 && str.charAt(i7 - i8) == '=';
    }
}
