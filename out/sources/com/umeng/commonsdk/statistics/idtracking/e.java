package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.ay;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.bz;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f47006a = 86400000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static e f47007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f47008c = ay.b().b("id");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Object f47009j = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private File f47010d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f47012f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f47015i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.umeng.commonsdk.statistics.proto.c f47011e = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Set<com.umeng.commonsdk.statistics.idtracking.a> f47014h = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f47013g = 86400000;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f47016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Set<String> f47017b = new HashSet();

        public a(Context context) {
            this.f47016a = context;
        }

        public synchronized boolean a(String str) {
            return !this.f47017b.contains(str);
        }

        public synchronized void b(String str) {
            this.f47017b.add(str);
        }

        public void c(String str) {
            this.f47017b.remove(str);
        }

        public synchronized void a() {
            try {
                if (!this.f47017b.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    Iterator<String> it = this.f47017b.iterator();
                    while (it.hasNext()) {
                        sb.append(it.next());
                        sb.append(',');
                    }
                    sb.deleteCharAt(sb.length() - 1);
                    PreferenceWrapper.getDefault(this.f47016a).edit().putString("invld_id", sb.toString()).commit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        public synchronized void b() {
            String[] strArrSplit;
            String string = PreferenceWrapper.getDefault(this.f47016a).getString("invld_id", null);
            if (!TextUtils.isEmpty(string) && (strArrSplit = string.split(",")) != null) {
                for (String str : strArrSplit) {
                    if (!TextUtils.isEmpty(str)) {
                        this.f47017b.add(str);
                    }
                }
            }
        }
    }

    e(Context context) {
        this.f47015i = null;
        this.f47010d = new File(context.getFilesDir(), f47008c);
        a aVar = new a(context);
        this.f47015i = aVar;
        aVar.b();
    }

    public static synchronized void a() {
        e eVar = f47007b;
        if (eVar != null) {
            eVar.e();
            f47007b = null;
        }
    }

    private synchronized void h() {
        try {
            com.umeng.commonsdk.statistics.proto.c cVar = new com.umeng.commonsdk.statistics.proto.c();
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            for (com.umeng.commonsdk.statistics.idtracking.a aVar : this.f47014h) {
                if (aVar.c()) {
                    if (aVar.d() != null) {
                        map.put(aVar.b(), aVar.d());
                    }
                    if (aVar.e() != null && !aVar.e().isEmpty()) {
                        arrayList.addAll(aVar.e());
                    }
                }
            }
            cVar.a(arrayList);
            cVar.a(map);
            synchronized (this) {
                this.f47011e = cVar;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private com.umeng.commonsdk.statistics.proto.c i() {
        Throwable th;
        FileInputStream fileInputStream;
        synchronized (f47009j) {
            if (!this.f47010d.exists()) {
                return null;
            }
            try {
                fileInputStream = new FileInputStream(this.f47010d);
                try {
                    try {
                        byte[] streamToByteArray = HelperUtils.readStreamToByteArray(fileInputStream);
                        com.umeng.commonsdk.statistics.proto.c cVar = new com.umeng.commonsdk.statistics.proto.c();
                        new bt().a(cVar, streamToByteArray);
                        HelperUtils.safeClose(fileInputStream);
                        return cVar;
                    } catch (Exception e7) {
                        e = e7;
                        e.printStackTrace();
                        HelperUtils.safeClose(fileInputStream);
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    HelperUtils.safeClose(fileInputStream);
                    throw th;
                }
            } catch (Exception e8) {
                e = e8;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
                HelperUtils.safeClose(fileInputStream);
                throw th;
            }
        }
    }

    public synchronized void b() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f47012f >= this.f47013g) {
                boolean z6 = false;
                for (com.umeng.commonsdk.statistics.idtracking.a aVar : this.f47014h) {
                    if (aVar.c() && aVar.a()) {
                        if (!aVar.c()) {
                            this.f47015i.b(aVar.b());
                        }
                        z6 = true;
                    }
                }
                if (z6) {
                    h();
                    this.f47015i.a();
                    g();
                }
                this.f47012f = jCurrentTimeMillis;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized com.umeng.commonsdk.statistics.proto.c c() {
        return this.f47011e;
    }

    public String d() {
        return null;
    }

    public synchronized void e() {
        try {
            if (f47007b == null) {
                return;
            }
            boolean z6 = false;
            for (com.umeng.commonsdk.statistics.idtracking.a aVar : this.f47014h) {
                if (aVar.c() && aVar.e() != null && !aVar.e().isEmpty()) {
                    aVar.a((List<com.umeng.commonsdk.statistics.proto.a>) null);
                    z6 = true;
                }
            }
            if (z6) {
                this.f47011e.b(false);
                g();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void f() {
        com.umeng.commonsdk.statistics.proto.c cVarI = i();
        if (cVarI == null) {
            return;
        }
        a(cVarI);
        ArrayList arrayList = new ArrayList(this.f47014h.size());
        synchronized (this) {
            try {
                this.f47011e = cVarI;
                for (com.umeng.commonsdk.statistics.idtracking.a aVar : this.f47014h) {
                    aVar.a(this.f47011e);
                    if (!aVar.c()) {
                        arrayList.add(aVar);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.f47014h.remove((com.umeng.commonsdk.statistics.idtracking.a) it.next());
                }
                h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void g() {
        com.umeng.commonsdk.statistics.proto.c cVar = this.f47011e;
        if (cVar != null) {
            b(cVar);
        }
    }

    public static synchronized e a(Context context) {
        try {
            if (f47007b == null) {
                e eVar = new e(context);
                f47007b = eVar;
                eVar.a(new f(context));
                f47007b.a(new b(context));
                f47007b.a(new j(context));
                f47007b.a(new d(context));
                f47007b.a(new g(context));
                f47007b.a(new i());
                if (FieldManager.allow(com.umeng.commonsdk.utils.d.G)) {
                    f47007b.a(new h(context));
                    if (DeviceConfig.isHonorDevice()) {
                        f47007b.a(new c(context));
                    }
                }
                f47007b.f();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f47007b;
    }

    private void b(com.umeng.commonsdk.statistics.proto.c cVar) {
        byte[] bArrA;
        synchronized (f47009j) {
            if (cVar != null) {
                try {
                    synchronized (this) {
                        a(cVar);
                        bArrA = new bz().a(cVar);
                    }
                    if (bArrA != null) {
                        HelperUtils.writeFile(this.f47010d, bArrA);
                    }
                } catch (Exception e7) {
                    e7.printStackTrace();
                }
            }
        }
    }

    private boolean a(com.umeng.commonsdk.statistics.idtracking.a aVar) {
        if (this.f47015i.a(aVar.b())) {
            return this.f47014h.add(aVar);
        }
        if (!AnalyticsConstants.UM_DEBUG) {
            return false;
        }
        MLog.w("invalid domain: " + aVar.b());
        return false;
    }

    public void a(long j7) {
        this.f47013g = j7;
    }

    private void a(com.umeng.commonsdk.statistics.proto.c cVar) {
        Map<String, com.umeng.commonsdk.statistics.proto.b> map;
        if (cVar == null || (map = cVar.f47102a) == null) {
            return;
        }
        if (map.containsKey("mac") && !FieldManager.allow(com.umeng.commonsdk.utils.d.f47182h)) {
            cVar.f47102a.remove("mac");
        }
        if (cVar.f47102a.containsKey("imei") && !FieldManager.allow(com.umeng.commonsdk.utils.d.f47181g)) {
            cVar.f47102a.remove("imei");
        }
        if (cVar.f47102a.containsKey("android_id") && !FieldManager.allow(com.umeng.commonsdk.utils.d.f47183i)) {
            cVar.f47102a.remove("android_id");
        }
        if (cVar.f47102a.containsKey("serial") && !FieldManager.allow(com.umeng.commonsdk.utils.d.f47184j)) {
            cVar.f47102a.remove("serial");
        }
        if (cVar.f47102a.containsKey("idfa") && !FieldManager.allow(com.umeng.commonsdk.utils.d.f47197w)) {
            cVar.f47102a.remove("idfa");
        }
        if (!cVar.f47102a.containsKey("oaid") || FieldManager.allow(com.umeng.commonsdk.utils.d.G)) {
            return;
        }
        cVar.f47102a.remove("oaid");
    }
}
