package org.apache.mina.proxy.handlers.socks;

import i6.a;
import i6.b;
import java.util.Arrays;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.filterchain.IoFilter;
import org.apache.mina.proxy.session.ProxyIoSession;
import org.apache.mina.proxy.utils.ByteUtilities;

/* JADX INFO: loaded from: classes8.dex */
public class Socks4LogicHandler extends AbstractSocksLogicHandler {
    private static final a logger = b.i(Socks4LogicHandler.class);

    public Socks4LogicHandler(ProxyIoSession proxyIoSession) {
        super(proxyIoSession);
    }

    @Override // org.apache.mina.proxy.ProxyLogicHandler
    public void doHandshake(IoFilter.NextFilter nextFilter) {
        logger.debug(" doHandshake()");
        writeRequest(nextFilter, this.request);
    }

    protected void handleResponse(IoBuffer ioBuffer) throws Exception {
        if (ioBuffer.get(0) != 0) {
            throw new Exception("Socks response seems to be malformed");
        }
        byte b7 = ioBuffer.get(1);
        ioBuffer.position(ioBuffer.position() + 8);
        if (b7 == 90) {
            setHandshakeComplete();
            return;
        }
        throw new Exception("Proxy handshake failed - Code: 0x" + ByteUtilities.asHex(new byte[]{b7}) + " (" + SocksProxyConstants.getReplyCodeAsString(b7) + ")");
    }

    @Override // org.apache.mina.proxy.ProxyLogicHandler
    public void messageReceived(IoFilter.NextFilter nextFilter, IoBuffer ioBuffer) {
        try {
            if (ioBuffer.remaining() >= 8) {
                handleResponse(ioBuffer);
            }
        } catch (Exception e7) {
            closeSession("Proxy handshake failed: ", e7);
        }
    }

    protected void writeRequest(IoFilter.NextFilter nextFilter, SocksProxyRequest socksProxyRequest) {
        try {
            boolean zEquals = Arrays.equals(socksProxyRequest.getIpAddress(), SocksProxyConstants.FAKE_IP);
            byte[] bytes = socksProxyRequest.getUserName().getBytes("ASCII");
            byte[] bytes2 = zEquals ? socksProxyRequest.getHost().getBytes("ASCII") : null;
            int length = bytes.length + 9;
            if (zEquals) {
                length += bytes2.length + 1;
            }
            IoBuffer ioBufferAllocate = IoBuffer.allocate(length);
            ioBufferAllocate.put(socksProxyRequest.getProtocolVersion());
            ioBufferAllocate.put(socksProxyRequest.getCommandCode());
            ioBufferAllocate.put(socksProxyRequest.getPort());
            ioBufferAllocate.put(socksProxyRequest.getIpAddress());
            ioBufferAllocate.put(bytes);
            ioBufferAllocate.put((byte) 0);
            if (zEquals) {
                ioBufferAllocate.put(bytes2);
                ioBufferAllocate.put((byte) 0);
            }
            if (zEquals) {
                logger.debug("  sending SOCKS4a request");
            } else {
                logger.debug("  sending SOCKS4 request");
            }
            ioBufferAllocate.flip();
            writeData(nextFilter, ioBufferAllocate);
        } catch (Exception e7) {
            closeSession("Unable to send Socks request: ", e7);
        }
    }
}
