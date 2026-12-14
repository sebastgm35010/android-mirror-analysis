package net.easyconn.server;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.Data;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.i1;
import net.easyconn.carman.utils.FileStorageManager;
import net.easyconn.carman.utils.L;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map f58666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static Context f58667b;

    class a extends Thread {
        a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            String strG = k.g();
            if (!TextUtils.isEmpty(strG) && k.f()) {
                k.h(new File("/data/local/tmp/" + strG));
            }
        }
    }

    static {
        HashMap map = new HashMap();
        f58666a = map;
        map.put(9, "libeasyconnrv23.so");
        f58666a.put(10, "libeasyconnrv23.so");
        f58666a.put(14, "libeasyconnrv40.so");
        f58666a.put(15, "libeasyconnrv40.so");
        f58666a.put(16, "libeasyconnrv40.so");
        f58666a.put(17, "libeasyconnrv42.so");
        f58666a.put(18, "libeasyconnrv42.so");
        f58666a.put(19, "libeasyconnrv44.so");
        f58666a.put(20, "libeasyconnrv44.so");
        f58666a.put(21, "libeasyconnrv50.so");
        f58666a.put(22, "libeasyconnrv50.so");
        f58666a.put(23, "libeasyconnrv60.so");
        f58666a.put(24, "libeasyconnrv70.so");
        f58666a.put(25, "libeasyconnrv71.so");
        f58666a.put(26, "libeasyconnrv80.so");
    }

    public static void d(Context context) {
        L.d("RV20XXUpdate", "checkUpdate start...");
        f58667b = context;
        new a("RV20XXUpdate").start();
    }

    private static String e(String str) {
        String str2 = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(str).getInputStream()));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                str2 = str2 + line + "\n";
            }
            L.d("RV20XXUpdate", "=====================> doExec s=" + str2);
        } catch (IOException e7) {
            L.e("RV20XXUpdate", e7);
        }
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean f() {
        String str = "x86";
        try {
            L.d("RV20XXUpdate", "downloadRV20XX start");
            String strE = e("getprop ro.product.cpu.abi");
            if (strE == null || strE.indexOf("x86") == -1) {
                str = "arm";
            }
            File file = new File(FileStorageManager.getRvDir(), "econn_rv_20xx.zip");
            String strM = file.exists() ? l.m(file) : "0";
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("package_name", "rv.carbit.com");
            jSONObject2.put("md5", strM);
            jSONObject2.put("system", str);
            jSONObject2.put(WiseOpenHianalyticsData.UNION_VERSION, "2.0");
            jSONObject.put("context", jSONObject2);
            JSONObject jSONObjectG = t5.a.g(d.f58653a + "v1.0/yl-rv-check-for-update.json", jSONObject.toString(), t5.c.d(f58667b, null).toString(), t5.c.c(f58667b).toString());
            if (jSONObjectG == null) {
                return false;
            }
            if ((jSONObjectG.optInt("code") + "").equals("0")) {
                if (jSONObjectG.has("context")) {
                    return p.g(f58667b, jSONObjectG.getJSONObject("context").getJSONObject("client_version").getString("file_url"), FileStorageManager.getRvDir(), "econn_rv_20xx.zip", false);
                }
                return true;
            }
        } catch (Exception e7) {
            L.e("RV20XXUpdate", e7);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String g() {
        Object[] array = f58666a.keySet().toArray();
        Arrays.sort(array);
        String str = "";
        for (Object obj : array) {
            Integer num = (Integer) obj;
            int iIntValue = num.intValue();
            if (new File("/data/local/tmp/" + ((String) f58666a.get(num))).exists()) {
                str = (String) f58666a.get(num);
                if (iIntValue == Build.VERSION.SDK_INT) {
                    return str;
                }
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:104:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00ed A[Catch: IOException -> 0x00bc, TRY_ENTER, TRY_LEAVE, TryCatch #17 {IOException -> 0x00bc, blocks: (B:75:0x00ed, B:51:0x00b8), top: B:111:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:93:0x00f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0107 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static boolean h(File file) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        ZipEntry entry;
        L.d("RV20XXUpdate", "unZipAndReplaceSo start");
        if (file == null) {
            return false;
        }
        InputStream fileInputStream = null;
        FileOutputStream fileOutputStream3 = null;
        fileInputStream = null;
        try {
            try {
                L.d("RV20XXUpdate", "unZipSo start");
                ZipFile zipFile = new ZipFile(new File(FileStorageManager.getRvDir(), "econn_rv_20xx.zip").getAbsoluteFile());
                String str = (String) f58666a.get(Integer.valueOf(Build.VERSION.SDK_INT));
                if (str == null || (entry = zipFile.getEntry(str)) == null) {
                    return false;
                }
                InputStream inputStream = zipFile.getInputStream(entry);
                try {
                    File file2 = new File(FileStorageManager.getRvDir(), str);
                    fileOutputStream = new FileOutputStream(file2, false);
                    try {
                        byte[] bArr = new byte[Data.MAX_DATA_BYTES];
                        while (true) {
                            int i7 = inputStream.read(bArr);
                            if (i7 <= 0) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i7);
                            fileInputStream = inputStream;
                        }
                        fileOutputStream.flush();
                        if (!l.m(file).equals(l.m(file2))) {
                            L.d("RV20XXUpdate", "ReplaceSo start");
                            fileOutputStream2 = new FileOutputStream(file, false);
                            try {
                                fileInputStream = new FileInputStream(file2);
                                while (true) {
                                    try {
                                        try {
                                            int i8 = fileInputStream.read(bArr);
                                            if (i8 <= 0) {
                                                break;
                                            }
                                            fileOutputStream2.write(bArr, 0, i8);
                                        } catch (Exception e7) {
                                            e = e7;
                                            L.d("RV20XXUpdate", e.getMessage());
                                            if (fileInputStream != null) {
                                                try {
                                                    fileInputStream.close();
                                                } catch (IOException e8) {
                                                    L.e("RV20XXUpdate", e8);
                                                }
                                            }
                                            if (fileOutputStream2 != null) {
                                                try {
                                                    fileOutputStream2.close();
                                                } catch (IOException e9) {
                                                    L.e("RV20XXUpdate", e9);
                                                }
                                            }
                                            if (fileOutputStream != null) {
                                                fileOutputStream.close();
                                            }
                                            return false;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        if (fileInputStream != null) {
                                            try {
                                                fileInputStream.close();
                                            } catch (IOException e10) {
                                                L.e("RV20XXUpdate", e10);
                                            }
                                        }
                                        if (fileOutputStream2 != null) {
                                            try {
                                                fileOutputStream2.close();
                                            } catch (IOException e11) {
                                                L.e("RV20XXUpdate", e11);
                                            }
                                        }
                                        if (fileOutputStream != null) {
                                            throw th;
                                        }
                                        try {
                                            fileOutputStream.close();
                                            throw th;
                                        } catch (IOException e12) {
                                            L.e("RV20XXUpdate", e12);
                                            throw th;
                                        }
                                    }
                                }
                                i1.onAction(NewMotion.GLOBAL_STATUS.value, "RV_20xx_update_success");
                                inputStream = fileInputStream;
                                fileOutputStream3 = fileOutputStream2;
                            } catch (Exception e13) {
                                e = e13;
                                fileInputStream = inputStream;
                            } catch (Throwable th2) {
                                th = th2;
                                fileInputStream = inputStream;
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                                if (fileOutputStream2 != null) {
                                    fileOutputStream2.close();
                                }
                                if (fileOutputStream != null) {
                                    throw th;
                                }
                                fileOutputStream.close();
                                throw th;
                            }
                        }
                        try {
                            inputStream.close();
                        } catch (IOException e14) {
                            L.e("RV20XXUpdate", e14);
                        }
                        if (fileOutputStream3 != null) {
                            try {
                                fileOutputStream3.close();
                            } catch (IOException e15) {
                                L.e("RV20XXUpdate", e15);
                            }
                        }
                        fileOutputStream.close();
                    } catch (Exception e16) {
                        e = e16;
                        fileOutputStream2 = null;
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream2 = null;
                    }
                } catch (Exception e17) {
                    e = e17;
                    fileOutputStream = null;
                    fileOutputStream2 = null;
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream = null;
                    fileOutputStream2 = null;
                }
                return false;
            } catch (IOException e18) {
                L.e("RV20XXUpdate", e18);
            }
        } catch (Exception e19) {
            e = e19;
            fileOutputStream = null;
            fileOutputStream2 = null;
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
            fileOutputStream2 = null;
        }
        L.d("RV20XXUpdate", e.getMessage());
        if (fileInputStream != null) {
            fileInputStream.close();
        }
        if (fileOutputStream2 != null) {
            fileOutputStream2.close();
        }
        if (fileOutputStream != null) {
            fileOutputStream.close();
        }
        return false;
    }
}
