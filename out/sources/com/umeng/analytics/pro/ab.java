package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.umeng.ccg.ActionInfo;
import com.umeng.ccg.CcgAgent;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class ab implements aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f45899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<ac> f45900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f45901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f45902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f45903e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f45904f;

    public ab(String str, ArrayList<ac> arrayList) {
        this.f45899a = null;
        new ArrayList();
        this.f45901c = "";
        this.f45902d = "";
        this.f45903e = "";
        this.f45904f = "";
        this.f45899a = str;
        this.f45900b = arrayList;
    }

    public String a() {
        return this.f45899a;
    }

    @Override // com.umeng.analytics.pro.aj
    public void b(String str, JSONObject jSONObject) {
    }

    public String c() {
        return this.f45902d;
    }

    private String c(String str) {
        String[] strArrSplit = str.split(",");
        String str2 = "";
        if (strArrSplit.length <= 0) {
            return "";
        }
        ArrayList<String> forbidSdkArray = CcgAgent.getForbidSdkArray(this.f45899a);
        if (forbidSdkArray != null && forbidSdkArray.size() > 0) {
            this.f45904f = forbidSdkArray.toString();
            for (String str3 : strArrSplit) {
                if (CcgAgent.getActionInfo(str3) != null && !forbidSdkArray.contains(str3)) {
                    return str3;
                }
            }
            return "";
        }
        for (String str4 : strArrSplit) {
            ActionInfo actionInfo = CcgAgent.getActionInfo(str4);
            if (actionInfo != null) {
                String[] supportAction = actionInfo.getSupportAction(UMGlobalContext.getAppContext());
                if (supportAction.length > 0) {
                    for (String str5 : supportAction) {
                        if (this.f45899a.equals(str5)) {
                            str2 = str4;
                            break;
                        }
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        return str2;
                    }
                } else {
                    continue;
                }
            }
        }
        return str2;
    }

    public void a(String str) {
        this.f45901c = str;
    }

    public String b() {
        return this.f45901c;
    }

    @Override // com.umeng.analytics.pro.aj
    public JSONObject a(String str, JSONObject jSONObject) {
        try {
            int size = this.f45900b.size();
            if (size == 0) {
                return null;
            }
            for (int i7 = 0; i7 < size; i7++) {
                if (this.f45900b.get(i7).b()) {
                    return null;
                }
            }
            if (CcgAgent.hasRegistedActionInfo() && !TextUtils.isEmpty(this.f45902d)) {
                String strC = c(this.f45902d);
                this.f45903e = strC;
                if (TextUtils.isEmpty(strC)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "采集项：" + this.f45899a + "; 未选中可用Module ; sdk: " + this.f45902d);
                } else {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "采集项：" + this.f45899a + "; 选中Module: " + this.f45903e + "; sdk: " + this.f45902d);
                }
            }
            ac acVar = this.f45900b.get(size - 1);
            if (acVar == null || !(acVar instanceof af)) {
                return null;
            }
            long jC = acVar.c();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("actionName", this.f45899a);
                jSONObject2.put(com.umeng.ccg.a.f46637u, this.f45902d);
                jSONObject2.put(com.umeng.ccg.a.f46634r, this.f45901c);
                jSONObject2.put("delay", jC);
                jSONObject2.put(com.umeng.ccg.a.f46635s, this.f45903e);
                jSONObject2.put(com.umeng.ccg.a.f46636t, this.f45904f);
            } catch (Throwable unused) {
            }
            return jSONObject2;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public void b(String str) {
        this.f45902d = str;
    }
}
