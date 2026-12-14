package net.easyconn.carman.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Registry;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class ImageUtils {
    private ImageUtils() {
        throw new AssertionError();
    }

    @Nullable
    public static byte[] bitmapToByte(@Nullable Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    @Nullable
    public static Drawable bitmapToDrawable(@Nullable Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return new BitmapDrawable(bitmap);
    }

    @Nullable
    public static byte[] bitmapToJPEGByte(@Nullable Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        byte[] bArrImageZoom = imageZoom(bitmap);
        if (bArrImageZoom != null) {
            return bArrImageZoom;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        bitmap.recycle();
        L.e(Registry.BUCKET_BITMAP, "ImageUtils bitmapToJPEGByte recycle " + bitmap);
        return byteArrayOutputStream.toByteArray();
    }

    @Nullable
    public static Bitmap byteToBitmap(@Nullable byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
    }

    @Nullable
    public static Drawable byteToDrawable(byte[] bArr) {
        return bitmapToDrawable(byteToBitmap(bArr));
    }

    private static void closeInputStream(@NonNull InputStream inputStream) {
        if (inputStream == null) {
            return;
        }
        try {
            inputStream.close();
        } catch (IOException e7) {
            throw new RuntimeException("IOException occurred. ", e7);
        }
    }

    @Nullable
    public static byte[] compressBitmap(@Nullable Bitmap bitmap, float f7) {
        if (bitmap == null || getBitmapSize(bitmap) <= f7) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i7 = 100;
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        while (byteArrayOutputStream.toByteArray().length / 1024.0f > f7) {
            i7 -= 5;
            byteArrayOutputStream.reset();
            if (i7 <= 0) {
                break;
            }
            bitmap.compress(Bitmap.CompressFormat.JPEG, i7, byteArrayOutputStream);
        }
        bitmap.recycle();
        L.e(Registry.BUCKET_BITMAP, "ImageUtils compressBitmap recycle " + bitmap);
        return byteArrayOutputStream.toByteArray();
    }

    public static Bitmap convertViewToBitmap(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        view.buildDrawingCache();
        return view.getDrawingCache();
    }

    public static Bitmap drawableToBitmap(@Nullable Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    @Nullable
    public static byte[] drawableToByte(Drawable drawable) {
        return bitmapToByte(drawableToBitmap(drawable));
    }

    public static Bitmap getBitmapFromUrl(String str, int i7) {
        return getBitmapFromUrl(str, i7, null);
    }

    public static int getBitmapSize(@NonNull Bitmap bitmap) {
        return bitmap.getAllocationByteCount();
    }

    public static Drawable getDrawableFromUrl(String str, int i7) {
        return getDrawableFromUrl(str, i7, null);
    }

    @Nullable
    public static InputStream getInputStreamFromUrl(String str, int i7) {
        return getInputStreamFromUrl(str, i7, null);
    }

    @Nullable
    private static byte[] imageZoom(Bitmap bitmap) {
        return compressBitmap(bitmap, 200.0f);
    }

    public static <K, V> boolean isEmpty(@Nullable Map<K, V> map) {
        return map == null || map.size() == 0;
    }

    @Nullable
    public static Bitmap scaleImage(@Nullable Bitmap bitmap, float f7, float f8) {
        if (bitmap == null) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(f7, f8);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    @Nullable
    public static Bitmap scaleImageTo(@NonNull Bitmap bitmap, int i7, int i8) {
        return scaleImage(bitmap, i7 / bitmap.getWidth(), i8 / bitmap.getHeight());
    }

    public static void setURLConnection(@Nullable Map<String, String> map, @Nullable HttpURLConnection httpURLConnection) {
        if (isEmpty(map) || httpURLConnection == null) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key != null && key.length() > 0) {
                httpURLConnection.setRequestProperty(key, entry.getValue());
            }
        }
    }

    public static Bitmap getBitmapFromUrl(String str, int i7, @Nullable Map<String, String> map) {
        InputStream inputStreamFromUrl = getInputStreamFromUrl(str, i7, map);
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamFromUrl);
        closeInputStream(inputStreamFromUrl);
        return bitmapDecodeStream;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r0v2 */
    public static Drawable getDrawableFromUrl(String str, int i7, @NonNull Map<String, String> map) throws Throwable {
        HttpURLConnection httpURLConnection;
        ?? r6 = 0;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                try {
                    setURLConnection(map, httpURLConnection);
                    if (i7 > 0) {
                        httpURLConnection.setReadTimeout(i7);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    Drawable drawableCreateFromStream = Drawable.createFromStream(inputStream, "src");
                    closeInputStream(inputStream);
                    httpURLConnection.disconnect();
                    return drawableCreateFromStream;
                } catch (Exception e7) {
                    e = e7;
                    L.e("getDrawableFromUrl", e);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                r6 = str;
                if (r6 != 0) {
                    r6.disconnect();
                }
                throw th;
            }
        } catch (Exception e8) {
            e = e8;
            httpURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
            if (r6 != 0) {
                r6.disconnect();
            }
            throw th;
        }
    }

    @Nullable
    private static InputStream getInputStreamFromUrl(String str, int i7, @Nullable Map<String, String> map) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            setURLConnection(map, httpURLConnection);
            if (i7 > 0) {
                httpURLConnection.setReadTimeout(i7);
            }
            return httpURLConnection.getInputStream();
        } catch (MalformedURLException e7) {
            throw new RuntimeException("MalformedURLException occurred. ", e7);
        } catch (IOException e8) {
            throw new RuntimeException("IOException occurred. ", e8);
        }
    }

    @Nullable
    public static byte[] bitmapToJPEGByte(@Nullable Bitmap bitmap, int i7) {
        if (bitmap == null) {
            return null;
        }
        byte[] bArrImageZoom = imageZoom(bitmap);
        if (bArrImageZoom != null) {
            return bArrImageZoom;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, i7, byteArrayOutputStream);
        bitmap.recycle();
        L.e(Registry.BUCKET_BITMAP, "ImageUtils bitmapToJPEGByte recycle " + bitmap);
        return byteArrayOutputStream.toByteArray();
    }
}
