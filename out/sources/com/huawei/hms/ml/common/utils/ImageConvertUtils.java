package com.huawei.hms.ml.common.utils;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.media.Image;
import com.google.common.primitives.UnsignedBytes;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class ImageConvertUtils {
    public static final int INDEX_PLANE_U = 1;
    public static final int INDEX_PLANE_V = 2;
    public static final int INDEX_PLANE_Y = 0;
    private static final ImageConvertUtils INSTANCE = new ImageConvertUtils();
    public static final int YUV_FORMAT_I420 = 1;
    public static final int YUV_FORMAT_NV21 = 2;

    private ImageConvertUtils() {
    }

    private static byte[] argbToNv21(int[] iArr, int i7, int i8) {
        int i9 = i7 * i8;
        int i10 = (i9 * 3) / 2;
        byte[] bArr = new byte[i10];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < i8; i13++) {
            int i14 = 0;
            while (i14 < i7) {
                int i15 = iArr[i12];
                int i16 = (16711680 & i15) >> 16;
                int i17 = (65280 & i15) >> 8;
                int i18 = 255;
                int i19 = i15 & 255;
                int i20 = (((((i16 * 66) + (i17 * 129)) + (i19 * 25)) + 128) >> 8) + 16;
                int i21 = (((((i16 * (-38)) - (i17 * 74)) + (i19 * 112)) + 128) >> 8) + 128;
                int i22 = (((((i16 * 112) - (i17 * 94)) - (i19 * 18)) + 128) >> 8) + 128;
                int i23 = i11 + 1;
                if (i20 < 0) {
                    i20 = 0;
                } else if (i20 > 255) {
                    i20 = 255;
                }
                bArr[i11] = (byte) i20;
                if (i13 % 2 == 0 && i12 % 2 == 0 && i9 < i10 - 2) {
                    int i24 = i9 + 1;
                    if (i22 < 0) {
                        i22 = 0;
                    } else if (i22 > 255) {
                        i22 = 255;
                    }
                    bArr[i9] = (byte) i22;
                    i9 += 2;
                    if (i21 < 0) {
                        i18 = 0;
                    } else if (i21 <= 255) {
                        i18 = i21;
                    }
                    bArr[i24] = (byte) i18;
                }
                i12++;
                i14++;
                i11 = i23;
            }
        }
        return bArr;
    }

    public static byte[] bitmap2Jpeg(Bitmap bitmap, int i7) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, i7, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } catch (IOException unused) {
            return new byte[0];
        }
    }

    public static byte[] bitmapToNv21(Bitmap bitmap, int i7, int i8) {
        if (bitmap == null || bitmap.getWidth() < i7 || bitmap.getHeight() < i8) {
            return new byte[0];
        }
        int[] iArr = new int[i7 * i8];
        bitmap.getPixels(iArr, 0, i7, 0, 0, i7, i8);
        return argbToNv21(iArr, i7, i8);
    }

    public static byte[] buffer2Byte(ByteBuffer byteBuffer) {
        byteBuffer.rewind();
        int iLimit = byteBuffer.limit();
        byte[] bArr = new byte[iLimit];
        byteBuffer.get(bArr, 0, iLimit);
        return bArr;
    }

    public static byte[] byteToNv21(byte[] bArr) {
        int length = bArr.length;
        int i7 = (length * 2) / 3;
        int i8 = length - i7;
        int i9 = length / 6;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, i7);
        for (int i10 = 0; i10 < i8; i10++) {
            if (i10 % 2 == 0) {
                bArr2[i7 + i10] = bArr[(i10 / 2) + i7];
            } else {
                bArr2[i7 + i10] = bArr[i7 + i9 + (i10 / 2)];
            }
        }
        return bArr2;
    }

    private static void checkFormat(Image image, int i7) {
        if (i7 != 1 && i7 != 2) {
            throw new IllegalArgumentException("only support YUV_FORMAT_I420 and YUV_FORMAT_NV21");
        }
        if (isImageFormatSupported(image)) {
            return;
        }
        throw new RuntimeException("can't convert Image to byte array, format " + image.getFormat());
    }

    private static int getChannelOffset(int i7, int i8, int i9) {
        if (i7 == 0) {
            return 0;
        }
        if (i7 != 1) {
            return i8 == 1 ? (int) (((double) i9) * 1.25d) : i9;
        }
        return i8 == 1 ? i9 : i9 + 1;
    }

    @TargetApi(21)
    public static byte[] getDataFromImage(Image image, int i7) {
        int i8;
        checkFormat(image, i7);
        Rect cropRect = image.getCropRect();
        int format = image.getFormat();
        int iWidth = cropRect.width();
        int iHeight = cropRect.height();
        Image.Plane[] planes = image.getPlanes();
        int i9 = iWidth * iHeight;
        byte[] bArr = new byte[(ImageFormat.getBitsPerPixel(format) * i9) / 8];
        int i10 = 0;
        byte[] bArr2 = new byte[planes[0].getRowStride()];
        int i11 = 0;
        while (i11 < planes.length) {
            ByteBuffer buffer = planes[i11].getBuffer();
            int rowStride = planes[i11].getRowStride();
            int pixelStride = planes[i11].getPixelStride();
            int channelOffset = getChannelOffset(i11, i7, i9);
            int outputStride = getOutputStride(i11, i7);
            int i12 = i11 == 0 ? i10 : 1;
            int i13 = iWidth >> i12;
            int i14 = iHeight >> i12;
            int i15 = iWidth;
            buffer.position(((cropRect.top >> i12) * rowStride) + ((cropRect.left >> i12) * pixelStride));
            int i16 = 0;
            while (i16 < i14) {
                if (pixelStride == 1 && outputStride == 1) {
                    buffer.get(bArr, channelOffset, i13);
                    channelOffset += i13;
                    i8 = i13;
                } else {
                    i8 = ((i13 - 1) * pixelStride) + 1;
                    buffer.get(bArr2, 0, i8);
                    for (int i17 = 0; i17 < i13; i17++) {
                        bArr[channelOffset] = bArr2[i17 * pixelStride];
                        channelOffset += outputStride;
                    }
                }
                if (i16 < i14 - 1) {
                    buffer.position((buffer.position() + rowStride) - i8);
                }
                i16++;
                cropRect = cropRect;
            }
            i11++;
            iWidth = i15;
            i10 = 0;
        }
        return bArr;
    }

    public static ImageConvertUtils getInstance() {
        return INSTANCE;
    }

    private static int getOutputStride(int i7, int i8) {
        return (i7 == 0 || i8 == 1) ? 1 : 2;
    }

    private static boolean isImageFormatSupported(Image image) {
        int format = image.getFormat();
        return format == 35 || format == 17 || format == 842094169;
    }

    public static byte[] nv21ToGray(byte[] bArr, int i7, int i8) {
        int i9 = i7 * i8;
        int i10 = i9 / 2;
        byte[] bArr2 = new byte[i10];
        Arrays.fill(bArr2, UnsignedBytes.MAX_POWER_OF_TWO);
        System.arraycopy(bArr2, 0, bArr, i9, i10);
        return bArr;
    }

    public static byte[] nv21ToJpeg(byte[] bArr, int i7, int i8) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                new YuvImage(bArr, 17, i7, i8, null).compressToJpeg(new Rect(0, 0, i7, i8), 100, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } catch (IOException unused) {
            return new byte[0];
        }
    }

    public static byte[] yuv2Buffer(Image image) {
        Image.Plane[] planes = image.getPlanes();
        ByteBuffer buffer = planes[0].getBuffer();
        ByteBuffer buffer2 = planes[1].getBuffer();
        ByteBuffer buffer3 = planes[2].getBuffer();
        int iRemaining = buffer.remaining();
        int iRemaining2 = buffer2.remaining();
        int iRemaining3 = buffer3.remaining();
        int i7 = iRemaining + iRemaining2 + iRemaining3;
        byte[] bArr = new byte[i7];
        buffer.get(bArr, 0, iRemaining);
        buffer3.get(bArr, iRemaining, iRemaining3);
        buffer2.get(bArr, i7 - iRemaining2, iRemaining2);
        return bArr;
    }
}
