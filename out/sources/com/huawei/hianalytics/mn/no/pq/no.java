package com.huawei.hianalytics.mn.no.pq;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class no {
    private List<com.huawei.hianalytics.mn.no.op.no.pq> mn;

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private String f42999no;
    private String op;
    private String pq;

    public no(List<com.huawei.hianalytics.mn.no.op.no.pq> list, String str, String str2, String str3) {
        this.mn = list;
        this.f42999no = str;
        this.op = str2;
        this.pq = str3;
    }

    public void mn() {
        if (!"_default_config_tag".equals(this.op)) {
            mn(this.mn, this.op, this.f42999no);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (com.huawei.hianalytics.mn.no.op.no.pq pqVar : this.mn) {
            String strMn = pqVar.mn();
            if (TextUtils.isEmpty(strMn) || "oper".equals(strMn)) {
                arrayList4.add(pqVar);
            } else if ("maint".equals(strMn)) {
                arrayList.add(pqVar);
            } else if ("preins".equals(strMn)) {
                arrayList2.add(pqVar);
            } else if ("diffprivacy".equals(strMn)) {
                arrayList3.add(pqVar);
            }
        }
        mn(arrayList4, "oper", "_default_config_tag");
        mn(arrayList, "maint", "_default_config_tag");
        mn(arrayList2, "preins", "_default_config_tag");
        mn(arrayList3, "diffprivacy", "_default_config_tag");
    }

    private void mn(List<com.huawei.hianalytics.mn.no.op.no.pq> list, String str, String str2) {
        if (list.isEmpty()) {
            return;
        }
        int size = (list.size() / 500) + 1;
        for (int i7 = 0; i7 < size; i7++) {
            int i8 = i7 * 500;
            List<com.huawei.hianalytics.mn.no.op.no.pq> listSubList = list.subList(i8, Math.min(list.size(), i8 + 500));
            String strReplace = UUID.randomUUID().toString().replace("-", "");
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jSt = ((long) com.huawei.hianalytics.mn.mn.op.st(str2, str)) * 86400000;
            ArrayList arrayList = new ArrayList();
            for (com.huawei.hianalytics.mn.no.op.no.pq pqVar : listSubList) {
                if (!com.huawei.hianalytics.mn.no.b.no.mn(pqVar.no(), jCurrentTimeMillis, jSt)) {
                    arrayList.add(pqVar);
                }
            }
            if (arrayList.size() > 0) {
                new op(str2, str, this.pq, arrayList, strReplace).mn();
            } else {
                com.huawei.hianalytics.mn.no.qr.mn.op("DataOrganizeHandler", "No data to report handler");
            }
        }
    }
}
