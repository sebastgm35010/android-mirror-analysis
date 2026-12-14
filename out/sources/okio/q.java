package okio;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

/* JADX INFO: loaded from: classes8.dex */
public abstract class q {
    public static final b0 a(File file) {
        return r.b(file);
    }

    public static final b0 b() {
        return s.a();
    }

    public static final g c(b0 b0Var) {
        return s.b(b0Var);
    }

    public static final h d(d0 d0Var) {
        return s.c(d0Var);
    }

    public static final boolean e(AssertionError assertionError) {
        return r.c(assertionError);
    }

    public static final b0 f(File file) {
        return r.g(file, false, 1, null);
    }

    public static final b0 g(File file, boolean z6) {
        return r.d(file, z6);
    }

    public static final b0 h(OutputStream outputStream) {
        return r.e(outputStream);
    }

    public static final b0 i(Socket socket) {
        return r.f(socket);
    }

    public static final d0 k(File file) {
        return r.h(file);
    }

    public static final d0 l(InputStream inputStream) {
        return r.i(inputStream);
    }

    public static final d0 m(Socket socket) {
        return r.j(socket);
    }
}
