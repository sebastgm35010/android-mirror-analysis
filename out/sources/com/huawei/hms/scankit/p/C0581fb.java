package com.huawei.hms.scankit.p;

import android.os.Bundle;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.ml.scan.HmsScan;
import java.util.UUID;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.fb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0581fb extends AbstractC0617ob {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f44366h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected String f44367i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected String f44368j;

    public C0581fb(Bundle bundle, String str) {
        super(bundle, DynamicModuleInitializer.getContext().getApplicationContext());
        this.f44366h = -1001;
        this.f44367i = AbstractC0617ob.f44519a;
        this.f44368j = AbstractC0617ob.f44520b;
        this.f44524f.put(WiseOpenHianalyticsData.UNION_CALLTIME, new C0573db(this, "yyyyMMddHHmmss.SSS").format(Long.valueOf(System.currentTimeMillis())));
        this.f44524f.put("transId", UUID.randomUUID().toString());
        this.f44524f.put(WiseOpenHianalyticsData.UNION_API_NAME, str);
    }

    private void g() {
        this.f44366h = -1001;
        this.f44367i = AbstractC0617ob.f44519a;
        this.f44368j = AbstractC0617ob.f44520b;
    }

    public void a(HmsScan[] hmsScanArr) {
        if (hmsScanArr != null) {
            this.f44366h = hmsScanArr.length;
            for (HmsScan hmsScan : hmsScanArr) {
                this.f44367i = AbstractC0617ob.a(hmsScan.scanType);
                this.f44368j = AbstractC0617ob.b(hmsScan.scanTypeForm);
            }
        }
    }

    public void b() {
        this.f44525g = System.currentTimeMillis();
    }

    public void c() {
        try {
            if (a()) {
                C0577eb c0577eb = new C0577eb(this);
                c0577eb.put("result", String.valueOf(this.f44366h));
                c0577eb.put(WiseOpenHianalyticsData.UNION_COSTTIME, String.valueOf(System.currentTimeMillis() - this.f44525g));
                c0577eb.put("scanType", this.f44367i);
                c0577eb.put("sceneType", this.f44368j);
                C0628rb.a().a(WiseOpenHianalyticsData.UNION_EVENT_ID, c0577eb);
                g();
            }
        } catch (NullPointerException unused) {
            com.huawei.hms.scankit.util.a.b("HaLog60000", "nullPoint");
        } catch (Exception unused2) {
            com.huawei.hms.scankit.util.a.b("HaLog60000", "logEnd Exception");
        }
    }

    public void c(int i7) {
        this.f44366h = i7;
    }
}
