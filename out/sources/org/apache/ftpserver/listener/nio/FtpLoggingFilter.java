package org.apache.ftpserver.listener.nio;

import i6.a;
import i6.b;
import org.apache.mina.core.filterchain.IoFilter;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.filter.logging.LoggingFilter;

/* JADX INFO: loaded from: classes8.dex */
public class FtpLoggingFilter extends LoggingFilter {
    private final a logger;
    private boolean maskPassword;

    public FtpLoggingFilter() {
        this(FtpLoggingFilter.class.getName());
    }

    public boolean isMaskPassword() {
        return this.maskPassword;
    }

    @Override // org.apache.mina.filter.logging.LoggingFilter, org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void messageReceived(IoFilter.NextFilter nextFilter, IoSession ioSession, Object obj) throws Exception {
        String str = (String) obj;
        if (this.maskPassword && str.trim().toUpperCase().startsWith("PASS ")) {
            str = "PASS *****";
        }
        this.logger.i("RECEIVED: {}", str);
        nextFilter.messageReceived(ioSession, obj);
    }

    public void setMaskPassword(boolean z6) {
        this.maskPassword = z6;
    }

    public FtpLoggingFilter(Class<?> cls) {
        this(cls.getName());
    }

    public FtpLoggingFilter(String str) {
        super(str);
        this.maskPassword = true;
        this.logger = b.j(str);
    }
}
