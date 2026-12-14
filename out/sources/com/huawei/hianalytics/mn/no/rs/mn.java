package com.huawei.hianalytics.mn.no.rs;

import android.content.Context;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes5.dex */
public final class mn extends SSLSocketFactory {
    private static final String[] mn = {"3DES", "DES", "MD5", "RC4", "aNULL", "eNULL", "TEA", "SHA0", "MD2", "MD4", "RIPEMD", "DESX", "DES40", "RC2", "ANON", "NULL", "TLS_EMPTY_RENEGOTIATION_INFO_SCSV", "TLS_RSA"};
    private static SocketFactory op;

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private final SSLContext f43005no;

    private mn(Context context) throws NoSuchAlgorithmException, KeyManagementException {
        SSLContext sSLContext = SSLContext.getInstance("TLSv1.2");
        this.f43005no = sSLContext;
        sSLContext.init(null, new X509TrustManager[]{new pq(context)}, null);
    }

    public static SocketFactory mn(Context context) {
        return no(context);
    }

    private static synchronized SocketFactory no(Context context) {
        String str;
        String str2;
        try {
            try {
                if (op == null) {
                    op = new mn(context);
                }
                return op;
            } catch (Throwable th) {
                throw th;
            }
        } catch (IOException unused) {
            str = "Factory";
            str2 = "getLocalInstanceLock(): Failed to new SSLSocketFactory instance,IO!";
            com.huawei.hianalytics.mn.no.qr.mn.op(str, str2);
            return null;
        } catch (KeyManagementException unused2) {
            str = "Factory";
            str2 = "getLocalInstanceLock(): Failed to new SSLSocketFactory instance,Key Manage!";
            com.huawei.hianalytics.mn.no.qr.mn.op(str, str2);
            return null;
        } catch (KeyStoreException unused3) {
            str = "Factory";
            str2 = "getLocalInstanceLock(): Failed to new SSLSocketFactory instance,Key Store!";
            com.huawei.hianalytics.mn.no.qr.mn.op(str, str2);
            return null;
        } catch (NoSuchAlgorithmException unused4) {
            str = "Factory";
            str2 = "getLocalInstanceLock(): Failed to new SSLSocketFactory instance,Algorithm Exception!";
            com.huawei.hianalytics.mn.no.qr.mn.op(str, str2);
            return null;
        } catch (GeneralSecurityException unused5) {
            str = "Factory";
            str2 = "getLocalInstanceLock(): GeneralSecurityException: Failed to new SSLSocketFactory instance";
            com.huawei.hianalytics.mn.no.qr.mn.op(str, str2);
            return null;
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i7) throws IOException {
        Socket socketCreateSocket = this.f43005no.getSocketFactory().createSocket(str, i7);
        mn(socketCreateSocket);
        return socketCreateSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        return new String[0];
    }

    private void mn(Socket socket) {
        if (socket instanceof SSLSocket) {
            SSLSocket sSLSocket = (SSLSocket) socket;
            mn(sSLSocket);
            no(sSLSocket);
        }
    }

    private static void no(SSLSocket sSLSocket) {
        String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        if (enabledCipherSuites == null || enabledCipherSuites.length == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : enabledCipherSuites) {
            if (!mn(str)) {
                arrayList.add(str);
            }
        }
        sSLSocket.setEnabledCipherSuites((String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i7, InetAddress inetAddress, int i8) {
        return createSocket(str, i7);
    }

    private void mn(SSLSocket sSLSocket) {
        if (sSLSocket != null) {
            sSLSocket.setEnabledProtocols(new String[]{"TLSv1.2"});
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i7) {
        return createSocket(inetAddress.getHostAddress(), i7);
    }

    private static boolean mn(String str) {
        for (String str2 : mn) {
            if (str.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i7, InetAddress inetAddress2, int i8) {
        return createSocket(inetAddress.getHostAddress(), i7);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String str, int i7, boolean z6) throws IOException {
        Socket socketCreateSocket = this.f43005no.getSocketFactory().createSocket(socket, str, i7, z6);
        mn(socketCreateSocket);
        return socketCreateSocket;
    }
}
