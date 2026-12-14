package org.apache.mina.proxy;

import javax.security.sasl.SaslException;

/* JADX INFO: loaded from: classes8.dex */
public class ProxyAuthException extends SaslException {
    private static final long serialVersionUID = -6511596809517532988L;

    public ProxyAuthException(String str) {
        super(str);
    }

    public ProxyAuthException(String str, Throwable th) {
        super(str, th);
    }
}
