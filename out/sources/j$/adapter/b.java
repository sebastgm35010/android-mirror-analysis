package j$.adapter;

import android.os.StrictMode;
import j$.desugar.sun.nio.fs.d;
import j$.nio.file.spi.c;
import java.net.URI;
import java.nio.file.FileSystems;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c f47998a;

    static {
        c cVarA;
        if (a.f47996a) {
            cVarA = j$.nio.file.spi.a.B(FileSystems.getDefault().provider());
        } else {
            if (a.f47997b) {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(StrictMode.getThreadPolicy()).permitDiskReads().build());
            }
            cVarA = d.a();
        }
        f47998a = cVarA;
        cVarA.j(URI.create("file:///"));
    }

    public static c a() {
        return f47998a;
    }
}
