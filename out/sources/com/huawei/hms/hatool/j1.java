package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import java.util.LinkedHashMap;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes5.dex */
public class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f43394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m f43395b;

    public j1(String str) {
        this.f43394a = str;
        this.f43395b = new m(str);
        i.c().a(this.f43394a, this.f43395b);
    }

    public void a(int i7) {
        y.d("hmsSdk", "onReport. TAG: " + this.f43394a + ", TYPE: " + i7);
        i1.a().a(this.f43394a, i7);
    }

    public final k b(int i7) {
        if (i7 == 0) {
            return this.f43395b.c();
        }
        if (i7 == 1) {
            return this.f43395b.b();
        }
        if (i7 == 2) {
            return this.f43395b.d();
        }
        if (i7 != 3) {
            return null;
        }
        return this.f43395b.a();
    }

    public final boolean c(int i7) {
        String str;
        if (i7 != 2) {
            k kVarB = b(i7);
            if (kVarB != null && !TextUtils.isEmpty(kVarB.h())) {
                return true;
            }
            str = "verifyURL(): URL check failed. type: " + i7;
        } else {
            if ("_default_config_tag".equals(this.f43394a)) {
                return true;
            }
            str = "verifyURL(): type: preins. Only default config can report Pre-install data.";
        }
        y.e("hmsSdk", str);
        return false;
    }

    public void a(int i7, String str, LinkedHashMap<String, String> linkedHashMap) {
        y.d("hmsSdk", "onEvent. TAG: " + this.f43394a + ", TYPE: " + i7 + ", eventId : " + str);
        if (s0.a(str) || !c(i7)) {
            y.e("hmsSdk", "onEvent() parameters check fail. Nothing will be recorded.TAG: " + this.f43394a + ", TYPE: " + i7);
            return;
        }
        if (!s0.a(linkedHashMap)) {
            y.e("hmsSdk", "onEvent() parameter mapValue will be cleared.TAG: " + this.f43394a + ", TYPE: " + i7);
            linkedHashMap = null;
        }
        i1.a().a(this.f43394a, i7, str, linkedHashMap);
    }

    public void b(k kVar) {
        y.c("hmsSdk", "HiAnalyticsInstanceImpl.setOperConf() is executed.TAG: " + this.f43394a);
        if (kVar != null) {
            this.f43395b.b(kVar);
        } else {
            this.f43395b.b(null);
            y.e("hmsSdk", "HiAnalyticsInstanceImpl.setOperConf(): config for oper is null!");
        }
    }

    public void a(Context context, String str, String str2) {
        y.d("hmsSdk", "onEvent(context). TAG: " + this.f43394a + ", eventId : " + str);
        if (context == null) {
            y.e("hmsSdk", "context is null in onevent ");
            return;
        }
        if (s0.a(str) || !c(0)) {
            y.e("hmsSdk", "onEvent() parameters check fail. Nothing will be recorded.TAG: " + this.f43394a);
            return;
        }
        if (!s0.a(EasyDriveProp.VALUE, str2, 65536)) {
            y.e("hmsSdk", "onEvent() parameter VALUE is overlong, content will be cleared.TAG: " + this.f43394a);
            str2 = "";
        }
        i1.a().a(this.f43394a, context, str, str2);
    }

    public void a(k kVar) {
        y.c("hmsSdk", "HiAnalyticsInstanceImpl.setMaintConf() is executed.TAG : " + this.f43394a);
        if (kVar != null) {
            this.f43395b.a(kVar);
        } else {
            y.e("hmsSdk", "HiAnalyticsInstanceImpl.setMaintConf(): config for maint is null!");
            this.f43395b.a((k) null);
        }
    }
}
