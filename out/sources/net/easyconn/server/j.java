package net.easyconn.server;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.Data;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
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
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f58664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static Context f58665b;

    class a extends Thread {
        a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            String strE = j.e();
            if (!TextUtils.isEmpty(strE) && j.d()) {
                j.f(new File("/data/local/tmp/" + strE));
            }
        }
    }

    static {
        HashMap map = new HashMap();
        f58664a = map;
        map.put(9, "easyconnrv23");
        map.put(10, "easyconnrv23");
        map.put(14, "easyconnrv40");
        map.put(15, "easyconnrv40");
        map.put(16, "easyconnrv40");
        map.put(17, "easyconnrv42");
        map.put(18, "easyconnrv43");
        map.put(19, "easyconnrv44");
        map.put(20, "easyconnrv44");
        map.put(21, "easyconnrv50");
        map.put(22, "easyconnrv50");
        map.put(23, "easyconnrv60");
        map.put(24, "easyconnrv70");
        map.put(25, "easyconnrv71");
    }

    public static void c(Context context) {
        L.d("RV10XXUpdate", "checkUpdate start...");
        f58665b = context;
        new a("RV10XXUpdate").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean d() {
        try {
            L.d("RV10XXUpdate", "downloadRV10XX start");
            File file = new File(FileStorageManager.getRvDir(), "econn_rv_10xx.zip");
            String strM = file.exists() ? l.m(file) : "0";
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("package_name", "rv.carbit.com");
            jSONObject2.put("md5", strM);
            jSONObject2.put("system", "arm");
            jSONObject2.put(WiseOpenHianalyticsData.UNION_VERSION, "1.0");
            jSONObject.put("context", jSONObject2);
            JSONObject jSONObjectG = t5.a.g(d.f58653a + "v1.0/yl-rv-check-for-update.json", jSONObject.toString(), t5.c.d(f58665b, null).toString(), t5.c.c(f58665b).toString());
            if (jSONObjectG == null) {
                return false;
            }
            if ((jSONObjectG.optInt("code") + "").equals("0")) {
                if (jSONObjectG.has("context")) {
                    return p.g(f58665b, jSONObjectG.getJSONObject("context").getJSONObject("client_version").getString("file_url"), FileStorageManager.getRvDir(), "econn_rv_10xx.zip", false);
                }
                return true;
            }
        } catch (Exception e7) {
            L.e("RV10XXUpdate", e7);
        }
        return false;
    }

    public static String e() {
        return new File("/data/local/tmp/easyconnrv").exists() ? "easyconnrv" : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x00ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00de A[Catch: IOException -> 0x00ad, TRY_ENTER, TRY_LEAVE, TryCatch #6 {IOException -> 0x00ad, blocks: (B:75:0x00de, B:51:0x00a9), top: B:99:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x00d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static boolean f(File file) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        ZipEntry entry;
        if (file == null) {
            return false;
        }
        InputStream inputStream = null;
        FileOutputStream fileOutputStream3 = null;
        inputStream = null;
        InputStream fileInputStream = null;
        try {
            try {
                try {
                    ZipFile zipFile = new ZipFile(new File(FileStorageManager.getRvDir(), "econn_rv_10xx.zip").getAbsoluteFile());
                    String str = (String) f58664a.get(Integer.valueOf(Build.VERSION.SDK_INT));
                    if (str == null || (entry = zipFile.getEntry(str)) == null) {
                        return false;
                    }
                    File file2 = new File(FileStorageManager.getRvDir(), str);
                    InputStream inputStream2 = zipFile.getInputStream(entry);
                    try {
                        fileOutputStream = new FileOutputStream(file2, false);
                        try {
                            byte[] bArr = new byte[Data.MAX_DATA_BYTES];
                            while (true) {
                                int i7 = inputStream2.read(bArr);
                                if (i7 <= 0) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i7);
                                fileInputStream = inputStream2;
                            }
                            fileOutputStream.flush();
                            if (!l.m(file).equals(l.m(file2))) {
                                fileOutputStream2 = new FileOutputStream(file, false);
                                try {
                                    fileInputStream = new FileInputStream(file2);
                                    while (true) {
                                        try {
                                            int i8 = fileInputStream.read(bArr);
                                            if (i8 <= 0) {
                                                break;
                                            }
                                            fileOutputStream2.write(bArr, 0, i8);
                                        } catch (Exception e7) {
                                            e = e7;
                                            L.d("RV10XXUpdate", e.getMessage());
                                            if (fileInputStream != null) {
                                                try {
                                                    fileInputStream.close();
                                                } catch (IOException e8) {
                                                    L.e("RV10XXUpdate", e8);
                                                }
                                            }
                                            if (fileOutputStream2 != null) {
                                                try {
                                                    fileOutputStream2.close();
                                                } catch (IOException e9) {
                                                    L.e("RV10XXUpdate", e9);
                                                }
                                            }
                                            if (fileOutputStream != null) {
                                                fileOutputStream.close();
                                            }
                                            return false;
                                        }
                                    }
                                    i1.onAction(NewMotion.GLOBAL_STATUS.value, "RV_10xx_update_success");
                                    inputStream2 = fileInputStream;
                                    fileOutputStream3 = fileOutputStream2;
                                } catch (Exception e10) {
                                    e = e10;
                                    fileInputStream = inputStream2;
                                } catch (Throwable th) {
                                    th = th;
                                    inputStream = inputStream2;
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (IOException e11) {
                                            L.e("RV10XXUpdate", e11);
                                        }
                                    }
                                    if (fileOutputStream2 != null) {
                                        try {
                                            fileOutputStream2.close();
                                        } catch (IOException e12) {
                                            L.e("RV10XXUpdate", e12);
                                        }
                                    }
                                    if (fileOutputStream == null) {
                                        throw th;
                                    }
                                    try {
                                        fileOutputStream.close();
                                        throw th;
                                    } catch (IOException e13) {
                                        L.e("RV10XXUpdate", e13);
                                        throw th;
                                    }
                                }
                            }
                            try {
                                inputStream2.close();
                            } catch (IOException e14) {
                                L.e("RV10XXUpdate", e14);
                            }
                            if (fileOutputStream3 != null) {
                                try {
                                    fileOutputStream3.close();
                                } catch (IOException e15) {
                                    L.e("RV10XXUpdate", e15);
                                }
                            }
                            fileOutputStream.close();
                        } catch (Exception e16) {
                            e = e16;
                            fileOutputStream2 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream2 = null;
                        }
                    } catch (Exception e17) {
                        e = e17;
                        fileOutputStream = null;
                        fileOutputStream2 = null;
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream = null;
                        fileOutputStream2 = null;
                    }
                    return false;
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Exception e18) {
                e = e18;
                fileOutputStream = null;
                fileOutputStream2 = null;
            } catch (Throwable th5) {
                th = th5;
                fileOutputStream = null;
                fileOutputStream2 = null;
            }
            L.d("RV10XXUpdate", e.getMessage());
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
        } catch (IOException e19) {
            L.e("RV10XXUpdate", e19);
        }
        return false;
    }
}
