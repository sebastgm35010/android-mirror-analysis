package com.umeng.analytics.pro;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public class ay {
    public static final String A = "rtd";
    public static final String B = "lepd";
    public static final String C = "ccfg";
    private static Map<String, String> D = null;
    private static String E = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f45984a = "env";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f45985b = "exp";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f45986c = "imp";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f45987d = "ua";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f45988e = "zc";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f45989f = "id";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f45990g = "zf";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f45991h = "exid";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f45992i = "ucc";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f45993j = "ugc";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f45994k = "usi";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f45995l = "uso";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f45996m = "user";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f45997n = "uspi";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f45998o = "dtfn";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f45999p = "pr";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f46000q = "upg";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f46001r = "pri";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f46002s = "probe";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f46003t = "bl";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f46004u = "wl";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f46005v = "subp";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f46006w = "subua";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f46007x = "sta";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f46008y = "emi";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f46009z = "sli";

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final ay f46010a = new ay();

        private a() {
        }
    }

    static {
        HashMap map = new HashMap();
        D = map;
        E = "";
        map.put(f45984a, "envelope");
        D.put(f45985b, ".umeng");
        D.put(f45986c, ".imprint");
        D.put(f45987d, "ua.db");
        D.put(f45988e, "umeng_zero_cache.db");
        D.put("id", "umeng_it.cache");
        D.put(f45990g, "umeng_zcfg_flag");
        D.put(f45991h, "exid.dat");
        D.put(f45992i, "umeng_common_config");
        D.put(f45993j, "umeng_general_config");
        D.put(f45994k, "um_session_id");
        D.put(f45995l, "umeng_sp_oaid");
        D.put("user", "mobclick_agent_user_");
        D.put(f45997n, "umeng_subprocess_info");
        D.put(f45998o, "delayed_transmission_flag_new");
        D.put("pr", "umeng_policy_result_flag");
        D.put(f46000q, "um_policy_grant");
        D.put(f46001r, "um_pri");
        D.put(f46002s, "UM_PROBE_DATA");
        D.put(f46003t, "ekv_bl");
        D.put(f46004u, "ekv_wl");
        D.put(f46005v, g.f46323a);
        D.put(f46006w, "ua_");
        D.put(f46007x, "stateless");
        D.put(f46008y, ".emitter");
        D.put(f46009z, "um_slmode_sp");
        D.put(A, "um_rtd_conf");
        D.put(B, "");
        D.put(C, ".dmpvedpogjhejs.cfg");
    }

    private ay() {
    }

    public void a(String str) {
        if (!TextUtils.isEmpty(str) && TextUtils.isEmpty(E)) {
            if (str.length() > 3) {
                E = str.substring(0, 3) + "_";
                return;
            }
            E = str + "_";
        }
    }

    public String b(String str) {
        if (!D.containsKey(str)) {
            return "";
        }
        String str2 = D.get(str);
        if (!f45985b.equalsIgnoreCase(str) && !f45986c.equalsIgnoreCase(str) && !f46008y.equalsIgnoreCase(str)) {
            return E + str2;
        }
        return FileUtils.FILE_EXTENSION_SEPARATOR + E + str2.substring(1);
    }

    public void a() {
        E = "";
    }

    public static ay b() {
        return a.f46010a;
    }
}
