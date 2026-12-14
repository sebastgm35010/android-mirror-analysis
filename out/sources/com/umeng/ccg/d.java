package com.umeng.ccg;

import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.umeng.analytics.pro.ab;
import com.umeng.analytics.pro.ac;
import com.umeng.analytics.pro.ad;
import com.umeng.analytics.pro.ae;
import com.umeng.analytics.pro.af;
import com.umeng.analytics.pro.ag;
import com.umeng.analytics.pro.ah;
import com.umeng.analytics.pro.ai;
import com.umeng.analytics.pro.ak;
import com.umeng.analytics.pro.am;
import com.umeng.analytics.pro.ao;
import com.umeng.analytics.pro.aq;
import com.umeng.analytics.pro.ar;
import com.umeng.analytics.pro.as;
import com.umeng.analytics.pro.au;
import com.umeng.analytics.pro.av;
import com.umeng.analytics.pro.aw;
import com.umeng.analytics.pro.ax;
import com.umeng.analytics.pro.ay;
import com.umeng.analytics.pro.bc;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class d implements com.umeng.ccg.c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f46672a = "iucc";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f46673b = ay.b().b(ay.C);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static JSONObject f46674c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f46675d = {com.umeng.ccg.a.f46622f, com.umeng.ccg.a.f46623g, com.umeng.ccg.a.f46624h};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f46676e = {com.umeng.ccg.a.f46622f, com.umeng.ccg.a.f46623g, com.umeng.ccg.a.f46624h, com.umeng.ccg.a.f46625i};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static ArrayList<ac> f46677f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static ArrayList<ac> f46678g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static ArrayList<ac> f46679h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static ArrayList<ac> f46680i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static ab f46681j = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static e f46682m = new e();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile String f46683k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Map<String, b> f46684l = new HashMap();

    public static class a extends BroadcastReceiver {
        public long a(ArrayList<ac> arrayList) {
            if (arrayList != null && arrayList.size() > 0) {
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    ac acVar = arrayList.get(i7);
                    if (acVar instanceof af) {
                        return ((af) acVar).c();
                    }
                }
            }
            return 0L;
        }

        public boolean b(ArrayList<ac> arrayList) {
            if (arrayList == null || arrayList.size() <= 0) {
                return false;
            }
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                if (arrayList.get(i7).b()) {
                    return false;
                }
            }
            return true;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                String action = intent.getAction();
                if (TextUtils.isEmpty(action)) {
                    return;
                }
                if (action.equals("android.intent.action.SCREEN_ON") && d.f46681j != null && (d.f46681j instanceof ae)) {
                    if (b(d.f46680i)) {
                        com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), 304, d.a(), null, a(d.f46680i) * 1000);
                    } else {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "don't send INVOKE_APPACT_WHEN_SCREEN_ON msg.");
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private JSONArray f46690b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f46691c;

        public b(JSONArray jSONArray, String str) {
            this.f46690b = jSONArray;
            this.f46691c = str;
        }

        public JSONArray a() {
            return this.f46690b;
        }

        public String b() {
            return this.f46691c;
        }
    }

    private class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f46692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f46693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f46694c;

        public c(String str, int i7, int i8) {
            this.f46692a = str;
            this.f46693b = i7;
            this.f46694c = i8;
        }
    }

    /* JADX INFO: renamed from: com.umeng.ccg.d$d, reason: collision with other inner class name */
    private static class C0191d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final d f46696a = new d();

        private C0191d() {
        }
    }

    public static class e extends BroadcastReceiver {
        public long a(ArrayList<ac> arrayList) {
            if (arrayList != null && arrayList.size() > 0) {
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    ac acVar = arrayList.get(i7);
                    if (acVar instanceof af) {
                        return ((af) acVar).c();
                    }
                }
            }
            return 0L;
        }

        public boolean b(ArrayList<ac> arrayList) {
            if (arrayList == null || arrayList.size() <= 0) {
                return false;
            }
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                if (arrayList.get(i7).b()) {
                    return false;
                }
            }
            return true;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                String action = intent.getAction();
                if (TextUtils.isEmpty(action)) {
                    return;
                }
                if (action.equals("android.intent.action.SCREEN_ON")) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "recv intent : ACTION_SCREEN_ON");
                    if (b(d.f46677f)) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "report screen_on event.");
                        com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), 301, d.a(), null, a(d.f46677f) * 1000);
                    } else {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "don't report screen_on event.");
                    }
                }
                if (action.equals("android.intent.action.SCREEN_OFF")) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "recv intent : ACTION_SCREEN_OFF");
                    if (b(d.f46678g)) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "report screen_off event.");
                        com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), 302, d.a(), null, a(d.f46678g) * 1000);
                    } else {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "don't report screen_off event.");
                    }
                }
                if (action.equals("android.intent.action.USER_PRESENT")) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "recv intent : ACTION_USER_PRESENT");
                    if (!b(d.f46679h)) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "don't report screen_unlock event.");
                        return;
                    }
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "report screen_unlock event.");
                    com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), 303, d.a(), null, a(d.f46679h) * 1000);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(Context context, String str, BroadcastReceiver broadcastReceiver) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(str);
        context.registerReceiver(broadcastReceiver, intentFilter);
    }

    private boolean g() {
        SharedPreferences sharedPreferencesA = au.a(UMGlobalContext.getAppContext());
        if (sharedPreferencesA != null) {
            String string = sharedPreferencesA.getString(au.f45976f, "");
            if (TextUtils.isEmpty(string)) {
                h();
                return false;
            }
            try {
                if (!as.a().keySet().equals(as.a(new JSONObject(string)).keySet())) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    private void h() {
        try {
            SharedPreferences sharedPreferencesA = au.a(UMGlobalContext.getAppContext());
            if (sharedPreferencesA != null) {
                sharedPreferencesA.edit().putString(au.f45976f, new JSONObject(as.a()).toString()).commit();
            }
        } catch (Throwable unused) {
        }
    }

    private boolean i() {
        try {
            SharedPreferences sharedPreferencesA = au.a(UMGlobalContext.getAppContext());
            return (sharedPreferencesA == null || TextUtils.isEmpty(sharedPreferencesA.getString(au.f45977g, ""))) ? false : true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private JSONObject j() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ax.b(UMUtils.genUmc(), byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ax.a(byteArray, UMUtils.genSin());
            String str = new String(byteArray);
            byteArrayOutputStream.reset();
            return new JSONObject(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private long b(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("ts")) {
            try {
                return jSONObject.optLong("ts");
            } catch (Throwable unused) {
            }
        }
        return 0L;
    }

    private void c(Context context) {
        ImprintHandler.getImprintService(context).registImprintCallback(f46672a, new UMImprintChangeCallback() { // from class: com.umeng.ccg.d.1
            @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
            public void onImprintValueChanged(String str, String str2) {
                com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), 107, d.a(), str2);
            }
        });
    }

    private Long d(Context context) {
        long j7 = 0L;
        try {
            SharedPreferences sharedPreferencesA = au.a(context);
            return sharedPreferencesA != null ? Long.valueOf(sharedPreferencesA.getLong(au.f45974d, 0L)) : j7;
        } catch (Throwable unused) {
            return j7;
        }
    }

    private String e(Context context) {
        try {
            SharedPreferences sharedPreferencesA = au.a(context);
            return sharedPreferencesA != null ? sharedPreferencesA.getString(au.f45975e, "") : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    private void c(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has(com.umeng.ccg.a.f46617a)) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(com.umeng.ccg.a.f46617a);
            ab abVarA = null;
            ab abVarA2 = jSONObjectOptJSONObject.has(com.umeng.ccg.a.f46618b) ? a(com.umeng.ccg.a.f46618b, jSONObjectOptJSONObject.optJSONObject(com.umeng.ccg.a.f46618b)) : null;
            ab abVarA3 = jSONObjectOptJSONObject.has(com.umeng.ccg.a.f46619c) ? a(com.umeng.ccg.a.f46619c, jSONObjectOptJSONObject.optJSONObject(com.umeng.ccg.a.f46619c)) : null;
            ab abVarA4 = jSONObjectOptJSONObject.has(com.umeng.ccg.a.f46620d) ? a(com.umeng.ccg.a.f46620d, jSONObjectOptJSONObject.optJSONObject(com.umeng.ccg.a.f46620d)) : null;
            ab abVarA5 = jSONObjectOptJSONObject.has(com.umeng.ccg.a.f46621e) ? a(com.umeng.ccg.a.f46621e, jSONObjectOptJSONObject.optJSONObject(com.umeng.ccg.a.f46621e)) : null;
            ab abVarA6 = jSONObjectOptJSONObject.has(com.umeng.ccg.a.f46622f) ? a(com.umeng.ccg.a.f46622f, jSONObjectOptJSONObject.optJSONObject(com.umeng.ccg.a.f46622f)) : null;
            ab abVarA7 = jSONObjectOptJSONObject.has(com.umeng.ccg.a.f46623g) ? a(com.umeng.ccg.a.f46623g, jSONObjectOptJSONObject.optJSONObject(com.umeng.ccg.a.f46623g)) : null;
            ab abVarA8 = jSONObjectOptJSONObject.has(com.umeng.ccg.a.f46624h) ? a(com.umeng.ccg.a.f46624h, jSONObjectOptJSONObject.optJSONObject(com.umeng.ccg.a.f46624h)) : null;
            if (jSONObjectOptJSONObject.has(com.umeng.ccg.a.f46625i)) {
                abVarA = a(com.umeng.ccg.a.f46625i, jSONObjectOptJSONObject.optJSONObject(com.umeng.ccg.a.f46625i));
                f46681j = abVarA;
            }
            ArrayList arrayList = new ArrayList();
            if (abVarA2 != null) {
                arrayList.add(abVarA2);
            }
            if (abVarA3 != null) {
                arrayList.add(abVarA3);
            }
            if (abVarA4 != null) {
                arrayList.add(abVarA4);
            }
            if (abVarA5 != null) {
                arrayList.add(abVarA5);
            }
            if (abVarA6 != null) {
                arrayList.add(abVarA6);
            }
            if (abVarA7 != null) {
                arrayList.add(abVarA7);
            }
            if (abVarA8 != null) {
                arrayList.add(abVarA8);
            }
            if (abVarA != null) {
                arrayList.add(abVarA);
            }
            com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), 202, a(), arrayList);
        } catch (Throwable unused) {
        }
    }

    public static d a() {
        return C0191d.f46696a;
    }

    synchronized JSONObject b(Context context) {
        FileInputStream fileInputStreamOpenFileInput;
        JSONObject jSONObject = null;
        try {
            File filesDir = context.getFilesDir();
            String str = f46673b;
            if (!new File(filesDir, str).exists()) {
                return null;
            }
            try {
                fileInputStreamOpenFileInput = context.openFileInput(str);
                try {
                    JSONObject jSONObject2 = new JSONObject(new String(ax.a(HelperUtils.readStreamToByteArray(fileInputStreamOpenFileInput), UMConfigure.sAppkey.getBytes())));
                    try {
                        as.a(fileInputStreamOpenFileInput);
                    } catch (Throwable unused) {
                    }
                    jSONObject = jSONObject2;
                } catch (Throwable unused2) {
                    as.a(fileInputStreamOpenFileInput);
                }
            } catch (Throwable unused3) {
                fileInputStreamOpenFileInput = null;
            }
        } catch (Throwable unused4) {
        }
        return jSONObject;
    }

    public void a(Context context) {
        com.umeng.ccg.c.a(context, 105, a(), null);
    }

    private boolean a(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has("code")) {
            return false;
        }
        try {
            return 200 == jSONObject.optInt("code") && jSONObject.has(com.umeng.ccg.a.f46617a) && jSONObject.has("ts");
        } catch (Throwable unused) {
            return false;
        }
    }

    private synchronized void a(Context context, JSONObject jSONObject, String str) {
        try {
            long jB = b(jSONObject);
            byte[] bArrA = ax.a(jSONObject.toString().getBytes(), UMConfigure.sAppkey.getBytes());
            if (bArrA != null && bArrA.length > 1) {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(context.getFilesDir(), f46673b));
                try {
                    fileOutputStream.write(bArrA);
                    fileOutputStream.flush();
                    as.a(fileOutputStream);
                    a(context, str, jB);
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "saveConfigFile success.");
                } catch (Throwable th) {
                    as.a(fileOutputStream);
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
    }

    private void b(String str) {
        String str2 = au.f45972b + str;
        SharedPreferences sharedPreferencesA = au.a(UMGlobalContext.getAppContext());
        if (sharedPreferencesA != null) {
            sharedPreferencesA.edit().putLong(str2, System.currentTimeMillis()).commit();
        }
    }

    private void a(String str, ac acVar) {
        if (com.umeng.ccg.a.f46622f.equalsIgnoreCase(str)) {
            if (f46677f == null) {
                f46677f = new ArrayList<>();
            }
            f46677f.add(acVar);
        }
        if (com.umeng.ccg.a.f46623g.equalsIgnoreCase(str)) {
            if (f46678g == null) {
                f46678g = new ArrayList<>();
            }
            f46678g.add(acVar);
        }
        if (com.umeng.ccg.a.f46624h.equalsIgnoreCase(str)) {
            if (f46679h == null) {
                f46679h = new ArrayList<>();
            }
            f46679h.add(acVar);
        }
        if (com.umeng.ccg.a.f46625i.equalsIgnoreCase(str)) {
            if (f46680i == null) {
                f46680i = new ArrayList<>();
            }
            f46680i.add(acVar);
        }
    }

    private ab a(String str, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ab abVar;
        JSONArray jSONArrayOptJSONArray2;
        String str2 = com.umeng.ccg.a.f46637u;
        if (jSONObject != null) {
            try {
                if (jSONObject.has(com.umeng.ccg.a.f46628l) && (jSONArrayOptJSONArray = jSONObject.optJSONArray(com.umeng.ccg.a.f46628l)) != null && jSONArrayOptJSONArray.length() > 0) {
                    JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(0);
                    boolean zHas = jSONObject2.has(com.umeng.ccg.a.f46629m);
                    boolean zHas2 = jSONObject2.has(com.umeng.ccg.a.f46632p);
                    boolean zHas3 = jSONObject2.has(com.umeng.ccg.a.f46633q);
                    if (!zHas || !zHas2 || !zHas3) {
                        return null;
                    }
                    try {
                        int iOptInt = jSONObject2.optInt(com.umeng.ccg.a.f46629m);
                        long jOptLong = jSONObject2.optLong(com.umeng.ccg.a.f46632p);
                        long jOptLong2 = jSONObject2.optLong(com.umeng.ccg.a.f46633q);
                        String strOptString = jSONObject2.optString(com.umeng.ccg.a.f46634r);
                        ArrayList arrayList = new ArrayList();
                        if (!jSONObject2.has(com.umeng.ccg.a.f46630n)) {
                            str2 = com.umeng.ccg.a.f46637u;
                        } else {
                            JSONArray jSONArrayOptJSONArray3 = jSONObject2.optJSONArray(com.umeng.ccg.a.f46630n);
                            HashSet hashSet = new HashSet();
                            if (jSONArrayOptJSONArray3 != null) {
                                int i7 = 0;
                                for (int length = jSONArrayOptJSONArray3.length(); i7 < length; length = length) {
                                    hashSet.add(Integer.valueOf(jSONArrayOptJSONArray3.getInt(i7)));
                                    i7++;
                                }
                            }
                            if (hashSet.size() > 0) {
                                am amVar = new am(hashSet);
                                if (Arrays.asList(f46675d).contains(str)) {
                                    a(str, amVar);
                                } else {
                                    arrayList.add(amVar);
                                    if (com.umeng.ccg.a.f46625i.equalsIgnoreCase(str)) {
                                        a(str, amVar);
                                    }
                                }
                            }
                        }
                        if (jSONObject2.has(com.umeng.ccg.a.f46631o)) {
                            String strOptString2 = jSONObject2.optString(com.umeng.ccg.a.f46631o);
                            if (!TextUtils.isEmpty(strOptString2)) {
                                ak akVar = new ak(strOptString2);
                                HashSet hashSet2 = new HashSet();
                                for (int i8 = 1; i8 <= 24; i8++) {
                                    if (akVar.a(i8)) {
                                        hashSet2.add(Integer.valueOf(i8));
                                    }
                                }
                                if (hashSet2.size() > 0) {
                                    ag agVar = new ag(hashSet2);
                                    if (Arrays.asList(f46675d).contains(str)) {
                                        a(str, agVar);
                                    } else {
                                        arrayList.add(agVar);
                                    }
                                    if (com.umeng.ccg.a.f46625i.equalsIgnoreCase(str)) {
                                        a(str, agVar);
                                    }
                                }
                            }
                        }
                        arrayList.add(new ai(iOptInt));
                        ah ahVar = new ah(str, jOptLong);
                        String[] strArr = f46675d;
                        if (Arrays.asList(strArr).contains(str)) {
                            a(str, ahVar);
                        } else {
                            arrayList.add(ahVar);
                        }
                        if (com.umeng.ccg.a.f46625i.equalsIgnoreCase(str)) {
                            a(str, ahVar);
                        }
                        af afVar = new af(jOptLong2);
                        if (Arrays.asList(strArr).contains(str)) {
                            a(str, afVar);
                            arrayList.add(afVar);
                        } else {
                            arrayList.add(afVar);
                        }
                        if (com.umeng.ccg.a.f46625i.equalsIgnoreCase(str)) {
                            a(str, afVar);
                        }
                        if (com.umeng.ccg.a.f46621e.equals(str)) {
                            abVar = new ad(str, arrayList);
                        } else if (com.umeng.ccg.a.f46625i.equals(str)) {
                            abVar = new ae(str, arrayList);
                        } else {
                            abVar = new ab(str, arrayList);
                        }
                        ab abVar2 = abVar;
                        try {
                            abVar2.b(str, jSONObject2);
                            abVar2.a(strOptString);
                            String str3 = "";
                            String str4 = str2;
                            if (jSONObject.has(str4) && (jSONArrayOptJSONArray2 = jSONObject.optJSONArray(str4)) != null) {
                                Map<String, b> map = this.f46684l;
                                if (map != null && !map.containsKey(str)) {
                                    this.f46684l.put(str, new b(new JSONArray(jSONArrayOptJSONArray2.toString()), strOptString));
                                }
                                int length2 = jSONArrayOptJSONArray2.length();
                                for (int i9 = 0; i9 < jSONArrayOptJSONArray2.length(); i9++) {
                                    str3 = str3 + jSONArrayOptJSONArray2.getString(i9);
                                    if (i9 < length2 - 1) {
                                        str3 = str3 + ",";
                                    }
                                }
                            }
                            abVar2.b(str3);
                            return abVar2;
                        } catch (Throwable unused) {
                            return abVar2;
                        }
                    } catch (Throwable unused2) {
                        return null;
                    }
                }
            } catch (Throwable unused3) {
            }
        }
        return null;
    }

    private void a(Context context, String str, long j7) {
        SharedPreferences sharedPreferencesA;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String[] strArrSplit = str.split("@");
            if (strArrSplit.length != 4 || (sharedPreferencesA = au.a(context)) == null) {
                return;
            }
            long j8 = Long.parseLong(strArrSplit[0]);
            String str2 = strArrSplit[1];
            SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
            editorEdit.putLong(au.f45973c, j7);
            editorEdit.putLong(au.f45974d, j8);
            editorEdit.putString(au.f45975e, str2).commit();
            UMRTLog.i(UMRTLog.RTLOG_TAG, "updateTsS1S2 : ts = " + j7 + "; s1 = " + j8 + "; s2 = " + str2);
        } catch (Throwable unused) {
        }
    }

    private void a(String str) {
        try {
            String[] strArrSplit = str.split("@");
            if (strArrSplit.length != 4) {
                return;
            }
            long j7 = Long.parseLong(strArrSplit[0]);
            String str2 = strArrSplit[1];
            if (!TextUtils.isEmpty(this.f46683k)) {
                String[] strArrSplit2 = this.f46683k.split("@");
                if (strArrSplit2.length == 2) {
                    long j8 = Long.parseLong(strArrSplit2[0]);
                    String str3 = strArrSplit2[1];
                    if (j8 == j7 && str3.equalsIgnoreCase(str2)) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "重复的iucc S1 and S2, 忽略本次更新，不发起fetch。");
                        return;
                    }
                }
            }
            SharedPreferences sharedPreferencesA = au.a(UMGlobalContext.getAppContext());
            if (sharedPreferencesA != null) {
                if (sharedPreferencesA.getLong(au.f45973c, 0L) != j7) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "local config ts != iuccS1, send FETCH_NEW_CONFIG msg.");
                    this.f46683k = String.valueOf(j7) + "@" + str2;
                    com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), 101, a(), str);
                    return;
                }
                d(UMGlobalContext.getAppContext());
                if (e(UMGlobalContext.getAppContext()).equalsIgnoreCase(str2)) {
                    return;
                }
                UMRTLog.i(UMRTLog.RTLOG_TAG, "local S2 != iuccS2, send FETCH_NEW_CONFIG msg.");
                this.f46683k = String.valueOf(j7) + "@" + str2;
                com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), 101, a(), str);
            }
        } catch (Throwable unused) {
        }
    }

    private void a(boolean z6) {
        try {
            SharedPreferences sharedPreferencesA = au.a(UMGlobalContext.getAppContext());
            if (sharedPreferencesA != null) {
                SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
                if (z6) {
                    editorEdit.putString(au.f45977g, "1").commit();
                } else {
                    editorEdit.putString(au.f45977g, "").commit();
                }
            }
        } catch (Throwable unused) {
        }
    }

    private JSONObject a(String str, int i7, int i8) {
        b bVar;
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            jSONObject.put("id", "$$_umc_ev1");
            jSONObject.put("ts", jCurrentTimeMillis);
            jSONObject.put(TtmlNode.TAG_TT, str);
            jSONObject.put(com.umeng.ccg.a.B, i7);
            jSONObject.put("result", i8);
            if (!this.f46684l.containsKey(com.umeng.ccg.a.f46625i) || (bVar = this.f46684l.get(com.umeng.ccg.a.f46625i)) == null) {
                return null;
            }
            JSONObject jSONObjectA = ao.a(UMGlobalContext.getAppContext(), bVar.a(), bVar.b());
            JSONObject jSONObjectA2 = ao.a(UMGlobalContext.getAppContext(), jSONObject);
            if (jSONObjectA == null || jSONObjectA2 == null) {
                return null;
            }
            return ao.a(jSONObjectA, jSONObjectA2);
        } catch (Throwable unused) {
            return null;
        }
    }

    JSONObject a(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            jSONObject.put("id", "$$_umc_ev2");
            jSONObject.put("ts", jCurrentTimeMillis);
            jSONObject.put(TtmlNode.TAG_TT, str);
            jSONObject.put("flag", str2);
            jSONObject.put("ss", str3);
            JSONObject jSONObjectA = ao.a(UMGlobalContext.getAppContext(), new JSONArray(), "");
            JSONObject jSONObjectA2 = ao.a(UMGlobalContext.getAppContext(), jSONObject);
            if (jSONObjectA == null || jSONObjectA2 == null) {
                return null;
            }
            return ao.a(jSONObjectA, jSONObjectA2);
        } catch (Throwable unused) {
            return null;
        }
    }

    @SuppressLint({"MissingPermission"})
    private void a(Context context, String str, JSONObject jSONObject) {
        Object objA;
        try {
            b(com.umeng.ccg.a.f46625i);
            final String strOptString = "";
            if (jSONObject.has("target")) {
                strOptString = jSONObject.optString("target");
            }
            if (TextUtils.isEmpty(strOptString)) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> target is empty, ignore umc_cfg process");
                return;
            }
            final int iOptInt = jSONObject.has(com.umeng.ccg.a.B) ? jSONObject.optInt(com.umeng.ccg.a.B) : 0;
            if (iOptInt == 0) {
                JSONObject jSONObjectJ = j();
                if (jSONObjectJ == null || (objA = aw.a(jSONObjectJ.optString(bc.aL), jSONObjectJ.optString(bc.aH), new Class[]{String.class}, context, new Object[]{jSONObjectJ.optString(bc.aB)})) == null) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("ss", Base64.encodeToString(ax.a(DeviceConfig.getPackageName(context).getBytes(), UMUtils.genSin()), 0).trim());
                aw.a(jSONObjectJ.optString("m"), jSONObjectJ.optString("x"), new Class[]{String.class, String.class, String[].class, Bundle.class, Activity.class, aw.a(jSONObjectJ.optString(bc.aJ)), Handler.class}, objA, new Object[]{strOptString, com.umeng.ccg.a.f46627k, null, bundle, null, new AccountManagerCallback<Bundle>() { // from class: com.umeng.ccg.d.2
                    @Override // android.accounts.AccountManagerCallback
                    public void run(AccountManagerFuture<Bundle> accountManagerFuture) {
                        int i7 = 1;
                        try {
                            accountManagerFuture.getResult();
                            i7 = 0;
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> umc_cfg p s!");
                        } catch (Throwable unused) {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> umc_cfg p f!");
                        }
                        com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), 305, d.a(), d.this.new c(strOptString, iOptInt, i7));
                    }
                }, null});
                return;
            }
            JSONObject jSONObjectA = a(strOptString, iOptInt, 0);
            if (jSONObjectA != null) {
                av.a(new aq(aq.f45953b, jSONObjectA), 0L, TimeUnit.SECONDS);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:133:0x03b4 A[Catch: all -> 0x0577, TryCatch #2 {all -> 0x0577, blocks: (B:9:0x002e, B:11:0x003c, B:17:0x005b, B:19:0x0071, B:20:0x007a, B:23:0x0086, B:25:0x0091, B:27:0x009b, B:30:0x00d5, B:32:0x00e0, B:34:0x00ea, B:37:0x0124, B:39:0x012f, B:41:0x0139, B:43:0x016f, B:45:0x0173, B:47:0x0195, B:49:0x01af, B:51:0x01bf, B:54:0x01c7, B:55:0x01d5, B:57:0x01db, B:58:0x01eb, B:60:0x01f1, B:61:0x0201, B:63:0x0207, B:65:0x020d, B:67:0x0213, B:69:0x021e, B:70:0x022c, B:72:0x0235, B:75:0x023e, B:77:0x024a, B:79:0x0250, B:82:0x0293, B:80:0x0278, B:83:0x029c, B:84:0x02a5, B:86:0x02ac, B:88:0x02b0, B:91:0x02ba, B:93:0x02ca, B:94:0x02d4, B:96:0x02da, B:99:0x02ee, B:101:0x02f7, B:103:0x0301, B:105:0x0307, B:106:0x030d, B:107:0x0339, B:108:0x033f, B:110:0x0346, B:112:0x034a, B:124:0x0393, B:126:0x039b, B:128:0x03a2, B:130:0x03a8, B:132:0x03b0, B:133:0x03b4, B:134:0x03b7, B:136:0x03bd, B:137:0x03dc, B:164:0x0497, B:166:0x04a5, B:168:0x04ab, B:169:0x04b6, B:175:0x04cd, B:177:0x04d9, B:178:0x04e8, B:186:0x0527, B:187:0x054d, B:189:0x0553), top: B:196:0x0015 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v15, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v17, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44 */
    @Override // com.umeng.ccg.c.a
    public void a(Object obj, int i7) {
        int i8;
        ArrayList arrayList;
        int size;
        b bVar;
        b bVar2;
        b bVar3;
        JSONObject jSONObjectB = null;
        try {
            switch (i7) {
                case 101:
                    if (obj != null && (obj instanceof String)) {
                        String str = (String) obj;
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "[workEvent]: recv FETCH_NEW_CONFIG msg. source iucc is: " + str);
                        JSONObject jSONObjectA = ao.a(UMGlobalContext.getAppContext(), str);
                        if (jSONObjectA != null) {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "[imprint] send request. body: " + jSONObjectA.toString());
                            av.a(new ar(ar.f45956a, jSONObjectA, str), 0L, TimeUnit.SECONDS);
                        }
                        if (i()) {
                            c(UMGlobalContext.getAppContext());
                            String strImprintProperty = UMEnvelopeBuild.imprintProperty(UMGlobalContext.getAppContext(), f46672a, "");
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "manual check iucc value: " + strImprintProperty);
                            a(strImprintProperty);
                        }
                        break;
                    }
                    break;
                case 102:
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[workEvent]: recv FETCH_RESPONSE msg.");
                    this.f46683k = "";
                    if (obj != null && (obj instanceof JSONObject)) {
                        JSONObject jSONObject = (JSONObject) obj;
                        if (a(jSONObject.optJSONObject("config"))) {
                            com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), 103, a(), jSONObject);
                        } else {
                            com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), 104, a(), null);
                        }
                    } else {
                        com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), 104, a(), null);
                    }
                    break;
                case 103:
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[workEvent]: recv FETCH_SUCCESS msg.");
                    Context appContext = UMGlobalContext.getAppContext();
                    if (obj != null && (obj instanceof JSONObject)) {
                        JSONObject jSONObject2 = (JSONObject) obj;
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("config");
                        String strOptString = jSONObject2.optString("sourceIucc");
                        if (jSONObjectOptJSONObject != null) {
                            if (i()) {
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 成功拉取云配参数后，检测到should fetch标志，清除此标志。更新SDK类型集缓存值");
                                h();
                                a(false);
                            }
                            a(appContext, jSONObjectOptJSONObject, strOptString);
                            CcgAgent.notifyConfigChanged(jSONObjectOptJSONObject);
                        }
                        break;
                    }
                    break;
                case 104:
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[workEvent]: recv FETCH_FAILED msg.");
                    break;
                case 105:
                    String[] collectItemList = CcgAgent.getCollectItemList();
                    int length = collectItemList.length;
                    ?? jSONObject3 = 0;
                    while (jSONObject3 < length) {
                        String str2 = collectItemList[jSONObject3];
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "[forbid_sdk] 采集项: " + str2 + "; 值: " + CcgAgent.getForbidSdkArray(str2).toString());
                        jSONObject3++;
                    }
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[workEvent]: recv LOAD_CONFIG msg.");
                    try {
                        try {
                            jSONObjectB = b(UMGlobalContext.getAppContext());
                            if (jSONObjectB != null && a(jSONObjectB)) {
                                i8 = 1;
                            } else {
                                i8 = 0;
                            }
                            jSONObject3 = new JSONObject();
                            jSONObject3.put("result", i8);
                            jSONObject3 = jSONObject3;
                            if (jSONObjectB != null) {
                                jSONObject3.put("config", jSONObjectB);
                            }
                            break;
                        } catch (Throwable unused) {
                            jSONObject3 = new JSONObject();
                            jSONObject3.put("result", 0);
                            jSONObject3 = jSONObject3;
                            if (0 != 0) {
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                    com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), 106, a(), jSONObject3);
                    break;
                case 106:
                    if (obj != null && (obj instanceof JSONObject)) {
                        JSONObject jSONObject4 = (JSONObject) obj;
                        if (jSONObject4.has("result")) {
                            if ((jSONObject4.optInt("result") & 1) != 0 && jSONObject4.has("config")) {
                                JSONObject jSONObjectOptJSONObject2 = jSONObject4.optJSONObject("config");
                                f46674c = jSONObjectOptJSONObject2;
                                if (jSONObjectOptJSONObject2 != null) {
                                    CcgAgent.notifyConfigReady(jSONObjectOptJSONObject2);
                                } else {
                                    CcgAgent.notifyConfigReady(null);
                                }
                            } else {
                                CcgAgent.notifyConfigReady(null);
                            }
                        }
                        if (g()) {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 检测到集成的SDK类型集合发生变化，发起云配参数拉取请求(设置本地should fetch标志).");
                            String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(UMGlobalContext.getAppContext(), f46672a, "");
                            a(true);
                            com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), 101, a(), strImprintProperty2);
                        } else {
                            c(UMGlobalContext.getAppContext());
                            String strImprintProperty3 = UMEnvelopeBuild.imprintProperty(UMGlobalContext.getAppContext(), f46672a, "");
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "manual check iucc value: " + strImprintProperty3);
                            a(strImprintProperty3);
                        }
                        break;
                    }
                    break;
                case 107:
                    if (obj != null) {
                        try {
                            if (obj instanceof String) {
                                String str3 = (String) obj;
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "[IMPRINT_IUCC_CHANGED] iucc : " + str3);
                                a(str3);
                            }
                        } catch (Throwable th) {
                            UMRTLog.e(UMRTLog.RTLOG_TAG, "[imprint] process error " + th.getMessage());
                            return;
                        }
                    }
                    break;
                default:
                    switch (i7) {
                        case 201:
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "recv PARSE_CONFIG msg.");
                            if (obj != null && (obj instanceof JSONObject)) {
                                c((JSONObject) obj);
                                break;
                            }
                            break;
                        case 202:
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "recv COLLECTION_JUDGMENT msg.");
                            if (obj != null && (obj instanceof ArrayList) && (size = (arrayList = (ArrayList) obj).size()) > 0) {
                                for (int i9 = 0; i9 < size; i9++) {
                                    ab abVar = (ab) arrayList.get(i9);
                                    String strA = abVar.a();
                                    if (com.umeng.ccg.a.f46625i.equalsIgnoreCase(strA)) {
                                        jSONObjectB = new JSONObject();
                                        jSONObjectB.put(com.umeng.ccg.a.f46626j, 202);
                                    }
                                    JSONObject jSONObjectA2 = abVar.a(strA, jSONObjectB);
                                    if (jSONObjectA2 != null) {
                                        long jOptLong = !Arrays.asList(f46675d).contains(abVar.a()) ? jSONObjectA2.optLong("delay") * 1000 : 0L;
                                        if (com.umeng.ccg.a.f46625i.equalsIgnoreCase(abVar.a()) && jSONObjectA2.optInt(com.umeng.ccg.a.f46642z) == 0) {
                                            jOptLong = jSONObjectA2.optLong("delay") * 1000;
                                        }
                                        long j7 = jOptLong;
                                        jSONObjectA2.remove("delay");
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "send START_COLLECT msg, delayTs = " + j7);
                                        com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), com.umeng.ccg.c.f46663n, a(), jSONObjectA2, j7);
                                    }
                                }
                                break;
                            }
                            break;
                        case com.umeng.ccg.c.f46663n /* 203 */:
                            if (obj != null && (obj instanceof JSONObject)) {
                                JSONObject jSONObject5 = (JSONObject) obj;
                                String strOptString2 = jSONObject5.optString("actionName");
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "recv START_COLLECT msg. name is : " + strOptString2);
                                if (com.umeng.ccg.b.a(strOptString2)) {
                                    String string = jSONObject5.toString();
                                    if (Arrays.asList(f46676e).contains(strOptString2)) {
                                        if (com.umeng.ccg.a.f46622f.equalsIgnoreCase(strOptString2)) {
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "register Intent.ACTION_SCREEN_ON");
                                            a(UMGlobalContext.getAppContext(), "android.intent.action.SCREEN_ON", f46682m);
                                        }
                                        if (com.umeng.ccg.a.f46623g.equalsIgnoreCase(strOptString2)) {
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "register Intent.ACTION_SCREEN_OFF");
                                            a(UMGlobalContext.getAppContext(), "android.intent.action.SCREEN_OFF", f46682m);
                                        }
                                        if (com.umeng.ccg.a.f46624h.equalsIgnoreCase(strOptString2)) {
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "register Intent.ACTION_USER_PRESENT");
                                            a(UMGlobalContext.getAppContext(), "android.intent.action.USER_PRESENT", f46682m);
                                        }
                                        if (com.umeng.ccg.a.f46625i.equalsIgnoreCase(strOptString2) && jSONObject5.has(com.umeng.ccg.a.f46642z)) {
                                            int iOptInt = jSONObject5.optInt(com.umeng.ccg.a.f46642z);
                                            if (iOptInt == 0) {
                                                a(UMGlobalContext.getAppContext(), strOptString2, jSONObject5);
                                            } else if (iOptInt == 1) {
                                                a(UMGlobalContext.getAppContext(), "android.intent.action.SCREEN_ON", new a());
                                            }
                                            break;
                                        }
                                    } else {
                                        b(strOptString2);
                                        if (CcgAgent.hasRegistedActionInfo()) {
                                            i9 = CcgAgent.getActionInfo("anti") != null ? 1 : 0;
                                            String strOptString3 = jSONObject5.optString(com.umeng.ccg.a.f46635s);
                                            if (TextUtils.isEmpty(strOptString3)) {
                                                UMRTLog.i(UMRTLog.RTLOG_TAG, "忽略 本次采集项[" + strOptString2 + "]采集请求.");
                                            } else {
                                                ActionInfo actionInfo = CcgAgent.getActionInfo(strOptString3);
                                                if (actionInfo != null) {
                                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "调用[" + strOptString3 + "] onCommand接口方法, 参数: " + jSONObject5.toString());
                                                    actionInfo.onCommand(UMGlobalContext.getAppContext(), strOptString2, jSONObject5);
                                                }
                                            }
                                            if (i9 == 0) {
                                                as.a(UMGlobalContext.getAppContext(), string);
                                            }
                                        } else {
                                            as.a(UMGlobalContext.getAppContext(), string);
                                        }
                                        break;
                                    }
                                } else {
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "Local switch of [" + strOptString2 + "] is off, ignore this command.");
                                    break;
                                }
                            }
                            break;
                        default:
                            switch (i7) {
                                case 301:
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "recv REPORT_SCREEN_ON msg.");
                                    b(com.umeng.ccg.a.f46622f);
                                    if (this.f46684l.containsKey(com.umeng.ccg.a.f46622f) && (bVar = this.f46684l.get(com.umeng.ccg.a.f46622f)) != null) {
                                        JSONObject jSONObjectA3 = ao.a(UMGlobalContext.getAppContext(), 1, bVar.a(), bVar.b());
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "screen_on event param: " + jSONObjectA3.toString());
                                        av.a(new aq(aq.f45952a, jSONObjectA3), 0L, TimeUnit.SECONDS);
                                        break;
                                    }
                                    break;
                                case 302:
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "recv REPORT_SCREEN_OFF msg.");
                                    b(com.umeng.ccg.a.f46623g);
                                    if (this.f46684l.containsKey(com.umeng.ccg.a.f46623g) && (bVar2 = this.f46684l.get(com.umeng.ccg.a.f46623g)) != null) {
                                        JSONObject jSONObjectA4 = ao.a(UMGlobalContext.getAppContext(), 3, bVar2.a(), bVar2.b());
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "screen_off event param: " + jSONObjectA4.toString());
                                        av.a(new aq(aq.f45952a, jSONObjectA4), 0L, TimeUnit.SECONDS);
                                        break;
                                    }
                                    break;
                                case 303:
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "recv REPORT_SCREEN_UNLOCK msg.");
                                    b(com.umeng.ccg.a.f46624h);
                                    if (this.f46684l.containsKey(com.umeng.ccg.a.f46624h) && (bVar3 = this.f46684l.get(com.umeng.ccg.a.f46624h)) != null) {
                                        JSONObject jSONObjectA5 = ao.a(UMGlobalContext.getAppContext(), 2, bVar3.a(), bVar3.b());
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "screen_unlock event param: " + jSONObjectA5.toString());
                                        av.a(new aq(aq.f45952a, jSONObjectA5), 0L, TimeUnit.SECONDS);
                                        break;
                                    }
                                    break;
                                case 304:
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "recv INVOKE_APPACT_WHEN_SC_ON msg.");
                                    if (!com.umeng.ccg.b.a(com.umeng.ccg.a.f46625i)) {
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "Local switch of [umc_cfg] is off, ignore this command.");
                                    } else {
                                        JSONObject jSONObject6 = new JSONObject();
                                        jSONObject6.put(com.umeng.ccg.a.f46626j, 304);
                                        ab abVar2 = f46681j;
                                        JSONObject jSONObjectA6 = abVar2.a(abVar2.a(), jSONObject6);
                                        if (jSONObjectA6 != null) {
                                            a(UMGlobalContext.getAppContext(), com.umeng.ccg.a.f46625i, jSONObjectA6);
                                        } else {
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "appActAction.process return null !");
                                        }
                                    }
                                    break;
                                case 305:
                                    c cVar = (c) obj;
                                    JSONObject jSONObjectA7 = a(cVar.f46692a, cVar.f46693b, cVar.f46694c);
                                    if (jSONObjectA7 != null) {
                                        av.a(new aq(aq.f45953b, jSONObjectA7), 0L, TimeUnit.SECONDS);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } catch (Throwable unused3) {
        }
    }
}
