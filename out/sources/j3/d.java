package j3;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f48427a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f48428b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f48429c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ArrayList f48430d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static k3.c f48431e;

    private d() {
    }

    public final ArrayList a() {
        return f48430d;
    }

    public final void b(k3.c cVar) {
        if (cVar != null) {
            f48430d.add(cVar);
        } else {
            k3.c cVar2 = f48431e;
            if (cVar2 != null) {
                ArrayList arrayList = f48430d;
                Intrinsics.g(cVar2);
                arrayList.remove(cVar2);
            }
        }
        f48431e = cVar;
    }
}
