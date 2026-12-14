package com.umeng.commonsdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.au;
import com.umeng.analytics.pro.ay;
import com.umeng.analytics.pro.az;
import com.umeng.analytics.pro.ba;
import com.umeng.analytics.pro.bc;
import com.umeng.analytics.pro.be;
import com.umeng.analytics.pro.bf;
import com.umeng.analytics.pro.bg;
import com.umeng.analytics.pro.n;
import com.umeng.analytics.pro.q;
import com.umeng.ccg.CcgAgent;
import com.umeng.ccg.ConfigListener;
import com.umeng.commonsdk.UMConfigureImpl;
import com.umeng.commonsdk.UMInnerManager;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.SelfChecker;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.listener.OnGetOaidListener;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.h;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.commonsdk.utils.d;
import com.umeng.commonsdk.utils.onMessageSendListener;
import com.umeng.commonsdk.vchannel.Sender;
import com.umeng.umzid.ZIDManager;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class c implements UMLogDataProtocol {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f46885b = "preInitInvokedFlag";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f46886c = "policyGrantInvokedFlag";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f46887d = "policyGrantResult";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f46888f = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f46896e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f46884a = ay.b().b(ay.f46000q);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Class<?> f46889g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Method f46890h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Method f46891i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Method f46892j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile String f46893k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile String f46894l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static boolean f46895m = false;

    static {
        c();
    }

    public c(Context context) {
        if (context != null) {
            this.f46896e = context.getApplicationContext();
        }
    }

    public static String b() {
        Method method;
        if (!TextUtils.isEmpty(f46894l)) {
            return f46894l;
        }
        Class<?> cls = f46889g;
        if (cls == null || (method = f46890h) == null || f46892j == null) {
            return "";
        }
        try {
            Object objInvoke = method.invoke(cls, new Object[0]);
            if (objInvoke == null) {
                return "";
            }
            String str = (String) f46892j.invoke(objInvoke, new Object[0]);
            try {
                f46894l = str;
            } catch (Throwable unused) {
            }
            return str;
        } catch (Throwable unused2) {
            return "";
        }
    }

    private static void c() {
        try {
            f46889g = ZIDManager.class;
            Method declaredMethod = ZIDManager.class.getDeclaredMethod("getInstance", new Class[0]);
            if (declaredMethod != null) {
                f46890h = declaredMethod;
            }
            Method declaredMethod2 = f46889g.getDeclaredMethod("getZID", Context.class);
            if (declaredMethod2 != null) {
                f46891i = declaredMethod2;
            }
            Method declaredMethod3 = f46889g.getDeclaredMethod("getSDKVersion", new Class[0]);
            if (declaredMethod3 != null) {
                f46892j = declaredMethod3;
            }
        } catch (Throwable unused) {
        }
    }

    private void d() {
        be beVarA = be.a(this.f46896e);
        bf bfVarA = beVarA.a(bg.f46100c);
        if (bfVarA != null) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [有状态]二级缓存记录构建成真正信封。");
            try {
                String str = bfVarA.f46092a;
                String str2 = bfVarA.f46093b;
                JSONObject jSONObjectA = new com.umeng.commonsdk.statistics.b().a(this.f46896e.getApplicationContext(), new JSONObject(bfVarA.f46094c), new JSONObject(bfVarA.f46095d), bfVarA.f46096e, str2, bfVarA.f46097f);
                if (jSONObjectA == null || !jSONObjectA.has("exception")) {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [有状态]二级缓存记录构建真正信封 成功! 删除二级缓存记录。");
                } else {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [有状态]二级缓存记录构建真正信封 失败。删除二级缓存记录");
                }
                beVarA.a(bg.f46100c, str);
                beVarA.b();
            } catch (Throwable unused) {
            }
        }
    }

    private void e() {
        if (f46895m) {
            if (FieldManager.allow(d.G)) {
                return;
            }
            f46895m = false;
        } else if (FieldManager.allow(d.G)) {
            f46895m = true;
            a(this.f46896e, new OnGetOaidListener() { // from class: com.umeng.commonsdk.internal.c.4
                @Override // com.umeng.commonsdk.listener.OnGetOaidListener
                public void onGetOaid(String str) {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> OAID云控参数更新(不采集->采集)：采集完成");
                    if (TextUtils.isEmpty(str)) {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> oaid返回null或者空串，不需要 伪冷启动。");
                        return;
                    }
                    try {
                        SharedPreferences sharedPreferences = c.this.f46896e.getSharedPreferences(h.f47022a, 0);
                        if (sharedPreferences != null) {
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            editorEdit.putString(h.f47023b, str);
                            editorEdit.commit();
                        }
                    } catch (Throwable unused) {
                    }
                    UMWorkDispatch.sendEvent(c.this.f46896e, a.f46877w, b.a(c.this.f46896e).a(), null);
                }
            });
        }
    }

    private void f() {
        if (FieldManager.allow(d.G)) {
            f46895m = true;
            UMConfigureImpl.registerInterruptFlag();
            UMConfigureImpl.init(this.f46896e);
            f46888f++;
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 要读取 oaid，需等待读取结果.");
            UMConfigureImpl.registerMessageSendListener(new onMessageSendListener() { // from class: com.umeng.commonsdk.internal.c.5
                @Override // com.umeng.commonsdk.utils.onMessageSendListener
                public void onMessageSend() {
                    if (c.this.f46896e != null) {
                        UMWorkDispatch.sendEvent(c.this.f46896e, a.f46878x, b.a(c.this.f46896e).a(), null);
                    }
                    UMConfigureImpl.removeMessageSendListener(this);
                }
            });
            a(this.f46896e, true);
        }
    }

    private void g() {
        if (f46888f <= 0) {
            h();
            e(this.f46896e);
        }
    }

    private void h() {
        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 真实构建条件满足，开始构建业务信封。");
        if (UMUtils.isMainProgress(this.f46896e)) {
            f(this.f46896e);
            UMInnerManager.sendInnerPackage(this.f46896e);
            if (!FieldManager.allow(d.at) && SdkVersion.SDK_TYPE == 0 && UMUtils.isMainProgress(this.f46896e)) {
                Context context = this.f46896e;
                UMWorkDispatch.sendEvent(context, a.G, b.a(context).a(), null, 5000L);
            }
            Context context2 = this.f46896e;
            UMWorkDispatch.sendEvent(context2, q.a.f46522z, CoreProtocol.getInstance(context2), null);
            Context context3 = this.f46896e;
            UMWorkDispatch.sendEvent(context3, a.f46874t, b.a(context3).a(), null);
        }
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public void removeCacheData(Object obj) {
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public JSONObject setupReportData(long j7) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02d4 A[Catch: all -> 0x03cf, TRY_LEAVE, TryCatch #1 {all -> 0x03cf, blocks: (B:20:0x008a, B:22:0x0092, B:24:0x00a1, B:25:0x00a4, B:26:0x00af, B:41:0x0111, B:45:0x0143, B:51:0x015b, B:53:0x0177, B:55:0x017d, B:56:0x018d, B:58:0x01b8, B:61:0x01c2, B:63:0x01c6, B:65:0x01da, B:84:0x0277, B:86:0x028e, B:88:0x0299, B:92:0x02a1, B:94:0x02a7, B:96:0x02b2, B:100:0x02bb, B:102:0x02c1, B:103:0x02cd, B:104:0x02d4), top: B:132:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:99:0x02b9 A[DONT_INVERT] */
    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public void workEvent(Object obj, int i7) throws JSONException, IllegalAccessException, ClassNotFoundException, InvocationTargetException {
        SharedPreferences.Editor editorEdit;
        ULog.i("walle", "[internal] workEvent");
        if (com.umeng.commonsdk.utils.c.a()) {
            if (32802 == i7) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 静默模式：进入心跳处理逻辑!");
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jB = com.umeng.commonsdk.utils.c.b(this.f46896e);
                boolean zE = com.umeng.commonsdk.utils.c.e(this.f46896e);
                if (com.umeng.commonsdk.utils.c.a(jB, jCurrentTimeMillis, com.umeng.commonsdk.utils.c.a(this.f46896e))) {
                    if (UMFrUtils.hasEnvelopeFile(this.f46896e, UMLogDataProtocol.UMBusinessType.U_Silent)) {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 静默心跳信封文件已存在，尝试发送之!");
                    } else {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 构建静默心跳信封.");
                        b(this.f46896e);
                    }
                    UMEnvelopeBuild.registerNetReceiver(this.f46896e);
                }
                if (zE) {
                    return;
                }
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> send REBUILD_DB msg in silent mode.");
                Context context = this.f46896e;
                UMWorkDispatch.sendEvent(context, q.a.f46512p, CoreProtocol.getInstance(context), null, 2000L);
            }
            return;
        }
        boolean z6 = true;
        try {
            switch (i7) {
                case a.f46860f /* 32769 */:
                    ULog.i("walle", "[internal] workEvent send envelope");
                    Class<?> cls = Class.forName("com.umeng.commonsdk.internal.UMInternalManagerAgent");
                    cls.getMethod("sendInternalEnvelopeByStateful2", Context.class).invoke(cls, this.f46896e);
                    break;
                case a.f46866l /* 32775 */:
                    Class<?> cls2 = Class.forName("com.umeng.commonsdk.internal.utils.InfoPreferenceAgent");
                    cls2.getMethod("saveUA", Context.class, String.class).invoke(cls2, this.f46896e, (String) obj);
                    break;
                case a.f46868n /* 32777 */:
                    ULog.i("walle", "[internal] workEvent send envelope");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(bc.aT, a.f46859e);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(bc.aA, new JSONObject());
                    JSONObject jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(this.f46896e, jSONObject, jSONObject2);
                    if (jSONObjectBuildEnvelopeWithExtHeader != null && !jSONObjectBuildEnvelopeWithExtHeader.has("exception")) {
                        ULog.i("walle", "[internal] workEvent send envelope back, result is ok");
                        break;
                    }
                    break;
                case a.f46869o /* 32779 */:
                    Sender.handleEvent(this.f46896e, (com.umeng.commonsdk.vchannel.b) obj);
                    break;
                case a.f46870p /* 32781 */:
                    if (!UMFrUtils.hasEnvelopeFile(this.f46896e, UMLogDataProtocol.UMBusinessType.U_ZeroEnv)) {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 构建零号报文");
                        a(this.f46896e);
                    } else {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 零号报文信封文件已存在，尝试发送之!");
                    }
                    break;
                case a.f46873s /* 32784 */:
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 零号报文流程，接收到云控配置加载成功通知(成功收到零号报文应答)。");
                    f();
                    f46888f--;
                    g();
                    UMUtils.saveSDKComponent();
                    break;
                case a.f46874t /* 32785 */:
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [有状态]接收到消费二级缓存数据通知.");
                    if (!be.a(this.f46896e).c()) {
                        d();
                        if (!UMWorkDispatch.eventHasExist(a.f46874t)) {
                            Context context2 = this.f46896e;
                            UMWorkDispatch.sendEvent(context2, a.f46874t, b.a(context2).a(), null);
                        }
                    } else {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [有状态]已消费完毕,二级缓存数据库为空.");
                    }
                    break;
                case a.f46875u /* 32786 */:
                    UMCrashManager.buildEnvelope(this.f46896e, obj);
                    break;
                case a.f46876v /* 32787 */:
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 触发2号仓遗留信封检查动作。");
                    String strA = com.umeng.commonsdk.stateless.d.a(this.f46896e, false);
                    String strA2 = com.umeng.commonsdk.stateless.d.a(this.f46896e, true);
                    if (TextUtils.isEmpty(strA)) {
                        z6 = false;
                    } else {
                        File file = new File(strA);
                        if (!file.exists() || !file.isDirectory()) {
                            z6 = false;
                        }
                    }
                    if (TextUtils.isEmpty(strA2)) {
                        if (!z6) {
                            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 触发2号仓遗留信封检查，没有需要处理的目录，不需要处理。");
                        }
                        break;
                    } else {
                        File file2 = new File(strA2);
                        if (!file2.exists() || !file2.isDirectory()) {
                            if (!z6) {
                                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 触发2号仓遗留信封检查，没有需要处理的目录，不需要处理。");
                            }
                            break;
                        }
                    }
                    if (!com.umeng.commonsdk.stateless.b.a()) {
                        new com.umeng.commonsdk.stateless.b(this.f46896e);
                        com.umeng.commonsdk.stateless.b.b();
                    } else {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 触发2号仓遗留信封检查，Sender已创建，不需要处理。");
                    }
                    break;
                case a.f46877w /* 32788 */:
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 云控下发参数更新，触发 伪冷启动。");
                    com.umeng.commonsdk.statistics.b.a();
                    e();
                    if (FieldManager.allow(d.E) && !UMWorkDispatch.eventHasExist()) {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 云控下发参数更新 前台计数器功能 打开，触发 5秒周期检查机制");
                        Context context3 = this.f46896e;
                        UMWorkDispatch.sendEventEx(context3, q.a.E, CoreProtocol.getInstance(context3), null, 5000L);
                    }
                    if (FieldManager.allow(d.F)) {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 云控下发参数更新 FirstResume功能 打开，触发 trigger");
                        n.a(this.f46896e).b(this.f46896e);
                    }
                    break;
                case a.f46878x /* 32790 */:
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 成功接收到(OAID)读取结束通知。");
                    f46888f--;
                    g();
                    break;
                case a.f46879y /* 32791 */:
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 正常冷启动流程，接收到云控配置加载成功通知。");
                    UMInnerManager.sendInnerPackage(this.f46896e);
                    if (!FieldManager.allow(d.at) && SdkVersion.SDK_TYPE == 0 && UMUtils.isMainProgress(this.f46896e)) {
                        Context context4 = this.f46896e;
                        UMWorkDispatch.sendEvent(context4, a.G, b.a(context4).a(), null, 5000L);
                    }
                    e(this.f46896e);
                    UMUtils.saveSDKComponent();
                    break;
                case a.f46880z /* 32792 */:
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 保存隐私授权结果.");
                    if (obj instanceof Integer) {
                        int iIntValue = ((Integer) obj).intValue();
                        SharedPreferences sharedPreferences = this.f46896e.getApplicationContext().getSharedPreferences(f46884a, 0);
                        if (sharedPreferences != null) {
                            sharedPreferences.edit().putInt("policyGrantResult", iIntValue).commit();
                        }
                    }
                    break;
                case a.A /* 32793 */:
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 保存preInit执行结果及授权API是否调用结果.");
                    if (obj instanceof JSONObject) {
                        JSONObject jSONObject3 = (JSONObject) obj;
                        if (jSONObject3.has(a.J)) {
                            int i8 = jSONObject3.getInt(a.J);
                            int i9 = jSONObject3.getInt(a.K);
                            int i10 = jSONObject3.getInt("policyGrantResult");
                            SharedPreferences sharedPreferences2 = this.f46896e.getApplicationContext().getSharedPreferences(f46884a, 0);
                            if (sharedPreferences2 != null && (editorEdit = sharedPreferences2.edit()) != null) {
                                editorEdit.putInt(f46885b, i8);
                                editorEdit.putInt(f46886c, i9);
                                editorEdit.putInt("policyGrantResult", i10);
                                editorEdit.commit();
                            }
                            File file3 = new File(this.f46896e.getFilesDir().getAbsolutePath() + File.separator + bg.f46110m);
                            if (!file3.exists()) {
                                file3.createNewFile();
                            }
                        }
                    }
                    break;
                case a.B /* 32800 */:
                    File file4 = new File(this.f46896e.getFilesDir().getAbsolutePath() + File.separator + bg.f46110m);
                    if (file4.exists()) {
                        file4.delete();
                    }
                    break;
                case a.C /* 32801 */:
                    SelfChecker.doCheck(this.f46896e);
                    break;
                case a.E /* 32803 */:
                    ConnectivityManager connectivityManager = (ConnectivityManager) this.f46896e.getSystemService("connectivity");
                    if (connectivityManager == null) {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> ConnectivityManager is null!");
                        com.umeng.commonsdk.framework.a.a(false);
                        com.umeng.commonsdk.stateless.b.a(false);
                    } else {
                        try {
                            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                            if (activeNetworkInfo == null) {
                                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> NetworkInfo is null!");
                                com.umeng.commonsdk.framework.a.a(false);
                                com.umeng.commonsdk.stateless.b.a(false);
                            } else if (activeNetworkInfo.isAvailable()) {
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> network state changed: Available");
                                com.umeng.commonsdk.framework.a.a(true);
                                com.umeng.commonsdk.stateless.b.a(true);
                            } else {
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> network state changed: unAvailable");
                                com.umeng.commonsdk.framework.a.a(false);
                                com.umeng.commonsdk.stateless.b.a(false);
                            }
                        } catch (Throwable unused) {
                            com.umeng.commonsdk.framework.a.a(false);
                            com.umeng.commonsdk.stateless.b.a(false);
                            return;
                        }
                    }
                    break;
                case a.F /* 32804 */:
                    d(this.f46896e);
                    break;
                case a.G /* 32805 */:
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "recv CLOUD_CONFIG_TRIGGER msg.");
                    CcgAgent.registerConfigListener(new ConfigListener() { // from class: com.umeng.commonsdk.internal.c.6
                        @Override // com.umeng.ccg.ConfigListener
                        public void onConfigReady(JSONObject jSONObject4) {
                            if (jSONObject4 == null) {
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "onConfigReady: empty config!");
                                return;
                            }
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "onConfigReady:" + jSONObject4.toString());
                            com.umeng.ccg.c.a(c.this.f46896e, 201, com.umeng.ccg.d.a(), jSONObject4);
                        }
                    });
                    SharedPreferences sharedPreferencesA = au.a(this.f46896e);
                    if (sharedPreferencesA != null) {
                        long j7 = sharedPreferencesA.getLong(au.f45971a, 0L);
                        if (j7 < Long.MAX_VALUE) {
                            j7++;
                        }
                        sharedPreferencesA.edit().putLong(au.f45971a, j7).commit();
                    }
                    CcgAgent.init(this.f46896e);
                    break;
            }
        } catch (Throwable unused2) {
        }
    }

    public String a() {
        Method method;
        if (!TextUtils.isEmpty(f46893k)) {
            return f46893k;
        }
        Class<?> cls = f46889g;
        if (cls == null || (method = f46890h) == null || f46891i == null) {
            return "";
        }
        try {
            Object objInvoke = method.invoke(cls, new Object[0]);
            if (objInvoke == null) {
                return "";
            }
            String str = (String) f46891i.invoke(objInvoke, this.f46896e);
            try {
                f46893k = str;
            } catch (Throwable unused) {
            }
            return str;
        } catch (Throwable unused2) {
            return "";
        }
    }

    private void b(Context context) {
        try {
            String strImprintProperty = UMEnvelopeBuild.imprintProperty(context, bc.f46026g, "");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.umeng.commonsdk.statistics.b.a("appkey"), UMGlobalContext.getInstance(context).getAppkey());
            jSONObject.put(com.umeng.commonsdk.statistics.b.a(bc.f46026g), strImprintProperty);
            JSONObject jSONObjectBuildSilentEnvelopeWithExtHeader = UMEnvelopeBuild.buildSilentEnvelopeWithExtHeader(context, jSONObject, null, UMServerURL.SILENT_HEART_BEAT);
            if (jSONObjectBuildSilentEnvelopeWithExtHeader == null || !jSONObjectBuildSilentEnvelopeWithExtHeader.has("exception")) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 构建心跳报文 成功!!!");
            } else {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 构建心跳报文失败.");
            }
        } catch (Throwable unused) {
        }
    }

    private void a(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.umeng.commonsdk.statistics.b.a("appkey"), UMGlobalContext.getInstance(context).getAppkey());
            jSONObject.put(com.umeng.commonsdk.statistics.b.a("app_version"), UMGlobalContext.getInstance(context).getAppVersion());
            jSONObject.put(com.umeng.commonsdk.statistics.b.a("os"), AnalyticsConstants.SDK_TYPE);
            JSONObject jSONObjectBuildZeroEnvelopeWithExtHeader = UMEnvelopeBuild.buildZeroEnvelopeWithExtHeader(context, jSONObject, null, UMServerURL.ZCFG_PATH);
            if (jSONObjectBuildZeroEnvelopeWithExtHeader == null || !jSONObjectBuildZeroEnvelopeWithExtHeader.has("exception")) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 构建零号报文 成功!!!");
            } else {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 构建零号报文失败.");
            }
        } catch (Throwable unused) {
        }
    }

    private void e(Context context) {
        Object objInvoke;
        Method declaredMethod;
        Context applicationContext = context.getApplicationContext();
        String appkey = UMUtils.getAppkey(context);
        try {
            Class<?> clsA = a("com.umeng.umzid.ZIDManager");
            Method declaredMethod2 = clsA.getDeclaredMethod("getInstance", new Class[0]);
            if (declaredMethod2 == null || (objInvoke = declaredMethod2.invoke(clsA, new Object[0])) == null || (declaredMethod = clsA.getDeclaredMethod("init", Context.class, String.class, a("com.umeng.umzid.IZIDCompletionCallback"))) == null) {
                return;
            }
            declaredMethod.invoke(objInvoke, applicationContext, appkey, null);
        } catch (Throwable unused) {
        }
    }

    private static void c(final Context context) {
        if (FieldManager.allow(d.G)) {
            a(context, new OnGetOaidListener() { // from class: com.umeng.commonsdk.internal.c.3
                @Override // com.umeng.commonsdk.listener.OnGetOaidListener
                public void onGetOaid(String str) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    try {
                        SharedPreferences sharedPreferences = context.getSharedPreferences(h.f47022a, 0);
                        if (sharedPreferences == null || sharedPreferences.getString(h.f47023b, "").equalsIgnoreCase(str)) {
                            return;
                        }
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 更新本地缓存OAID");
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putString(h.f47023b, str);
                        editorEdit.commit();
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    private static void f(Context context) {
        File file = new File(context.getFilesDir().getAbsolutePath() + File.separator + bg.f46109l);
        if (file.exists()) {
            return;
        }
        try {
            file.createNewFile();
        } catch (Throwable unused) {
        }
    }

    public static void a(final Context context, final boolean z6) {
        new Thread(new Runnable() { // from class: com.umeng.commonsdk.internal.c.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    SharedPreferences sharedPreferences = context.getSharedPreferences(h.f47022a, 0);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strA = az.a(context);
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (!TextUtils.isEmpty(strA) && sharedPreferences != null) {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putString(h.f47024c, (jCurrentTimeMillis2 - jCurrentTimeMillis) + "");
                        editorEdit.commit();
                    }
                    if (sharedPreferences != null) {
                        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                        editorEdit2.putString(h.f47023b, strA);
                        editorEdit2.commit();
                    }
                    if (DeviceConfig.isHonorDevice()) {
                        if (ba.c()) {
                            String strC = az.c(context);
                            if (sharedPreferences != null) {
                                SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
                                editorEdit3.putString(com.umeng.commonsdk.statistics.idtracking.c.f47001b, strC);
                                editorEdit3.commit();
                            }
                        } else if (ba.b() && sharedPreferences != null) {
                            SharedPreferences.Editor editorEdit4 = sharedPreferences.edit();
                            editorEdit4.putString(com.umeng.commonsdk.statistics.idtracking.c.f47001b, strA);
                            editorEdit4.commit();
                        }
                    }
                    if (z6) {
                        UMConfigureImpl.removeInterruptFlag();
                    }
                } catch (Throwable unused) {
                }
            }
        }).start();
    }

    private void d(Context context) {
        long jLongValue;
        long jLongValue2;
        if (context == null) {
            return;
        }
        String str = AnalyticsConfig.RTD_SP_FILE;
        String strA = com.umeng.common.b.a(context, str, AnalyticsConfig.DEBUG_KEY);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        String strA2 = com.umeng.common.b.a(context, str, AnalyticsConfig.RTD_START_TIME);
        String strA3 = com.umeng.common.b.a(context, str, "period");
        if (TextUtils.isEmpty(strA2)) {
            jLongValue = 0;
        } else {
            try {
                jLongValue = Long.valueOf(strA2).longValue();
            } catch (Throwable unused) {
                jLongValue = 0;
            }
        }
        if (TextUtils.isEmpty(strA3)) {
            jLongValue2 = 0;
        } else {
            try {
                jLongValue2 = Long.valueOf(strA3).longValue();
            } catch (Throwable unused2) {
                jLongValue2 = 0;
            }
        }
        if (jLongValue == 0 || jLongValue2 == 0) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [RTD]本地缓存startTime或者duration值无效，清除缓存数据");
            com.umeng.common.b.a(context, AnalyticsConfig.RTD_SP_FILE);
            return;
        }
        if (System.currentTimeMillis() - jLongValue > jLongValue2 * 60000) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [RTD]本地缓存dk值已经超时，清除缓存数据。");
            com.umeng.common.b.a(context, AnalyticsConfig.RTD_SP_FILE);
            if (AnalyticsConfig.isRealTimeDebugMode()) {
                AnalyticsConfig.turnOffRealTimeDebug();
                return;
            }
            return;
        }
        HashMap map = new HashMap();
        map.put(AnalyticsConfig.DEBUG_KEY, strA);
        if (AnalyticsConfig.isRealTimeDebugMode()) {
            return;
        }
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [RTD]本地缓存dk值在有效期内，切换到埋点验证模式。");
        AnalyticsConfig.turnOnRealTimeDebug(map);
    }

    private static void a(Context context, final OnGetOaidListener onGetOaidListener) {
        if (context == null) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        new Thread(new Runnable() { // from class: com.umeng.commonsdk.internal.c.2
            @Override // java.lang.Runnable
            public void run() {
                String strA = az.a(applicationContext);
                OnGetOaidListener onGetOaidListener2 = onGetOaidListener;
                if (onGetOaidListener2 != null) {
                    onGetOaidListener2.onGetOaid(strA);
                }
            }
        }).start();
    }

    private static Class<?> a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
