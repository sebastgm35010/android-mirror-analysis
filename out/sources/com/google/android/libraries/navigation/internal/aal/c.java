package com.google.android.libraries.navigation.internal.aal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f7816a = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final aa f7817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private LatLngBounds f7818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f7819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f7820e;

    public c() {
        aa aaVar = aa.f7657a;
        com.google.android.libraries.navigation.internal.aad.s.k(aaVar, "cameraUtils");
        this.f7817b = aaVar;
        this.f7818c = null;
        this.f7819d = 2.0f;
        this.f7820e = 21.0f;
    }

    private static double i(double d7, double d8, double d9) {
        return Math.max(Math.min(d7, d9), d8);
    }

    private static double j(double d7, double d8) {
        double dAbs = Math.abs(d7 - d8);
        return dAbs < 180.0d ? dAbs : 360.0d - dAbs;
    }

    private static float k(float f7, float f8, float f9) {
        return Math.max(Math.min(f7, f9), f8);
    }

    private final float l(float f7, LatLng latLng, boolean z6, com.google.android.libraries.navigation.internal.aad.ak akVar, double d7) {
        float fP = p(m(f7), z6, akVar, d7);
        h(latLng);
        return k(fP, 2.0f, 21.0f);
    }

    private final synchronized float m(float f7) {
        return k(f7, this.f7819d, this.f7820e);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0082 A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:4:0x0009, B:6:0x001e, B:8:0x0036, B:18:0x0057, B:20:0x0082, B:29:0x00b0, B:31:0x00c4, B:35:0x00cd, B:37:0x00f8, B:38:0x00fc, B:43:0x011e, B:50:0x012f, B:57:0x015f, B:61:0x01be, B:63:0x01cc, B:72:0x022f, B:74:0x0240, B:76:0x0246, B:81:0x024e, B:67:0x01dd, B:69:0x01ef, B:60:0x01a4, B:41:0x0105, B:42:0x010a, B:23:0x008a, B:24:0x0098, B:27:0x00a3, B:28:0x00ae), top: B:86:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0084  */
    /* JADX WARN: Code duplicated, block: B:23:0x008a A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:4:0x0009, B:6:0x001e, B:8:0x0036, B:18:0x0057, B:20:0x0082, B:29:0x00b0, B:31:0x00c4, B:35:0x00cd, B:37:0x00f8, B:38:0x00fc, B:43:0x011e, B:50:0x012f, B:57:0x015f, B:61:0x01be, B:63:0x01cc, B:72:0x022f, B:74:0x0240, B:76:0x0246, B:81:0x024e, B:67:0x01dd, B:69:0x01ef, B:60:0x01a4, B:41:0x0105, B:42:0x010a, B:23:0x008a, B:24:0x0098, B:27:0x00a3, B:28:0x00ae), top: B:86:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x009b  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a3 A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:4:0x0009, B:6:0x001e, B:8:0x0036, B:18:0x0057, B:20:0x0082, B:29:0x00b0, B:31:0x00c4, B:35:0x00cd, B:37:0x00f8, B:38:0x00fc, B:43:0x011e, B:50:0x012f, B:57:0x015f, B:61:0x01be, B:63:0x01cc, B:72:0x022f, B:74:0x0240, B:76:0x0246, B:81:0x024e, B:67:0x01dd, B:69:0x01ef, B:60:0x01a4, B:41:0x0105, B:42:0x010a, B:23:0x008a, B:24:0x0098, B:27:0x00a3, B:28:0x00ae), top: B:86:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00ae A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:4:0x0009, B:6:0x001e, B:8:0x0036, B:18:0x0057, B:20:0x0082, B:29:0x00b0, B:31:0x00c4, B:35:0x00cd, B:37:0x00f8, B:38:0x00fc, B:43:0x011e, B:50:0x012f, B:57:0x015f, B:61:0x01be, B:63:0x01cc, B:72:0x022f, B:74:0x0240, B:76:0x0246, B:81:0x024e, B:67:0x01dd, B:69:0x01ef, B:60:0x01a4, B:41:0x0105, B:42:0x010a, B:23:0x008a, B:24:0x0098, B:27:0x00a3, B:28:0x00ae), top: B:86:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f8 A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:4:0x0009, B:6:0x001e, B:8:0x0036, B:18:0x0057, B:20:0x0082, B:29:0x00b0, B:31:0x00c4, B:35:0x00cd, B:37:0x00f8, B:38:0x00fc, B:43:0x011e, B:50:0x012f, B:57:0x015f, B:61:0x01be, B:63:0x01cc, B:72:0x022f, B:74:0x0240, B:76:0x0246, B:81:0x024e, B:67:0x01dd, B:69:0x01ef, B:60:0x01a4, B:41:0x0105, B:42:0x010a, B:23:0x008a, B:24:0x0098, B:27:0x00a3, B:28:0x00ae), top: B:86:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0101  */
    /* JADX WARN: Code duplicated, block: B:41:0x0105 A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:4:0x0009, B:6:0x001e, B:8:0x0036, B:18:0x0057, B:20:0x0082, B:29:0x00b0, B:31:0x00c4, B:35:0x00cd, B:37:0x00f8, B:38:0x00fc, B:43:0x011e, B:50:0x012f, B:57:0x015f, B:61:0x01be, B:63:0x01cc, B:72:0x022f, B:74:0x0240, B:76:0x0246, B:81:0x024e, B:67:0x01dd, B:69:0x01ef, B:60:0x01a4, B:41:0x0105, B:42:0x010a, B:23:0x008a, B:24:0x0098, B:27:0x00a3, B:28:0x00ae), top: B:86:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x010a A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:4:0x0009, B:6:0x001e, B:8:0x0036, B:18:0x0057, B:20:0x0082, B:29:0x00b0, B:31:0x00c4, B:35:0x00cd, B:37:0x00f8, B:38:0x00fc, B:43:0x011e, B:50:0x012f, B:57:0x015f, B:61:0x01be, B:63:0x01cc, B:72:0x022f, B:74:0x0240, B:76:0x0246, B:81:0x024e, B:67:0x01dd, B:69:0x01ef, B:60:0x01a4, B:41:0x0105, B:42:0x010a, B:23:0x008a, B:24:0x0098, B:27:0x00a3, B:28:0x00ae), top: B:86:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0124  */
    /* JADX WARN: Code duplicated, block: B:49:0x012d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0151  */
    /* JADX WARN: Code duplicated, block: B:56:0x015d  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a4 A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:4:0x0009, B:6:0x001e, B:8:0x0036, B:18:0x0057, B:20:0x0082, B:29:0x00b0, B:31:0x00c4, B:35:0x00cd, B:37:0x00f8, B:38:0x00fc, B:43:0x011e, B:50:0x012f, B:57:0x015f, B:61:0x01be, B:63:0x01cc, B:72:0x022f, B:74:0x0240, B:76:0x0246, B:81:0x024e, B:67:0x01dd, B:69:0x01ef, B:60:0x01a4, B:41:0x0105, B:42:0x010a, B:23:0x008a, B:24:0x0098, B:27:0x00a3, B:28:0x00ae), top: B:86:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01cc A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:4:0x0009, B:6:0x001e, B:8:0x0036, B:18:0x0057, B:20:0x0082, B:29:0x00b0, B:31:0x00c4, B:35:0x00cd, B:37:0x00f8, B:38:0x00fc, B:43:0x011e, B:50:0x012f, B:57:0x015f, B:61:0x01be, B:63:0x01cc, B:72:0x022f, B:74:0x0240, B:76:0x0246, B:81:0x024e, B:67:0x01dd, B:69:0x01ef, B:60:0x01a4, B:41:0x0105, B:42:0x010a, B:23:0x008a, B:24:0x0098, B:27:0x00a3, B:28:0x00ae), top: B:86:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01dd A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:4:0x0009, B:6:0x001e, B:8:0x0036, B:18:0x0057, B:20:0x0082, B:29:0x00b0, B:31:0x00c4, B:35:0x00cd, B:37:0x00f8, B:38:0x00fc, B:43:0x011e, B:50:0x012f, B:57:0x015f, B:61:0x01be, B:63:0x01cc, B:72:0x022f, B:74:0x0240, B:76:0x0246, B:81:0x024e, B:67:0x01dd, B:69:0x01ef, B:60:0x01a4, B:41:0x0105, B:42:0x010a, B:23:0x008a, B:24:0x0098, B:27:0x00a3, B:28:0x00ae), top: B:86:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01ef A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:4:0x0009, B:6:0x001e, B:8:0x0036, B:18:0x0057, B:20:0x0082, B:29:0x00b0, B:31:0x00c4, B:35:0x00cd, B:37:0x00f8, B:38:0x00fc, B:43:0x011e, B:50:0x012f, B:57:0x015f, B:61:0x01be, B:63:0x01cc, B:72:0x022f, B:74:0x0240, B:76:0x0246, B:81:0x024e, B:67:0x01dd, B:69:0x01ef, B:60:0x01a4, B:41:0x0105, B:42:0x010a, B:23:0x008a, B:24:0x0098, B:27:0x00a3, B:28:0x00ae), top: B:86:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x022b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0240 A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:4:0x0009, B:6:0x001e, B:8:0x0036, B:18:0x0057, B:20:0x0082, B:29:0x00b0, B:31:0x00c4, B:35:0x00cd, B:37:0x00f8, B:38:0x00fc, B:43:0x011e, B:50:0x012f, B:57:0x015f, B:61:0x01be, B:63:0x01cc, B:72:0x022f, B:74:0x0240, B:76:0x0246, B:81:0x024e, B:67:0x01dd, B:69:0x01ef, B:60:0x01a4, B:41:0x0105, B:42:0x010a, B:23:0x008a, B:24:0x0098, B:27:0x00a3, B:28:0x00ae), top: B:86:0x0009 }] */
    private final synchronized CameraPosition n(@NonNull CameraPosition cameraPosition, double d7, com.google.android.libraries.navigation.internal.aad.ak akVar, boolean z6, double d8) {
        double d9;
        double d10;
        float fP;
        float f7;
        float f8;
        float fMin;
        boolean z7;
        double dAbs;
        double dAbs2;
        double dMin;
        int height;
        boolean z8;
        double dPow;
        boolean z9;
        double dLog;
        double dI;
        LatLng latLng;
        double d11;
        LatLng latLng2;
        float fL;
        try {
            com.google.android.libraries.navigation.internal.aad.s.c(!Float.isNaN(cameraPosition.zoom));
            LatLng latLng3 = cameraPosition.target;
            double d12 = latLng3.longitude;
            double degrees = latLng3.latitude;
            LatLngBounds latLngBounds = this.f7818c;
            if (latLngBounds != null) {
                LatLng latLng4 = latLngBounds.southwest;
                LatLng latLng5 = latLngBounds.northeast;
                degrees = i(degrees, latLng4.latitude, latLng5.latitude);
                d9 = d12;
                if (!o(latLngBounds, d9)) {
                    double d13 = latLng5.longitude;
                    double dJ = j(d13, d9);
                    double d14 = latLng4.longitude;
                    d10 = dJ <= j(d14, d9) ? d13 : d14;
                    degrees = degrees;
                }
                float fM = m(cameraPosition.zoom);
                com.google.android.libraries.navigation.internal.aad.s.c(!Float.isNaN(fM));
                fP = p(fM, z6, akVar, d8);
                com.google.android.libraries.navigation.internal.aad.s.c(!Float.isNaN(fP));
                f7 = ((float) d7) / 2.0f;
                if (fP >= 16.0f) {
                    f8 = 82.5f - f7;
                } else {
                    if (fP > 14.0f) {
                        fMin = Math.min(((((-14.0f) + fP) * 30.0f) / 2.0f) + 60.0f, 82.5f);
                    } else if (fP > 10.0f) {
                        fMin = ((((-10.0f) + fP) * 15.0f) / 4.0f) + 45.0f;
                    } else {
                        f8 = 45.0f - f7;
                    }
                    f8 = fMin - f7;
                }
                float f9 = cameraPosition.tilt;
                float f10 = cameraPosition.bearing;
                float fK = k(f9, 0.0f, f8);
                com.google.android.libraries.navigation.internal.aad.s.k(akVar, "view");
                if (akVar.getWidth() > 0 || akVar.getHeight() <= 0) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                com.google.android.libraries.navigation.internal.aad.s.b(z7, "Illegal view size: %s", akVar);
                double d15 = f10;
                dAbs = Math.abs(Math.cos(Math.toRadians(d15)));
                dAbs2 = Math.abs(Math.sin(Math.toRadians(d15)));
                if (dAbs < 1.0E-6d) {
                    if (dAbs2 < 1.0E-6d) {
                        height = akVar.getHeight();
                    } else {
                        dMin = Math.min(((double) akVar.getHeight()) / dAbs, ((double) akVar.getWidth()) / dAbs2);
                    }
                    double d16 = dMin / d8;
                    if (fP >= 0.0f || fP >= 50.0f) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    com.google.android.libraries.navigation.internal.aad.s.b(z8, "Unsupported zoom level: %s", Float.valueOf(fP));
                    dPow = d16 / (Math.pow(2.0d, fP) * 256.0d);
                    if (degrees > -90.0d || degrees >= 90.0d) {
                        z9 = false;
                    } else {
                        z9 = true;
                    }
                    com.google.android.libraries.navigation.internal.aad.s.b(z9, "Invalid latitude from [-90, 90]: %s", Double.valueOf(degrees));
                    dLog = Math.log(Math.tan((Math.toRadians(degrees) * 0.5d) + 0.7853981633974483d)) / 3.141592653589793d;
                    double dI2 = i(1.0d - dPow, 0.0d, 1.0d);
                    dI = i(dLog, -dI2, dI2);
                    if (dI == dLog) {
                        double dAtan = Math.atan(Math.exp(dI * 3.141592653589793d)) - 0.7853981633974483d;
                        degrees = Math.toDegrees(dAtan + dAtan);
                    }
                    latLng = cameraPosition.target;
                    if (Math.abs(degrees - latLng.latitude) <= 1.0E-6d || Math.abs(d10 - latLng.longitude) > 1.0E-6d) {
                        d11 = d10;
                        LatLng latLng6 = new LatLng(degrees, d11);
                        if (com.google.android.libraries.navigation.internal.aad.p.f(f7816a, 2)) {
                            com.google.android.libraries.navigation.internal.aad.aj.f(this).a("dest.lat", cameraPosition.target.latitude).a("dest.lng", cameraPosition.target.longitude).a("screenPercent", dPow).a("rawY", dLog).a("clampedY", dI).a("clampedLatitude", degrees).a("clampedLongitude", d11);
                        }
                        latLng2 = latLng6;
                    } else {
                        latLng2 = latLng;
                        fK = fK;
                    }
                    fL = l(fP, latLng2, z6, akVar, d8);
                    if (latLng2 != cameraPosition.target && fL == cameraPosition.zoom && fK == cameraPosition.tilt) {
                        return cameraPosition;
                    }
                    CameraPosition.Builder builder = new CameraPosition.Builder(cameraPosition);
                    builder.target(latLng2);
                    builder.zoom(fL);
                    builder.tilt(fK);
                    return builder.build();
                }
                height = akVar.getWidth();
                dMin = height;
                double d17 = dMin / d8;
                if (fP >= 0.0f) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                com.google.android.libraries.navigation.internal.aad.s.b(z8, "Unsupported zoom level: %s", Float.valueOf(fP));
                dPow = d17 / (Math.pow(2.0d, fP) * 256.0d);
                if (degrees > -90.0d) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                com.google.android.libraries.navigation.internal.aad.s.b(z9, "Invalid latitude from [-90, 90]: %s", Double.valueOf(degrees));
                dLog = Math.log(Math.tan((Math.toRadians(degrees) * 0.5d) + 0.7853981633974483d)) / 3.141592653589793d;
                double dI3 = i(1.0d - dPow, 0.0d, 1.0d);
                dI = i(dLog, -dI3, dI3);
                if (dI == dLog) {
                    double dAtan2 = Math.atan(Math.exp(dI * 3.141592653589793d)) - 0.7853981633974483d;
                    degrees = Math.toDegrees(dAtan2 + dAtan2);
                }
                latLng = cameraPosition.target;
                if (Math.abs(degrees - latLng.latitude) <= 1.0E-6d) {
                    d11 = d10;
                    LatLng latLng7 = new LatLng(degrees, d11);
                    if (com.google.android.libraries.navigation.internal.aad.p.f(f7816a, 2)) {
                        com.google.android.libraries.navigation.internal.aad.aj.f(this).a("dest.lat", cameraPosition.target.latitude).a("dest.lng", cameraPosition.target.longitude).a("screenPercent", dPow).a("rawY", dLog).a("clampedY", dI).a("clampedLatitude", degrees).a("clampedLongitude", d11);
                    }
                    latLng2 = latLng7;
                } else {
                    d11 = d10;
                    LatLng latLng8 = new LatLng(degrees, d11);
                    if (com.google.android.libraries.navigation.internal.aad.p.f(f7816a, 2)) {
                        com.google.android.libraries.navigation.internal.aad.aj.f(this).a("dest.lat", cameraPosition.target.latitude).a("dest.lng", cameraPosition.target.longitude).a("screenPercent", dPow).a("rawY", dLog).a("clampedY", dI).a("clampedLatitude", degrees).a("clampedLongitude", d11);
                    }
                    latLng2 = latLng8;
                }
                fL = l(fP, latLng2, z6, akVar, d8);
                if (latLng2 != cameraPosition.target) {
                }
                CameraPosition.Builder builder2 = new CameraPosition.Builder(cameraPosition);
                builder2.target(latLng2);
                builder2.zoom(fL);
                builder2.tilt(fK);
                return builder2.build();
            }
            d9 = d12;
            d10 = d9;
            float fM2 = m(cameraPosition.zoom);
            com.google.android.libraries.navigation.internal.aad.s.c(!Float.isNaN(fM2));
            fP = p(fM2, z6, akVar, d8);
            com.google.android.libraries.navigation.internal.aad.s.c(!Float.isNaN(fP));
            f7 = ((float) d7) / 2.0f;
            if (fP >= 16.0f) {
                f8 = 82.5f - f7;
            } else {
                if (fP > 14.0f) {
                    fMin = Math.min(((((-14.0f) + fP) * 30.0f) / 2.0f) + 60.0f, 82.5f);
                } else if (fP > 10.0f) {
                    fMin = ((((-10.0f) + fP) * 15.0f) / 4.0f) + 45.0f;
                } else {
                    f8 = 45.0f - f7;
                }
                f8 = fMin - f7;
            }
            float f11 = cameraPosition.tilt;
            float f12 = cameraPosition.bearing;
            float fK2 = k(f11, 0.0f, f8);
            com.google.android.libraries.navigation.internal.aad.s.k(akVar, "view");
            if (akVar.getWidth() > 0) {
                z7 = false;
            } else {
                z7 = false;
            }
            com.google.android.libraries.navigation.internal.aad.s.b(z7, "Illegal view size: %s", akVar);
            double d18 = f12;
            dAbs = Math.abs(Math.cos(Math.toRadians(d18)));
            dAbs2 = Math.abs(Math.sin(Math.toRadians(d18)));
            if (dAbs < 1.0E-6d) {
                if (dAbs2 < 1.0E-6d) {
                    height = akVar.getHeight();
                } else {
                    dMin = Math.min(((double) akVar.getHeight()) / dAbs, ((double) akVar.getWidth()) / dAbs2);
                }
                double d19 = dMin / d8;
                if (fP >= 0.0f) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                com.google.android.libraries.navigation.internal.aad.s.b(z8, "Unsupported zoom level: %s", Float.valueOf(fP));
                dPow = d19 / (Math.pow(2.0d, fP) * 256.0d);
                if (degrees > -90.0d) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                com.google.android.libraries.navigation.internal.aad.s.b(z9, "Invalid latitude from [-90, 90]: %s", Double.valueOf(degrees));
                dLog = Math.log(Math.tan((Math.toRadians(degrees) * 0.5d) + 0.7853981633974483d)) / 3.141592653589793d;
                double dI4 = i(1.0d - dPow, 0.0d, 1.0d);
                dI = i(dLog, -dI4, dI4);
                if (dI == dLog) {
                    double dAtan3 = Math.atan(Math.exp(dI * 3.141592653589793d)) - 0.7853981633974483d;
                    degrees = Math.toDegrees(dAtan3 + dAtan3);
                }
                latLng = cameraPosition.target;
                if (Math.abs(degrees - latLng.latitude) <= 1.0E-6d) {
                    d11 = d10;
                    LatLng latLng9 = new LatLng(degrees, d11);
                    if (com.google.android.libraries.navigation.internal.aad.p.f(f7816a, 2)) {
                        com.google.android.libraries.navigation.internal.aad.aj.f(this).a("dest.lat", cameraPosition.target.latitude).a("dest.lng", cameraPosition.target.longitude).a("screenPercent", dPow).a("rawY", dLog).a("clampedY", dI).a("clampedLatitude", degrees).a("clampedLongitude", d11);
                    }
                    latLng2 = latLng9;
                } else {
                    d11 = d10;
                    LatLng latLng10 = new LatLng(degrees, d11);
                    if (com.google.android.libraries.navigation.internal.aad.p.f(f7816a, 2)) {
                        com.google.android.libraries.navigation.internal.aad.aj.f(this).a("dest.lat", cameraPosition.target.latitude).a("dest.lng", cameraPosition.target.longitude).a("screenPercent", dPow).a("rawY", dLog).a("clampedY", dI).a("clampedLatitude", degrees).a("clampedLongitude", d11);
                    }
                    latLng2 = latLng10;
                }
                fL = l(fP, latLng2, z6, akVar, d8);
                if (latLng2 != cameraPosition.target) {
                }
                CameraPosition.Builder builder3 = new CameraPosition.Builder(cameraPosition);
                builder3.target(latLng2);
                builder3.zoom(fL);
                builder3.tilt(fK2);
                return builder3.build();
            }
            height = akVar.getWidth();
            dMin = height;
            double d110 = dMin / d8;
            if (fP >= 0.0f) {
                z8 = false;
            } else {
                z8 = false;
            }
            com.google.android.libraries.navigation.internal.aad.s.b(z8, "Unsupported zoom level: %s", Float.valueOf(fP));
            dPow = d110 / (Math.pow(2.0d, fP) * 256.0d);
            if (degrees > -90.0d) {
                z9 = false;
            } else {
                z9 = false;
            }
            com.google.android.libraries.navigation.internal.aad.s.b(z9, "Invalid latitude from [-90, 90]: %s", Double.valueOf(degrees));
            dLog = Math.log(Math.tan((Math.toRadians(degrees) * 0.5d) + 0.7853981633974483d)) / 3.141592653589793d;
            double dI5 = i(1.0d - dPow, 0.0d, 1.0d);
            dI = i(dLog, -dI5, dI5);
            if (dI == dLog) {
                double dAtan4 = Math.atan(Math.exp(dI * 3.141592653589793d)) - 0.7853981633974483d;
                degrees = Math.toDegrees(dAtan4 + dAtan4);
            }
            latLng = cameraPosition.target;
            if (Math.abs(degrees - latLng.latitude) <= 1.0E-6d) {
                d11 = d10;
                LatLng latLng11 = new LatLng(degrees, d11);
                if (com.google.android.libraries.navigation.internal.aad.p.f(f7816a, 2)) {
                    com.google.android.libraries.navigation.internal.aad.aj.f(this).a("dest.lat", cameraPosition.target.latitude).a("dest.lng", cameraPosition.target.longitude).a("screenPercent", dPow).a("rawY", dLog).a("clampedY", dI).a("clampedLatitude", degrees).a("clampedLongitude", d11);
                }
                latLng2 = latLng11;
            } else {
                d11 = d10;
                LatLng latLng12 = new LatLng(degrees, d11);
                if (com.google.android.libraries.navigation.internal.aad.p.f(f7816a, 2)) {
                    com.google.android.libraries.navigation.internal.aad.aj.f(this).a("dest.lat", cameraPosition.target.latitude).a("dest.lng", cameraPosition.target.longitude).a("screenPercent", dPow).a("rawY", dLog).a("clampedY", dI).a("clampedLatitude", degrees).a("clampedLongitude", d11);
                }
                latLng2 = latLng12;
            }
            fL = l(fP, latLng2, z6, akVar, d8);
            if (latLng2 != cameraPosition.target) {
            }
            CameraPosition.Builder builder4 = new CameraPosition.Builder(cameraPosition);
            builder4.target(latLng2);
            builder4.zoom(fL);
            builder4.tilt(fK2);
            return builder4.build();
        } catch (Throwable th) {
            throw th;
        }
    }

    private static synchronized boolean o(LatLngBounds latLngBounds, double d7) {
        double d8 = latLngBounds.southwest.longitude;
        double d9 = latLngBounds.northeast.longitude;
        if (d8 <= d9) {
            return d8 <= d7 && d7 <= d9;
        }
        return d8 <= d7 || d7 <= d9;
    }

    private static float p(float f7, boolean z6, com.google.android.libraries.navigation.internal.aad.ak akVar, double d7) {
        if (!z6) {
            return f7;
        }
        double width = akVar.getWidth();
        double height = akVar.getHeight();
        com.google.android.libraries.navigation.internal.aad.s.l(width, "screenWidthPx is 0");
        com.google.android.libraries.navigation.internal.aad.s.l(height, "screenHeightPx is 0");
        com.google.android.libraries.navigation.internal.aad.s.l(d7, "screenDensity is 0");
        return Math.max(f7, (float) Math.ceil(aa.a(1073741824, (int) (((double) ((int) Math.ceil(Math.hypot(width, height)))) + (256.0d * d7)), d7)));
    }

    public final synchronized float a(float f7, LatLng latLng, be beVar) {
        return l(f7, latLng, beVar.x(), beVar.k(), beVar.f7787a);
    }

    @NonNull
    public final CameraPosition b(@NonNull CameraPosition cameraPosition, @NonNull aw awVar) {
        double dA = awVar.a();
        com.google.android.libraries.navigation.internal.aad.ak akVarG = awVar.g();
        awVar.j();
        return n(cameraPosition, dA, akVarG, awVar.f7766a.x(), awVar.b());
    }

    @NonNull
    public final CameraPosition c(@NonNull CameraPosition cameraPosition, @NonNull be beVar) {
        com.google.android.libraries.navigation.internal.aad.s.k(beVar, "worldModelState");
        return n(cameraPosition, beVar.a(), beVar.k(), beVar.x(), beVar.f7787a);
    }

    public final synchronized void d() {
        this.f7819d = 2.0f;
        this.f7820e = 21.0f;
    }

    public final synchronized void e(@Nullable LatLngBounds latLngBounds) {
        this.f7818c = latLngBounds;
    }

    public final synchronized void f(float f7) {
        float fK = k(f7, 2.0f, 21.0f);
        this.f7820e = fK;
        this.f7819d = Math.min(fK, this.f7819d);
    }

    public final synchronized void g(float f7) {
        float fK = k(f7, 2.0f, 21.0f);
        this.f7819d = fK;
        this.f7820e = Math.max(fK, this.f7820e);
    }

    public final void h(@NonNull LatLng latLng) {
        com.google.android.libraries.navigation.internal.aad.s.k(latLng, "latLng");
    }
}
