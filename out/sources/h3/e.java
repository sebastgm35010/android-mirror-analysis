package h3;

import android.text.TextUtils;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.google.map.R;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static DecimalFormat f47799a = new DecimalFormat("0.0");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static DecimalFormat f47800b = new DecimalFormat("0");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final DecimalFormat f47801c = new DecimalFormat("0.0");

    public static String a(int i7) {
        return new SimpleDateFormat("HH:mm", Locale.getDefault()).format(Long.valueOf((((long) i7) * 1000) + System.currentTimeMillis()));
    }

    public static synchronized String b(int i7) {
        StringBuilder sb;
        String string;
        try {
            if (i7 < 1000) {
                sb = new StringBuilder();
                sb.append(i7);
                sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                sb.append(x.a().getString(R.string.metre));
            } else if (i7 < 100000) {
                String str = f47799a.format(((double) (i7 - (i7 % 100))) / 1000.0d);
                int iLastIndexOf = str.lastIndexOf(".0");
                if (iLastIndexOf != -1) {
                    string = str.substring(0, iLastIndexOf) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + x.a().getString(R.string.distance);
                } else {
                    sb = new StringBuilder();
                    sb.append(str);
                    sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                    sb.append(x.a().getString(R.string.distance));
                }
            } else {
                sb = new StringBuilder();
                sb.append(f47800b.format(((double) i7) / 1000.0d));
                sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                sb.append(x.a().getString(R.string.distance));
            }
            string = sb.toString();
        } catch (Throwable th) {
            throw th;
        }
        return string;
    }

    public static String c(long j7) {
        StringBuilder sb;
        int iE = e(j7);
        int iF = f(j7);
        String string = "";
        if (iE != 0) {
            string = "" + iE + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + x.a().getString(R.string.material_timepicker_hour);
        }
        if (iF != 0) {
            if (iE != 0) {
                sb = new StringBuilder();
                sb.append(string);
                sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            } else {
                sb = new StringBuilder();
                sb.append(string);
            }
            sb.append(iF);
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb.append(x.a().getString(R.string.material_timepicker_minute));
            string = sb.toString();
        }
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        return MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + x.a().getString(R.string.material_timepicker_minute);
    }

    public static String d(long j7) {
        StringBuilder sb;
        int iE = e(j7);
        int iF = f(j7);
        String string = "";
        if (iE != 0) {
            string = "" + iE;
        }
        if (iF != 0) {
            if (iE != 0) {
                sb = new StringBuilder();
                sb.append(string);
                string = ":";
            } else {
                sb = new StringBuilder();
            }
            sb.append(string);
            sb.append(iF);
            string = sb.toString();
        }
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        return string + 1;
    }

    private static int e(long j7) {
        return (int) (j7 / 3600);
    }

    private static int f(long j7) {
        long jRound = Math.round((j7 % 3600) / 60.0d);
        L.d("MapUtil", "second:" + jRound);
        return (int) jRound;
    }

    public static boolean g() {
        return b3.a.r() != null && b3.a.r().l() > 0 && b3.a.r().o() > 0 && b3.a.r().h() && ((double) b3.a.r().l()) / ((double) b3.a.r().o()) >= 0.75d;
    }

    public static boolean h(long j7) {
        return e(j7) > 0;
    }
}
