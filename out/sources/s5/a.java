package s5;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.custom.home.base.BaseWidgetView;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f60164a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f60165b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f60166c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f60167d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f60168e = new LinkedHashMap();

    private a() {
    }

    public final BaseWidgetView a(Context context, String key) {
        Intrinsics.j(context, "context");
        Intrinsics.j(key, "key");
        Class cls = (Class) f60166c.get(key);
        if (cls == null) {
            return null;
        }
        try {
            return (BaseWidgetView) cls.getConstructor(Context.class).newInstance(context);
        } catch (Exception e7) {
            e7.printStackTrace();
            return null;
        }
    }
}
