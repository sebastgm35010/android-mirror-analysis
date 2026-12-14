package e4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import net.easyconn.carman.common.base.BaseActivity;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f47387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ArrayList f47388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static BaseActivity f47389c;

    /* JADX INFO: renamed from: e4.a$a, reason: collision with other inner class name */
    public interface InterfaceC0206a {
        void m(HashMap map);
    }

    private a() {
    }

    public static synchronized a a(BaseActivity baseActivity) {
        try {
            if (f47387a == null) {
                f47387a = new a();
                f47388b = new ArrayList();
                f47389c = baseActivity;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f47387a;
    }

    public void b(HashMap map) {
        ArrayList arrayList = f47388b;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        Iterator it = f47388b.iterator();
        while (it.hasNext()) {
            ((InterfaceC0206a) it.next()).m(map);
        }
    }

    public void c(InterfaceC0206a interfaceC0206a) {
        ArrayList arrayList = f47388b;
        if (arrayList != null) {
            arrayList.add(interfaceC0206a);
        }
    }
}
