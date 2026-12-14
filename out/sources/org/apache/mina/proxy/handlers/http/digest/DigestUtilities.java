package org.apache.mina.proxy.handlers.http.digest;

import com.mapbox.maps.plugin.locationcomponent.ModelSourceWrapper;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import javax.security.sasl.AuthenticationException;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.proxy.session.ProxyIoSession;
import org.apache.mina.proxy.utils.ByteUtilities;
import org.apache.mina.proxy.utils.StringUtilities;

/* JADX INFO: loaded from: classes8.dex */
public class DigestUtilities {
    public static final String SESSION_HA1 = DigestUtilities.class + ".SessionHA1";
    public static final String[] SUPPORTED_QOPS;
    private static MessageDigest md5;

    static {
        try {
            md5 = MessageDigest.getInstance("MD5");
            SUPPORTED_QOPS = new String[]{"auth", "auth-int"};
        } catch (NoSuchAlgorithmException e7) {
            throw new RuntimeException(e7);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.security.sasl.AuthenticationException */
    /* JADX WARN: Code duplicated, block: B:10:0x0044  */
    /* JADX WARN: Code duplicated, block: B:13:0x004f  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:64:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0023  */
    public static String computeResponseValue(IoSession ioSession, HashMap<String, String> map, String str, String str2, String str3, String str4) throws AuthenticationException, UnsupportedEncodingException {
        StringBuilder sb;
        String strStringTo8859_1;
        byte[] bArrDigest;
        byte[] bArrDigest2;
        byte[] bArrDigest3;
        byte[] bArrDigest4;
        byte[] bArrDigest5;
        boolean zEqualsIgnoreCase = "md5-sess".equalsIgnoreCase(StringUtilities.getDirectiveValue(map, "algorithm", false));
        if (zEqualsIgnoreCase) {
            Object obj = SESSION_HA1;
            if (ioSession.getAttribute(obj) == null) {
                sb = new StringBuilder();
                sb.append(StringUtilities.stringTo8859_1(StringUtilities.getDirectiveValue(map, "username", true)));
                sb.append(':');
                strStringTo8859_1 = StringUtilities.stringTo8859_1(StringUtilities.getDirectiveValue(map, "realm", false));
                if (strStringTo8859_1 != null) {
                    sb.append(strStringTo8859_1);
                }
                sb.append(':');
                sb.append(str2);
                if (zEqualsIgnoreCase) {
                    synchronized (md5) {
                        md5.reset();
                        bArrDigest2 = md5.digest(sb.toString().getBytes(str3));
                    }
                    synchronized (md5) {
                        md5.reset();
                        bArrDigest = md5.digest((ByteUtilities.asHex(bArrDigest2) + ':' + StringUtilities.stringTo8859_1(StringUtilities.getDirectiveValue(map, "nonce", true)) + ':' + StringUtilities.stringTo8859_1(StringUtilities.getDirectiveValue(map, "cnonce", true))).getBytes(str3));
                    }
                    ioSession.setAttribute(SESSION_HA1, bArrDigest);
                } else {
                    synchronized (md5) {
                        md5.reset();
                        byte[] bArrDigest6 = md5.digest(sb.toString().getBytes(str3));
                    }
                    bArrDigest = bArrDigest6;
                }
            } else {
                bArrDigest = (byte[]) ioSession.getAttribute(obj);
            }
        } else {
            sb = new StringBuilder();
            sb.append(StringUtilities.stringTo8859_1(StringUtilities.getDirectiveValue(map, "username", true)));
            sb.append(':');
            strStringTo8859_1 = StringUtilities.stringTo8859_1(StringUtilities.getDirectiveValue(map, "realm", false));
            if (strStringTo8859_1 != null) {
                sb.append(strStringTo8859_1);
            }
            sb.append(':');
            sb.append(str2);
            if (zEqualsIgnoreCase) {
                synchronized (md5) {
                    md5.reset();
                    bArrDigest2 = md5.digest(sb.toString().getBytes(str3));
                    synchronized (md5) {
                        md5.reset();
                        bArrDigest = md5.digest((ByteUtilities.asHex(bArrDigest2) + ':' + StringUtilities.stringTo8859_1(StringUtilities.getDirectiveValue(map, "nonce", true)) + ':' + StringUtilities.stringTo8859_1(StringUtilities.getDirectiveValue(map, "cnonce", true))).getBytes(str3));
                        ioSession.setAttribute(SESSION_HA1, bArrDigest);
                    }
                }
            } else {
                synchronized (md5) {
                    md5.reset();
                    byte[] bArrDigest7 = md5.digest(sb.toString().getBytes(str3));
                    bArrDigest = bArrDigest7;
                }
            }
        }
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(':');
        sb2.append(StringUtilities.getDirectiveValue(map, ModelSourceWrapper.URL, false));
        String directiveValue = StringUtilities.getDirectiveValue(map, "qop", false);
        if ("auth-int".equalsIgnoreCase(directiveValue)) {
            ProxyIoSession proxyIoSession = (ProxyIoSession) ioSession.getAttribute(ProxyIoSession.PROXY_SESSION);
            synchronized (md5) {
                md5.reset();
                bArrDigest5 = md5.digest(str4.getBytes(proxyIoSession.getCharsetName()));
            }
            sb2.append(':');
            sb2.append(bArrDigest5);
        }
        synchronized (md5) {
            md5.reset();
            bArrDigest3 = md5.digest(sb2.toString().getBytes(str3));
        }
        synchronized (md5) {
            md5.reset();
            bArrDigest4 = md5.digest((ByteUtilities.asHex(bArrDigest) + ':' + StringUtilities.getDirectiveValue(map, "nonce", true) + ":00000001:" + StringUtilities.getDirectiveValue(map, "cnonce", true) + ':' + directiveValue + ':' + ByteUtilities.asHex(bArrDigest3)).getBytes(str3));
        }
        return ByteUtilities.asHex(bArrDigest4);
    }
}
