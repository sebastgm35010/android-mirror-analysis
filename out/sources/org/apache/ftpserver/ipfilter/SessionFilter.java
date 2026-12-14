package org.apache.ftpserver.ipfilter;

import org.apache.mina.core.session.IoSession;

/* JADX INFO: loaded from: classes8.dex */
public interface SessionFilter {
    boolean accept(IoSession ioSession);
}
