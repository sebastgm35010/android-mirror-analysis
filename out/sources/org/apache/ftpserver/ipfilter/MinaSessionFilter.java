package org.apache.ftpserver.ipfilter;

import org.apache.mina.core.filterchain.IoFilter;
import org.apache.mina.core.filterchain.IoFilterAdapter;
import org.apache.mina.core.session.IoSession;

/* JADX INFO: loaded from: classes8.dex */
public class MinaSessionFilter extends IoFilterAdapter {
    private final SessionFilter filter;

    public MinaSessionFilter(SessionFilter sessionFilter) {
        this.filter = sessionFilter;
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void sessionCreated(IoFilter.NextFilter nextFilter, IoSession ioSession) {
        if (this.filter.accept(ioSession)) {
            nextFilter.sessionCreated(ioSession);
        } else {
            ioSession.close(true);
        }
    }
}
