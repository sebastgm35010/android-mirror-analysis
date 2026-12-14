package com.huawei.hms.scankit;

import android.content.Context;
import androidx.core.view.ViewCompat;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static byte[] f44683a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static byte[] f44684b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static byte[] f44685c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static float[] f44686d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f44687e = 8136;

    public static int a() {
        return f44687e;
    }

    public static byte[] b() {
        return f44684b;
    }

    public static void c(Context context, String str) {
        com.huawei.hms.scankit.util.a.c("MsModel", "load model...." + str);
        if (f44683a != null) {
            return;
        }
        InputStream inputStreamOpen = null;
        try {
            try {
                try {
                    inputStreamOpen = context.getAssets().open(str);
                    StringBuilder sb = new StringBuilder();
                    sb.append("inputStream");
                    sb.append(inputStreamOpen);
                    com.huawei.hms.scankit.util.a.c("MsModel", sb.toString());
                    byte[] bArr = new byte[inputStreamOpen.available()];
                    inputStreamOpen.read(bArr);
                    inputStreamOpen.close();
                    f44683a = bArr;
                    inputStreamOpen.close();
                } catch (IOException unused) {
                    com.huawei.hms.scankit.util.a.b("MsModel", "loadModel inputStream.close() IOException");
                }
            } catch (IOException unused2) {
                com.huawei.hms.scankit.util.a.b("MsModel", "loadModel IOException");
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
            } catch (Exception unused3) {
                com.huawei.hms.scankit.util.a.b("MsModel", "loadModel Exception");
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
            }
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (IOException unused4) {
                    com.huawei.hms.scankit.util.a.b("MsModel", "loadModel inputStream.close() IOException");
                }
            }
            throw th;
        }
    }

    public static byte[] d() {
        return f44683a;
    }

    public static float[] e() {
        return f44686d;
    }

    public static float a(byte[] bArr, int i7) {
        return Float.intBitsToFloat((int) ((((long) bArr[i7 + 3]) << 24) | ((long) (((int) (((long) (((int) (((long) (bArr[i7] & 255)) | (((long) bArr[i7 + 1]) << 8))) & 65535)) | (((long) bArr[i7 + 2]) << 16))) & ViewCompat.MEASURED_SIZE_MASK))));
    }

    public static void b(Context context, String str) {
        com.huawei.hms.scankit.util.a.c("MsModel", "load corner model...." + str);
        if (f44685c != null) {
            return;
        }
        InputStream inputStreamOpen = null;
        try {
            try {
                try {
                    inputStreamOpen = context.getAssets().open(str);
                    StringBuilder sb = new StringBuilder();
                    sb.append("4inputStream");
                    sb.append(inputStreamOpen);
                    com.huawei.hms.scankit.util.a.c("MsModel", sb.toString());
                    byte[] bArr = new byte[inputStreamOpen.available()];
                    inputStreamOpen.read(bArr);
                    inputStreamOpen.close();
                    f44685c = bArr;
                    inputStreamOpen.close();
                } catch (IOException unused) {
                    com.huawei.hms.scankit.util.a.b("MsModel", "loadConerModel inputStream.close() IOException");
                }
            } catch (IOException unused2) {
                com.huawei.hms.scankit.util.a.b("MsModel", "loadConerModel IOException");
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
            } catch (Exception unused3) {
                com.huawei.hms.scankit.util.a.b("MsModel", "loadConerModel Exception");
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
            }
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (IOException unused4) {
                    com.huawei.hms.scankit.util.a.b("MsModel", "loadConerModel inputStream.close() IOException");
                }
            }
            throw th;
        }
    }

    public static void d(Context context, String str) {
        com.huawei.hms.scankit.util.a.c("MsModel", "ms anrchos...." + str);
        if (f44686d != null) {
            return;
        }
        InputStream inputStreamOpen = null;
        try {
            try {
                try {
                    try {
                        inputStreamOpen = context.getAssets().open(str);
                        StringBuilder sb = new StringBuilder();
                        sb.append("2inputStream");
                        sb.append(inputStreamOpen);
                        com.huawei.hms.scankit.util.a.c("MsModel", sb.toString());
                        int iAvailable = inputStreamOpen.available();
                        byte[] bArr = new byte[iAvailable];
                        inputStreamOpen.read(bArr);
                        inputStreamOpen.close();
                        f44686d = new float[iAvailable / 4];
                        int i7 = 0;
                        while (true) {
                            float[] fArr = f44686d;
                            if (i7 >= fArr.length) {
                                inputStreamOpen.close();
                                return;
                            } else {
                                fArr[i7] = a(bArr, i7 * 4);
                                i7++;
                            }
                        }
                    } catch (IOException unused) {
                        com.huawei.hms.scankit.util.a.b("MsModel", "loadMsAnchors inputStream.close() IOException");
                    }
                } catch (IOException unused2) {
                    com.huawei.hms.scankit.util.a.b("MsModel", "loadMsAnchors IOException");
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                }
            } catch (Exception unused3) {
                com.huawei.hms.scankit.util.a.b("MsModel", "loadMsAnchors Exception");
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    inputStreamOpen.close();
                } catch (IOException unused4) {
                    com.huawei.hms.scankit.util.a.b("MsModel", "loadMsAnchors inputStream.close() IOException");
                }
            }
            throw th;
        }
    }

    public static void a(Context context, String str) {
        com.huawei.hms.scankit.util.a.c("MsModel", "load angle model...." + str);
        if (f44684b != null) {
            return;
        }
        InputStream inputStreamOpen = null;
        try {
            try {
                try {
                    inputStreamOpen = context.getAssets().open(str);
                    StringBuilder sb = new StringBuilder();
                    sb.append("3inputStream");
                    sb.append(inputStreamOpen);
                    com.huawei.hms.scankit.util.a.c("MsModel", sb.toString());
                    byte[] bArr = new byte[inputStreamOpen.available()];
                    inputStreamOpen.read(bArr);
                    inputStreamOpen.close();
                    f44684b = bArr;
                    inputStreamOpen.close();
                } catch (IOException unused) {
                    com.huawei.hms.scankit.util.a.b("MsModel", "loadAngleModel inputStream.close() IOException");
                }
            } catch (IOException unused2) {
                com.huawei.hms.scankit.util.a.b("MsModel", "loadAngleModel IOException");
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
            } catch (Exception unused3) {
                com.huawei.hms.scankit.util.a.b("MsModel", "loadAngleModel Exception");
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
            }
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (IOException unused4) {
                    com.huawei.hms.scankit.util.a.b("MsModel", "loadAngleModel inputStream.close() IOException");
                }
            }
            throw th;
        }
    }

    public static byte[] c() {
        return f44685c;
    }
}
