package net.easyconn.carman.common;

import android.app.Activity;
import java.util.ArrayList;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class i {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f55031o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static i f55032p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f55033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f55034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f55035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f55036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f55037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f55038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f55039g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f55040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f55041i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f55042j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f55043k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f55044l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f55045m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ArrayList f55046n = new ArrayList();

    public interface a {
    }

    private i() {
    }

    public static synchronized i a() {
        try {
            if (f55032p == null) {
                f55032p = new i();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f55032p;
    }

    public void b(Activity activity, boolean z6) {
        this.f55033a = activity;
        this.f55045m = z6;
        int i7 = SpUtil.getInt(activity, "version_wrc_connect", 0);
        int i8 = SpUtil.getInt(activity, "version_wrc_buy", 0);
        int i9 = SpUtil.getInt(activity, "version_offline_map", 0);
        int i10 = SpUtil.getInt(activity, "version_setting_wechat", 0);
        int i11 = SpUtil.getInt(activity, "version_integral_shopping", 0);
        int i12 = SpUtil.getInt(activity, "version_road_rescue", 0);
        SpUtil.getInt(activity, "version_direction_function", 0);
        int i13 = SpUtil.getInt(activity, "version_lib_headsetctrol", 0);
        int i14 = SpUtil.getInt(activity, "version_navi_settings", 0);
        int i15 = SpUtil.getInt(activity, "version_find_car", 0);
        int i16 = SpUtil.getInt(activity, "version_shop", 0);
        this.f55035c = 2 > i7;
        this.f55036d = i8 < 0;
        this.f55037e = i9 < 0;
        this.f55038f = 1 > i16;
        this.f55039g = i10 < 0;
        this.f55040h = i13 < 0;
        this.f55041i = i11 < 0;
        this.f55042j = f55031o > i12;
        this.f55044l = 1 > i14;
        this.f55043k = i15 < 0;
        if (this.f55045m) {
            return;
        }
        this.f55035c = false;
        this.f55036d = false;
    }

    public boolean c() {
        return this.f55043k || this.f55044l || this.f55040h || this.f55035c || this.f55036d || this.f55037e || this.f55039g || this.f55041i || this.f55042j || this.f55038f;
    }

    public boolean d(a aVar) {
        this.f55034b = aVar;
        return c();
    }
}
