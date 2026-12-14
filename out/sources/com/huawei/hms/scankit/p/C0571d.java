package com.huawei.hms.scankit.p;

import android.graphics.Point;
import android.hardware.Camera;
import android.os.Build;
import android.util.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C0571d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C0567c f44341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Point f44342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Point f44343c;

    private void b(Camera.Parameters parameters) {
        if (parameters.isZoomSupported()) {
            parameters.setZoom(1);
        } else {
            Log.w("CameraManager", "initCameraParameters::setDefaultZoom not support zoom");
        }
    }

    private void c(Camera.Parameters parameters) {
        String str;
        String[] strArr = {"continuous-picture", "continuous-video", TtmlNode.TEXT_EMPHASIS_AUTO};
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        if (supportedFocusModes == null) {
            Log.w("CameraManager", "setFocusMode failed, use default");
            return;
        }
        int i7 = 0;
        while (true) {
            if (i7 >= 3) {
                str = null;
                break;
            }
            str = strArr[i7];
            if (supportedFocusModes.contains(str)) {
                break;
            } else {
                i7++;
            }
        }
        if (str != null) {
            Log.i("CameraManager", "setFocusMode: " + str);
            parameters.setFocusMode(str);
        }
    }

    void a(Camera camera, C0567c c0567c) {
        if (camera == null || c0567c == null) {
            throw new IllegalArgumentException("initCameraParameters param is invalid");
        }
        Camera.Parameters parameters = camera.getParameters();
        this.f44341a = c0567c;
        this.f44342b = a(parameters, c0567c.a(), false);
        Log.d("CameraManager", "initCameraParameters previewCameraSize: " + this.f44342b.toString());
        if (c0567c.c() == 0) {
            this.f44343c = a(parameters, c0567c.a(), true);
            Log.d("CameraManager", "initCameraParameters pictureCameraSize: " + this.f44343c.toString());
        }
        a(camera, this.f44342b, this.f44343c);
    }

    Point a() {
        return this.f44342b;
    }

    private void a(Camera camera, Point point, Point point2) {
        if (this.f44341a == null) {
            return;
        }
        Camera.Parameters parameters = camera.getParameters();
        parameters.setPreviewSize(point.x, point.y);
        if (this.f44341a.c() == 0) {
            parameters.setPictureSize(point2.x, point2.y);
        }
        if (this.f44341a.b() != 1) {
            a(parameters);
        }
        c(parameters);
        b(parameters);
        if (this.f44341a.e()) {
            parameters.setRecordingHint(true);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            a(parameters, true);
        }
        camera.setParameters(parameters);
    }

    public static void a(Camera.Parameters parameters, boolean z6) {
        try {
            Method method = Camera.Parameters.class.getMethod("setScanOptEnable", Boolean.TYPE);
            if (method != null) {
                method.invoke(parameters, Boolean.valueOf(z6));
                StringBuilder sb = new StringBuilder();
                sb.append("setScanOptEnable isOpt ");
                sb.append(z6);
                Log.i("CameraManager", sb.toString());
            }
        } catch (IllegalAccessException unused) {
            Log.e("CameraManager", "setScanOptEnable reflection IllegalAccessException");
        } catch (NoSuchMethodException unused2) {
            Log.e("CameraManager", "setScanOptEnable reflection NoSuchMethodException");
        } catch (InvocationTargetException unused3) {
            Log.e("CameraManager", "setScanOptEnable reflection InvocationTargetException");
        } catch (Exception unused4) {
            Log.e("CameraManager", "setScanOptEnable reflection Exception");
        }
    }

    private Point a(Camera.Parameters parameters, Point point, boolean z6) {
        List<Camera.Size> supportedPictureSizes;
        if (!z6) {
            supportedPictureSizes = parameters.getSupportedPreviewSizes();
        } else {
            supportedPictureSizes = parameters.getSupportedPictureSizes();
        }
        if (supportedPictureSizes != null && !supportedPictureSizes.isEmpty()) {
            return a(supportedPictureSizes, point);
        }
        Log.e("CameraManager", "CameraConfigImpl::findCameraResolution camera not support");
        return new Point(0, 0);
    }

    private Point a(List<Camera.Size> list, Point point) {
        double d7 = ((double) point.x) / ((double) point.y);
        int i7 = 0;
        double dAbs = Double.MAX_VALUE;
        int i8 = 0;
        for (Camera.Size size : list) {
            int i9 = size.width;
            int i10 = size.height;
            if (i9 == point.x && i10 == point.y) {
                return new Point(i9, i10);
            }
            if (i9 * i10 >= 153600.0d) {
                double d8 = (((double) i9) / ((double) i10)) - d7;
                if (Math.abs(d8) < dAbs) {
                    dAbs = Math.abs(d8);
                    i8 = i10;
                    i7 = i9;
                }
            }
        }
        return new Point(i7, i8);
    }

    private void a(Camera.Parameters parameters) {
        C0567c c0567c = this.f44341a;
        if (c0567c == null) {
            return;
        }
        String strF = c0567c.f();
        if (!strF.equals("off") && !strF.equals("torch")) {
            strF = "off";
        }
        parameters.setFlashMode(strF);
    }
}
