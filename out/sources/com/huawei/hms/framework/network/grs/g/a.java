package com.huawei.hms.framework.network.grs.g;

import android.content.Context;
import android.net.Uri;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected d f43240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f43241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f43242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f43243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f43244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f43245f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final GrsBaseInfo f43246g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.huawei.hms.framework.network.grs.e.c f43247h;

    /* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.g.a$a, reason: collision with other inner class name */
    private enum EnumC0152a {
        GRSPOST,
        GRSGET,
        GRSDEFAULT
    }

    public a(String str, int i7, c cVar, Context context, String str2, GrsBaseInfo grsBaseInfo, com.huawei.hms.framework.network.grs.e.c cVar2) {
        this.f43241b = str;
        this.f43242c = cVar;
        this.f43243d = i7;
        this.f43244e = context;
        this.f43245f = str2;
        this.f43246g = grsBaseInfo;
        this.f43247h = cVar2;
    }

    private EnumC0152a h() {
        if (this.f43241b.isEmpty()) {
            return EnumC0152a.GRSDEFAULT;
        }
        String strA = a(this.f43241b);
        if (strA.contains("1.0")) {
            return EnumC0152a.GRSGET;
        }
        return strA.contains("2.0") ? EnumC0152a.GRSPOST : EnumC0152a.GRSDEFAULT;
    }

    public Context a() {
        return this.f43244e;
    }

    public c b() {
        return this.f43242c;
    }

    public String c() {
        return this.f43241b;
    }

    public int d() {
        return this.f43243d;
    }

    public String e() {
        return this.f43245f;
    }

    public com.huawei.hms.framework.network.grs.e.c f() {
        return this.f43247h;
    }

    public Callable<d> g() {
        if (EnumC0152a.GRSDEFAULT.equals(h())) {
            return null;
        }
        return EnumC0152a.GRSGET.equals(h()) ? new f(this.f43241b, this.f43243d, this.f43242c, this.f43244e, this.f43245f, this.f43246g) : new g(this.f43241b, this.f43243d, this.f43242c, this.f43244e, this.f43245f, this.f43246g, this.f43247h);
    }

    private String a(String str) {
        return Uri.parse(str).getPath();
    }
}
