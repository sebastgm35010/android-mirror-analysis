package net.easyconn.carman.utils;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Looper;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.Target;
import com.mapbox.api.geocoding.v6.models.V6Worldview;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
public class GeneralUtil {
    public static final String TAG = "GeneralUtil";
    private static Pattern geoPattern = Pattern.compile("geo:(.*)\\?");
    private static Pattern geoPattern2 = Pattern.compile("geo:(.*)");
    private static Pattern AddressPattern = Pattern.compile("\\((.*)\\)");

    public static Bitmap drawableToBitmap(@NonNull Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static int getAge(@NonNull String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split("-");
                if (strArrSplit.length > 2 && !"0000".equals(strArrSplit[0])) {
                    int i7 = Integer.parseInt(strArrSplit[0]);
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(new Date());
                    return calendar.get(1) - i7;
                }
            }
        } catch (NumberFormatException e7) {
            L.e(TAG, e7);
        }
        return 0;
    }

    public static String getFormatString(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Application applicationA = net.easyconn.carman.common.base.x.a();
        net.easyconn.carman.sdk_communication.h0.k(applicationA).m();
        String string = applicationA.getString(net.easyconn.carman.common.R.string.placeholder_device);
        String string2 = applicationA.getString(net.easyconn.carman.common.R.string.label_car_display);
        if (Config.isSdk()) {
            L.d(TAG, "getFormatString sdk getProjectType: " + m2.e.h().m());
            if (m2.e.h().m() == net.easyconn.carman.common.base.h1.VIRTUAL_MAP.f()) {
                string2 = applicationA.getString(net.easyconn.carman.common.R.string.label_instrument);
            }
        }
        return str.replace(string, string2);
    }

    public static Spanned getHeightLightText(@NonNull String str, @NonNull String str2, int i7) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return Html.fromHtml(str2.replace(str, "<font color='" + i7 + "'>" + str + "</font>"));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static String getSystemProperty(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
            try {
                try {
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    try {
                        bufferedReader.close();
                    } catch (Exception unused) {
                        L.e(TAG, "Exception while closing InputStream");
                    }
                    return line;
                } catch (Exception unused2) {
                    L.e(TAG, "Unable to read sysprop " + str);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception unused3) {
                            L.e(TAG, "Exception while closing InputStream");
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Exception unused4) {
                        L.e(TAG, "Exception while closing InputStream");
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedReader2 != null) {
                bufferedReader2.close();
            }
            throw th;
        }
    }

    public static String getThirdGeoAddress(@NonNull Uri uri) {
        Matcher matcher = AddressPattern.matcher(uri.toString());
        if (!matcher.find()) {
            return null;
        }
        String strGroup = matcher.group(1);
        if (TextUtils.isEmpty(strGroup)) {
            return null;
        }
        return strGroup;
    }

    public static double[] getThirdGeoPoint(@NonNull Uri uri) {
        try {
            Matcher matcher = geoPattern.matcher(uri.toString());
            if (matcher.find()) {
                String strGroup = matcher.group(1);
                if (TextUtils.isEmpty(strGroup)) {
                    return null;
                }
                String[] strArrSplit = strGroup.split(",");
                if (strArrSplit.length == 2) {
                    return new double[]{Double.parseDouble(strArrSplit[0]), Double.parseDouble(strArrSplit[1])};
                }
                return null;
            }
            Matcher matcher2 = geoPattern2.matcher(uri.toString());
            if (!matcher2.find()) {
                return null;
            }
            String strGroup2 = matcher2.group(1);
            if (TextUtils.isEmpty(strGroup2)) {
                return null;
            }
            String[] strArrSplit2 = strGroup2.split(",");
            if (strArrSplit2.length == 2) {
                return new double[]{Double.parseDouble(strArrSplit2[0]), Double.parseDouble(strArrSplit2[1])};
            }
            return null;
        } catch (NumberFormatException e7) {
            L.e(TAG, e7);
            return null;
        }
    }

    public static boolean isCoordinateValid(double d7, double d8) {
        return d7 != 0.0d && d8 != 0.0d && d8 <= 180.0d && d8 >= -180.0d && d7 <= 90.0d && d7 >= -90.0d;
    }

    public static boolean isGpsPermissionOk(@Nullable Context context) {
        if (context != null) {
            try {
                return context.checkCallingOrSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0 && context.checkCallingOrSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0;
            } catch (Exception e7) {
                L.e(TAG, e7);
            }
        }
        return false;
    }

    public static boolean isNetworkConnectToast(@NonNull Context context) {
        if (NetUtils.isOpenNetWork(context)) {
            return true;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            l2.i0.b(context, net.easyconn.carman.common.R.string.network_error);
            return false;
        }
        Looper.prepare();
        l2.i0.b(context, net.easyconn.carman.common.R.string.network_error);
        Looper.loop();
        return false;
    }

    public static boolean isZh_CN(@NonNull Context context) {
        Locale locale = context.getResources().getConfiguration().locale;
        if ("zh".equalsIgnoreCase(locale.getLanguage())) {
            return V6Worldview.CHINA.equalsIgnoreCase(locale.getCountry()) || "".equalsIgnoreCase(locale.getCountry());
        }
        return false;
    }

    public static void onClearGlideMemory(Context context) {
        if (context == null) {
            return;
        }
        Glide.get(context).clearMemory();
    }

    public static void onClearTarget(Context context, @Nullable Target target) {
        if (target != null) {
            Glide.with(net.easyconn.carman.common.base.x.a()).clear((Target<?>) target);
        }
    }

    public static String toDBC(@NonNull String str) {
        char[] charArray = str.toCharArray();
        for (int i7 = 0; i7 < charArray.length; i7++) {
            char c7 = charArray[i7];
            if (c7 == 12288) {
                charArray[i7] = ' ';
            } else if (c7 > 65280 && c7 < 65375) {
                charArray[i7] = (char) (c7 - 65248);
            }
        }
        return new String(charArray);
    }

    public int dip2px(@NonNull Context context, float f7) {
        return (int) ((f7 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public int px2dip(@NonNull Context context, float f7) {
        return (int) ((f7 / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public int sp2px(@NonNull Context context, float f7) {
        return (int) ((f7 * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public static String getFormatString(String str, Context context) {
        if (!TextUtils.isEmpty(str) && context != null) {
            String string = context.getString(net.easyconn.carman.common.R.string.placeholder_device);
            String string2 = context.getString(net.easyconn.carman.common.R.string.label_car_display);
            if (Config.isSdk()) {
                L.d(TAG, "getFormatString sdk getProjectType: " + m2.e.h().m());
                if (m2.e.h().m() == net.easyconn.carman.common.base.h1.VIRTUAL_MAP.f()) {
                    string2 = context.getString(net.easyconn.carman.common.R.string.label_instrument);
                }
            }
            return str.replace(string, string2);
        }
        return "";
    }
}
