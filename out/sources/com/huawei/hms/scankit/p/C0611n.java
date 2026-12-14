package com.huawei.hms.scankit.p;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.mapbox.api.geocoding.v6.models.V6Worldview;
import java.util.Locale;
import net.easyconn.carman.mirror.PalaceGridItemLocal;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C0611n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f44500a = "n";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f44501b = GrsBaseInfo.CountryCodeSource.UNKNOWN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f44502c;

    public C0611n(Context context, boolean z6) {
        this.f44502c = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        b(context, z6);
        this.f44502c = this.f44502c.toUpperCase(Locale.ENGLISH);
    }

    private void b(Context context, boolean z6) {
        if (context == null) {
            throw new NullPointerException("context must be not null.Please provide app's Context");
        }
        try {
            d();
            if (e()) {
                Log.d(f44500a, "getCountryCode get country code from {%s}VENDOR_COUNTRY");
                return;
            }
            a(context, z6);
            if (e()) {
                Log.d(f44500a, "getCountryCode get country code from {%s}SIM_COUNTRY");
                return;
            }
            c();
            if (e()) {
                Log.d(f44500a, "getCountryCode get country code from {%s}LOCALE_INFO");
            }
        } catch (Exception unused) {
            Log.w(f44500a, "get CountryCode error");
        }
    }

    private void c() {
        this.f44502c = a("get", "ro.product.locale.region", "android.os.SystemProperties", GrsBaseInfo.CountryCodeSource.UNKNOWN);
        this.f44501b = GrsBaseInfo.CountryCodeSource.LOCALE_INFO;
        String str = f44500a;
        Log.d(str, "getLocaleCountryCode=" + this.f44502c);
        if (V6Worldview.CHINA.equalsIgnoreCase(this.f44502c)) {
            return;
        }
        Log.e(str, "getLocaleCountryCode from system language is not reliable.");
        this.f44502c = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        this.f44501b = GrsBaseInfo.CountryCodeSource.UNKNOWN;
    }

    private void d() {
        this.f44501b = GrsBaseInfo.CountryCodeSource.VENDOR_COUNTRY;
        this.f44502c = a("get", "ro.hw.country", "android.os.SystemProperties", GrsBaseInfo.CountryCodeSource.UNKNOWN);
        String str = f44500a;
        Log.e(str, "getVendorCountry=" + this.f44502c);
        if (!"eu".equalsIgnoreCase(this.f44502c) && !"la".equalsIgnoreCase(this.f44502c)) {
            b();
            return;
        }
        Log.e(str, "getVendorCountry equals eu or la ,not reliable");
        this.f44502c = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        this.f44501b = GrsBaseInfo.CountryCodeSource.UNKNOWN;
    }

    private boolean e() {
        return !GrsBaseInfo.CountryCodeSource.UNKNOWN.equals(this.f44502c);
    }

    public String a() {
        return this.f44502c;
    }

    private void a(Context context, boolean z6) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getApplicationContext().getSystemService(PalaceGridItemLocal.KEY_PHONE);
        if (telephonyManager != null) {
            if (!z6 || telephonyManager.getPhoneType() == 2) {
                this.f44502c = telephonyManager.getSimCountryIso();
                this.f44501b = GrsBaseInfo.CountryCodeSource.SIM_COUNTRY;
                Log.e(f44500a, "getSimCountryCode by not enableNetwork, countryCode=" + this.f44502c);
            } else {
                this.f44502c = telephonyManager.getNetworkCountryIso();
                this.f44501b = GrsBaseInfo.CountryCodeSource.NETWORK_COUNTRY;
                Log.e(f44500a, "getSimCountryCode by enableNetwork, countryCode=" + this.f44502c);
            }
        }
        b();
    }

    private static String a(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            try {
                Class<?> cls = Class.forName(str3);
                return (String) cls.getMethod(str, String.class, String.class).invoke(cls, str2, str4);
            } catch (RuntimeException e7) {
                throw e7;
            } catch (Exception e8) {
                Log.e(f44500a, "getProperty catch exception: ", e8);
                return str4;
            }
        }
        Log.w(f44500a, "reflect class for method has exception.");
        return str4;
    }

    private void b() {
        String str = this.f44502c;
        if (str == null || str.length() != 2) {
            this.f44502c = GrsBaseInfo.CountryCodeSource.UNKNOWN;
            this.f44501b = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        }
    }
}
