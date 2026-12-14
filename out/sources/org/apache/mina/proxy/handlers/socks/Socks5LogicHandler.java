package org.apache.mina.proxy.handlers.socks;

import i6.a;
import i6.b;
import java.io.UnsupportedEncodingException;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetSocketAddress;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.filterchain.IoFilter;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.proxy.session.ProxyIoSession;
import org.apache.mina.proxy.utils.ByteUtilities;
import org.ietf.jgss.GSSContext;
import org.ietf.jgss.GSSCredential;
import org.ietf.jgss.GSSException;
import org.ietf.jgss.GSSManager;
import org.ietf.jgss.GSSName;
import org.ietf.jgss.Oid;

/* JADX INFO: loaded from: classes8.dex */
public class Socks5LogicHandler extends AbstractSocksLogicHandler {
    private static final a LOGGER = b.i(Socks5LogicHandler.class);
    private static final String SELECTED_AUTH_METHOD = Socks5LogicHandler.class.getName() + ".SelectedAuthMethod";
    private static final String HANDSHAKE_STEP = Socks5LogicHandler.class.getName() + ".HandshakeStep";
    private static final String GSS_CONTEXT = Socks5LogicHandler.class.getName() + ".GSSContext";
    private static final String GSS_TOKEN = Socks5LogicHandler.class.getName() + ".GSSToken";

    public Socks5LogicHandler(ProxyIoSession proxyIoSession) {
        super(proxyIoSession);
        getSession().setAttribute(HANDSHAKE_STEP, 0);
    }

    private IoBuffer encodeAuthenticationPacket(SocksProxyRequest socksProxyRequest) throws GSSException, UnsupportedEncodingException {
        byte bByteValue = ((Byte) getSession().getAttribute(SELECTED_AUTH_METHOD)).byteValue();
        if (bByteValue == 0) {
            getSession().setAttribute(HANDSHAKE_STEP, 2);
            return null;
        }
        if (bByteValue == 1) {
            return encodeGSSAPIAuthenticationPacket(socksProxyRequest);
        }
        if (bByteValue != 2) {
            return null;
        }
        byte[] bytes = socksProxyRequest.getUserName().getBytes("ASCII");
        byte[] bytes2 = socksProxyRequest.getPassword().getBytes("ASCII");
        IoBuffer ioBufferAllocate = IoBuffer.allocate(bytes.length + 3 + bytes2.length);
        ioBufferAllocate.put((byte) 1);
        ioBufferAllocate.put((byte) bytes.length);
        ioBufferAllocate.put(bytes);
        ioBufferAllocate.put((byte) bytes2.length);
        ioBufferAllocate.put(bytes2);
        return ioBufferAllocate;
    }

    private IoBuffer encodeGSSAPIAuthenticationPacket(SocksProxyRequest socksProxyRequest) throws GSSException {
        GSSContext gSSContextCreateContext = (GSSContext) getSession().getAttribute(GSS_CONTEXT);
        if (gSSContextCreateContext == null) {
            GSSManager gSSManager = GSSManager.getInstance();
            GSSName gSSNameCreateName = gSSManager.createName(socksProxyRequest.getServiceKerberosName(), (Oid) null);
            Oid oid = new Oid(SocksProxyConstants.KERBEROS_V5_OID);
            a aVar = LOGGER;
            if (aVar.q()) {
                aVar.debug("Available mechs:");
                for (Oid oid2 : gSSManager.getMechs()) {
                    if (oid2.equals(oid)) {
                        LOGGER.debug("Found Kerberos V OID available");
                    }
                    LOGGER.a("{} with oid = {}", gSSManager.getNamesForMech(oid2), oid2);
                }
            }
            gSSContextCreateContext = gSSManager.createContext(gSSNameCreateName, oid, (GSSCredential) null, 0);
            gSSContextCreateContext.requestMutualAuth(true);
            gSSContextCreateContext.requestConf(false);
            gSSContextCreateContext.requestInteg(false);
            getSession().setAttribute(GSS_CONTEXT, gSSContextCreateContext);
        }
        IoSession session = getSession();
        String str = GSS_TOKEN;
        byte[] bArr = (byte[]) session.getAttribute(str);
        if (bArr != null) {
            LOGGER.a("  Received Token[{}] = {}", Integer.valueOf(bArr.length), ByteUtilities.asHex(bArr));
        }
        if (gSSContextCreateContext.isEstablished()) {
            return null;
        }
        if (bArr == null) {
            bArr = new byte[32];
        }
        byte[] bArrInitSecContext = gSSContextCreateContext.initSecContext(bArr, 0, bArr.length);
        if (bArrInitSecContext == null) {
            return null;
        }
        LOGGER.a("  Sending Token[{}] = {}", Integer.valueOf(bArrInitSecContext.length), ByteUtilities.asHex(bArrInitSecContext));
        getSession().setAttribute(str, bArrInitSecContext);
        IoBuffer ioBufferAllocate = IoBuffer.allocate(bArrInitSecContext.length + 4);
        ioBufferAllocate.put(new byte[]{1, 1});
        ioBufferAllocate.put(ByteUtilities.intToNetworkByteOrder(bArrInitSecContext.length, 2));
        ioBufferAllocate.put(bArrInitSecContext);
        return ioBufferAllocate;
    }

    private IoBuffer encodeInitialGreetingPacket(SocksProxyRequest socksProxyRequest) {
        byte[] bArr = SocksProxyConstants.SUPPORTED_AUTH_METHODS;
        byte length = (byte) bArr.length;
        IoBuffer ioBufferAllocate = IoBuffer.allocate(length + 2);
        ioBufferAllocate.put(socksProxyRequest.getProtocolVersion());
        ioBufferAllocate.put(length);
        ioBufferAllocate.put(bArr);
        return ioBufferAllocate;
    }

    private IoBuffer encodeProxyRequestPacket(SocksProxyRequest socksProxyRequest) throws UnsupportedEncodingException {
        int length;
        byte b7;
        InetSocketAddress endpointAddress = socksProxyRequest.getEndpointAddress();
        byte[] bytes = null;
        if (endpointAddress == null || endpointAddress.isUnresolved()) {
            bytes = socksProxyRequest.getHost() != null ? socksProxyRequest.getHost().getBytes("ASCII") : null;
            if (bytes == null) {
                throw new IllegalArgumentException("SocksProxyRequest object has no suitable endpoint information");
            }
            length = bytes.length + 7;
            b7 = 3;
        } else if (endpointAddress.getAddress() instanceof Inet6Address) {
            length = 22;
            b7 = 4;
        } else if (endpointAddress.getAddress() instanceof Inet4Address) {
            length = 10;
            b7 = 1;
        } else {
            length = 6;
            b7 = 0;
        }
        IoBuffer ioBufferAllocate = IoBuffer.allocate(length);
        ioBufferAllocate.put(socksProxyRequest.getProtocolVersion());
        ioBufferAllocate.put(socksProxyRequest.getCommandCode());
        ioBufferAllocate.put((byte) 0);
        ioBufferAllocate.put(b7);
        if (bytes == null) {
            ioBufferAllocate.put(socksProxyRequest.getIpAddress());
        } else {
            ioBufferAllocate.put((byte) bytes.length);
            ioBufferAllocate.put(bytes);
        }
        ioBufferAllocate.put(socksProxyRequest.getPort());
        return ioBufferAllocate;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.ietf.jgss.GSSException */
    private void writeRequest(IoFilter.NextFilter nextFilter, SocksProxyRequest socksProxyRequest, int i7) throws GSSException {
        IoBuffer ioBufferEncodeAuthenticationPacket;
        try {
            if (i7 == 0) {
                ioBufferEncodeAuthenticationPacket = encodeInitialGreetingPacket(socksProxyRequest);
            } else if (i7 == 1) {
                ioBufferEncodeAuthenticationPacket = encodeAuthenticationPacket(socksProxyRequest);
                if (ioBufferEncodeAuthenticationPacket == null) {
                    i7 = 2;
                }
            } else {
                ioBufferEncodeAuthenticationPacket = null;
            }
            if (i7 == 2) {
                ioBufferEncodeAuthenticationPacket = encodeProxyRequestPacket(socksProxyRequest);
            }
            ioBufferEncodeAuthenticationPacket.flip();
            writeData(nextFilter, ioBufferEncodeAuthenticationPacket);
        } catch (Exception e7) {
            closeSession("Unable to send Socks request: ", e7);
        }
    }

    @Override // org.apache.mina.proxy.AbstractProxyLogicHandler
    protected void closeSession(String str) {
        GSSContext gSSContext = (GSSContext) getSession().getAttribute(GSS_CONTEXT);
        if (gSSContext != null) {
            try {
                gSSContext.dispose();
            } catch (GSSException e7) {
                e7.printStackTrace();
                super.closeSession(str, e7);
                return;
            }
        }
        super.closeSession(str);
    }

    @Override // org.apache.mina.proxy.ProxyLogicHandler
    public synchronized void doHandshake(IoFilter.NextFilter nextFilter) {
        LOGGER.debug(" doHandshake()");
        writeRequest(nextFilter, this.request, ((Integer) getSession().getAttribute(HANDSHAKE_STEP)).intValue());
    }

    protected void handleResponse(IoFilter.NextFilter nextFilter, IoBuffer ioBuffer, int i7) throws Exception {
        int i8;
        GSSContext gSSContext;
        int i9 = 0;
        int i10 = 2;
        if (i7 == 0) {
            byte b7 = ioBuffer.get(1);
            if (b7 == -1) {
                throw new IllegalStateException("No acceptable authentication method to use with the socks proxy server");
            }
            getSession().setAttribute(SELECTED_AUTH_METHOD, Byte.valueOf(b7));
        } else if (i7 == 1) {
            if (((Byte) getSession().getAttribute(SELECTED_AUTH_METHOD)).byteValue() == 1) {
                int iPosition = ioBuffer.position();
                if (ioBuffer.get(0) != 1) {
                    throw new IllegalStateException("Authentication failed");
                }
                if ((ioBuffer.get(1) & 255) == 255) {
                    throw new IllegalStateException("Authentication failed: GSS API Security Context Failure");
                }
                if (ioBuffer.remaining() < 2) {
                    ioBuffer.position(iPosition);
                    return;
                }
                byte[] bArr = new byte[2];
                ioBuffer.get(bArr);
                int iMakeIntFromByte2 = ByteUtilities.makeIntFromByte2(bArr);
                if (ioBuffer.remaining() < iMakeIntFromByte2) {
                    return;
                }
                byte[] bArr2 = new byte[iMakeIntFromByte2];
                ioBuffer.get(bArr2);
                getSession().setAttribute(GSS_TOKEN, bArr2);
            } else {
                if (ioBuffer.get(1) != 0) {
                    throw new IllegalStateException("Authentication failed");
                }
                i9 = 2;
            }
            i10 = i9;
        } else if (i7 == 2) {
            byte b8 = ioBuffer.get(3);
            if (b8 == 4) {
                i8 = 22;
            } else if (b8 == 1) {
                i8 = 10;
            } else {
                if (b8 != 3) {
                    throw new IllegalStateException("Unknwon address type");
                }
                i8 = ioBuffer.get(4) + 7;
            }
            if (ioBuffer.remaining() >= i8) {
                byte b9 = ioBuffer.get(1);
                LOGGER.l("  response status: {}", SocksProxyConstants.getReplyCodeAsString(b9));
                if (b9 == 0) {
                    ioBuffer.position(ioBuffer.position() + i8);
                    setHandshakeComplete();
                    return;
                } else {
                    throw new Exception("Proxy handshake failed - Code: 0x" + ByteUtilities.asHex(new byte[]{b9}));
                }
            }
            return;
        }
        if (i10 > 0) {
            ioBuffer.position(ioBuffer.position() + i10);
        }
        if (i7 != 1 || ((Byte) getSession().getAttribute(SELECTED_AUTH_METHOD)).byteValue() != 1 || ((gSSContext = (GSSContext) getSession().getAttribute(GSS_CONTEXT)) != null && gSSContext.isEstablished())) {
            getSession().setAttribute(HANDSHAKE_STEP, Integer.valueOf(i7 + 1));
        }
        doHandshake(nextFilter);
    }

    @Override // org.apache.mina.proxy.ProxyLogicHandler
    public synchronized void messageReceived(IoFilter.NextFilter nextFilter, IoBuffer ioBuffer) {
        try {
            try {
                int iIntValue = ((Integer) getSession().getAttribute(HANDSHAKE_STEP)).intValue();
                if (iIntValue == 0 && ioBuffer.get(0) != 5) {
                    throw new IllegalStateException("Wrong socks version running on server");
                }
                if ((iIntValue == 0 || iIntValue == 1) && ioBuffer.remaining() >= 2) {
                    handleResponse(nextFilter, ioBuffer, iIntValue);
                } else if (iIntValue == 2 && ioBuffer.remaining() >= 5) {
                    handleResponse(nextFilter, ioBuffer, iIntValue);
                }
            } catch (Exception e7) {
                closeSession("Proxy handshake failed: ", e7);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
