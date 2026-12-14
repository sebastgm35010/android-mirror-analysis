package com.carbit.map.sdk.utils;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Base64;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.Utils;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.enums.LayerColorType;
import com.carbit.map.sdk.enums.LayerIconType;
import com.carbit.map.server.MapResourceUtil;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJ,\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\u000b2\b\b\u0001\u0010\u0011\u001a\u00020\u000b2\b\b\u0001\u0010\u0012\u001a\u00020\u000bJ\n\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0002J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\u000fJ.\u0010\u0017\u001a\u0004\u0018\u00010\u00152\b\b\u0001\u0010\u0018\u001a\u00020\u000b2\b\b\u0001\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u000bJ,\u0010\u0017\u001a\u0004\u0018\u00010\u00152\b\b\u0001\u0010\u0018\u001a\u00020\u000b2\b\b\u0001\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bJ,\u0010\u0017\u001a\u0004\u0018\u00010\u00152\b\b\u0001\u0010\u0018\u001a\u00020\u000b2\b\b\u0001\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000bJ$\u0010\u001e\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u0011\u001a\u00020\u000bJ\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000bJ\u0010\u0010 \u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010!\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u000bJ\u0010\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000bH\u0007J8\u0010$\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020(J*\u0010)\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010*\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bJ&\u0010+\u001a\u00020,2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u00072\u0006\u0010.\u001a\u00020/J\n\u00100\u001a\u00020\u0004*\u00020\u0007J\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u00072\b\b\u0002\u00101\u001a\u00020\u0007J\u0014\u00102\u001a\u00020(*\u00020\u00072\b\b\u0002\u00101\u001a\u00020\u0007J\u000e\u0010\r\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0015J\u001e\u00103\u001a\u0004\u0018\u000104*\u00020\u00042\u0006\u00105\u001a\u00020\u00072\b\b\u0002\u00101\u001a\u00020\u0007J\u0012\u00106\u001a\u00020,*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fJ\n\u00107\u001a\u00020\u0007*\u00020\u0004¨\u00068"}, d2 = {"Lcom/carbit/map/sdk/utils/ImageUtil;", "", "()V", "drawTextToBitmap", "Landroid/graphics/Bitmap;", "bitmap", "text", "", "paint", "Landroid/graphics/Paint;", "paddingLeft", "", "paddingTop", "getBitmap", "context", "Landroid/content/Context;", "id", "width", "height", "getDCIM", "getDestinationDrawable", "Landroid/graphics/drawable/Drawable;", "getFlagDrawable", "getGroupDrawable", "iconId", "bgId", "colorType", "Lcom/carbit/map/sdk/enums/LayerColorType;", "color", "colorString", "getLocationDrawable", "getMemberDrawable", "getOriginDrawable", "getPoiDrawable", "num", "getPoiNumRes", "getPointDrawable", "iconType", "Lcom/carbit/map/sdk/enums/LayerIconType;", "isInsetBottom", "", "getVectorDrawable", "resId", "saveBitmapToAlbum", "", "mimeType", "compressFormat", "Landroid/graphics/Bitmap$CompressFormat;", "base64ToBitmap", FileDownloadModel.PATH, "bitmapExists", "saveLocal", "Ljava/io/File;", "name", "saveToGallery", "toBase64", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ImageUtil {

    @NotNull
    public static final ImageUtil INSTANCE = new ImageUtil();

    private ImageUtil() {
    }

    public static /* synthetic */ Bitmap bitmap$default(ImageUtil imageUtil, String str, String str2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str2 = MapResourceUtil.INSTANCE.getSnapshotFolder(Utils.getApp());
        }
        return imageUtil.bitmap(str, str2);
    }

    public static /* synthetic */ boolean bitmapExists$default(ImageUtil imageUtil, String str, String str2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str2 = MapResourceUtil.INSTANCE.getSnapshotFolder(Utils.getApp());
        }
        return imageUtil.bitmapExists(str, str2);
    }

    private final String getDCIM() {
        if (!Intrinsics.e("mounted", Environment.getExternalStorageState())) {
            return "";
        }
        String strS = Intrinsics.s(Environment.getExternalStorageDirectory().getPath(), "/dcim/");
        if (new File(strS).exists()) {
            return strS;
        }
        String strS2 = Intrinsics.s(Environment.getExternalStorageDirectory().getPath(), "/DCIM/");
        File file = new File(strS2);
        return (file.exists() || file.mkdirs()) ? strS2 : "";
    }

    public static /* synthetic */ Drawable getGroupDrawable$default(ImageUtil imageUtil, int i7, int i8, LayerColorType layerColorType, int i9, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            layerColorType = LayerColorType.BLUE;
        }
        return imageUtil.getGroupDrawable(i7, i8, layerColorType, i9);
    }

    public static /* synthetic */ Drawable getLocationDrawable$default(ImageUtil imageUtil, Context context, LayerColorType layerColorType, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            layerColorType = LayerColorType.BLUE;
        }
        if ((i8 & 4) != 0) {
            i7 = context.getResources().getDimensionPixelOffset(R.dimen.dp_40);
        }
        return imageUtil.getLocationDrawable(context, layerColorType, i7);
    }

    public static /* synthetic */ Drawable getMemberDrawable$default(ImageUtil imageUtil, Context context, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i7 = context.getResources().getDimensionPixelOffset(R.dimen.dp_50);
        }
        return imageUtil.getMemberDrawable(context, i7);
    }

    public static /* synthetic */ Drawable getPointDrawable$default(ImageUtil imageUtil, Context context, LayerColorType layerColorType, LayerIconType layerIconType, int i7, boolean z6, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            layerColorType = LayerColorType.BLUE;
        }
        LayerColorType layerColorType2 = layerColorType;
        if ((i8 & 4) != 0) {
            layerIconType = LayerIconType.GENERAL;
        }
        LayerIconType layerIconType2 = layerIconType;
        if ((i8 & 8) != 0) {
            i7 = context.getResources().getDimensionPixelOffset(R.dimen.dp_32);
        }
        int i9 = i7;
        if ((i8 & 16) != 0) {
            z6 = true;
        }
        return imageUtil.getPointDrawable(context, layerColorType2, layerIconType2, i9, z6);
    }

    public static /* synthetic */ File saveLocal$default(ImageUtil imageUtil, Bitmap bitmap, String str, String str2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = MapResourceUtil.INSTANCE.getSnapshotFolder(Utils.getApp());
        }
        return imageUtil.saveLocal(bitmap, str, str2);
    }

    @NotNull
    public final Bitmap base64ToBitmap(@NotNull String str) {
        Intrinsics.j(str, "<this>");
        byte[] bArrDecode = Base64.decode(str, 0);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        Intrinsics.i(bitmapDecodeByteArray, "decodeByteArray(bytes, 0, bytes.size)");
        return bitmapDecodeByteArray;
    }

    @Nullable
    public final Bitmap bitmap(@NotNull String str, @NotNull String path) {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(path, "path");
        if (FileUtils.isFileExists(Intrinsics.s(path, str))) {
            return BitmapFactory.decodeFile(Intrinsics.s(path, str));
        }
        return null;
    }

    public final boolean bitmapExists(@NotNull String str, @NotNull String path) {
        Intrinsics.j(str, "<this>");
        Intrinsics.j(path, "path");
        return FileUtils.isFileExists(Intrinsics.s(path, str));
    }

    @NotNull
    public final Bitmap drawTextToBitmap(@NotNull Bitmap bitmap, @NotNull String text, @NotNull Paint paint, int paddingLeft, int paddingTop) {
        Intrinsics.j(bitmap, "bitmap");
        Intrinsics.j(text, "text");
        Intrinsics.j(paint, "paint");
        Bitmap.Config config = bitmap.getConfig();
        paint.setDither(true);
        paint.setFilterBitmap(true);
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCopy = bitmap.copy(config, true);
        Intrinsics.i(bitmapCopy, "bitmap.copy(bitmapConfig, true)");
        new Canvas(bitmapCopy).drawText(text, paddingLeft, paddingTop, paint);
        return bitmapCopy;
    }

    @NotNull
    public final Bitmap getBitmap(@NotNull Context context, @DrawableRes int id, @DimenRes int width, @DimenRes int height) {
        Intrinsics.j(context, "context");
        Resources resources = context.getResources();
        VectorDrawableCompat vectorDrawableCompatCreate = VectorDrawableCompat.create(resources, id, null);
        Bitmap bitmap$default = vectorDrawableCompatCreate != null ? DrawableKt.toBitmap$default(vectorDrawableCompatCreate, resources.getDimensionPixelSize(width), resources.getDimensionPixelSize(height), null, 4, null) : null;
        Intrinsics.g(bitmap$default);
        return bitmap$default;
    }

    @Nullable
    public final Drawable getDestinationDrawable(@NotNull Context context) {
        Intrinsics.j(context, "context");
        return new LayerDrawable(new Drawable[]{getVectorDrawable(context, R.drawable.ic_destination, context.getResources().getDimensionPixelOffset(R.dimen.dp_18), context.getResources().getDimensionPixelOffset(R.dimen.dp_50))});
    }

    @Nullable
    public final Drawable getFlagDrawable(@NotNull Context context) {
        Intrinsics.j(context, "context");
        return getVectorDrawable(context, R.drawable.ic_flag, context.getResources().getDimensionPixelOffset(R.dimen.dp_52), context.getResources().getDimensionPixelOffset(R.dimen.dp_71));
    }

    @Nullable
    public final Drawable getGroupDrawable(@DrawableRes int iconId, @DrawableRes int bgId, @NotNull LayerColorType colorType, int width) {
        Intrinsics.j(colorType, "colorType");
        return getGroupDrawable(iconId, bgId, colorType.getValue(), width);
    }

    @Nullable
    public final Drawable getLocationDrawable(@NotNull Context context, @NotNull LayerColorType colorType, int width) {
        Intrinsics.j(context, "context");
        Intrinsics.j(colorType, "colorType");
        return getGroupDrawable(R.drawable.ic_group_mine, R.drawable.ic_group_mine_bg, colorType, width);
    }

    @Nullable
    public final Drawable getMemberDrawable(@NotNull Context context, int width) {
        Intrinsics.j(context, "context");
        return getVectorDrawable(context, R.drawable.ic_group_member, width, width);
    }

    @Nullable
    public final Drawable getOriginDrawable(@NotNull Context context) {
        Intrinsics.j(context, "context");
        return getVectorDrawable(context, R.drawable.ic_origin, context.getResources().getDimensionPixelOffset(R.dimen.dp_18), context.getResources().getDimensionPixelOffset(R.dimen.dp_18));
    }

    @Nullable
    public final Drawable getPoiDrawable(@NotNull Context context, int num) {
        Intrinsics.j(context, "context");
        if (num > 99) {
            return null;
        }
        Resources resources = context.getResources();
        VectorDrawableCompat vectorDrawableCompatCreate = VectorDrawableCompat.create(resources, R.drawable.ic_poi, null);
        boolean z6 = num > 9;
        VectorDrawableCompat vectorDrawableCompatCreate2 = VectorDrawableCompat.create(resources, getPoiNumRes(num % 10), null);
        LayerDrawable layerDrawable = z6 ? new LayerDrawable(new VectorDrawableCompat[]{vectorDrawableCompatCreate, vectorDrawableCompatCreate2, VectorDrawableCompat.create(resources, getPoiNumRes(num / 10), null)}) : new LayerDrawable(new VectorDrawableCompat[]{vectorDrawableCompatCreate, vectorDrawableCompatCreate2});
        layerDrawable.setLayerWidth(0, resources.getDimensionPixelSize(R.dimen.dp_18));
        layerDrawable.setLayerHeight(0, resources.getDimensionPixelSize(R.dimen.dp_50));
        layerDrawable.setLayerWidth(1, resources.getDimensionPixelSize(R.dimen.dp_12));
        layerDrawable.setLayerHeight(1, resources.getDimensionPixelSize(R.dimen.dp_12));
        layerDrawable.setLayerInsetTop(1, resources.getDimensionPixelSize(R.dimen.dp_3));
        if (z6) {
            layerDrawable.setLayerInsetLeft(1, resources.getDimensionPixelSize(R.dimen.dp_6));
            layerDrawable.setLayerWidth(2, resources.getDimensionPixelSize(R.dimen.dp_12));
            layerDrawable.setLayerHeight(2, resources.getDimensionPixelSize(R.dimen.dp_12));
            layerDrawable.setLayerInsetTop(2, resources.getDimensionPixelSize(R.dimen.dp_3));
        } else {
            layerDrawable.setLayerInsetLeft(1, resources.getDimensionPixelSize(R.dimen.dp_3));
        }
        return layerDrawable;
    }

    @DrawableRes
    public final int getPoiNumRes(int num) {
        switch (num) {
            case 1:
                return R.drawable.poi_1;
            case 2:
                return R.drawable.poi_2;
            case 3:
                return R.drawable.poi_3;
            case 4:
                return R.drawable.poi_4;
            case 5:
                return R.drawable.poi_5;
            case 6:
                return R.drawable.poi_6;
            case 7:
                return R.drawable.poi_7;
            case 8:
                return R.drawable.poi_8;
            case 9:
                return R.drawable.poi_9;
            default:
                return R.drawable.poi_0;
        }
    }

    @Nullable
    public final Drawable getPointDrawable(@NotNull Context context, @NotNull LayerColorType colorType, @NotNull LayerIconType iconType, int width, boolean isInsetBottom) {
        Intrinsics.j(context, "context");
        Intrinsics.j(colorType, "colorType");
        Intrinsics.j(iconType, "iconType");
        VectorDrawableCompat vectorDrawableCompatCreate = VectorDrawableCompat.create(context.getResources(), R.drawable.way_point_icon, null);
        VectorDrawableCompat vectorDrawableCompatCreate2 = VectorDrawableCompat.create(context.getResources(), iconType.getResId(), null);
        if (vectorDrawableCompatCreate != null) {
            vectorDrawableCompatCreate.setTint(Color.parseColor(colorType.getValue()));
        }
        if (vectorDrawableCompatCreate2 != null) {
            vectorDrawableCompatCreate2.setTint(-1);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new VectorDrawableCompat[]{vectorDrawableCompatCreate, vectorDrawableCompatCreate2});
        layerDrawable.setLayerWidth(0, width);
        layerDrawable.setLayerHeight(0, width);
        int i7 = width / 2;
        layerDrawable.setLayerWidth(1, i7);
        layerDrawable.setLayerHeight(1, i7);
        int i8 = width / 4;
        layerDrawable.setLayerInsetLeft(1, i8);
        layerDrawable.setLayerInsetRight(1, i8);
        layerDrawable.setLayerInsetTop(1, width / 12);
        if (isInsetBottom) {
            layerDrawable.setLayerInsetBottom(0, width);
            layerDrawable.setLayerInsetBottom(1, width);
        }
        return layerDrawable;
    }

    @Nullable
    public final Drawable getVectorDrawable(@NotNull Context context, @DrawableRes int resId, int width, int height) {
        Intrinsics.j(context, "context");
        LayerDrawable layerDrawable = new LayerDrawable(new VectorDrawableCompat[]{VectorDrawableCompat.create(context.getResources(), resId, null)});
        layerDrawable.setLayerWidth(0, width);
        layerDrawable.setLayerHeight(0, height);
        return layerDrawable;
    }

    public final void saveBitmapToAlbum(@NotNull Context context, @NotNull Bitmap bitmap, @NotNull String mimeType, @NotNull Bitmap.CompressFormat compressFormat) {
        OutputStream outputStreamOpenOutputStream;
        Intrinsics.j(context, "context");
        Intrinsics.j(bitmap, "bitmap");
        Intrinsics.j(mimeType, "mimeType");
        Intrinsics.j(compressFormat, "compressFormat");
        ContentValues contentValues = new ContentValues();
        String str = System.currentTimeMillis() + ".jpg";
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", mimeType);
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("relative_path", Environment.DIRECTORY_DCIM);
        } else {
            contentValues.put("_data", ((Object) Environment.getExternalStorageDirectory().getPath()) + '/' + ((Object) Environment.DIRECTORY_DCIM) + '/' + str);
        }
        Uri uriInsert = context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert == null || (outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriInsert)) == null) {
            return;
        }
        try {
            bitmap.compress(compressFormat, 100, outputStreamOpenOutputStream);
            CloseableKt.a(outputStreamOpenOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.a(outputStreamOpenOutputStream, th);
                throw th2;
            }
        }
    }

    @Nullable
    public final File saveLocal(@NotNull Bitmap bitmap, @NotNull String name, @NotNull String path) {
        Intrinsics.j(bitmap, "<this>");
        Intrinsics.j(name, "name");
        Intrinsics.j(path, "path");
        File file = new File(path);
        if (!FileUtils.isFileExists(file)) {
            file.mkdirs();
        }
        File file2 = new File(path, name);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return file2;
        } catch (IOException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public final void saveToGallery(@NotNull Bitmap bitmap, @NotNull Context context) {
        Intrinsics.j(bitmap, "<this>");
        Intrinsics.j(context, "context");
        File file = new File(getDCIM());
        if (!file.exists()) {
            file.mkdir();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(file, System.currentTimeMillis() + ".jpg"));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (FileNotFoundException e7) {
            e7.printStackTrace();
        } catch (IOException e8) {
            e8.printStackTrace();
        }
        context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.parse(Intrinsics.s("file://", getDCIM()))));
    }

    @NotNull
    public final String toBase64(@NotNull Bitmap bitmap) throws IOException {
        Intrinsics.j(bitmap, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        byteArrayOutputStream.flush();
        byteArrayOutputStream.close();
        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        Intrinsics.i(strEncodeToString, "encodeToString(bitmapBytes, Base64.DEFAULT)");
        return strEncodeToString;
    }

    @Nullable
    public final Drawable getGroupDrawable(@DrawableRes int iconId, @DrawableRes int bgId, @NotNull String colorString, int width) {
        Intrinsics.j(colorString, "colorString");
        return getGroupDrawable(iconId, bgId, Color.parseColor(colorString), width);
    }

    @Nullable
    public final Drawable getGroupDrawable(@DrawableRes int iconId, @DrawableRes int bgId, int color, int width) {
        VectorDrawableCompat vectorDrawableCompatCreate = VectorDrawableCompat.create(Utils.getApp().getResources(), iconId, null);
        VectorDrawableCompat vectorDrawableCompatCreate2 = VectorDrawableCompat.create(Utils.getApp().getResources(), bgId, null);
        if (vectorDrawableCompatCreate != null) {
            vectorDrawableCompatCreate.setTint(color);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new VectorDrawableCompat[]{vectorDrawableCompatCreate2, vectorDrawableCompatCreate});
        layerDrawable.setLayerWidth(0, width);
        layerDrawable.setLayerHeight(0, width);
        layerDrawable.setLayerWidth(1, width);
        layerDrawable.setLayerHeight(1, width);
        return layerDrawable;
    }

    @Nullable
    public final Bitmap getBitmap(@Nullable Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return null;
        }
        Drawable drawableMutate = constantState.newDrawable().mutate();
        Intrinsics.i(drawableMutate, "constantState.newDrawable().mutate()");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawableMutate.getIntrinsicWidth(), drawableMutate.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawableMutate.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawableMutate.draw(canvas);
        return bitmapCreateBitmap;
    }
}
