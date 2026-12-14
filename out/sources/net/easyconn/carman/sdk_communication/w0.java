package net.easyconn.carman.sdk_communication;

import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Base64;
import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.C;
import com.huawei.hms.framework.common.ContainerUtils;
import j$.net.URLEncoder;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.xml.namespace.QName;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.c2;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.utils.L;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

/* JADX INFO: loaded from: classes8.dex */
public abstract class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f57106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f57107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c2 f57108c = new a();

    class a implements c2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f57109b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private String f57110f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private Map f57111g0;

        a() {
        }

        @Override // net.easyconn.carman.c2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void f(Map map) {
            this.f57111g0 = map;
            this.f57109b = ((Boolean) map.get("freeVersion")).booleanValue();
            this.f57110f0 = (String) map.get("channel");
        }

        @Override // java.lang.Runnable
        public void run() {
            if (w0.f57106a) {
                L.d("SAELicenseHelper", "IsFindingWebSite....");
                return;
            }
            boolean unused = w0.f57106a = true;
            if (this.f57109b) {
                String unused2 = w0.f57107b = BuildConfigBridge.getImpl().getEnvironment().d();
                boolean unused3 = w0.f57106a = false;
                L.d("SAELicenseHelper", "Find: " + w0.f57107b);
                return;
            }
            String str = this.f57110f0;
            f2.d dVarA = BuildConfigBridge.getImpl().getEnvironment().a();
            L.d("SAELicenseHelper", "environmentType: " + dVarA.g());
            if (dVarA == f2.d.ONLINE || dVarA == f2.d.PRE_ONLINE) {
                if (w0.f57107b == null || w0.f57107b.length() == 0) {
                    new Thread(new e(c.a("y8vSc8E3MM6oDwjlYb/QcstQnRcqcri1YsS="), str)).start();
                    new Thread(new e(c.a("y8vSc8E3MM6fBRLQnscfnbtSMb5XYfi1YB=="), str)).start();
                    return;
                }
                return;
            }
            String unused4 = w0.f57107b = BuildConfigBridge.getImpl().getEnvironment().c();
            boolean unused5 = w0.f57106a = false;
            L.d("SAELicenseHelper", "Find: " + w0.f57107b);
        }
    }

    class b implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ StringBuilder f57112a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f57113b;

        b(StringBuilder sb, CountDownLatch countDownLatch) {
            this.f57112a = sb;
            this.f57113b = countDownLatch;
        }

        @Override // net.easyconn.carman.sdk_communication.p
        public void a(h4.o oVar) {
            this.f57112a.append(oVar.j());
            this.f57113b.countDown();
        }

        @Override // net.easyconn.carman.sdk_communication.p
        public void b() {
            this.f57113b.countDown();
        }

        @Override // net.easyconn.carman.sdk_communication.p
        public void onError(Throwable th) {
            this.f57113b.countDown();
        }

        @Override // net.easyconn.carman.sdk_communication.p
        public void onRemove() {
            this.f57113b.countDown();
        }

        @Override // net.easyconn.carman.sdk_communication.p
        public void onTimeOut() {
            this.f57113b.countDown();
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static boolean f57114a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static boolean f57115b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static ArrayList f57116c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static SparseArray f57117d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static SparseIntArray f57118e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final char[] f57119f = {'B', 'n', 'Y', 'y', 'a', 'c', 'b', 'D', 'K', 'C', '0', '2', 'E', '5', 'k', 'd', 'm', 'v', 'M', 'z', 'p', '+', 's', 'I', 'V', 'x', 'A', 'g', 'L', 'u', 'G', 'O', 'H', '7', 'r', '1', 'e', 't', 'w', '8', 'F', 'l', 'Z', '4', '/', 'U', 'Q', 'X', 'q', 'j', 'f', 'P', 'S', 'h', 'R', 'o', 'N', 'i', '3', 'W', 'T', '6', 'J', '9', '='};

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final char[] f57120g = {'4', 'W', 'T', '6', 'J', '0', '=', 'u', 'G', 'O', 'H', '7', 'r', '2', 'e', 't', 'w', '9', 'F', 'l', 'Z', '5', '/', 'U', 'Q', 'X', 'q', 'j', 'f', 'P', 'S', 'h', 'R', 'o', 'N', 'i', 'B', 'n', 'Y', 'y', 'a', 'c', 'b', 'D', 'K', 'C', '8', '1', 'E', '3', 'k', 'd', 'm', 'v', 'M', 'z', 'p', '+', 's', 'I', 'V', 'x', 'A', 'g', 'L'};

        public static String a(String str) {
            if (f57114a) {
                return str;
            }
            b();
            StringBuilder sb = new StringBuilder();
            for (int i7 = 0; i7 < str.length(); i7 += 4) {
                int i8 = f57118e.get(str.charAt(i7));
                int i9 = f57118e.get(str.charAt(i7 + 1));
                int i10 = f57118e.get(str.charAt(i7 + 2));
                int i11 = f57118e.get(str.charAt(i7 + 3));
                sb.append((char) (((i8 << 2) | (i9 >> 4)) ^ 102));
                if (i10 != 64) {
                    sb.append((char) (((i9 & 15) << 4) | (i10 >> 2)));
                    if (i11 != 64) {
                        sb.append((char) (((i10 & 3) << 6) | i11));
                    }
                }
            }
            return sb.toString();
        }

        public static void b() {
            if (f57115b) {
                return;
            }
            f57115b = true;
            char[] cArr = f57119f;
            f57116c = new ArrayList(cArr.length);
            for (char c7 : cArr) {
                f57116c.add(Character.valueOf(c7));
            }
            f57117d = new SparseArray();
            f57118e = new SparseIntArray();
            for (int i7 = 0; i7 < f57119f.length; i7++) {
                f57117d.put(i7, (Character) f57116c.get(i7));
                f57118e.put(((Character) f57116c.get(i7)).charValue(), i7);
            }
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f57121a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f57122b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f57123c;
    }

    public static class e implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f57124b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final String f57125f0;

        public e(String str, String str2) {
            this.f57124b = str;
            this.f57125f0 = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    URL url = new URL(this.f57124b + "/1.html");
                    L.d("SAELicenseHelper", "GET: " + url);
                    HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setReadTimeout(10000);
                    httpURLConnection.setConnectTimeout(15000);
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setDoOutput(false);
                    httpURLConnection.connect();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            } else {
                                sb.append(line);
                            }
                        } catch (Throwable th) {
                            bufferedReader.close();
                            throw th;
                        }
                    }
                    bufferedReader.close();
                    if (w0.f57107b == null && "ok".equalsIgnoreCase(sb.toString())) {
                        b0 b0VarM = h0.k(net.easyconn.carman.common.base.x.a()).m();
                        ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = b0VarM.M();
                        if (!b0VarM.n() || ecp_c2p_client_infoM == null || TextUtils.equals(ecp_c2p_client_infoM.t(), this.f57125f0)) {
                            String unused = w0.f57107b = this.f57124b;
                        } else {
                            L.d("SAELicenseHelper", "ready set Site but channel not match");
                        }
                        synchronized ("SAE_ONLINE_LOCK") {
                            "SAE_ONLINE_LOCK".notifyAll();
                        }
                    }
                    httpURLConnection.disconnect();
                    L.d("SAELicenseHelper", this.f57124b + " GET Result: " + w0.f57107b);
                } catch (Exception e7) {
                    L.e("SAELicenseHelper", e7);
                }
                boolean unused2 = w0.f57106a = false;
            } catch (Throwable th2) {
                boolean unused3 = w0.f57106a = false;
                throw th2;
            }
        }
    }

    public static byte[] a(byte[] bArr) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA0OUZJk+czvufIQwRmPzbUOUaGLAX83j/VjVQTCDdPaivUaTjqwaEZu5QwqmEZLwv/YaXqzcfNH+bgYuBSrrvpVGg4tDaaY3hSlHi3ptApNnF+FeavGW93qCNNg6DAesE+1PHiGUvd2DpjKuXuR8mYGKn9PaXuNMLSQdKa8+x8fqeeqG2tNNHm0d+iTdMXa185IbXXUoCX/P6EKNPue5b+utiuALNZqD3PZKfSb6b4Z7gdlX3wk5XErD9ZtyrkAyll3qK7uH8OTVIBcqmYvK+Dez9kcGwFxRNf+QDyWgfL1wUbVKAKQ06EAVtFrFfPEe8j0JML00I7otbI8wymxdG4QIDAQAB", 2)));
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(1, publicKeyGeneratePublic);
        return cipher.doFinal(bArr);
    }

    public static String b() {
        if (BuildConfigBridge.getImpl().isMotoTool()) {
            f57107b = "http://wxlink.sinaapp.com";
        }
        String str = f57107b;
        if (str == null || str.length() == 0) {
            ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = h0.k(net.easyconn.carman.common.base.x.a()).m().M();
            if (ecp_c2p_client_infoM != null && ecp_c2p_client_infoM.K()) {
                f57107b = BuildConfigBridge.getImpl().getEnvironment().d();
            } else if (BuildConfigBridge.getImpl().getEnvironment().a() == f2.d.ONLINE) {
                L.d("SAELicenseHelper", "skip online site check mOnlineSite = " + f57107b);
            } else {
                f57107b = BuildConfigBridge.getImpl().getEnvironment().c();
            }
        }
        if (TextUtils.isEmpty(f57107b)) {
            return "";
        }
        return f57107b + "/index.php";
    }

    public static void g(boolean z6, String str) {
        if (z6) {
            f57107b = BuildConfigBridge.getImpl().getEnvironment().d();
            L.d("SAELicenseHelper", "Find: " + f57107b);
            return;
        }
        if (f57106a) {
            L.d("SAELicenseHelper", "IsFindingWebSite..");
            return;
        }
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("freeVersion", Boolean.valueOf(z6));
        arrayMap.put("channel", str);
        c2 c2Var = f57108c;
        c2Var.f(arrayMap);
        net.easyconn.carman.j.i().f(c2Var);
    }

    public static d h(String str) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes());
        byteArrayInputStream.reset();
        XPath xPathNewXPath = XPathFactory.newInstance().newXPath();
        InputSource inputSource = new InputSource(byteArrayInputStream);
        QName qName = XPathConstants.NODESET;
        NodeList nodeList = (NodeList) xPathNewXPath.evaluate("/Doc/state", inputSource, qName);
        NodeList nodeList2 = null;
        if (nodeList == null || nodeList.getLength() <= 0) {
            return null;
        }
        d dVar = new d();
        dVar.f57121a = nodeList.item(0).getTextContent();
        byteArrayInputStream.reset();
        NodeList nodeList3 = (NodeList) xPathNewXPath.evaluate("/Doc/data", new InputSource(byteArrayInputStream), qName);
        if (nodeList3 != null && nodeList3.getLength() > 0) {
            dVar.f57122b = nodeList3.item(0).getTextContent();
        }
        try {
            byteArrayInputStream.reset();
            nodeList2 = (NodeList) xPathNewXPath.evaluate("/Doc/setInfo", new InputSource(byteArrayInputStream), qName);
        } catch (Throwable unused) {
        }
        if (nodeList2 != null && nodeList2.getLength() > 0) {
            dVar.f57123c = nodeList2.item(0).getTextContent();
        }
        return dVar;
    }

    public static String i(String str) {
        a0 a0VarL = h0.k(net.easyconn.carman.common.base.x.a()).l();
        if (a0VarL.n() && a0VarL.D()) {
            j4.o oVar = new j4.o(net.easyconn.carman.common.base.x.a(), str.getBytes());
            oVar.e(1140850816);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            StringBuilder sb = new StringBuilder();
            try {
                a0VarL.i().h(oVar, WorkRequest.MIN_BACKOFF_MILLIS, new b(sb, countDownLatch));
                synchronized (countDownLatch) {
                    try {
                        countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                return sb.toString();
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
        String strB = b();
        if (TextUtils.isEmpty(strB)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized ("SAE_ONLINE_LOCK") {
                try {
                    "SAE_ONLINE_LOCK".wait(C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
                } catch (InterruptedException e8) {
                    L.e("SAELicenseHelper", "getHttpResponseDirectly e =" + e8);
                }
            }
            String strB2 = b();
            L.d("SAELicenseHelper", "getHttpResponseDirectly site = " + strB2 + " wait time = " + (System.currentTimeMillis() - jCurrentTimeMillis));
            strB = strB2;
        }
        if (TextUtils.isEmpty(strB)) {
            strB = l();
        }
        return j(strB, str);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00fc  */
    public static String j(String str, String str2) throws Throwable {
        InputStream errorStream;
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                byte[] bArrEncode = Base64.encode(a(str2.getBytes()), 2);
                Charset charset = StandardCharsets.UTF_8;
                String str3 = new String(bArrEncode, charset);
                URL url = new URL(str);
                L.e("SAELicenseHelper", String.format("request:%s body(%s) \n strEncrypedQ:%s", str, str2, str3));
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) url.openConnection();
                try {
                    httpURLConnection2.setReadTimeout(10000);
                    httpURLConnection2.setConnectTimeout(15000);
                    httpURLConnection2.setRequestMethod("POST");
                    httpURLConnection2.setDoInput(true);
                    httpURLConnection2.setDoOutput(true);
                    ArrayMap arrayMap = new ArrayMap();
                    arrayMap.put("q", str3);
                    OutputStream outputStream = httpURLConnection2.getOutputStream();
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, charset));
                    bufferedWriter.write(k(arrayMap));
                    bufferedWriter.close();
                    outputStream.close();
                    httpURLConnection2.connect();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection2.getInputStream()));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                bufferedReader.close();
                                String string = sb.toString();
                                httpURLConnection2.disconnect();
                                return string;
                            }
                            sb.append(line);
                            sb.append('\n');
                        } catch (Throwable th) {
                            bufferedReader.close();
                            throw th;
                        }
                    }
                } catch (Exception e7) {
                    e = e7;
                    httpURLConnection = httpURLConnection2;
                    if (httpURLConnection == null || (errorStream = httpURLConnection.getErrorStream()) == null) {
                        throw e;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("response code ");
                    sb2.append(httpURLConnection.getResponseCode());
                    sb2.append("\n");
                    sb2.append(httpURLConnection.getResponseMessage());
                    sb2.append("\n");
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(errorStream));
                    while (true) {
                        try {
                            String line2 = bufferedReader2.readLine();
                            if (line2 == null) {
                                bufferedReader2.close();
                                String string2 = sb2.toString();
                                httpURLConnection.disconnect();
                                return string2;
                            }
                            sb2.append(line2);
                            sb2.append('\n');
                        } catch (Throwable th2) {
                            bufferedReader2.close();
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    httpURLConnection = httpURLConnection2;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (Exception e8) {
                e = e8;
            }
        } catch (Throwable th4) {
            th = th4;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            throw th;
        }
    }

    private static String k(Map map) {
        StringBuilder sb = new StringBuilder();
        boolean z6 = true;
        for (Map.Entry entry : map.entrySet()) {
            if (z6) {
                z6 = false;
            } else {
                sb.append(ContainerUtils.FIELD_DELIMITER);
            }
            sb.append(URLEncoder.encode((String) entry.getKey(), "UTF-8"));
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(URLEncoder.encode((String) entry.getValue(), "UTF-8"));
        }
        return sb.toString();
    }

    private static String l() {
        String strC = BuildConfigBridge.getImpl().isMotoTool() ? "http://wxlink.sinaapp.com" : "";
        String str = f57107b;
        if (str == null || str.length() == 0) {
            ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = h0.k(net.easyconn.carman.common.base.x.a()).m().M();
            strC = (ecp_c2p_client_infoM == null || !ecp_c2p_client_infoM.K()) ? BuildConfigBridge.getImpl().getEnvironment().c() : BuildConfigBridge.getImpl().getEnvironment().d();
        }
        if (TextUtils.isEmpty(f57107b)) {
            return strC;
        }
        return f57107b + "/index.php";
    }
}
