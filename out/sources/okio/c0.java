package okio;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
final class c0 extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Socket f59205a;

    public c0(Socket socket) {
        Intrinsics.j(socket, "socket");
        this.f59205a = socket;
    }

    @Override // okio.d
    protected IOException newTimeoutException(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // okio.d
    protected void timedOut() {
        try {
            this.f59205a.close();
        } catch (AssertionError e7) {
            if (!q.e(e7)) {
                throw e7;
            }
            r.f59241a.log(Level.WARNING, "Failed to close timed out socket " + this.f59205a, (Throwable) e7);
        } catch (Exception e8) {
            r.f59241a.log(Level.WARNING, "Failed to close timed out socket " + this.f59205a, (Throwable) e8);
        }
    }
}
