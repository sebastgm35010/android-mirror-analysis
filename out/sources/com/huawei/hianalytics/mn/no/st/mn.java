package com.huawei.hianalytics.mn.no.st;

import com.huawei.hianalytics.mn.no.b.pq;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class mn {
    private String mn = com.huawei.hianalytics.mn.mn.no.a().getFilesDir().getPath();

    mn() {
    }

    private String no(String str) {
        return this.mn + "/hms/component/".replace("component", str);
    }

    private String op() {
        return "f6040d0e807aaec325ecf44823765544e92905158169f694b282bf17388632cf95a83bae7d2d235c1f039b0df1dcca5fda619b6f7f459f2ff8d70ddb7b601592fe29fcae58c028f319b3b12495e67aa5390942a997a8cb572c8030b2df5c2b622608bea02b0c3e5d4dff3f72c9e3204049a45c0760cd3604af8d57f0e0c693cc";
    }

    public String mn() throws Throwable {
        String strMn;
        String strMn2;
        String strMn3;
        String strMn4;
        String strOp = op();
        if (no()) {
            com.huawei.hianalytics.mn.no.qr.mn.no("ComponentManager", "refresh components");
            com.huawei.hianalytics.mn.no.mn.no noVarMn = com.huawei.hianalytics.mn.no.mn.no.mn();
            com.huawei.hianalytics.mn.no.mn.no.mn mnVar = com.huawei.hianalytics.mn.no.mn.no.mn.RSA;
            strMn = noVarMn.no(mnVar);
            mn("aprpap", strMn);
            strMn2 = com.huawei.hianalytics.mn.no.mn.no.mn().no(mnVar);
            mn("febdoc", strMn2);
            strMn3 = com.huawei.hianalytics.mn.no.mn.no.mn().no(mnVar);
            mn("marfil", strMn3);
            strMn4 = com.huawei.hianalytics.mn.no.mn.no.mn().no(mnVar);
            mn("maywnj", strMn4);
            com.huawei.hianalytics.mn.no.uv.mn.mn(com.huawei.hianalytics.mn.mn.no.a(), "Privacy_MY", "assemblyFlash", System.currentTimeMillis());
        } else {
            strMn = mn("aprpap");
            strMn2 = mn("febdoc");
            strMn3 = mn("marfil");
            strMn4 = mn("maywnj");
        }
        return com.huawei.hianalytics.mn.no.mn.no.mn().mn(mn(strMn, strMn2, strMn3, strOp), com.huawei.hianalytics.mn.no.mn.no.mn().no(strMn4));
    }

    private String mn(String str) throws Throwable {
        File file = new File(no(str), "hianalytics_".concat(String.valueOf(str)));
        if (mn(file)) {
            return pq.mn(file);
        }
        String strNo = com.huawei.hianalytics.mn.no.mn.no.mn().no(com.huawei.hianalytics.mn.no.mn.no.mn.RSA);
        pq.mn(file, strNo);
        return strNo;
    }

    private boolean no() {
        long jNo = com.huawei.hianalytics.mn.no.uv.mn.no(com.huawei.hianalytics.mn.mn.no.a(), "Privacy_MY", "assemblyFlash", -1L);
        if (-1 != jNo) {
            return System.currentTimeMillis() - jNo > 31536000000L;
        }
        com.huawei.hianalytics.mn.no.qr.mn.no("ComponentManager", "First init components");
        return true;
    }

    private void mn(String str, String str2) throws Throwable {
        File file = new File(no(str));
        File file2 = new File(no(str), "hianalytics_".concat(String.valueOf(str)));
        if (!file.exists() && file.mkdirs()) {
            com.huawei.hianalytics.mn.no.qr.mn.no("ComponentManager", "file directory is mkdirs");
        }
        if (mn(file2)) {
            pq.mn(file2, str2);
        } else {
            com.huawei.hianalytics.mn.no.qr.mn.op("ComponentManager", "refreshComponent():file is not found,and file is create failed");
        }
    }

    private boolean mn(File file) {
        if (file.exists()) {
            return true;
        }
        try {
            return file.createNewFile();
        } catch (IOException unused) {
            com.huawei.hianalytics.mn.no.qr.mn.op("ComponentManager", "create new file error!");
            return false;
        }
    }

    private char[] mn(String str, String str2, String str3, String str4) {
        byte[] bArrNo = com.huawei.hianalytics.mn.no.mn.no.mn().no(str);
        byte[] bArrNo2 = com.huawei.hianalytics.mn.no.mn.no.mn().no(str2);
        byte[] bArrNo3 = com.huawei.hianalytics.mn.no.mn.no.mn().no(str3);
        byte[] bArrNo4 = com.huawei.hianalytics.mn.no.mn.no.mn().no(str4);
        int length = bArrNo.length;
        if (length > bArrNo2.length) {
            length = bArrNo2.length;
        }
        if (length > bArrNo3.length) {
            length = bArrNo3.length;
        }
        if (length > bArrNo4.length) {
            length = bArrNo4.length;
        }
        char[] cArr = new char[length];
        for (int i7 = 0; i7 < length; i7++) {
            cArr[i7] = (char) (((bArrNo[i7] ^ bArrNo2[i7]) ^ bArrNo3[i7]) ^ bArrNo4[i7]);
        }
        return cArr;
    }
}
