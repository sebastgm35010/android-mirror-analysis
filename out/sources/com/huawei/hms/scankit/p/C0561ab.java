package com.huawei.hms.scankit.p;

import android.content.Context;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.Locale;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.ab, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C0561ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f44314a = "ab";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f44315b = GrsBaseInfo.CountryCodeSource.UNKNOWN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f44316c;

    public C0561ab(Context context, boolean z6) {
        this.f44316c = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        a(context, z6);
        this.f44316c = this.f44316c.toUpperCase(Locale.ENGLISH);
    }

    private boolean b() {
        return !GrsBaseInfo.CountryCodeSource.UNKNOWN.equals(this.f44316c);
    }

    public String a() {
        return this.f44316c;
    }

    private void a(Context context, boolean z6) {
        if (context != null) {
            try {
                this.f44316c = GrsApp.getInstance().getIssueCountryCode(context);
                if (b()) {
                    Logger.i(f44314a, "getCountryCode unknown");
                }
            } catch (NullPointerException unused) {
                Logger.w(f44314a, "get CountryCode error");
            } catch (Exception unused2) {
                Logger.w(f44314a, "get CountryCode error");
            }
        }
    }
}
