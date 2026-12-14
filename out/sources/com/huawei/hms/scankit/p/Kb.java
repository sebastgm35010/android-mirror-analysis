package com.huawei.hms.scankit.p;

import com.blankj.utilcode.constant.PermissionConstants;
import com.huawei.hms.ml.scan.HmsScan;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class Kb extends Fb {
    private static void a(String[] strArr, HmsScan.EventTime eventTime) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        for (String str : strArr) {
            C0660zb.a(str, eventTime);
        }
    }

    @Override // com.huawei.hms.scankit.p.Fb
    public HmsScan b(com.huawei.hms.scankit.aiscan.common.x xVar) {
        String strA = Fb.a(xVar);
        if (!strA.startsWith("BEGIN:VEVENT")) {
            return null;
        }
        String str = strA + "\n";
        String strA2 = a("SUMMARY", str, true);
        String strA3 = a(PermissionConstants.LOCATION, str, true);
        String strA4 = a("ORGANIZER", str, true);
        String strA5 = a("DESCRIPTION", str, true);
        String strA6 = a("STATUS", str, true);
        String[] strArrB = b("DTSTART", str, true);
        String[] strArrB2 = b("DTEND", str, true);
        HmsScan.EventTime eventTime = new HmsScan.EventTime(-1, -1, -1, -1, -1, -1, false, "");
        HmsScan.EventTime eventTime2 = new HmsScan.EventTime(-1, -1, -1, -1, -1, -1, false, "");
        a(strArrB, eventTime);
        a(strArrB2, eventTime2);
        return new HmsScan(xVar.i(), Fb.a(xVar.b()), strA2, HmsScan.EVENT_INFO_FORM, xVar.g(), Fb.a(xVar.h()), null, new com.huawei.hms.scankit.F(new HmsScan.EventInfo(strA2, eventTime, eventTime2, strA3, strA5, strA4, strA6)));
    }

    private static String a(CharSequence charSequence, String str, boolean z6) {
        List<List<String>> listA = Jb.a(charSequence, str, z6, false);
        return (listA == null || listA.isEmpty()) ? "" : listA.get(listA.size() - 1).get(0);
    }

    private static String[] b(CharSequence charSequence, String str, boolean z6) {
        List<List<String>> listA = Jb.a(charSequence, str, z6, false);
        if (listA != null && !listA.isEmpty()) {
            int size = listA.size();
            String[] strArr = new String[size];
            for (int i7 = 0; i7 < size; i7++) {
                strArr[i7] = listA.get(i7).get(0);
            }
            return strArr;
        }
        return new String[0];
    }
}
