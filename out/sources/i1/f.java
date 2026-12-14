package i1;

import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseIntArray;
import j$.net.URLEncoder;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import javax.crypto.Cipher;
import javax.xml.namespace.QName;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;
import net.easyconn.carman.utils.L;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f47909a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SparseIntArray f47910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f47911c = {'B', 'n', 'Y', 'y', 'a', 'c', 'b', 'D', 'K', 'C', '0', '2', 'E', '5', 'k', 'd', 'm', 'v', 'M', 'z', 'p', '+', 's', 'I', 'V', 'x', 'A', 'g', 'L', 'u', 'G', 'O', 'H', '7', 'r', '1', 'e', 't', 'w', '8', 'F', 'l', 'Z', '4', '/', 'U', 'Q', 'X', 'q', 'j', 'f', 'P', 'S', 'h', 'R', 'o', 'N', 'i', '3', 'W', 'T', '6', 'J', '9', '='};

    public static String a(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i7 = 0; i7 < str.length(); i7 += 4) {
            int i8 = f47910b.get(str.charAt(i7));
            int i9 = f47910b.get(str.charAt(i7 + 1));
            int i10 = f47910b.get(str.charAt(i7 + 2));
            int i11 = f47910b.get(str.charAt(i7 + 3));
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

    public static byte[] b(byte[] bArr) {
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA0OUZJk+czvufIQwRmPzbUOUaGLAX83j/VjVQTCDdPaivUaTjqwaEZu5QwqmEZLwv/YaXqzcfNH+bgYuBSrrvpVGg4tDaaY3hSlHi3ptApNnF+FeavGW93qCNNg6DAesE+1PHiGUvd2DpjKuXuR8mYGKn9PaXuNMLSQdKa8+x8fqeeqG2tNNHm0d+iTdMXa185IbXXUoCX/P6EKNPue5b+utiuALNZqD3PZKfSb6b4Z7gdlX3wk5XErD9ZtyrkAyll3qK7uH8OTVIBcqmYvK+Dez9kcGwFxRNf+QDyWgfL1wUbVKAKQ06EAVtFrFfPEe8j0JML00I7otbI8wymxdG4QIDAQAB", 2)));
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(2, publicKeyGeneratePublic);
            return cipher.doFinal(bArr);
        } catch (Exception e7) {
            L.e("LicenseUtil", e7);
            return null;
        }
    }

    public static String c(String str) {
        try {
            return URLEncoder.encode(str, StandardCharsets.UTF_8.name());
        } catch (UnsupportedEncodingException e7) {
            L.e("LicenseUtil", e7);
            return null;
        }
    }

    public static b d(String str) {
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
        b bVar = new b();
        bVar.f47899a = nodeList.item(0).getTextContent();
        byteArrayInputStream.reset();
        NodeList nodeList3 = (NodeList) xPathNewXPath.evaluate("/Doc/data", new InputSource(byteArrayInputStream), qName);
        if (nodeList3 != null && nodeList3.getLength() > 0) {
            bVar.f47900b = nodeList3.item(0).getTextContent();
        }
        try {
            byteArrayInputStream.reset();
            nodeList2 = (NodeList) xPathNewXPath.evaluate("/Doc/setInfo", new InputSource(byteArrayInputStream), qName);
        } catch (Throwable unused) {
        }
        if (nodeList2 != null && nodeList2.getLength() > 0) {
            bVar.f47901c = nodeList2.item(0).getTextContent();
        }
        return bVar;
    }

    public static void e() {
        if (f47909a) {
            return;
        }
        f47909a = true;
        char[] cArr = f47911c;
        ArrayList arrayList = new ArrayList(cArr.length);
        for (char c7 : cArr) {
            arrayList.add(Character.valueOf(c7));
        }
        f47910b = new SparseIntArray();
        for (int i7 = 0; i7 < f47911c.length; i7++) {
            f47910b.put(((Character) arrayList.get(i7)).charValue(), i7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x005e A[Catch: IOException -> 0x005a, TRY_LEAVE, TryCatch #0 {IOException -> 0x005a, blocks: (B:31:0x0056, B:35:0x005e), top: B:48:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0070 A[Catch: IOException -> 0x006c, TRY_LEAVE, TryCatch #8 {IOException -> 0x006c, blocks: (B:40:0x0068, B:44:0x0070), top: B:55:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.BufferedReader] */
    public static String f(File file) throws Throwable {
        ?? r6;
        BufferedReader bufferedReader;
        FileReader fileReader;
        StringBuilder sb = new StringBuilder();
        FileReader fileReader2 = null;
        try {
            try {
                fileReader = new FileReader(file);
                try {
                    bufferedReader = new BufferedReader(fileReader);
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb.append(line);
                            sb.append('\n');
                        } catch (IOException e7) {
                            e = e7;
                            L.e("LicenseUtil", e);
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                } catch (IOException e8) {
                                    L.e("LicenseUtil", e8);
                                    return null;
                                }
                            } else if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return null;
                        }
                    }
                    if (sb.length() > 0) {
                        sb.setLength(sb.length() - 1);
                    }
                    String string = sb.toString();
                    try {
                        fileReader.close();
                        bufferedReader.close();
                    } catch (IOException e9) {
                        L.e("LicenseUtil", e9);
                    }
                    return string;
                } catch (IOException e10) {
                    e = e10;
                    bufferedReader = null;
                } catch (Throwable th) {
                    th = th;
                    file = null;
                    fileReader2 = fileReader;
                    r6 = file;
                    if (fileReader2 != null) {
                        try {
                            fileReader2.close();
                            if (r6 != 0) {
                                r6.close();
                            }
                        } catch (IOException e11) {
                            L.e("LicenseUtil", e11);
                            throw th;
                        }
                    } else if (r6 != 0) {
                        r6.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e12) {
            e = e12;
            bufferedReader = null;
            fileReader = null;
        } catch (Throwable th3) {
            th = th3;
            r6 = 0;
            if (fileReader2 != null) {
                fileReader2.close();
                if (r6 != 0) {
                    r6.close();
                }
            } else if (r6 != 0) {
                r6.close();
            }
            throw th;
        }
    }

    public static boolean g(File file, String str) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            L.e("LicenseUtil", "content is empty");
            return false;
        }
        FileWriter fileWriter = null;
        try {
            try {
                FileWriter fileWriter2 = new FileWriter(file);
                try {
                    fileWriter2.write(str);
                    try {
                        fileWriter2.close();
                        return true;
                    } catch (IOException e7) {
                        L.e("LicenseUtil", e7);
                        return true;
                    }
                } catch (IOException e8) {
                    e = e8;
                    fileWriter = fileWriter2;
                    L.e("LicenseUtil", e);
                    if (fileWriter != null) {
                        try {
                            fileWriter.close();
                        } catch (IOException e9) {
                            L.e("LicenseUtil", e9);
                        }
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileWriter = fileWriter2;
                    if (fileWriter != null) {
                        try {
                            fileWriter.close();
                        } catch (IOException e10) {
                            L.e("LicenseUtil", e10);
                        }
                    }
                    throw th;
                }
            } catch (IOException e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
