package com.huawei.hms.framework.network.grs.g;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f43252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final GrsBaseInfo f43253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.huawei.hms.framework.network.grs.e.a f43254c;

    public b(Context context, com.huawei.hms.framework.network.grs.e.a aVar, GrsBaseInfo grsBaseInfo) {
        this.f43252a = context;
        this.f43253b = grsBaseInfo;
        this.f43254c = aVar;
    }

    public String a(boolean z6) {
        String strA;
        String str = com.huawei.hms.framework.network.grs.a.a(this.f43254c.a().a("geoipCountryCode", ""), "geoip.countrycode").get("ROOT");
        Logger.i("GeoipCountry", "geoIpCountry is: " + str);
        String strA2 = this.f43254c.a().a("geoipCountryCodetime", "0");
        long j7 = 0;
        if (!TextUtils.isEmpty(strA2) && strA2.matches("\\d+")) {
            try {
                j7 = Long.parseLong(strA2);
            } catch (NumberFormatException e7) {
                Logger.w("GeoipCountry", "convert urlParamKey from String to Long catch NumberFormatException.", e7);
            }
        }
        if (TextUtils.isEmpty(str) || com.huawei.hms.framework.network.grs.h.e.a(Long.valueOf(j7))) {
            com.huawei.hms.framework.network.grs.g.k.c cVar = new com.huawei.hms.framework.network.grs.g.k.c(this.f43253b, this.f43252a);
            cVar.a("geoip.countrycode");
            com.huawei.hms.framework.network.grs.e.c cVarC = this.f43254c.c();
            if (cVarC != null) {
                try {
                    strA = i.a(cVarC.a("services", ""), cVar.c());
                } catch (JSONException e8) {
                    Logger.w("GeoipCountry", "getGeoipCountry merge services occure jsonException. %s", StringUtils.anonymizeMessage(e8.getMessage()));
                    strA = null;
                }
                if (!TextUtils.isEmpty(strA)) {
                    cVarC.b("services", strA);
                }
            }
            if (z6) {
                d dVarA = this.f43254c.b().a(cVar, "geoip.countrycode", cVarC);
                if (dVarA != null) {
                    str = com.huawei.hms.framework.network.grs.a.a(dVarA.j(), "geoip.countrycode").get("ROOT");
                }
                Logger.i("GeoipCountry", "sync request to query geoip.countrycode is:" + str);
            } else {
                Logger.i("GeoipCountry", "async request to query geoip.countrycode");
                this.f43254c.b().a(cVar, null, "geoip.countrycode", cVarC);
            }
        }
        return str;
    }
}
