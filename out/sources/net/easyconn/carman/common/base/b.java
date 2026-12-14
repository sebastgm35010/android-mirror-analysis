package net.easyconn.carman.common.base;

import android.app.Activity;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f54196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static List f54197b = new LinkedList();

    private b() {
    }

    public static b b() {
        if (f54196a == null) {
            synchronized (b.class) {
                try {
                    if (f54196a == null) {
                        f54196a = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f54196a;
    }

    public synchronized void a(Activity activity) {
        f54197b.add(activity);
    }
}
