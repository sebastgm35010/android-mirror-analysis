package com.huawei.hms.scankit.util;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.huawei.hms.framework.common.SystemPropUtils;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.hmsscankit.ScanUtil;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.ml.scan.HmsScanBase;
import com.mapbox.api.geocoding.v6.models.V6Worldview;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Locale;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.RomUtils;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f44678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f44679b;

    public static boolean a(int[][] iArr, int i7) {
        return i7 >= 0 && i7 < iArr.length;
    }

    public static int b(int i7) {
        if (i7 == 0) {
            return 0;
        }
        if (i7 == HmsScanBase.QRCODE_SCAN_TYPE) {
            return 256;
        }
        if (i7 == HmsScanBase.AZTEC_SCAN_TYPE) {
            return 4096;
        }
        if (i7 == HmsScanBase.DATAMATRIX_SCAN_TYPE) {
            return 16;
        }
        if (i7 == HmsScanBase.PDF417_SCAN_TYPE) {
            return 2048;
        }
        if (i7 == HmsScanBase.CODE39_SCAN_TYPE) {
            return 2;
        }
        if (i7 == HmsScanBase.CODE93_SCAN_TYPE) {
            return 4;
        }
        if (i7 == HmsScanBase.CODE128_SCAN_TYPE) {
            return 1;
        }
        if (i7 == HmsScanBase.EAN13_SCAN_TYPE) {
            return 32;
        }
        if (i7 == HmsScanBase.EAN8_SCAN_TYPE) {
            return 64;
        }
        if (i7 == HmsScanBase.ITF14_SCAN_TYPE) {
            return 128;
        }
        if (i7 == HmsScanBase.UPCCODE_A_SCAN_TYPE) {
            return 512;
        }
        if (i7 == HmsScanBase.UPCCODE_E_SCAN_TYPE) {
            return 1024;
        }
        if (i7 == HmsScanBase.CODABAR_SCAN_TYPE) {
            return 8;
        }
        return i7;
    }

    public static int c(Context context) {
        int identifier;
        if (context.getResources() == null || (identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android")) <= 0) {
            return 0;
        }
        return context.getResources().getDimensionPixelSize(identifier);
    }

    public static boolean d(Context context) {
        String string = context.getResources().getConfiguration().toString();
        return string.contains("hwMultiwindow-magic") || string.contains("hw-magic-windows");
    }

    private static String e() {
        String str = Build.BRAND;
        if (TextUtils.isEmpty(str) || str.equalsIgnoreCase("HUAWEI")) {
            return "navigationbar_is_min";
        }
        if (str.equalsIgnoreCase("XIAOMI")) {
            return "force_fsg_nav_bar";
        }
        return (str.equalsIgnoreCase(RomUtils.ROM_VIVO) || str.equalsIgnoreCase(RomUtils.ROM_OPPO)) ? "navigation_gesture_on" : "navigationbar_is_min";
    }

    public static boolean f(Context context) {
        try {
            return "CN".equalsIgnoreCase(SystemPropUtils.getProperty("get", "ro.hw.country", "android.os.SystemProperties", GrsBaseInfo.CountryCodeSource.UNKNOWN));
        } catch (RuntimeException | Exception unused) {
            return false;
        }
    }

    public static boolean g(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return Math.sqrt(Math.pow((double) (((float) displayMetrics.widthPixels) / displayMetrics.xdpi), 2.0d) + Math.pow((double) (((float) displayMetrics.heightPixels) / displayMetrics.ydpi), 2.0d)) >= 5.5d;
    }

    public static boolean h(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return Math.sqrt(Math.pow((double) (((float) displayMetrics.widthPixels) / displayMetrics.xdpi), 2.0d) + Math.pow((double) (((float) displayMetrics.heightPixels) / displayMetrics.ydpi), 2.0d)) >= 8.0d && ((float) displayMetrics.widthPixels) / ((float) displayMetrics.heightPixels) > 1.3f;
    }

    public static boolean i(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return Math.sqrt(Math.pow((double) (((float) displayMetrics.widthPixels) / displayMetrics.xdpi), 2.0d) + Math.pow((double) (((float) displayMetrics.heightPixels) / displayMetrics.ydpi), 2.0d)) >= 7.0d;
    }

    public static boolean j(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), e(), 0) == 0;
    }

    public static boolean a(int[] iArr, int i7) {
        return i7 >= 0 && i7 < iArr.length;
    }

    public static boolean a(byte[] bArr, int i7) {
        return i7 >= 0 && i7 < bArr.length;
    }

    public static boolean d() {
        String str = Build.BRAND;
        return str != null && str.toLowerCase().equals("samsung");
    }

    public static boolean a(byte[][] bArr, int i7) {
        return i7 >= 0 && i7 < bArr.length;
    }

    public static boolean c() {
        try {
            return "-1".equalsIgnoreCase(SystemPropUtils.getProperty("get", "sys.hw_multiwin_for_camera", "android.os.SystemProperties", GrsBaseInfo.CountryCodeSource.UNKNOWN));
        } catch (RuntimeException | Exception unused) {
            return false;
        }
    }

    public static boolean a(String[] strArr, int i7) {
        return i7 >= 0 && i7 < strArr.length;
    }

    public static boolean a(float[] fArr, int i7) {
        return i7 >= 0 && i7 < fArr.length;
    }

    public static boolean c(Activity activity) {
        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        return rotation == 0 || rotation == 2;
    }

    public static HmsScan[] a(HmsScan[] hmsScanArr) {
        if (hmsScanArr != null && hmsScanArr.length != 0) {
            for (HmsScan hmsScan : hmsScanArr) {
                if (hmsScan != null) {
                    hmsScan.scanType = b(hmsScan.scanType);
                }
            }
        }
        return hmsScanArr;
    }

    public static boolean e(Context context) {
        return (context instanceof Activity) && ((Activity) context).isInMultiWindowMode();
    }

    public static int a(int i7) {
        if (i7 <= 0 || i7 >= 8192) {
            return 0;
        }
        if (((i7 - 1) & i7) == 0) {
            return i7;
        }
        int i8 = HmsScanBase.AZTEC_SCAN_TYPE;
        int iB = (i7 & i8) != 0 ? b(i8) : 0;
        int i9 = HmsScanBase.CODABAR_SCAN_TYPE;
        if ((i7 & i9) != 0) {
            iB |= b(i9);
        }
        int i10 = HmsScanBase.CODE39_SCAN_TYPE;
        if ((i7 & i10) != 0) {
            iB |= b(i10);
        }
        int i11 = HmsScanBase.CODE93_SCAN_TYPE;
        if ((i7 & i11) != 0) {
            iB |= b(i11);
        }
        int i12 = HmsScanBase.CODE128_SCAN_TYPE;
        if ((i7 & i12) != 0) {
            iB |= b(i12);
        }
        int i13 = HmsScanBase.DATAMATRIX_SCAN_TYPE;
        if ((i7 & i13) != 0) {
            iB |= b(i13);
        }
        int i14 = HmsScanBase.EAN8_SCAN_TYPE;
        if ((i7 & i14) != 0) {
            iB |= b(i14);
        }
        int i15 = HmsScanBase.EAN13_SCAN_TYPE;
        if ((i7 & i15) != 0) {
            iB |= b(i15);
        }
        int i16 = HmsScanBase.QRCODE_SCAN_TYPE;
        if ((i7 & i16) != 0) {
            iB |= b(i16);
        }
        int i17 = HmsScanBase.ITF14_SCAN_TYPE;
        if ((i7 & i17) != 0) {
            iB |= b(i17);
        }
        int i18 = HmsScanBase.PDF417_SCAN_TYPE;
        if ((i7 & i18) != 0) {
            iB |= b(i18);
        }
        int i19 = HmsScanBase.UPCCODE_A_SCAN_TYPE;
        if ((i7 & i19) != 0) {
            iB |= b(i19);
        }
        int i20 = HmsScanBase.UPCCODE_E_SCAN_TYPE;
        return (i7 & i20) != 0 ? iB | b(i20) : iB;
    }

    public static boolean b(Activity activity) {
        return a(activity) == 102;
    }

    public static boolean b(Context context) {
        if (a(context) && TextUtils.isEmpty(f44679b)) {
            f44679b = context.getSharedPreferences("scanExt", 0).getString("scanExt", "unSet");
        }
        return "forbid".equals(f44679b);
    }

    private static String b(Context context, Intent intent) {
        Uri data = new Intent(intent).getData();
        if (DocumentsContract.isDocumentUri(context, data)) {
            String documentId = DocumentsContract.getDocumentId(data);
            if ("com.android.providers.media.documents".equals(data.getAuthority())) {
                return a(context, MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "_id=" + documentId.split(":")[1]);
            }
            if (!"com.android.providers.downloads.documents".equals(data.getAuthority())) {
                return null;
            }
            try {
                return a(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.parseLong(documentId)), (String) null);
            } catch (NumberFormatException unused) {
                a.b("ScankitUtils", "NumberFormatException in withAppendedId");
                return null;
            } catch (Exception unused2) {
                a.b("ScankitUtils", "Exception in withAppendedId");
                return null;
            }
        }
        if ("content".equalsIgnoreCase(data.getScheme())) {
            return a(context, data, (String) null);
        }
        return null;
    }

    public static boolean b() {
        return V6Worldview.ARGENTINA.equals(Locale.getDefault().getLanguage()) || "ur".equals(Locale.getDefault().getLanguage()) || "ug".equals(Locale.getDefault().getLanguage()) || "iw".equals(Locale.getDefault().getLanguage()) || "fa".equals(Locale.getDefault().getLanguage());
    }

    public static Bitmap a(Bitmap bitmap, int i7, int i8) {
        if (bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            return null;
        }
        return a(bitmap, i7 / bitmap.getWidth(), i8 / bitmap.getHeight());
    }

    public static Bitmap a(Bitmap bitmap, float f7, float f8) {
        if (f7 <= 0.0f || f8 <= 0.0f) {
            return null;
        }
        float f9 = 1.0f / f7;
        float f10 = 1.0f / f8;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i7 = (int) (width * f7);
        int i8 = (int) (height * f8);
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int[] iArr2 = new int[i7 * i8];
        for (int i9 = 0; i9 < i8; i9++) {
            for (int i10 = 0; i10 < i7; i10++) {
                iArr2[(i9 * i7) + i10] = iArr[(((int) (i9 * f10)) * width) + ((int) (i10 * f9))];
            }
        }
        Log.d(">>>", "dstPixels:" + i7 + " x " + i8);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArr2, 0, i7, 0, 0, i7, i8);
        return bitmapCreateBitmap;
    }

    public static int a(Context context, String str) {
        return context.checkPermission(str, Process.myPid(), Process.myUid()) == -1 ? -1 : 0;
    }

    public static String a(String str) {
        return AppOpsManager.permissionToOp(str);
    }

    public static ResolveInfo a(Intent intent, String str, Activity activity) {
        intent.setPackage(str);
        List<ResolveInfo> listQueryIntentActivities = activity.getPackageManager().queryIntentActivities(intent, 0);
        if (listQueryIntentActivities.isEmpty()) {
            return null;
        }
        return listQueryIntentActivities.get(0);
    }

    public static boolean a(String str, Activity activity) {
        PackageInfo packageInfo;
        try {
            packageInfo = activity.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            a.c("Utils", "NameNotFoundException Exception");
            packageInfo = null;
        }
        if (packageInfo == null) {
            return false;
        }
        int i7 = packageInfo.applicationInfo.flags;
        return ((i7 & 1) == 1) || ((i7 & 128) == 1);
    }

    public static boolean a() {
        try {
            return "-1".equalsIgnoreCase(SystemPropUtils.getProperty("get", "sys.multiwin_for_camera", "android.os.SystemProperties", GrsBaseInfo.CountryCodeSource.UNKNOWN));
        } catch (RuntimeException | Exception unused) {
            return false;
        }
    }

    public static int a(Activity activity) {
        try {
            Class<?> cls = Class.forName("com.huawei.android.app.ActivityManagerEx");
            Method declaredMethod = cls.getDeclaredMethod("getActivityWindowMode", Activity.class);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(cls, activity);
            if (objInvoke == null) {
                return -1;
            }
            return Integer.valueOf(String.valueOf(objInvoke)).intValue();
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | NumberFormatException | InvocationTargetException unused) {
            return -1;
        }
    }

    public static boolean a(Context context) {
        if (TextUtils.isEmpty(f44678a)) {
            try {
                f44678a = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getString("scanExt", "unSet");
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("scanerror", "checkPermission NameNotFoundException");
            } catch (Exception unused2) {
                Log.e("scanerror", "checkPermission Exception");
            }
        }
        return "readUri".equals(f44678a);
    }

    public static Bitmap a(Bitmap bitmap, float f7) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.setRotate(f7, width / 2, height / 2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, false);
        if (!bitmapCreateBitmap.equals(bitmap) && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    public static Bitmap a(Bitmap bitmap, int i7) {
        if (i7 == 0) {
            return a(bitmap, 90.0f);
        }
        if (i7 != 2) {
            return i7 != 3 ? bitmap : a(bitmap, 180.0f);
        }
        return a(bitmap, 270.0f);
    }

    public static Bitmap a(Context context, Intent intent) {
        Bitmap bitmapA;
        Bitmap bitmapCompressBitmap;
        if (!a(context)) {
            String strB = b(context, intent);
            if (TextUtils.isEmpty(strB)) {
                return null;
            }
            if (Build.VERSION.SDK_INT > 28 && context.getApplicationInfo() != null && context.getApplicationInfo().targetSdkVersion > 28) {
                a.a("ScanBitmap", "compressBitmap above android 29");
                bitmapCompressBitmap = ScanUtil.compressBitmapForAndroid29(context, strB);
            } else {
                a.a("ScanBitmap", "compressBitmap below android 29");
                bitmapCompressBitmap = ScanUtil.compressBitmap(context, strB);
            }
            if (bitmapCompressBitmap != null) {
                return bitmapCompressBitmap;
            }
            a.a("ScanBitmap", "compressBitmap above android 29");
            return ScanUtil.compressBitmapForAndroid29(context, strB);
        }
        Uri data = intent.getData();
        if (data == null || (bitmapA = a(context, data)) == null) {
            return null;
        }
        return bitmapA;
    }

    private static String a(Context context, Uri uri, String str) {
        String string = null;
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, str, null, null);
            if (cursorQuery != null) {
                string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndex("_data")) : null;
                cursorQuery.close();
            }
            return string;
        } catch (IllegalStateException unused) {
            a.b("ScankitUtils", "IllegalStateException in getImagePath");
            return null;
        } catch (Exception unused2) {
            a.b("ScankitUtils", "Exception in getImagePath");
            return null;
        }
    }

    public static Bitmap a(Context context, Uri uri) throws Throwable {
        InputStream inputStreamOpenInputStream;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        InputStream inputStream = null;
        try {
            try {
                inputStreamOpenInputStream = context.getApplicationContext().getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream == null) {
                    if (inputStreamOpenInputStream != null) {
                        inputStreamOpenInputStream.close();
                    }
                    return null;
                }
                try {
                    byte[] bArrA = a(inputStreamOpenInputStream);
                    BitmapFactory.decodeByteArray(bArrA, 0, bArrA.length, options);
                    a(context, options);
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrA, 0, bArrA.length, options);
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException unused) {
                        a.b("ScankitUtils", "IOException in getImagePath");
                    }
                    return bitmapDecodeByteArray;
                } catch (IOException unused2) {
                    if (inputStreamOpenInputStream != null) {
                        inputStreamOpenInputStream.close();
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    inputStream = inputStreamOpenInputStream;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused3) {
                            a.b("ScankitUtils", "IOException in getImagePath");
                        }
                    }
                    throw th;
                }
            } catch (IOException unused4) {
                a.b("ScankitUtils", "IOException in getImagePath");
            }
        } catch (IOException unused5) {
            inputStreamOpenInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static byte[] a(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i7 = inputStream.read(bArr);
            if (i7 != -1) {
                byteArrayOutputStream.write(bArr, 0, i7);
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            }
        }
    }

    private static void a(Context context, BitmapFactory.Options options) {
        boolean z6;
        int i7 = options.outWidth;
        int i8 = options.outHeight;
        if (i7 == 0 || i8 == 0) {
            return;
        }
        if (i7 > i8) {
            i7 = i8;
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(EasyDriveProp.ACTIVITY);
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            z6 = ((double) memoryInfo.totalMem) / Math.pow(1024.0d, 3.0d) < 5.5d;
        } catch (NullPointerException unused) {
            a.b("exception", "NullPointerException");
        } catch (Exception unused2) {
            a.b("exception", "Exception");
        }
        int i9 = z6 ? 1200 : 3000;
        options.inSampleSize = i7 > i9 ? Math.round(i7 / i9) : 1;
        options.inJustDecodeBounds = false;
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        options.inPurgeable = true;
        options.inInputShareable = true;
    }
}
