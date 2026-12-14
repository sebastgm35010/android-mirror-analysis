package com.huawei.hms.mlsdk.common;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.YuvImage;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.huawei.hms.ml.common.utils.StreamUtils;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class BitmapUtils {
    private static final String TAG = "BitmapUtils";

    public static Bitmap cut(Bitmap bitmap, Point[] pointArr, int i7) {
        if (bitmap == null || pointArr == null || pointArr.length != 4) {
            return null;
        }
        for (Point point : pointArr) {
            if (point == null) {
                return null;
            }
        }
        Point point2 = pointArr[0];
        Point point3 = pointArr[1];
        Point point4 = pointArr[2];
        double dAtan2 = Math.atan2(point3.y - point2.y, point3.x - point2.x);
        float degrees = (float) Math.toDegrees(dAtan2);
        if (Math.abs((int) degrees) <= 0) {
            return cutPaddingExtendRect(bitmap, point2, point4, 0, 0, i7);
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i8 = width >> 1;
        int i9 = height >> 1;
        Point point5 = new Point(i8, i9);
        Matrix matrix = new Matrix();
        matrix.setRotate(-degrees, i8, i9);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        return cutPaddingExtendRect(bitmapCreateBitmap, rotateCoordinate(bitmap, point5, point2, dAtan2), rotateCoordinate(bitmap, point5, point4, dAtan2), (bitmapCreateBitmap.getWidth() - width) >> 1, (bitmapCreateBitmap.getHeight() - height) >> 1, i7);
    }

    private static Bitmap cutPaddingExtendRect(Bitmap bitmap, Point point, Point point2, int i7, int i8, int i9) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i10 = (point.x + i7) - i9;
        if (i10 < 0) {
            i10 = 0;
        }
        int i11 = (point.y + i8) - i9;
        int i12 = i11 >= 0 ? i11 : 0;
        int i13 = point2.x + i7 + i9;
        if (i13 <= width) {
            width = i13;
        }
        int i14 = point2.y + i8 + i9;
        if (i14 <= height) {
            height = i14;
        }
        return Bitmap.createBitmap(bitmap, i10, i12, width - i10, height - i12);
    }

    public static Bitmap getBitmap(ByteBuffer byteBuffer, MLFrame.Property property) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            byteBuffer.rewind();
            int iLimit = byteBuffer.limit();
            byte[] bArr = new byte[iLimit];
            byteBuffer.get(bArr, 0, iLimit);
            YuvImage yuvImage = new YuvImage(bArr, 17, property.getWidth(), property.getHeight(), null);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                yuvImage.compressToJpeg(new Rect(0, 0, property.getWidth(), property.getHeight()), 100, byteArrayOutputStream2);
                Bitmap bitmapRotateBitmap = rotateBitmap(BitmapFactory.decodeByteArray(byteArrayOutputStream2.toByteArray(), 0, byteArrayOutputStream2.size()), property.getQuadrant());
                StreamUtils.closeStreams(byteArrayOutputStream2);
                return bitmapRotateBitmap;
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = byteArrayOutputStream2;
                StreamUtils.closeStreams(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static Bitmap rotateBitmap(Bitmap bitmap, int i7) {
        int i8;
        Matrix matrix = new Matrix();
        if (i7 == 1) {
            i8 = 90;
        } else if (i7 != 2) {
            i8 = i7 != 3 ? 0 : SubsamplingScaleImageView.ORIENTATION_270;
        } else {
            i8 = 180;
        }
        matrix.postRotate(i8);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    private static Point rotateCoordinate(Bitmap bitmap, Point point, Point point2, double d7) {
        int height = bitmap.getHeight();
        int i7 = point2.x;
        int i8 = height - point2.y;
        int i9 = point.x;
        int i10 = height - point.y;
        double d8 = i7 - i9;
        double d9 = i8 - i10;
        return new Point((int) (((Math.cos(d7) * d8) - (Math.sin(d7) * d9)) + ((double) i9)), height - ((int) (((d8 * Math.sin(d7)) + (d9 * Math.cos(d7))) + ((double) i10))));
    }
}
