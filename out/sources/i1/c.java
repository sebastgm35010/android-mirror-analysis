package i1;

import android.util.ArrayMap;
import android.util.Base64;
import com.huawei.hms.framework.common.ContainerUtils;
import j$.net.URLEncoder;
import java.io.BufferedReader;
import java.io.BufferedWriter;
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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {
    private static byte[] a(byte[] bArr) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA0OUZJk+czvufIQwRmPzbUOUaGLAX83j/VjVQTCDdPaivUaTjqwaEZu5QwqmEZLwv/YaXqzcfNH+bgYuBSrrvpVGg4tDaaY3hSlHi3ptApNnF+FeavGW93qCNNg6DAesE+1PHiGUvd2DpjKuXuR8mYGKn9PaXuNMLSQdKa8+x8fqeeqG2tNNHm0d+iTdMXa185IbXXUoCX/P6EKNPue5b+utiuALNZqD3PZKfSb6b4Z7gdlX3wk5XErD9ZtyrkAyll3qK7uH8OTVIBcqmYvK+Dez9kcGwFxRNf+QDyWgfL1wUbVKAKQ06EAVtFrFfPEe8j0JML00I7otbI8wymxdG4QIDAQAB", 2)));
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(1, publicKeyGeneratePublic);
        return cipher.doFinal(bArr);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00fc  */
    public static String b(String str, String str2) throws Throwable {
        InputStream errorStream;
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                byte[] bArrEncode = Base64.encode(a(str2.getBytes()), 2);
                Charset charset = StandardCharsets.UTF_8;
                String str3 = new String(bArrEncode, charset);
                URL url = new URL(str);
                L.d("LicenseHttpApi", String.format("request:%s body(%s) \n strEncrypedQ:%s", str, str2, str3));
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
                    bufferedWriter.write(c(arrayMap));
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

    private static String c(Map map) {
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
}
