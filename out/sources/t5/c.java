package t5;

import android.content.Context;
import android.content.pm.PackageManager;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import net.easyconn.carman.utils.L;
import net.easyconn.server.PackageService;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {
    public static JSONObject a(String str) {
        return new JSONObject("{\"context\":{\"ecServerData\":[" + str + "]}}");
    }

    public static File b(Context context, String str) {
        return new File(context.getApplicationContext().getDir("my-bins", 0), str);
    }

    public static JSONObject c(Context context) {
        String str = null;
        if (context == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        String packageName = context.getPackageName();
        int i7 = 0;
        try {
            str = context.getPackageManager().getPackageInfo(packageName, 1).versionName;
            i7 = context.getPackageManager().getPackageInfo(packageName, 1).versionCode;
            context.getPackageName();
        } catch (PackageManager.NameNotFoundException e7) {
            L.e("StatsUtil", e7);
        }
        try {
            jSONObject.put("package_name", packageName);
            jSONObject.put("version_name", str);
            jSONObject.put("version_code", i7);
            int i8 = PackageService.X0;
            if (i8 != 0) {
                jSONObject.put("channel", i8);
            }
        } catch (JSONException e8) {
            L.e("StatsUtil", e8);
        }
        return jSONObject;
    }

    public static JSONObject d(Context context, b bVar) {
        L.d("StatsUtil", "getDeviceInfo start");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("imei", f2.a.g(context));
        } catch (Exception e7) {
            L.e("StatsUtil", e7);
        }
        return jSONObject;
    }

    public static String e(Context context, String str) {
        return f(b(context, str));
    }

    public static String f(File file) {
        if (!file.exists()) {
            return null;
        }
        L.d("StatsUtil", "readFileStr file: " + file.getAbsolutePath());
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[fileInputStream.available()];
                String str = new String(bArr, 0, fileInputStream.read(bArr));
                fileInputStream.close();
                return str;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e7) {
            L.e("StatsUtil", e7);
            return null;
        }
    }

    public static String g(String str) {
        String str2 = "";
        FileInputStream fileInputStream = null;
        try {
            try {
                try {
                    if (new File(str).exists()) {
                        FileInputStream fileInputStream2 = new FileInputStream(str);
                        try {
                            try {
                                byte[] bArr = new byte[fileInputStream2.available()];
                                fileInputStream2.read(bArr);
                                String str3 = new String(bArr);
                                try {
                                    L.d("StatsUtil", "readStatsFileStr() file: " + str);
                                    L.d("StatsUtil", "readStatsFileStr() statsStr: " + str3);
                                    fileInputStream = fileInputStream2;
                                    str2 = str3;
                                } catch (Exception e7) {
                                    e = e7;
                                    fileInputStream = fileInputStream2;
                                    str2 = str3;
                                    L.e("StatsUtil", e);
                                    if (fileInputStream != null) {
                                        fileInputStream.close();
                                    }
                                    return str2;
                                }
                            } catch (Exception e8) {
                                e = e8;
                                fileInputStream = fileInputStream2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream = fileInputStream2;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Exception e9) {
                                    L.e("StatsUtil", e9);
                                }
                            }
                            throw th;
                        }
                    }
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                } catch (Exception e10) {
                    e = e10;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e11) {
            L.e("StatsUtil", e11);
        }
        return str2;
    }

    public static void h(File file, String str, boolean z6) {
        if (str == null) {
            return;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, z6);
                if (z6) {
                    try {
                        fileOutputStream2.write("##divider##".getBytes());
                    } catch (Exception e7) {
                        e = e7;
                        fileOutputStream = fileOutputStream2;
                        L.e("StatsUtil", e);
                        fileOutputStream.close();
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        try {
                            fileOutputStream.close();
                        } catch (Exception e8) {
                            L.e("StatsUtil", e8);
                        }
                        throw th;
                    }
                }
                fileOutputStream2.write(str.getBytes());
                fileOutputStream2.close();
            } catch (Exception e9) {
                e = e9;
            }
        } catch (Exception e10) {
            L.e("StatsUtil", e10);
        }
    }
}
