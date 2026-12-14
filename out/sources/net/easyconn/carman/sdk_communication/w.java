package net.easyconn.carman.sdk_communication;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class w extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Socket f57105b;

    public w(Socket socket, m5.f fVar) {
        this.f57105b = socket;
    }

    @Override // net.easyconn.carman.sdk_communication.b
    public void b() {
        try {
            this.f57105b.close();
        } catch (IOException e7) {
            e7.printStackTrace();
        }
    }

    @Override // net.easyconn.carman.sdk_communication.b
    public String c() {
        return this.f57105b.getInetAddress().getHostAddress();
    }

    @Override // net.easyconn.carman.sdk_communication.b
    public InetAddress d() {
        return this.f57105b.getInetAddress();
    }

    @Override // net.easyconn.carman.sdk_communication.b
    public InputStream e() {
        return this.f57105b.getInputStream();
    }

    @Override // net.easyconn.carman.sdk_communication.b
    public InetAddress f() {
        return this.f57105b.getLocalAddress();
    }

    @Override // net.easyconn.carman.sdk_communication.b
    public OutputStream g() {
        return this.f57105b.getOutputStream();
    }

    @Override // net.easyconn.carman.sdk_communication.b
    public int h() {
        try {
            return this.f57105b.getSoTimeout();
        } catch (IOException e7) {
            L.e("NetSocket", e7);
            return 0;
        }
    }

    @Override // net.easyconn.carman.sdk_communication.b
    public m5.f i() {
        return null;
    }

    @Override // net.easyconn.carman.sdk_communication.b
    public Object j() {
        return this.f57105b;
    }

    @Override // net.easyconn.carman.sdk_communication.b
    public boolean k() {
        return this.f57105b.isClosed();
    }

    @Override // net.easyconn.carman.sdk_communication.b
    public boolean l(b bVar) {
        Socket socket = this.f57105b;
        if (socket == null || socket.isClosed()) {
            return true;
        }
        if (!(bVar.j() instanceof Socket)) {
            return false;
        }
        Socket socket2 = (Socket) bVar.j();
        if (!(socket2.getRemoteSocketAddress() instanceof InetSocketAddress) || !(this.f57105b.getRemoteSocketAddress() instanceof InetSocketAddress)) {
            return false;
        }
        InetSocketAddress inetSocketAddress = (InetSocketAddress) socket2.getRemoteSocketAddress();
        return inetSocketAddress.getHostString() != null && inetSocketAddress.getHostString().equalsIgnoreCase(((InetSocketAddress) this.f57105b.getRemoteSocketAddress()).getHostString());
    }

    @Override // net.easyconn.carman.sdk_communication.b
    public void q(boolean z6) throws SocketException {
        this.f57105b.setKeepAlive(z6);
    }

    @Override // net.easyconn.carman.sdk_communication.b
    public void r(int i7) throws SocketException {
        this.f57105b.setSoTimeout(i7);
    }

    @Override // net.easyconn.carman.sdk_communication.b
    public void s(boolean z6) throws SocketException {
        this.f57105b.setTcpNoDelay(z6);
    }

    public String toString() {
        return "NetSocket{mRealSocket=" + this.f57105b + '}';
    }
}
