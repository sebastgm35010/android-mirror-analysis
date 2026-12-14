package net.easyconn.custom.home;

import android.util.Log;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f58460a = new b();

    private b() {
    }

    private final void e(int i7, String str, String str2) {
        Log.println(i7, str, str2);
    }

    public final void a(String tag, String msg) {
        Intrinsics.j(tag, "tag");
        Intrinsics.j(msg, "msg");
        e(3, tag, msg);
    }

    public final void b(String tag, String msg) {
        Intrinsics.j(tag, "tag");
        Intrinsics.j(msg, "msg");
        e(6, tag, msg);
    }

    public final void c(String tag, Throwable throwable) {
        Intrinsics.j(tag, "tag");
        Intrinsics.j(throwable, "throwable");
        throwable.printStackTrace();
    }

    public final void d(String tag, String msg) {
        Intrinsics.j(tag, "tag");
        Intrinsics.j(msg, "msg");
        e(4, tag, msg);
    }

    public final void f(String tag, String msg) {
        Intrinsics.j(tag, "tag");
        Intrinsics.j(msg, "msg");
        e(5, tag, msg);
    }
}
