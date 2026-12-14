package com.huawei.hianalytics.mn.rs;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hianalytics.mn.no.op.mn.qr;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import java.util.LinkedHashMap;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes5.dex */
public class op {
    public qr mn;

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private String f43018no;

    public op(String str) {
        this.f43018no = str;
        this.mn = new qr(str);
        com.huawei.hianalytics.mn.no.op.mn.mn.mn().mn(this.f43018no, this.mn);
    }

    private com.huawei.hianalytics.mn.no.op.mn.op no(int i7) {
        if (i7 == 0) {
            return this.mn.no();
        }
        if (i7 == 1) {
            return this.mn.mn();
        }
        if (i7 == 2) {
            return this.mn.op();
        }
        if (i7 != 3) {
            return null;
        }
        return this.mn.pq();
    }

    public void mn(int i7) {
        com.huawei.hianalytics.mn.no.qr.mn.mn("hmsSdk", "HiAnalyticsInstance.onReport() is execute.TAG: %s,TYPE: %d", this.f43018no, Integer.valueOf(i7));
        no.mn().mn(this.f43018no, i7);
    }

    public void op(com.huawei.hianalytics.mn.no.op.mn.op opVar) {
        com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "HiAnalyticsInstanceImpl.setOperConf() is executed.TAG: " + this.f43018no);
        if (opVar != null) {
            this.mn.no(opVar);
        } else {
            this.mn.no(null);
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "HiAnalyticsInstanceImpl.setOperConf(): config for oper is null!");
        }
    }

    public void pq(com.huawei.hianalytics.mn.no.op.mn.op opVar) {
        com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "HiAnalyticsInstanceImpl.setPreInstallConf() is executed.TAG: " + this.f43018no);
        if (opVar != null) {
            this.mn.op(opVar);
        } else {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "HiAnalyticsInstanceImpl.setPreInstallConf(): config for PRE-INSTALL is null!");
            this.mn.op(null);
        }
    }

    private boolean op(int i7) {
        String strConcat;
        if (i7 != 2) {
            com.huawei.hianalytics.mn.no.op.mn.op opVarNo = no(i7);
            if (opVarNo != null && !TextUtils.isEmpty(opVarNo.tu())) {
                return true;
            }
            strConcat = "verifyURL(): URL check failed. type: ".concat(String.valueOf(i7));
        } else {
            if ("_default_config_tag".equals(this.f43018no)) {
                return true;
            }
            strConcat = "verifyURL(): type: preins. Only default config can report Pre-install data.";
        }
        com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", strConcat);
        return false;
    }

    public void mn(int i7, com.huawei.hianalytics.mn.no.op.mn.op opVar) {
        com.huawei.hianalytics.mn.no.op.mn.op opVar2;
        if (opVar == null) {
            com.huawei.hianalytics.mn.no.qr.mn.mn("hmsSdk", "HiAnalyticsInstanceImpl.refresh(). Parameter config is null.TAG : %s , TYPE : %d", this.f43018no, Integer.valueOf(i7));
            opVar2 = null;
        } else {
            opVar2 = new com.huawei.hianalytics.mn.no.op.mn.op(opVar);
        }
        com.huawei.hianalytics.mn.no.qr.mn.mn("hmsSdk", "HiAnalyticsInstanceImpl.refresh() is executed.TAG : %s , TYPE : %d", this.f43018no, Integer.valueOf(i7));
        if (i7 == 0) {
            op(opVar2);
            com.huawei.hianalytics.mn.no.tu.mn.mn().mn(this.f43018no);
        } else {
            if (i7 == 1) {
                mn(opVar2);
                return;
            }
            if (i7 == 2) {
                pq(opVar2);
            } else if (i7 != 3) {
                com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "refresh(): HiAnalyticsType can only be OPERATION ,MAINTAIN or DIFF_PRIVACY.");
            } else {
                no(opVar2);
            }
        }
    }

    public void no(int i7, String str) {
        com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "HiAnalyticsInstanceImpl.setStrOAID() is executed.TAG : " + this.f43018no);
        com.huawei.hianalytics.mn.no.op.mn.op opVarNo = no(i7);
        if (opVarNo == null) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "setOAID(): No related config found.type : ".concat(String.valueOf(i7)));
            return;
        }
        if (!com.huawei.hianalytics.mn.no.b.op.mn("oaid", str, 4096)) {
            str = "";
        }
        opVarNo.op(str);
    }

    public void mn(int i7, String str) {
        com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "HiAnalyticsInstanceImpl.setUpid() is executed.TAG : " + this.f43018no);
        com.huawei.hianalytics.mn.no.op.mn.op opVarNo = no(i7);
        if (opVarNo == null) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "setUpid(): No related config found.type : ".concat(String.valueOf(i7)));
            return;
        }
        if (!com.huawei.hianalytics.mn.no.b.op.mn("upid", str, 4096)) {
            str = "";
        }
        opVarNo.rs(str);
    }

    public void no(int i7, String str, LinkedHashMap<String, String> linkedHashMap) {
        com.huawei.hianalytics.mn.no.qr.mn.mn("hmsSdk", "HiAnalyticsInstance.onStreamEvent() is execute.TAG: %s,TYPE: %d", this.f43018no, Integer.valueOf(i7));
        if (com.huawei.hianalytics.mn.no.b.op.mn(str) || !op(i7)) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "onStreamEvent() parameters check fail. Nothing will be recorded.TAG: " + this.f43018no + ", TYPE: " + i7);
            return;
        }
        if (!com.huawei.hianalytics.mn.no.b.op.mn(linkedHashMap)) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "onStreamEvent() parameter mapValue will be cleared.TAG: " + this.f43018no + ", TYPE: " + i7);
            linkedHashMap = null;
        }
        no.mn().no(this.f43018no, i7, str, linkedHashMap);
    }

    public void mn(int i7, String str, LinkedHashMap<String, String> linkedHashMap) {
        com.huawei.hianalytics.mn.no.qr.mn.mn("hmsSdk", "HiAnalyticsInstance.onEvent(int type, String eventId, Map<String, String> mapValue) is execute.TAG: %s,TYPE: %d", this.f43018no, Integer.valueOf(i7));
        if (com.huawei.hianalytics.mn.no.b.op.mn(str) || !op(i7)) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "onEvent() parameters check fail. Nothing will be recorded.TAG: " + this.f43018no + ", TYPE: " + i7);
            return;
        }
        if (!com.huawei.hianalytics.mn.no.b.op.mn(linkedHashMap)) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "onEvent() parameter mapValue will be cleared.TAG: " + this.f43018no + ", TYPE: " + i7);
            linkedHashMap = null;
        }
        no.mn().mn(this.f43018no, i7, str, linkedHashMap);
    }

    public void no(Context context) {
        com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "HiAnalyticsInstance.onResume() is execute.TAG: " + this.f43018no);
        if (context == null) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "context is null in onResume! Nothing will be recorded.");
        } else {
            if (op(0)) {
                no.mn().no(this.f43018no, context);
                return;
            }
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "onResume() URL check fail. Nothing will be recorded.TAG: " + this.f43018no);
        }
    }

    public void mn(int i7, boolean z6) {
        com.huawei.hianalytics.mn.no.qr.mn.mn("hmsSdk", "HiAnalyticsInstanceImpl.setOAIDTrackingFlag() is executed.TAG : %s , TYPE : %d", this.f43018no, Integer.valueOf(i7));
        com.huawei.hianalytics.mn.no.op.mn.op opVarNo = no(i7);
        if (opVarNo == null) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "setOAIDTrackingFlag(): No related config found.type : ".concat(String.valueOf(i7)));
        } else {
            opVarNo.pq(z6 ? "true" : DirectionsCriteria.OVERVIEW_FALSE);
        }
    }

    public void no(Context context, LinkedHashMap<String, String> linkedHashMap) {
        com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "HiAnalyticsInstance.onResume(context,map) is execute.TAG: " + this.f43018no);
        if (context == null) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "context is null in onResume! Nothing will be recorded.");
            return;
        }
        if (!op(0)) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "onResume() URL check fail. Nothing will be recorded.TAG: " + this.f43018no);
        } else {
            if (!com.huawei.hianalytics.mn.no.b.op.mn(linkedHashMap)) {
                com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "onResume() parameter mapValue will be cleared.TAG: " + this.f43018no);
                linkedHashMap = null;
            }
            no.mn().no(this.f43018no, context, linkedHashMap);
        }
    }

    public void mn(Context context) {
        com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "HiAnalyticsInstance.onPause() is execute.TAG: " + this.f43018no);
        if (context == null) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "context is null in onPause! Nothing will be recorded.TAG: " + this.f43018no);
        } else {
            if (op(0)) {
                no.mn().mn(this.f43018no, context);
                return;
            }
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "onResume() URL check fail. Nothing will be recorded.TAG: " + this.f43018no);
        }
    }

    public void no(com.huawei.hianalytics.mn.no.op.mn.op opVar) {
        com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "HiAnalyticsInstanceImpl.setDiffConf() is executed.TAG : " + this.f43018no);
        if (opVar != null) {
            this.mn.pq(opVar);
        } else {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "HiAnalyticsInstanceImpl.setDiffConf(): config for diffPrivacy is null!");
            this.mn.pq(null);
        }
    }

    public void mn(Context context, int i7) {
        com.huawei.hianalytics.mn.no.qr.mn.mn("hmsSdk", "HiAnalyticsInstance.onReport(Context context) is execute.TAG: %s,TYPE: %d", this.f43018no, Integer.valueOf(i7));
        if (context == null) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "context is null in onReport!");
        } else {
            no.mn().mn(this.f43018no, i7);
        }
    }

    public void no(String str, LinkedHashMap<String, String> linkedHashMap) {
        com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "HiAnalyticsInstance.onResume(viewname,map) is execute.TAG: " + this.f43018no);
        if (!op(0)) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "onResume() URL check fail. Nothing will be recorded.TAG: " + this.f43018no);
        } else if (TextUtils.isEmpty(str) || !com.huawei.hianalytics.mn.no.b.op.mn("viewName", str, "[a-zA-Z_][a-zA-Z0-9. _-]{0,255}")) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "onResume() parameter viewName verify failed. Nothing will be recorded.TAG: " + this.f43018no);
        } else {
            if (!com.huawei.hianalytics.mn.no.b.op.mn(linkedHashMap)) {
                com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "onResume() parameter mapValue will be cleared.TAG: " + this.f43018no);
                linkedHashMap = null;
            }
            no.mn().no(this.f43018no, str, linkedHashMap);
        }
    }

    public void mn(Context context, String str, String str2) {
        com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "HiAnalyticsInstance.onEvent(eventId, mapValue) is execute.TAG : " + this.f43018no);
        if (context == null) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "context is null in onevent ");
            return;
        }
        if (com.huawei.hianalytics.mn.no.b.op.mn(str) || !op(0)) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "onEvent() parameters check fail. Nothing will be recorded.TAG: " + this.f43018no);
        } else {
            if (!com.huawei.hianalytics.mn.no.b.op.mn(EasyDriveProp.VALUE, str2, 65536)) {
                com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "onEvent() parameter VALUE is overlong, content will be cleared.TAG: " + this.f43018no);
                str2 = "";
            }
            no.mn().mn(this.f43018no, context, str, str2);
        }
    }

    public void mn(Context context, LinkedHashMap<String, String> linkedHashMap) {
        com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "HiAnalyticsInstance.onPause(context,map) is execute.TAG: " + this.f43018no);
        if (context == null) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "context is null in onPause! Nothing will be recorded.");
            return;
        }
        if (!op(0)) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "onResume() URL check fail. Nothing will be recorded.TAG: " + this.f43018no);
        } else {
            if (!com.huawei.hianalytics.mn.no.b.op.mn(linkedHashMap)) {
                com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "onPause() parameter mapValue will be cleared.TAG: " + this.f43018no);
                linkedHashMap = null;
            }
            no.mn().mn(this.f43018no, context, linkedHashMap);
        }
    }

    public void mn(com.huawei.hianalytics.mn.no.op.mn.op opVar) {
        com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "HiAnalyticsInstanceImpl.setMaintConf() is executed.TAG : " + this.f43018no);
        if (opVar != null) {
            this.mn.mn(opVar);
        } else {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "HiAnalyticsInstanceImpl.setMaintConf(): config for maint is null!");
            this.mn.mn((com.huawei.hianalytics.mn.no.op.mn.op) null);
        }
    }

    public void mn(String str, LinkedHashMap<String, String> linkedHashMap) {
        com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "HiAnalyticsInstance.onPause(viewName,map) is execute.TAG: " + this.f43018no);
        if (!op(0)) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "onPause() URL check fail. Nothing will be recorded.TAG: " + this.f43018no);
        } else if (TextUtils.isEmpty(str) || !com.huawei.hianalytics.mn.no.b.op.mn("viewName", str, "[a-zA-Z_][a-zA-Z0-9. _-]{0,255}")) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "onPause() parameter viewName verify failed. Nothing will be recorded.TAG: " + this.f43018no);
        } else {
            if (!com.huawei.hianalytics.mn.no.b.op.mn(linkedHashMap)) {
                com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "onPause() parameter mapValue will be cleared.TAG: " + this.f43018no);
                linkedHashMap = null;
            }
            no.mn().mn(this.f43018no, str, linkedHashMap);
        }
    }
}
