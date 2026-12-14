package com.huawei.hms.hmsscankit;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.maps.android.BuildConfig;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.hmsscankit.api.IRemoteCreator;
import com.huawei.hms.hmsscankit.api.IRemoteDecoderDelegate;
import com.huawei.hms.ml.scan.HmsBuildBitmapOption;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.ml.scan.HmsScanAnalyzerOptions;
import com.huawei.hms.scankit.p.C0613nb;
import com.huawei.hms.scankit.p.C0621pb;
import java.lang.reflect.InvocationTargetException;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile C0613nb f43544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile IRemoteDecoderDelegate f43545b;

    static HmsScan[] a(Context context, Bitmap bitmap, HmsScanAnalyzerOptions hmsScanAnalyzerOptions) {
        HmsScan[] hmsScanArr = new HmsScan[0];
        if (f43545b == null) {
            IRemoteCreator iRemoteCreatorB = j.b(context);
            if (iRemoteCreatorB == null) {
                return hmsScanArr;
            }
            try {
                f43545b = iRemoteCreatorB.newRemoteDecoderDelegate();
            } catch (RemoteException unused) {
                com.huawei.hms.scankit.util.a.b("RemoteDecoder", "RemoteException");
            }
        }
        if (f43545b == null) {
            return hmsScanArr;
        }
        try {
            Bundle bundle = new Bundle();
            if (hmsScanAnalyzerOptions != null) {
                bundle.putInt(DetailRect.FORMAT_FLAG, hmsScanAnalyzerOptions.mode);
                bundle.putBoolean(DetailRect.PHOTO_MODE, hmsScanAnalyzerOptions.photoMode);
            }
            bundle.putInt(DetailRect.TYPE_TRANS, 3);
            bundle.putAll(C0621pb.a(context));
            HmsScan[] hmsScanArrDecodeWithBitmap = f43545b.decodeWithBitmap(ObjectWrapper.wrap(bitmap), ObjectWrapper.wrap(bundle));
            return hmsScanArrDecodeWithBitmap != null ? hmsScanArrDecodeWithBitmap : hmsScanArr;
        } catch (RemoteException unused2) {
            com.huawei.hms.scankit.util.a.b("RemoteDecoder", "RemoteException");
            return hmsScanArr;
        }
    }

    private static void a(Bundle bundle) {
        if (DynamicModuleInitializer.getContext() == null) {
            try {
                j.a(AGConnectInstance.getInstance().getContext());
            } catch (ClassNotFoundException unused) {
                com.huawei.hms.scankit.util.a.b("RemoteDecoder", "buildBitmapLog ClassNotFoundException");
            } catch (IllegalAccessException unused2) {
                com.huawei.hms.scankit.util.a.b("RemoteDecoder", "buildBitmapLog IllegalAccessException");
            } catch (Exception unused3) {
                com.huawei.hms.scankit.util.a.b("RemoteDecoder", "buildBitmapLog Exception");
            } catch (NoClassDefFoundError unused4) {
                com.huawei.hms.scankit.util.a.b("RemoteDecoder", "buildBitmapLog NoClassDefFoundError");
                return;
            } catch (NoSuchMethodException unused5) {
                com.huawei.hms.scankit.util.a.b("RemoteDecoder", "buildBitmapLog NoSuchMethodException");
            } catch (InvocationTargetException unused6) {
                com.huawei.hms.scankit.util.a.b("RemoteDecoder", "buildBitmapLog InvocationTargetException");
            }
        }
        if (f43544a == null) {
            try {
                f43544a = new C0613nb();
                f43544a.a(bundle);
            } catch (RuntimeException unused7) {
                com.huawei.hms.scankit.util.a.b("RemoteDecoder", "buildBitmapLog RuntimeException");
            } catch (Exception unused8) {
                com.huawei.hms.scankit.util.a.b("RemoteDecoder", "buildBitmapLog Exception");
            }
        }
    }

    public static Bundle a(String str, int i7, int i8, int i9, HmsBuildBitmapOption hmsBuildBitmapOption) {
        Bundle bundle = new Bundle();
        bundle.putInt("contentLength", str == null ? -1 : str.length());
        bundle.putInt("scanType", i7);
        bundle.putInt("reqWidth", i8);
        bundle.putInt("reqHeight", i9);
        bundle.putString("buildBitmapOption", hmsBuildBitmapOption == null ? BuildConfig.TRAVIS : hmsBuildBitmapOption.toString());
        bundle.putString(WiseOpenHianalyticsData.UNION_API_NAME, "BuildBitmap");
        bundle.putLong(WiseOpenHianalyticsData.UNION_CALLTIME, System.currentTimeMillis());
        bundle.putString("transId", UUID.randomUUID().toString());
        return bundle;
    }

    public static void a(int i7, Bitmap bitmap, Bundle bundle) {
        if (bundle != null) {
            bundle.putInt("result", i7);
            bundle.putInt("outputWidth", bitmap == null ? -1 : bitmap.getWidth());
            bundle.putInt("outputHeight", bitmap != null ? bitmap.getHeight() : -1);
            long j7 = bundle.getLong(WiseOpenHianalyticsData.UNION_CALLTIME);
            bundle.putLong(WiseOpenHianalyticsData.UNION_COSTTIME, System.currentTimeMillis() - j7);
            bundle.putString(WiseOpenHianalyticsData.UNION_CALLTIME, new f("yyyyMMddHHmmss.SSS").format(Long.valueOf(j7)));
            a(bundle);
        }
    }
}
