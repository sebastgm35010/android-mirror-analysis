package okio;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f59241a = Logger.getLogger("okio.Okio");

    public static final b0 b(File appendingSink) {
        Intrinsics.j(appendingSink, "$this$appendingSink");
        return q.h(new FileOutputStream(appendingSink, true));
    }

    public static final boolean c(AssertionError isAndroidGetsocknameError) {
        String message;
        Intrinsics.j(isAndroidGetsocknameError, "$this$isAndroidGetsocknameError");
        return (isAndroidGetsocknameError.getCause() == null || (message = isAndroidGetsocknameError.getMessage()) == null || !StringsKt__StringsKt.N(message, "getsockname failed", false, 2, null)) ? false : true;
    }

    public static final b0 d(File sink, boolean z6) {
        Intrinsics.j(sink, "$this$sink");
        return q.h(new FileOutputStream(sink, z6));
    }

    public static final b0 e(OutputStream sink) {
        Intrinsics.j(sink, "$this$sink");
        return new u(sink, new e0());
    }

    public static final b0 f(Socket sink) throws IOException {
        Intrinsics.j(sink, "$this$sink");
        c0 c0Var = new c0(sink);
        OutputStream outputStream = sink.getOutputStream();
        Intrinsics.i(outputStream, "getOutputStream()");
        return c0Var.sink(new u(outputStream, c0Var));
    }

    public static /* synthetic */ b0 g(File file, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = false;
        }
        return q.g(file, z6);
    }

    public static final d0 h(File source) {
        Intrinsics.j(source, "$this$source");
        return q.l(new FileInputStream(source));
    }

    public static final d0 i(InputStream source) {
        Intrinsics.j(source, "$this$source");
        return new p(source, new e0());
    }

    public static final d0 j(Socket source) throws IOException {
        Intrinsics.j(source, "$this$source");
        c0 c0Var = new c0(source);
        InputStream inputStream = source.getInputStream();
        Intrinsics.i(inputStream, "getInputStream()");
        return c0Var.source(new p(inputStream, c0Var));
    }
}
