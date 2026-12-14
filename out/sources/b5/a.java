package b5;

import android.content.Context;
import android.content.res.Resources;
import net.easyconn.carman.common.R;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static a f1746h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f1749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f1750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f1752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f1753g;

    private a(Context context) {
        c(context);
    }

    public static a a(Context context) {
        if (context == null) {
            throw new NullPointerException("StringBena context is null");
        }
        if (f1746h == null) {
            synchronized (a.class) {
                try {
                    if (f1746h == null) {
                        f1746h = new a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f1746h;
    }

    private Resources b(Context context) {
        return context.getResources();
    }

    private void c(Context context) {
        Resources resourcesB = b(context);
        this.f1747a = resourcesB.getString(R.string.system_feed_back_text);
        this.f1748b = resourcesB.getString(R.string.car_conn);
        this.f1749c = resourcesB.getString(R.string.suggestion_feedback);
        this.f1750d = resourcesB.getString(R.string.easyconn_syms_set);
        this.f1751e = resourcesB.getString(R.string.auto_dialog_ok);
        this.f1752f = resourcesB.getString(R.string.auto_dialog_cancel);
        this.f1753g = "获取";
    }
}
