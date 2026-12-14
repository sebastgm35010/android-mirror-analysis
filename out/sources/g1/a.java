package g1;

import android.content.Context;
import android.util.SparseArray;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f47639a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SparseArray f47640b = new SparseArray(21000);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static char[] f47641c = {38646, 19968, 20108, 19977, 22235, 20116, 20845, 19971, 20843, 20061};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String[] f47642d = new String[0];

    public static String a(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (char c7 : str.toCharArray()) {
            if (c7 > 128) {
                String[] strArrC = c(c7);
                if (strArrC != null) {
                    stringBuffer.append(strArrC[0].charAt(0));
                }
            } else {
                stringBuffer.append(c7);
            }
        }
        return stringBuffer.toString().replaceAll("\\W", "").trim();
    }

    private static synchronized void b(Context context) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open("unicode_to_hanyu_pinyin.txt")));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (line.length() > 0) {
                        int i7 = Integer.parseInt(line.substring(0, 4), 16);
                        sb.setLength(0);
                        ArrayList arrayList = new ArrayList(8);
                        int length = line.length();
                        for (int i8 = 6; i8 < length; i8++) {
                            char cCharAt = line.charAt(i8);
                            if (cCharAt == ',' || cCharAt == ')') {
                                String string = sb.toString();
                                if (!arrayList.contains(string)) {
                                    arrayList.add(string);
                                }
                                sb.setLength(0);
                            } else if (!Character.isDigit(cCharAt)) {
                                sb.append(cCharAt);
                            }
                        }
                        f47640b.append(i7, (String[]) arrayList.toArray(f47642d));
                    }
                }
                bufferedReader.close();
                L.d(f47639a, "load pinyin dic cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            L.e(f47639a, th3);
        }
    }

    public static synchronized String[] c(char c7) {
        SparseArray sparseArray;
        try {
            sparseArray = f47640b;
            if (sparseArray.size() == 0) {
                b(x.a());
            }
        } catch (Throwable th) {
            throw th;
        }
        return (String[]) sparseArray.get(c7);
    }
}
