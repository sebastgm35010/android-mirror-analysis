package net.easyconn.carman.sdk_communication;

import java.io.IOException;
import java.net.ServerSocket;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class v extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ServerSocket f57096a;

    public v(ServerSocket serverSocket, m5.f fVar) {
        this.f57096a = serverSocket;
    }

    @Override // net.easyconn.carman.sdk_communication.a
    public b a() {
        try {
            return new w(this.f57096a.accept(), null);
        } catch (IOException e7) {
            L.e("NetServerSocket", e7);
            return null;
        }
    }

    @Override // net.easyconn.carman.sdk_communication.a
    public void b() {
        try {
            this.f57096a.close();
        } catch (IOException e7) {
            L.e("NetServerSocket", e7);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.a
    public boolean c() {
        return this.f57096a.isClosed();
    }

    public String toString() {
        return "{mServerSocket=" + this.f57096a + "}";
    }
}
