package com.huawei.hianalytics.mn.no.st;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public class no {
    private static no mn;

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private String f43007no;
    private String op;

    public static no mn() {
        if (mn == null) {
            pq();
        }
        return mn;
    }

    private static synchronized void pq() {
        if (mn == null) {
            mn = new no();
        }
    }

    private String qr() {
        String strNo = com.huawei.hianalytics.mn.no.uv.mn.no(com.huawei.hianalytics.mn.mn.no.a(), "Privacy_MY", "PrivacyData", "");
        com.huawei.hianalytics.mn.no.mn.no noVarMn = com.huawei.hianalytics.mn.no.mn.no.mn();
        if (TextUtils.isEmpty(strNo)) {
            String strNo2 = noVarMn.no(com.huawei.hianalytics.mn.no.mn.no.mn.AES);
            mn(strNo2);
            return strNo2;
        }
        com.huawei.hianalytics.mn.no.mn.no.mn mnVar = com.huawei.hianalytics.mn.no.mn.no.mn.AES;
        String strMn = noVarMn.mn(mnVar).mn(rs(), strNo);
        if (!TextUtils.isEmpty(strMn)) {
            return strMn;
        }
        String strNo3 = noVarMn.no(mnVar);
        mn(strNo3);
        return strNo3;
    }

    private String rs() {
        if (TextUtils.isEmpty(this.op)) {
            this.op = new mn().mn();
        }
        return this.op;
    }

    public void no() {
        String strNo = com.huawei.hianalytics.mn.no.mn.no.mn().no(com.huawei.hianalytics.mn.no.mn.no.mn.AES);
        if (mn(strNo)) {
            this.f43007no = strNo;
        }
    }

    public String op() {
        if (TextUtils.isEmpty(this.f43007no)) {
            this.f43007no = qr();
        }
        return this.f43007no;
    }

    private boolean mn(String str) {
        com.huawei.hianalytics.mn.no.qr.mn.no("RootKeyManager", "refresh sp aes key");
        String strNo = com.huawei.hianalytics.mn.no.mn.no.mn().mn(com.huawei.hianalytics.mn.no.mn.no.mn.AES).no(rs(), str);
        if (TextUtils.isEmpty(strNo)) {
            com.huawei.hianalytics.mn.no.qr.mn.no("RootKeyManager", "refreshLocalKey(): encrypted key is empty");
            return false;
        }
        com.huawei.hianalytics.mn.no.uv.mn.mn(com.huawei.hianalytics.mn.mn.no.a(), "Privacy_MY", "PrivacyData", strNo);
        com.huawei.hianalytics.mn.no.uv.mn.mn(com.huawei.hianalytics.mn.mn.no.a(), "Privacy_MY", "flashKeyTime", System.currentTimeMillis());
        return true;
    }
}
