package com.huawei.hms.scankit.p;

import android.text.TextUtils;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.huawei.hms.ml.scan.HmsScan;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.tb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0636tb extends Fb {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f44574g = Pattern.compile("(?:MECARD:)([\\s\\S]+)", 2);

    private static HmsScan.PeopleName a(String str, String str2) {
        HmsScan.PeopleName peopleName = new HmsScan.PeopleName("", "", "", "", "", "", "");
        peopleName.spelling = str2;
        int iIndexOf = str.indexOf(",");
        if (iIndexOf < 0) {
            peopleName.fullName = str;
            String[] strArrSplit = str.split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            if (strArrSplit.length > 0) {
                peopleName.givenName = strArrSplit[0];
            }
            if (strArrSplit.length > 1) {
                peopleName.familyName = strArrSplit[1];
            }
        } else {
            peopleName.familyName = str.substring(0, iIndexOf);
            int i7 = iIndexOf + 1;
            int iIndexOf2 = str.indexOf(",", i7);
            if (iIndexOf2 < 0) {
                peopleName.givenName = str.substring(i7);
            } else {
                peopleName.givenName = str.substring(i7, iIndexOf2);
            }
            peopleName.fullName = peopleName.givenName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + peopleName.familyName;
        }
        return peopleName;
    }

    private static HmsScan.TelPhoneNumber[] c(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return new HmsScan.TelPhoneNumber[0];
        }
        HmsScan.TelPhoneNumber[] telPhoneNumberArr = new HmsScan.TelPhoneNumber[strArr.length];
        for (int i7 = 0; i7 < strArr.length; i7++) {
            telPhoneNumberArr[i7] = new HmsScan.TelPhoneNumber(HmsScan.TelPhoneNumber.OTHER_USE_TYPE, strArr[i7]);
        }
        return telPhoneNumberArr;
    }

    @Override // com.huawei.hms.scankit.p.Fb
    public HmsScan b(com.huawei.hms.scankit.aiscan.common.x xVar) {
        String strA = Fb.a(xVar);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        Matcher matcher = f44574g.matcher(strA);
        if (!matcher.matches()) {
            return null;
        }
        String[] strArrSplit = matcher.group(1).split("(?<=(?<!\\\\)(?:\\\\\\\\){0,100});");
        String strA2 = a(strArrSplit, "N:");
        if (strA2.length() == 0) {
            return null;
        }
        String[] strArrB = b(strArrSplit, "TEL:");
        String[] strArrB2 = b(strArrSplit, "EMAIL:");
        String[] strArrB3 = b(strArrSplit, "ADR:");
        String[] strArrB4 = b(strArrSplit, "URL:");
        String strA3 = a(strArrSplit, "SOUND:");
        HmsScan.ContactDetail contactDetail = new HmsScan.ContactDetail(a(strA2, strA3), "", a(strArrSplit, "ORG:"), c(strArrB), b(strArrB2), a(strArrB3), strArrB4, a(strArrSplit, "NOTE:"));
        return new HmsScan(xVar.i(), Fb.a(xVar.b()), contactDetail.peopleName.fullName, HmsScan.CONTACT_DETAIL_FORM, xVar.g(), Fb.a(xVar.h()), null, new com.huawei.hms.scankit.F(contactDetail));
    }

    private static HmsScan.AddressInfo[] a(String[] strArr) {
        if (strArr != null && strArr.length != 0) {
            HmsScan.AddressInfo[] addressInfoArr = new HmsScan.AddressInfo[strArr.length];
            for (int i7 = 0; i7 < strArr.length; i7++) {
                addressInfoArr[i7] = new HmsScan.AddressInfo(new String[]{strArr[i7]}, HmsScan.AddressInfo.OTHER_USE_TYPE);
            }
            return addressInfoArr;
        }
        return new HmsScan.AddressInfo[0];
    }

    private static String a(String[] strArr, String str) {
        for (String str2 : strArr) {
            if (str2.startsWith(str)) {
                return Fb.b(str2.substring(str.length()));
            }
        }
        return "";
    }

    private static HmsScan.EmailContent[] b(String[] strArr) {
        if (strArr != null && strArr.length != 0) {
            HmsScan.EmailContent[] emailContentArr = new HmsScan.EmailContent[strArr.length];
            for (int i7 = 0; i7 < strArr.length; i7++) {
                emailContentArr[i7] = new HmsScan.EmailContent(strArr[i7], "", "", HmsScan.EmailContent.OTHER_USE_TYPE);
            }
            return emailContentArr;
        }
        return new HmsScan.EmailContent[0];
    }

    private static String[] b(String[] strArr, String str) {
        ArrayList arrayList = new ArrayList(5);
        for (String str2 : strArr) {
            if (str2.startsWith(str)) {
                arrayList.add(Fb.b(str2.substring(str.length())));
            }
        }
        return (String[]) arrayList.toArray(Fb.f44007f);
    }
}
