package com.umeng.analytics.pro;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class ae extends ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f45907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f45908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f45909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList<Pair<String, Integer>> f45910d;

    public ae(String str, ArrayList<ac> arrayList) {
        super(str, arrayList);
    }

    public void a(int i7) {
        this.f45907a = i7;
    }

    public void b(int i7) {
        this.f45908b = i7;
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(new String(ax.a(Base64.decode(str, 0), UMUtils.genSin())));
            int length = jSONArray.length();
            if (length > 0) {
                this.f45910d = new ArrayList<>();
            }
            for (int i7 = 0; i7 < length; i7++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i7);
                String strOptString = jSONObject.has("type") ? jSONObject.optString("type") : "";
                int iValueOf = jSONObject.has(com.umeng.ccg.a.B) ? Integer.valueOf(jSONObject.optInt(com.umeng.ccg.a.B)) : 1;
                if (!TextUtils.isEmpty(strOptString)) {
                    this.f45910d.add(new Pair<>(strOptString, iValueOf));
                }
            }
            this.f45909c = this.f45910d.size();
        } catch (Throwable unused) {
        }
    }

    public int d() {
        return this.f45909c;
    }

    public int e() {
        return this.f45907a;
    }

    public int f() {
        return this.f45908b;
    }

    public ArrayList<Pair<String, Integer>> g() {
        return this.f45910d;
    }

    @Override // com.umeng.analytics.pro.ab
    public String a() {
        return super.a();
    }

    @Override // com.umeng.analytics.pro.ab
    public String b() {
        return super.b();
    }

    @Override // com.umeng.analytics.pro.ab
    public void a(String str) {
        super.a(str);
    }

    @Override // com.umeng.analytics.pro.ab
    public void b(String str) {
        super.b(str);
    }

    private void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                int i7 = this.f45907a;
                int i8 = 0;
                if (i7 != 0) {
                    if (i7 == 1) {
                        int randNumber = DeviceConfig.getRandNumber(0, this.f45909c - 1);
                        String str = (String) this.f45910d.get(randNumber).first;
                        int iIntValue = ((Integer) this.f45910d.get(randNumber).second).intValue();
                        jSONObject.put("target", str);
                        jSONObject.put(com.umeng.ccg.a.B, iIntValue);
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "selPoclicy: 1, currIndex: " + randNumber);
                        return;
                    }
                    return;
                }
                SharedPreferences sharedPreferencesA = au.a(UMGlobalContext.getAppContext());
                if (sharedPreferencesA != null) {
                    int i9 = sharedPreferencesA.getInt(au.f45978h, 0);
                    if (i9 < this.f45909c) {
                        String str2 = (String) this.f45910d.get(i9).first;
                        int iIntValue2 = ((Integer) this.f45910d.get(i9).second).intValue();
                        jSONObject.put("target", str2);
                        jSONObject.put(com.umeng.ccg.a.B, iIntValue2);
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "selPoclicy: 0, currIndex: " + i9);
                        if (i9 < this.f45909c - 1) {
                            i8 = i9 + 1;
                        }
                    } else {
                        String str3 = (String) this.f45910d.get(0).first;
                        int iIntValue3 = ((Integer) this.f45910d.get(0).second).intValue();
                        jSONObject.put("target", str3);
                        jSONObject.put(com.umeng.ccg.a.B, iIntValue3);
                    }
                    sharedPreferencesA.edit().putInt(au.f45978h, i8).commit();
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.umeng.analytics.pro.ab, com.umeng.analytics.pro.aj
    public void b(String str, JSONObject jSONObject) {
        super.b(str, jSONObject);
        if (jSONObject.has(com.umeng.ccg.a.f46641y)) {
            a(jSONObject.optInt(com.umeng.ccg.a.f46641y));
        }
        if (jSONObject.has(com.umeng.ccg.a.f46642z)) {
            b(jSONObject.optInt(com.umeng.ccg.a.f46642z));
        }
        if (jSONObject.has(com.umeng.ccg.a.f46640x)) {
            c(jSONObject.optString(com.umeng.ccg.a.f46640x));
        }
    }

    @Override // com.umeng.analytics.pro.ab
    public String c() {
        return super.c();
    }

    @Override // com.umeng.analytics.pro.ab, com.umeng.analytics.pro.aj
    public JSONObject a(String str, JSONObject jSONObject) {
        JSONObject jSONObjectA = super.a(str, jSONObject);
        if (this.f45909c == 0) {
            return null;
        }
        if (jSONObject != null) {
            try {
                jSONObjectA.put(com.umeng.ccg.a.f46642z, this.f45908b);
                jSONObjectA.put(com.umeng.ccg.a.f46641y, this.f45907a);
                int iOptInt = jSONObject.optInt(com.umeng.ccg.a.f46626j);
                if (this.f45908b == 0 && iOptInt == 202) {
                    a(jSONObjectA);
                }
                if (this.f45908b == 1 && iOptInt == 304) {
                    a(jSONObjectA);
                }
            } catch (Throwable unused) {
            }
        }
        return jSONObjectA;
    }
}
