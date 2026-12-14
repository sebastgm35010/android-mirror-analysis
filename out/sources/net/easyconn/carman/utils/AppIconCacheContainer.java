package net.easyconn.carman.utils;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.LruCache;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import net.easyconn.carman.bridge.VMBridge;

/* JADX INFO: loaded from: classes8.dex */
public class AppIconCacheContainer {
    private static final String TAG = "AppIconCacheContainer";
    private static AppIconCacheContainer sImageLoader;
    private static LruCache<String, Bitmap> sMemoryCache;

    @NonNull
    private final AppIconCache mAppIconCache;

    @NonNull
    private final Map<String, Integer> mDefaultIconMap = new HashMap();

    private AppIconCacheContainer() {
        sMemoryCache = new LruCache<>(((int) Runtime.getRuntime().maxMemory()) / 7);
        this.mAppIconCache = new AppIconCache(10485760);
    }

    private void downloadIcon(final String str, final File file) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        net.easyconn.carman.j.r(new Runnable() { // from class: net.easyconn.carman.utils.AppIconCacheContainer.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    httpURLConnection.setConnectTimeout(1000);
                    httpURLConnection.setReadTimeout(1000);
                    if (httpURLConnection.getResponseCode() == 200) {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            try {
                                byte[] bArr = new byte[4096];
                                while (true) {
                                    int i7 = inputStream.read(bArr);
                                    if (i7 == -1) {
                                        break;
                                    } else {
                                        fileOutputStream.write(bArr, 0, i7);
                                    }
                                    L.e(AppIconCacheContainer.TAG, e);
                                }
                                fileOutputStream.flush();
                                inputStream.close();
                                fileOutputStream.close();
                            } catch (Throwable th) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (Exception e7) {
                            L.e(AppIconCacheContainer.TAG, e7);
                        }
                    }
                } catch (IOException e8) {
                    L.e(AppIconCacheContainer.TAG, e8);
                }
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await(2L, TimeUnit.SECONDS);
        } catch (InterruptedException e7) {
            L.e(TAG, e7);
        }
    }

    @Nullable
    private static Bitmap getAppIcon(@NonNull Context context, @NonNull String str) {
        try {
            Drawable smallDrawable = getSmallDrawable(context.createPackageContext(str, 2), context.getPackageManager().getPackageInfo(str, 0).applicationInfo.icon);
            if (smallDrawable != null) {
                return getBitmapFromDrawable(smallDrawable);
            }
        } catch (Exception e7) {
            L.e(TAG, e7.getMessage());
        }
        return getDefaultIcon(context);
    }

    @Nullable
    public static Drawable getAppIconDrawable(@NonNull Context context, @Nullable String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        try {
            return getSmallDrawable(context.createPackageContext(str, 2), context.getPackageManager().getPackageInfo(str, 0).applicationInfo.icon);
        } catch (Exception e7) {
            L.e(TAG, e7.getMessage());
            return null;
        }
    }

    @RequiresApi(api = 26)
    private static Bitmap getBitmapFromAdaptiveIconDrawable(@NonNull AdaptiveIconDrawable adaptiveIconDrawable) {
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{adaptiveIconDrawable.getBackground(), adaptiveIconDrawable.getForeground()});
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(layerDrawable.getIntrinsicWidth(), layerDrawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        layerDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        layerDrawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private static Bitmap getBitmapFromDrawable(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if (Build.VERSION.SDK_INT >= 26 && a.a(drawable)) {
            return getBitmapFromAdaptiveIconDrawable(b.a(drawable));
        }
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        drawable.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public static Bitmap getBitmapFromIcon(@NonNull Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        drawable.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    private static Bitmap getDefaultIcon(@NonNull Context context) {
        try {
            return getBitmapFromDrawable(context.getPackageManager().getDefaultActivityIcon());
        } catch (Exception e7) {
            L.e(TAG, e7);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00da  */
    @Nullable
    private synchronized Bitmap getDownloadIconByFile(String str, @Nullable String str2) {
        Bitmap bitmapDecodeFile;
        try {
            Integer num = this.mDefaultIconMap.get(str);
            if (num != null && num.intValue() > 0) {
                bitmapDecodeFile = BitmapFactory.decodeResource(net.easyconn.carman.common.base.x.a().getResources(), num.intValue());
            } else if (str2 == null || str2.length() <= 0) {
                bitmapDecodeFile = null;
            } else {
                File file = new File(FileStorageManager.getDownloadDir(), str2.hashCode() + "");
                if (!file.exists()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    L.d(TAG, "downloadIcon packageName:" + str + ", iconPath:" + str2 + ", start");
                    downloadIcon(str2, file);
                    L.d(TAG, "downloadIcon packageName:" + str + ", cacheFile:" + file.getAbsolutePath() + ", cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
                if (file.exists()) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                    int iMin = Math.min(options.outWidth / PsExtractor.AUDIO_STREAM, options.outHeight / PsExtractor.AUDIO_STREAM);
                    options.inJustDecodeBounds = false;
                    options.inSampleSize = iMin;
                    bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                } else {
                    bitmapDecodeFile = null;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return bitmapDecodeFile;
    }

    public static AppIconCacheContainer getInstance() {
        if (sImageLoader == null) {
            synchronized (AppIconCacheContainer.class) {
                try {
                    if (sImageLoader == null) {
                        sImageLoader = new AppIconCacheContainer();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sImageLoader;
    }

    @Nullable
    private static Drawable getSmallDrawable(@NonNull Context context, int i7) {
        int[] iArr = {PsExtractor.VIDEO_STREAM_MASK, 320, 480};
        for (int i8 = 0; i8 < 3; i8++) {
            Drawable drawableForDensity = context.getResources().getDrawableForDensity(i7, iArr[i8]);
            if (drawableForDensity != null) {
                return drawableForDensity;
            }
        }
        return null;
    }

    @Nullable
    public static Drawable getVMAppIconWithDrawable(@NonNull Context context, @NonNull String str) {
        PackageManager packageManager = context.getPackageManager();
        try {
            String installedAppPath = VMBridge.getImpl().getInstalledAppPath(str);
            L.d(TAG, "getVMAppIconWithDrawable: packageName=" + str + " ,filepath=" + installedAppPath);
            if (TextUtils.isEmpty(installedAppPath)) {
                L.e(TAG, "getVMAppIconWithDrawable filepath is null.");
                return null;
            }
            ApplicationInfo applicationInfo = packageManager.getPackageArchiveInfo(installedAppPath, 1).applicationInfo;
            applicationInfo.sourceDir = installedAppPath;
            applicationInfo.publicSourceDir = installedAppPath;
            return applicationInfo.loadIcon(packageManager);
        } catch (Exception e7) {
            L.e(TAG, e7.getMessage());
            return null;
        }
    }

    private boolean isLC44() {
        return "344".equals(ChannelUtil.getLinkChannel(net.easyconn.carman.common.base.x.a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getLocalAppIconWithBitmap$0(String str, Bitmap bitmap, AppIconLoadListener appIconLoadListener) {
        this.mAppIconCache.put(str, bitmap);
        appIconLoadListener.onAppIconLoad(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getLocalAppIconWithBitmap$1(Context context, final String str, boolean z6, String str2, final AppIconLoadListener appIconLoadListener) {
        final Bitmap localAppIconWithBitmap = getLocalAppIconWithBitmap(context, str, true, z6, str2);
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.utils.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f57727b.lambda$getLocalAppIconWithBitmap$0(str, localAppIconWithBitmap, appIconLoadListener);
            }
        });
    }

    @Nullable
    private static Bitmap removeTransparentBorder(@NonNull Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int iMin = width;
        int iMin2 = height;
        int iMax = 0;
        int iMax2 = 0;
        for (int i7 = 0; i7 < width; i7++) {
            for (int i8 = 0; i8 < height; i8++) {
                if (Color.alpha(bitmap.getPixel(i7, i8)) != 0) {
                    iMin = Math.min(iMin, i7);
                    iMin2 = Math.min(iMin2, i8);
                    iMax = Math.max(iMax, i7);
                    iMax2 = Math.max(iMax2, i8);
                }
            }
        }
        try {
            return Bitmap.createBitmap(bitmap, iMin, iMin2, (iMax - iMin) + 1, (iMax2 - iMin2) + 1);
        } catch (Exception e7) {
            L.e(TAG, e7, "width:" + width + ", height:" + height + ", left:" + iMin + ", top:" + iMin2 + ", right:" + iMax + ", bottom:" + iMax2);
            return null;
        }
    }

    @Nullable
    public synchronized Bitmap getAppIconBitmap(@NonNull Context context, String str) {
        Bitmap appIcon;
        try {
            appIcon = sMemoryCache.get(str);
            if (appIcon == null || appIcon.isRecycled()) {
                appIcon = getAppIcon(context, str);
                if (appIcon != null) {
                    sMemoryCache.put(str, appIcon);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return appIcon;
    }

    public void getLocalAppIconWithBitmap(@NonNull final Context context, @Nullable final String str, @NonNull final AppIconLoadListener appIconLoadListener, final boolean z6, @Nullable final String str2) {
        Bitmap bitmap = this.mAppIconCache.get(str);
        if (bitmap != null) {
            appIconLoadListener.onAppIconLoad(bitmap);
        } else {
            net.easyconn.carman.j.r(new Runnable() { // from class: net.easyconn.carman.utils.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f57716b.lambda$getLocalAppIconWithBitmap$1(context, str, z6, str2, appIconLoadListener);
                }
            });
        }
    }

    public synchronized Bitmap getShortcutBitmap(@NonNull Context context, int i7) {
        Bitmap bitmapFromDrawable;
        try {
            String strValueOf = String.valueOf(i7);
            bitmapFromDrawable = sMemoryCache.get(strValueOf);
            if (bitmapFromDrawable == null || bitmapFromDrawable.isRecycled()) {
                Drawable smallDrawable = getSmallDrawable(context, i7);
                if (smallDrawable != null && (bitmapFromDrawable = getBitmapFromDrawable(smallDrawable)) != null) {
                    sMemoryCache.put(strValueOf, bitmapFromDrawable);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return bitmapFromDrawable;
    }

    public void onLowMemory() {
        L.d(TAG, "onLowMemory()");
        this.mAppIconCache.clearMemory();
    }

    public void onTrimMemory(int i7) {
        L.d(TAG, String.format("onTrimMemory(%s)", Integer.valueOf(i7)));
        this.mAppIconCache.trimMemory(i7);
    }

    public void release() {
        L.d(TAG, "release()");
        this.mAppIconCache.clearMemory();
    }

    public void removeBitmapToMemoryCache(String str) {
        sMemoryCache.remove(str);
    }

    @NonNull
    public Bitmap getLocalAppIconWithBitmap(@NonNull Context context, @Nullable String str, boolean z6, @Nullable String str2) {
        Bitmap bitmap = this.mAppIconCache.get(str);
        if (bitmap != null) {
            return bitmap;
        }
        Bitmap localAppIconWithBitmap = getLocalAppIconWithBitmap(context, str, true, z6, str2);
        this.mAppIconCache.put(str, localAppIconWithBitmap);
        return localAppIconWithBitmap;
    }

    @NonNull
    private Bitmap getLocalAppIconWithBitmap(@NonNull Context context, @Nullable String str, boolean z6, boolean z7, @Nullable String str2) {
        Bitmap bitmapFromIcon;
        Drawable defaultActivityIcon;
        L.d(TAG, "getLocalAppIconWithBitmap: " + str + " ,useTwinSpace=" + z7 + " ,iconOnlinePath=" + str2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        PackageManager packageManager = context.getPackageManager();
        if (!TextUtils.isEmpty(str)) {
            bitmapFromIcon = null;
            try {
                defaultActivityIcon = context.createPackageContext(str, 2).getResources().getDrawableForDensity(packageManager.getPackageInfo(str, 0).applicationInfo.icon, context.getResources().getDisplayMetrics().densityDpi + 40);
            } catch (Exception e7) {
                L.e(TAG, e7);
                defaultActivityIcon = null;
            }
            if ("com.jl.afx2015".equals(str)) {
                L.e(TAG, "eee");
            }
            L.d(TAG, "getDrawableForDensity: " + str + " , time =" + (System.currentTimeMillis() - jCurrentTimeMillis));
            if (defaultActivityIcon == null && z7 && (defaultActivityIcon = getVMAppIconWithDrawable(context, str)) == null) {
                bitmapFromIcon = getDownloadIconByFile(str, str2);
            }
            if (bitmapFromIcon == null) {
                if (defaultActivityIcon == null) {
                    defaultActivityIcon = packageManager.getDefaultActivityIcon();
                }
                bitmapFromIcon = getBitmapFromIcon(defaultActivityIcon);
            }
        } else {
            bitmapFromIcon = getBitmapFromIcon(packageManager.getDefaultActivityIcon());
        }
        if (z6 && !isLC44()) {
            Bitmap bitmapRemoveTransparentBorder = removeTransparentBorder(bitmapFromIcon);
            L.d(TAG, "removeTransparentBorder: " + str + " , time =" + (System.currentTimeMillis() - jCurrentTimeMillis));
            if (bitmapRemoveTransparentBorder != null) {
                return bitmapRemoveTransparentBorder;
            }
        }
        L.d(TAG, "getLocalAppIconWithBitmap: " + str + " , time =" + (System.currentTimeMillis() - jCurrentTimeMillis));
        return bitmapFromIcon;
    }
}
