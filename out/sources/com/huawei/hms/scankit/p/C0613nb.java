package com.huawei.hms.scankit.p;

import android.os.Bundle;
import com.huawei.hms.feature.DynamicModuleInitializer;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.nb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0613nb extends AbstractC0617ob {
    public C0613nb() {
        super(null, DynamicModuleInitializer.getContext());
    }

    public void a(Bundle bundle) {
        if (bundle == null || !a()) {
            return;
        }
        try {
            if (bundle.containsKey("scanType") && (bundle.get("scanType") instanceof Integer)) {
                bundle.putString("scanType", AbstractC0617ob.a(bundle.getInt("scanType")));
            }
            C0609mb c0609mb = new C0609mb(this);
            for (String str : bundle.keySet()) {
                c0609mb.put(str, String.valueOf(bundle.get(str)));
            }
            C0628rb.a().a("60002", c0609mb);
        } catch (RuntimeException unused) {
            com.huawei.hms.scankit.util.a.b("HaLog60002", "RuntimeException");
        } catch (Exception unused2) {
            com.huawei.hms.scankit.util.a.b("HaLog60002", "Exception");
        }
    }
}
