package org.apache.mina.handler.multiton;

import org.apache.mina.core.session.IoSession;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public interface SingleSessionIoHandlerFactory {
    SingleSessionIoHandler getHandler(IoSession ioSession) throws Exception;
}
