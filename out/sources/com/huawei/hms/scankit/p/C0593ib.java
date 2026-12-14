package com.huawei.hms.scankit.p;

import android.os.Bundle;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.hmsscankit.DetailRect;
import com.huawei.hms.ml.scan.HmsScan;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Timer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.ib, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0593ib extends AbstractC0617ob {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile String f44423h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile String f44424i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f44425j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile long f44426k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f44427l;

    /* JADX INFO: renamed from: com.huawei.hms.scankit.p.ib$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f44428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f44429b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f44430c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f44431d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f44432e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f44433f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f44434g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f44435h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f44436i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f44437j;

        /* synthetic */ a(long j7, String str, String str2, boolean z6, int i7, int i8, C0585gb c0585gb) {
            this(j7, str, str2, z6, i7, i8);
        }

        private a(long j7, String str, String str2, boolean z6, int i7, int i8) {
            this.f44431d = j7;
            this.f44429b = str;
            this.f44430c = str2;
            this.f44435h = z6;
            this.f44436i = i7;
            this.f44428a = i8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a b(String str) {
            this.f44434g = str;
            return this;
        }

        public a a(int i7) {
            this.f44428a = i7;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a a(long j7) {
            this.f44432e = j7;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a a(boolean z6) {
            this.f44437j = z6;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a a(String str) {
            this.f44433f = str;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.huawei.hms.scankit.p.ib$b */
    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f44438a = b.class.getSimpleName();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Timer f44439b = new Timer();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile boolean f44440c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List<a> f44441d = new ArrayList(10);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List<a> f44442e = new ArrayList(10);

        /* JADX INFO: renamed from: com.huawei.hms.scankit.p.ib$b$a */
        private class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private StringBuilder f44444a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private AtomicInteger[] f44445b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private String[] f44446c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private long[] f44447d;

            private a() {
                this.f44444a = new StringBuilder(100);
                this.f44445b = new AtomicInteger[]{new AtomicInteger(), new AtomicInteger(), new AtomicInteger(), new AtomicInteger(), new AtomicInteger(), new AtomicInteger(), new AtomicInteger()};
                this.f44446c = new String[]{"lt10K:", "lt100K:", "lt1M:", "lt3M:", "lt10M:", "lt40M:", "gt40M:"};
                this.f44447d = new long[]{10240, 102400, PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED, 3145728, 10485760, 41943040, Long.MAX_VALUE};
            }

            /* JADX INFO: Access modifiers changed from: private */
            public String a() {
                StringBuilder sb = this.f44444a;
                sb.delete(0, sb.length());
                this.f44444a.append("{");
                for (int i7 = 0; i7 < this.f44445b.length; i7++) {
                    this.f44444a.append(this.f44446c[i7]);
                    this.f44444a.append(this.f44445b[i7]);
                    this.f44444a.append(",");
                }
                StringBuilder sb2 = this.f44444a;
                sb2.replace(sb2.length() - 1, this.f44444a.length(), "}");
                return this.f44444a.toString();
            }

            /* synthetic */ a(b bVar, C0585gb c0585gb) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a(int i7) {
                int i8 = 0;
                while (true) {
                    AtomicInteger[] atomicIntegerArr = this.f44445b;
                    if (i8 >= atomicIntegerArr.length) {
                        return;
                    }
                    if (i7 <= this.f44447d[i8]) {
                        atomicIntegerArr[i8].addAndGet(1);
                        return;
                    }
                    i8++;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: com.huawei.hms.scankit.p.ib$b$b, reason: collision with other inner class name */
        class C0154b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private StringBuilder f44449a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private SparseArray<AtomicInteger> f44450b;

            private C0154b() {
                this.f44449a = new StringBuilder(60);
                this.f44450b = new C0601kb(this);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a(int i7) {
                if (this.f44450b.get(i7) == null) {
                    this.f44450b.put(i7, new C0605lb(this));
                } else {
                    this.f44450b.get(i7).addAndGet(1);
                }
            }

            /* synthetic */ C0154b(b bVar, C0585gb c0585gb) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public String a() {
                StringBuilder sb = this.f44449a;
                sb.delete(0, sb.length());
                this.f44449a.append("{");
                for (int i7 = 0; i7 < this.f44450b.size(); i7++) {
                    this.f44449a.append(this.f44450b.keyAt(i7));
                    this.f44449a.append(":");
                    this.f44449a.append(this.f44450b.valueAt(i7));
                    this.f44449a.append(",");
                }
                StringBuilder sb2 = this.f44449a;
                sb2.replace(sb2.length() - 1, this.f44449a.length(), "}");
                return this.f44449a.toString();
            }
        }

        public b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            if (this.f44441d.size() > 0) {
                synchronized (this) {
                    List<a> list = this.f44441d;
                    List<a> list2 = this.f44442e;
                    this.f44441d = list2;
                    this.f44442e = list;
                    list2.clear();
                }
                a(this.f44442e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(a aVar) {
            if (this.f44441d.size() > 100) {
                return;
            }
            synchronized (this) {
                try {
                    this.f44441d.add(aVar);
                    if (this.f44440c) {
                        this.f44440c = false;
                        this.f44439b.schedule(new C0597jb(this), 1000L);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void a(List<a> list) {
            HashSet<String> hashSet = new HashSet();
            Iterator<a> it = list.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().f44430c);
            }
            for (String str : hashSet) {
                Boolean bool = null;
                C0154b c0154b = new C0154b(this, 0 == true ? 1 : 0);
                a aVar = new a(this, 0 == true ? 1 : 0);
                String str2 = "";
                long j7 = Long.MIN_VALUE;
                long j8 = 0;
                long j9 = 0;
                long j10 = 0;
                long j11 = 0;
                long j12 = Long.MAX_VALUE;
                String str3 = "";
                String str4 = str3;
                for (a aVar2 : list) {
                    str2 = aVar2.f44429b;
                    str3 = aVar2.f44433f;
                    str4 = aVar2.f44434g;
                    Boolean boolValueOf = Boolean.valueOf(aVar2.f44435h);
                    j9 += aVar2.f44432e - aVar2.f44431d;
                    c0154b.a(aVar2.f44428a);
                    aVar.a(aVar2.f44436i);
                    j8++;
                    if (aVar2.f44437j) {
                        j11++;
                    }
                    if (aVar2.f44428a != 0) {
                        j10++;
                    }
                    if (aVar2.f44432e - aVar2.f44431d < j12) {
                        j12 = aVar2.f44432e - aVar2.f44431d;
                    }
                    if (aVar2.f44432e - aVar2.f44431d > j7) {
                        j7 = aVar2.f44432e - aVar2.f44431d;
                    }
                    bool = boolValueOf;
                }
                LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
                linkedHashMap.putAll(C0593ib.this.f44524f);
                linkedHashMap.put("result", c0154b.a());
                linkedHashMap.put("imgSizeHistogram", aVar.a());
                linkedHashMap.put(WiseOpenHianalyticsData.UNION_CALLTIME, str2);
                linkedHashMap.put("transId", str);
                if (j8 != 0) {
                    j9 /= j8;
                }
                linkedHashMap.put(WiseOpenHianalyticsData.UNION_COSTTIME, String.valueOf(j9));
                linkedHashMap.put("allCnt", String.valueOf(j8));
                linkedHashMap.put("failCnt", String.valueOf(j10));
                linkedHashMap.put("codeCnt", String.valueOf(j11));
                linkedHashMap.put("scanType", str3);
                linkedHashMap.put("sceneType", str4);
                linkedHashMap.put("min", String.valueOf(j12));
                linkedHashMap.put("max", String.valueOf(j7));
                linkedHashMap.put("algPhotoMode", String.valueOf(bool));
                C0628rb.a().a("60001", linkedHashMap);
            }
        }

        public void a() {
            Timer timer = this.f44439b;
            if (timer != null) {
                timer.cancel();
            }
        }
    }

    public C0593ib(Bundle bundle, String str) {
        super(bundle, DynamicModuleInitializer.getContext().getApplicationContext());
        this.f44425j = false;
        this.f44427l = new b();
        this.f44524f.put(WiseOpenHianalyticsData.UNION_API_NAME, str);
        if (DetailRect.PHOTO_MODE.equals(str)) {
            this.f44425j = true;
        }
    }

    public void a(String str) {
        this.f44524f.put("algapi", str);
    }

    public a a(boolean z6, int i7) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (this.f44425j) {
                return new a(jCurrentTimeMillis, new C0585gb(this, "yyyyMMddHHmmss.SSS").format(Long.valueOf(jCurrentTimeMillis)), UUID.randomUUID().toString(), z6, i7, 0, null);
            }
            if (jCurrentTimeMillis - this.f44426k > 1500) {
                String str = new C0589hb(this, "yyyyMMddHHmmss.SSS").format(Long.valueOf(jCurrentTimeMillis));
                String string = UUID.randomUUID().toString();
                if (jCurrentTimeMillis - this.f44426k > 1500) {
                    this.f44423h = str;
                    this.f44424i = string;
                    this.f44426k = jCurrentTimeMillis;
                }
            }
            return new a(jCurrentTimeMillis, this.f44423h, this.f44424i, z6, i7, 0, null);
        } catch (Exception unused) {
            com.huawei.hms.scankit.util.a.b("HaLog6001", "exception happens");
            return new a(jCurrentTimeMillis, this.f44423h, this.f44424i, z6, i7, 0, null);
        }
    }

    public void a(HmsScan[] hmsScanArr, a aVar) {
        try {
            String str = AbstractC0617ob.f44519a;
            String strB = AbstractC0617ob.f44520b;
            if (a()) {
                boolean z6 = false;
                int i7 = 0;
                z6 = false;
                if (hmsScanArr != null && hmsScanArr.length > 0) {
                    int length = hmsScanArr.length;
                    while (i7 < length) {
                        HmsScan hmsScan = hmsScanArr[i7];
                        String strA = AbstractC0617ob.a(hmsScan.scanType);
                        i7++;
                        strB = AbstractC0617ob.b(hmsScan.scanTypeForm);
                        str = strA;
                    }
                    z6 = true;
                }
                this.f44427l.a(aVar.a(System.currentTimeMillis()).a(z6).a(str).b(strB));
                this.f44426k = aVar.f44432e;
            }
        } catch (NullPointerException unused) {
            com.huawei.hms.scankit.util.a.b("HaLog60001", "nullPoint");
        } catch (Exception unused2) {
            com.huawei.hms.scankit.util.a.b("HaLog60001", "logEnd Exception");
        }
    }
}
