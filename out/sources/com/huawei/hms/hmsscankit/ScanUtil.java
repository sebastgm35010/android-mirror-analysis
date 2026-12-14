package com.huawei.hms.hmsscankit;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import com.huawei.hms.ml.scan.HmsBuildBitmapOption;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.ml.scan.HmsScanAnalyzerOptions;
import com.huawei.hms.ml.scan.HmsScanBase;
import com.huawei.hms.mlsdk.common.MLFrame;
import com.huawei.hms.scankit.p.Ob;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes5.dex */
public class ScanUtil {
    public static final int CAMERA_ININT_ERROR = -1000;
    static final String CONTEXT_METHOD = "initializeModule";
    static final String CONTEXT_PATH = "com.huawei.hms.feature.DynamicModuleInitializer";
    static final String CREATOR_PATH = "com.huawei.hms.scankit.Creator";
    public static final int ERROR_NO_CAMERA_PERMISSION = 1;
    public static final int ERROR_NO_READ_PERMISSION = 2;
    private static final int MAX_BITMAP_SIZE = 52428800;
    static final String MODULE_SCANKIT = "huawei_module_scankit";
    static final String MODULE_SCANKIT_LOCAL = "huawei_module_scankit_local";
    public static final String RESULT = "SCAN_RESULT";
    public static final int SUCCESS = 0;

    public static Bitmap buildBitmap(String str, int i7, int i8, int i9, HmsBuildBitmapOption hmsBuildBitmapOption) throws WriterException {
        return new Ob().a(str, i7, i8, i9, hmsBuildBitmapOption);
    }

    public static Bitmap compressBitmap(Context context, String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        dealBitmapFactoryOption(context, options);
        return BitmapFactory.decodeFile(str, options);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0039 A[Catch: all -> 0x0036, Exception -> 0x0063, NullPointerException -> 0x006d, TryCatch #4 {all -> 0x0036, blocks: (B:7:0x001f, B:9:0x0025, B:12:0x0039, B:14:0x0044, B:16:0x004b, B:24:0x0063, B:30:0x006f), top: B:46:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x0044 A[Catch: all -> 0x0036, Exception -> 0x0063, NullPointerException -> 0x006d, TRY_LEAVE, TryCatch #4 {all -> 0x0036, blocks: (B:7:0x001f, B:9:0x0025, B:12:0x0039, B:14:0x0044, B:16:0x004b, B:24:0x0063, B:30:0x006f), top: B:46:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0037: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:56), block:B:11:0x0037 */
    public static Bitmap compressBitmapForAndroid29(Context context, String str) {
        Cursor cursorQuery;
        Cursor cursor;
        Uri uriWithAppendedPath = null;
        uriWithAppendedPath = null;
        uriWithAppendedPath = null;
        uriWithAppendedPath = null;
        uriWithAppendedPath = null;
        uriWithAppendedPath = null;
        Cursor cursor2 = null;
        try {
            try {
                try {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    cursorQuery = contentResolver.query(uri, new String[]{"_id"}, "_data=?", new String[]{str}, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                uriWithAppendedPath = Uri.withAppendedPath(uri, String.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex("_id"))));
                            } else if (new File(str).exists()) {
                                ContentValues contentValues = new ContentValues();
                                contentValues.put("_data", str);
                                uriWithAppendedPath = context.getContentResolver().insert(uri, contentValues);
                            }
                            if (cursorQuery != null) {
                                try {
                                    cursorQuery.close();
                                } catch (Exception unused) {
                                    com.huawei.hms.scankit.util.a.b("exception", "Exception");
                                }
                            }
                        } catch (NullPointerException unused2) {
                            com.huawei.hms.scankit.util.a.b("exception", "NullPointerException");
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                        } catch (Exception unused3) {
                            com.huawei.hms.scankit.util.a.b("exception", "Exception");
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                        }
                    } else {
                        if (new File(str).exists()) {
                            ContentValues contentValues2 = new ContentValues();
                            contentValues2.put("_data", str);
                            uriWithAppendedPath = context.getContentResolver().insert(uri, contentValues2);
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        try {
                            cursor2.close();
                        } catch (Exception unused4) {
                            com.huawei.hms.scankit.util.a.b("exception", "Exception");
                        }
                    }
                    throw th;
                }
            } catch (NullPointerException unused5) {
                cursorQuery = null;
            } catch (Exception unused6) {
                cursorQuery = null;
            } catch (Throwable th2) {
                th = th2;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (Exception unused7) {
            com.huawei.hms.scankit.util.a.b("exception", "Exception");
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        getBitmapFromUri(context, uriWithAppendedPath, options);
        dealBitmapFactoryOption(context, options);
        return getBitmapFromUri(context, uriWithAppendedPath, options);
    }

    private static void dealBitmapFactoryOption(Context context, BitmapFactory.Options options) {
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
            com.huawei.hms.scankit.util.a.b("exception", "NullPointerException");
        } catch (Exception unused2) {
            com.huawei.hms.scankit.util.a.b("exception", "Exception");
        }
        int i9 = z6 ? 1200 : 3000;
        options.inSampleSize = i7 > i9 ? Math.round(i7 / i9) : 1;
        options.inJustDecodeBounds = false;
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        options.inPurgeable = true;
        options.inInputShareable = true;
    }

    public static HmsScan[] decodeWithBitmap(Context context, Bitmap bitmap, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        if (bitmap != null && bitmap.getWidth() * bitmap.getHeight() <= MAX_BITMAP_SIZE) {
            return g.a(context, bitmap, hmsScanAnalyzerOptions);
        }
        if (bitmap != null) {
            com.huawei.hms.scankit.util.a.d("ScanUtil", "input image is too large:" + bitmap.getWidth());
        }
        return new HmsScan[0];
    }

    public static HmsScan[] detectForHmsDector(Context context, MLFrame mLFrame, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        return b.a(context, mLFrame, hmsScanAnalyzerOptions);
    }

    private static Bitmap getBitmapFromUri(Context context, Uri uri, BitmapFactory.Options options) {
        if (uri == null) {
            com.huawei.hms.scankit.util.a.a("ScanBitmap", "uri == null");
            return null;
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
            parcelFileDescriptorOpenFileDescriptor.close();
            return bitmapDecodeFileDescriptor;
        } catch (FileNotFoundException unused) {
            com.huawei.hms.scankit.util.a.b("exception", "FileNotFoundException");
            return null;
        } catch (IOException unused2) {
            com.huawei.hms.scankit.util.a.b("exception", "IOException");
            return null;
        } catch (Exception unused3) {
            com.huawei.hms.scankit.util.a.b("exception", "Exception");
            return null;
        }
    }

    public static boolean isScanAvailable(Context context) {
        return true;
    }

    public static boolean selfPermissionGranted(Context context, int i7, String str) {
        if (i7 >= 23) {
            if (com.huawei.hms.scankit.util.b.a(str) == null || context.checkSelfPermission(str) == 0) {
                return true;
            }
        } else if (com.huawei.hms.scankit.util.b.a(context, str) == 0) {
            return true;
        }
        return false;
    }

    public static int startScan(Activity activity, int i7, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        int i8;
        try {
            i8 = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 16384).applicationInfo.targetSdkVersion;
        } catch (PackageManager.NameNotFoundException unused) {
            com.huawei.hms.scankit.util.a.b("exception", "NameNotFoundException");
            i8 = 28;
        } catch (RuntimeException unused2) {
            com.huawei.hms.scankit.util.a.b("exception", "RuntimeException");
            i8 = 28;
        }
        if (!selfPermissionGranted(activity, i8, "android.permission.CAMERA")) {
            return 1;
        }
        Intent intent = new Intent(activity, (Class<?>) ScanKitActivity.class);
        if (hmsScanAnalyzerOptions != null) {
            intent.putExtra(HmsScanBase.SCAN_FORMAT_FLAG, hmsScanAnalyzerOptions.mode);
            intent.putExtra(HmsScanBase.SCAN_VIEW_FLAG, hmsScanAnalyzerOptions.viewType);
        }
        activity.startActivityForResult(intent, i7);
        return 0;
    }
}
