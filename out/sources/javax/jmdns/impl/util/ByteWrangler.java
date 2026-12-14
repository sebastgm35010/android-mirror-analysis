package javax.jmdns.impl.util;

import com.huawei.hms.framework.common.ContainerUtils;
import i6.a;
import i6.b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class ByteWrangler {
    public static final String CHARSET_NAME = "UTF-8";
    public static final int MAX_DATA_LENGTH = 256;
    public static final int MAX_VALUE_LENGTH = 255;
    private static a logger = b.i(ByteWrangler.class);
    public static final byte[] NO_VALUE = new byte[0];
    public static final byte[] EMPTY_TXT = {0};
    private static final Charset CHARSET_UTF_8 = Charset.forName("UTF-8");

    public static byte[] encodeText(String str) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(256);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(100);
        writeUTF(byteArrayOutputStream2, str);
        byte[] byteArray = byteArrayOutputStream2.toByteArray();
        if (byteArray.length > 255) {
            logger.j("Cannot have individual values larger that 255 chars. Offending value: {}", str);
            return EMPTY_TXT;
        }
        byteArrayOutputStream.write((byte) byteArray.length);
        byteArrayOutputStream.write(byteArray, 0, byteArray.length);
        byte[] byteArray2 = byteArrayOutputStream.toByteArray();
        return byteArray2.length > 0 ? byteArray2 : EMPTY_TXT;
    }

    public static void readProperties(Map<String, byte[]> map, byte[] bArr) throws Exception {
        int i7;
        if (bArr != null) {
            int i8 = 0;
            while (i8 < bArr.length) {
                int i9 = i8 + 1;
                int i10 = bArr[i8] & 255;
                if (i10 == 0 || (i7 = i9 + i10) > bArr.length) {
                    map.clear();
                    return;
                }
                int i11 = 0;
                while (i11 < i10 && bArr[i9 + i11] != 61) {
                    i11++;
                }
                String utf = readUTF(bArr, i9, i11);
                if (utf == null) {
                    map.clear();
                    return;
                }
                if (i11 == i10) {
                    map.put(utf, NO_VALUE);
                } else {
                    int i12 = i11 + 1;
                    int i13 = i10 - i12;
                    byte[] bArr2 = new byte[i13];
                    System.arraycopy(bArr, i9 + i12, bArr2, 0, i13);
                    map.put(utf, bArr2);
                }
                i8 = i7;
            }
        }
    }

    public static String readUTF(byte[] bArr) {
        return readUTF(bArr, 0, bArr.length);
    }

    public static byte[] textFromProperties(Map<String, ?> map) {
        byte[] byteArray = null;
        if (map != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(256);
                for (Map.Entry<String, ?> entry : map.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(100);
                    writeUTF(byteArrayOutputStream2, key);
                    if (value != null) {
                        if (value instanceof String) {
                            byteArrayOutputStream2.write(61);
                            writeUTF(byteArrayOutputStream2, (String) value);
                        } else {
                            if (!(value instanceof byte[])) {
                                throw new IllegalArgumentException("Invalid property value: " + value);
                            }
                            byte[] bArr = (byte[]) value;
                            if (bArr.length > 0) {
                                byteArrayOutputStream2.write(61);
                                byteArrayOutputStream2.write(bArr, 0, bArr.length);
                            } else {
                                value = null;
                            }
                        }
                    }
                    byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                    if (byteArray2.length > 255) {
                        a aVar = logger;
                        StringBuilder sb = new StringBuilder();
                        sb.append(key);
                        sb.append(value == null ? "" : ContainerUtils.KEY_VALUE_DELIMITER + value);
                        aVar.j("Cannot have individual values larger that 255 chars. Offending value: {}", sb.toString());
                        return EMPTY_TXT;
                    }
                    byteArrayOutputStream.write((byte) byteArray2.length);
                    byteArrayOutputStream.write(byteArray2, 0, byteArray2.length);
                }
                byteArray = byteArrayOutputStream.toByteArray();
            } catch (IOException e7) {
                throw new RuntimeException("unexpected exception: " + e7);
            }
        }
        return (byteArray == null || byteArray.length <= 0) ? EMPTY_TXT : byteArray;
    }

    public static void writeUTF(OutputStream outputStream, String str) throws IOException {
        outputStream.write(str.getBytes(CHARSET_UTF_8));
    }

    public static String readUTF(byte[] bArr, int i7, int i8) {
        return new String(bArr, i7, i8, CHARSET_UTF_8);
    }
}
