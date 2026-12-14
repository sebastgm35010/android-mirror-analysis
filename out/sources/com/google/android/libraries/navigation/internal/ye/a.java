package com.google.android.libraries.navigation.internal.ye;

import com.google.android.libraries.navigation.internal.ye.z;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public class a<API extends z<API>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.yg.j f40243a;

    protected a(com.google.android.libraries.navigation.internal.yg.j jVar) {
        this.f40243a = jVar;
    }

    public static void b(String str, com.google.android.libraries.navigation.internal.yg.f fVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ").format(new Date(TimeUnit.NANOSECONDS.toMillis(fVar.e()))));
        sb.append(": logging error [");
        com.google.android.libraries.navigation.internal.yg.i.DEFAULT.a(fVar.f(), sb);
        sb.append("]: ");
        sb.append(str);
        PrintStream printStream = System.err;
        printStream.println(sb);
        printStream.flush();
    }

    protected final String a() {
        return this.f40243a.a();
    }

    protected final boolean c(Level level) {
        return this.f40243a.d(level);
    }
}
