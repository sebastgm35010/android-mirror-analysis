package com.huawei.hianalytics.mn.no.pq;

import android.os.Build;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class pq {
    public static com.huawei.hianalytics.mn.no.op.no.qr mn() {
        com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "generate UploadData");
        st.mn().no();
        if (!TextUtils.isEmpty(st.mn().pq())) {
            return new com.huawei.hianalytics.mn.no.op.no.qr(st.mn().op());
        }
        com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "event chifer is empty");
        return null;
    }

    public static Map<String, String> no(String str, String str2) {
        HashMap map = new HashMap();
        map.put("App-Id", com.huawei.hianalytics.mn.mn.no.qr());
        map.put("App-Ver", com.huawei.hianalytics.mn.mn.no.rs());
        map.put("Sdk-Name", "hianalytics");
        map.put("Sdk-Ver", "2.2.0.304");
        map.put("Device-Type", Build.MODEL);
        map.put("servicetag", str);
        com.huawei.hianalytics.mn.no.qr.mn.mn("hmsSdk", "sendData RequestId : %s", str2);
        map.put("Request-Id", str2);
        return map;
    }

    public static com.huawei.hianalytics.mn.qr.mn mn(String str, String str2) {
        com.huawei.hianalytics.mn.qr.mn mnVar = new com.huawei.hianalytics.mn.qr.mn();
        mnVar.mn(com.huawei.hianalytics.mn.op.no.mn.mn().pq(str, str2));
        return mnVar;
    }

    public static com.huawei.hianalytics.mn.qr.no mn(String str, String str2, String str3, String str4) {
        com.huawei.hianalytics.mn.qr.no noVar = new com.huawei.hianalytics.mn.qr.no();
        noVar.rs(str);
        noVar.mn(com.huawei.hianalytics.mn.mn.no.qr());
        noVar.op(str2);
        noVar.qr(str4);
        StringBuffer stringBuffer = new StringBuffer("hmshi");
        stringBuffer.append(str3);
        stringBuffer.append("qrt");
        noVar.pq(stringBuffer.toString());
        return noVar;
    }

    public static com.huawei.hianalytics.mn.qr.op mn(String str, String str2, String str3) {
        com.huawei.hianalytics.mn.qr.op opVar = new com.huawei.hianalytics.mn.qr.op();
        opVar.mn(com.huawei.hianalytics.mn.mn.no.no());
        opVar.no(com.huawei.hianalytics.mn.mn.no.pq());
        opVar.op(str3);
        opVar.pq(com.huawei.hianalytics.mn.op.no.mn.mn().qr(str2, str));
        return opVar;
    }
}
