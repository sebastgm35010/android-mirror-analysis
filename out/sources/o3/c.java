package o3;

import com.google.gson.Gson;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static byte[] f59096a;

    private static Date a(Date date, long j7) {
        return new Date(date.getTime() + (j7 * 86400000));
    }

    private static String b(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        return simpleDateFormat.format(a(simpleDateFormat.parse("2020-01-01"), m(str)));
    }

    public static q3.g c(byte[] bArr) {
        f59096a = bArr;
        try {
            com.google.android.libraries.navigation.internal.zi.q.a(new Gson().fromJson(h(), q3.g.class));
            return null;
        } catch (Exception e7) {
            t3.h.b(e7.getMessage());
            return null;
        }
    }

    private static int d(int i7) {
        return f59096a[i7] & 255;
    }

    public static String e(byte[] bArr) {
        f59096a = bArr;
        return h();
    }

    private static q3.h f(String str) {
        q3.h hVar = new q3.h();
        String strSubstring = str.substring(0, 4);
        String strSubstring2 = str.substring(4, 8);
        try {
            hVar.a(b(strSubstring));
            hVar.b(m(strSubstring2));
        } catch (ParseException e7) {
            e7.printStackTrace();
        }
        return hVar;
    }

    private static int g(int i7) {
        return (d(i7 + 3) << 24) | d(i7) | (d(i7 + 1) << 8) | (d(i7 + 2) << 16);
    }

    private static String h() {
        byte[] bArr = f59096a;
        return new String(bArr, 0, bArr.length, StandardCharsets.UTF_8);
    }

    private static int i() {
        return f59096a.length;
    }

    public static String j(byte[] bArr) {
        f59096a = bArr;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i7 = 0;
        while (i7 < i()) {
            int i8 = i7 + 1;
            sb.append(String.format("%02X", Integer.valueOf(d(i7))));
            if (i8 % 4 == 0 && i8 >= 4) {
                arrayList.add(f(sb.toString()));
                sb = new StringBuilder();
            }
            i7 = i8;
        }
        return new Gson().toJson(arrayList);
    }

    public static HashMap k(byte[] bArr) {
        t3.h.a("receiveData" + Arrays.toString(bArr));
        f59096a = bArr;
        HashMap map = new HashMap();
        int i7 = i();
        int i8 = 0;
        while (i8 < i7) {
            int i9 = i8 + 1;
            byte bD = (byte) d(i8);
            switch (bD) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 12:
                case 13:
                case 15:
                case 16:
                case 17:
                case 28:
                case 30:
                case 32:
                    map.put(Byte.valueOf(bD), Integer.valueOf(l(i9)));
                    i8 += 3;
                    break;
                case 5:
                case 10:
                case 11:
                case 14:
                    map.put(Byte.valueOf(bD), Integer.valueOf(g(i9)));
                    i8 += 5;
                    break;
                case 6:
                case 7:
                case 8:
                case 9:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 31:
                    i8 += 2;
                    map.put(Byte.valueOf(bD), Integer.valueOf(d(i9)));
                    break;
                case 26:
                case 27:
                case 29:
                default:
                    i8 = i9;
                    break;
            }
        }
        return map;
    }

    private static int l(int i7) {
        return (d(i7 + 1) << 8) | d(i7);
    }

    private static long m(String str) {
        return Long.parseLong(str, 16);
    }
}
