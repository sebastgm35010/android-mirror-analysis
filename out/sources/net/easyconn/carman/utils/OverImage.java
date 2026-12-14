package net.easyconn.carman.utils;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.annotation.RequiresApi;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import net.easyconn.carman.view.cover.H5PersonalNormalWebCover;

/* JADX INFO: loaded from: classes8.dex */
public class OverImage {
    private static final String TAG = "SendEmptyImage";

    @RequiresApi(api = 17)
    public static Bitmap createSafeDriveImg(Context context) {
        String str = context.getString(net.easyconn.carman.common.R.string.safe_drive_line1) + "\n" + GeneralUtil.getFormatString(context.getString(net.easyconn.carman.common.R.string.safe_drive_line2));
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        float f7 = context.getResources().getDisplayMetrics().density;
        Bitmap bitmapG = net.easyconn.carman.common.h.g(displayMetrics, 1080, 1080);
        Canvas canvas = new Canvas(bitmapG);
        Rect rect = new Rect(0, 0, 1080, 1080);
        Paint paint = new Paint(1);
        canvas.drawRect(rect, paint);
        paint.setColor(-1);
        TextPaint textPaint = new TextPaint();
        textPaint.setColor(-1);
        textPaint.setTextSize(f7 * 20.0f);
        StaticLayout staticLayout = new StaticLayout(str, textPaint, bitmapG.getWidth(), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        canvas.translate((bitmapG.getWidth() - staticLayout.getWidth()) / 2, (bitmapG.getHeight() - staticLayout.getHeight()) / 2);
        staticLayout.draw(canvas);
        return bitmapG;
    }

    private static void mkdir(String str) {
        L.d(TAG, "mkdir path = " + str);
        String[] strArrSplit = str.split(File.separator);
        StringBuilder sb = new StringBuilder();
        for (int i7 = 1; i7 < strArrSplit.length; i7++) {
            sb.append(File.separator);
            sb.append(strArrSplit[i7]);
            File file = new File(strArrSplit[0] + ((Object) sb));
            if (!file.exists()) {
                L.d(TAG, "newF.mkdirs() = " + file.mkdirs());
            }
        }
    }

    public static boolean saveBitmap(Context context, Bitmap bitmap) {
        return Build.VERSION.SDK_INT >= 29 ? saveBitmapHigherQ(context, bitmap) : saveBitmapUnderQ(context, bitmap);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ee A[Catch: all -> 0x00dc, TRY_LEAVE, TryCatch #6 {all -> 0x00dc, blocks: (B:8:0x00b8, B:24:0x00e9, B:26:0x00ee), top: B:39:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @RequiresApi(api = 29)
    private static boolean saveBitmapHigherQ(Context context, Bitmap bitmap) throws Throwable {
        Uri uriInsert;
        OutputStream outputStreamOpenOutputStream;
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getPath());
        String str = File.separator;
        sb.append(str);
        sb.append("Screenshots");
        String string = sb.toString();
        mkdir(string);
        String str2 = System.currentTimeMillis() + "qrcode";
        L.d(TAG, "saveBitmapHigherQ: filePath = " + (string + str + str2 + ".jpg"));
        ContentValues contentValues = new ContentValues();
        contentValues.put(H5PersonalNormalWebCover.KEY_TITLE, str2);
        contentValues.put("_display_name", str2);
        contentValues.put("mime_type", "image/JPEG");
        contentValues.put("datetaken", str2);
        contentValues.put("relative_path", Environment.DIRECTORY_DCIM + str + "Screenshots");
        ContentResolver contentResolver = context.getContentResolver();
        OutputStream outputStream = null;
        try {
            try {
                uriInsert = context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                try {
                    if (TextUtils.isEmpty(uriInsert.toString())) {
                        return false;
                    }
                    outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                    try {
                        try {
                            contentResolver.update(uriInsert, contentValues, null, null);
                            boolean zCompress = bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStreamOpenOutputStream);
                            outputStreamOpenOutputStream.flush();
                            outputStreamOpenOutputStream.close();
                            context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uriInsert));
                            try {
                                outputStreamOpenOutputStream.close();
                            } catch (IOException e7) {
                                e7.printStackTrace();
                            }
                            return zCompress;
                        } catch (Exception e8) {
                            e = e8;
                            e.printStackTrace();
                            if (uriInsert != null) {
                                contentResolver.delete(uriInsert, null, null);
                            }
                            if (outputStreamOpenOutputStream != null) {
                                try {
                                    outputStreamOpenOutputStream.close();
                                } catch (IOException e9) {
                                    e9.printStackTrace();
                                }
                            }
                            return false;
                        }
                    } catch (Throwable th) {
                        th = th;
                        outputStream = outputStreamOpenOutputStream;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Exception e11) {
                    e = e11;
                    outputStreamOpenOutputStream = null;
                }
            } catch (Throwable th2) {
                th = th2;
                if (outputStream != null) {
                    outputStream.close();
                }
                throw th;
            }
        } catch (Exception e12) {
            e = e12;
            uriInsert = null;
            outputStreamOpenOutputStream = null;
        }
        e.printStackTrace();
        if (uriInsert != null) {
            contentResolver.delete(uriInsert, null, null);
        }
        if (outputStreamOpenOutputStream != null) {
            outputStreamOpenOutputStream.close();
        }
        return false;
    }

    private static boolean saveBitmapUnderQ(Context context, Bitmap bitmap) {
        String str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getPath() + File.separator + "Screenshots";
        mkdir(str);
        File file = new File(str, System.currentTimeMillis() + "qrcode.png");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            boolean zCompress = bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file)));
            return zCompress;
        } catch (IOException e7) {
            e7.printStackTrace();
            return false;
        }
    }
}
