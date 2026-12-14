package net.easyconn.carman.common.httpapi;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.io.Reader;
import java.text.SimpleDateFormat;
import java.util.Date;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.mirror.PalaceGridItemLocal;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class SystemProp {
    private static final String FD_FILE_INFO = "lrwx------ 1 u0_a1102 u0_a1102 64 2021-12-15 19:01";
    public static final String TAG = "SystemProp";
    public static final int TOKEN_ERROR = 1015;

    public static String dumpAllProcessFD(Context context) {
        StringBuilder sb = new StringBuilder();
        int i7 = 0;
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) x.a().getSystemService(EasyDriveProp.ACTIVITY)).getRunningAppProcesses()) {
            sb.append("process fd ");
            sb.append(runningAppProcessInfo.pid);
            sb.append('\n');
            try {
                LineNumberReader lineNumberReader = new LineNumberReader(new InputStreamReader(Runtime.getRuntime().exec("ls -al /proc/" + runningAppProcessInfo.pid + "/fd/ ").getInputStream()));
                while (true) {
                    String line = lineNumberReader.readLine();
                    if (line != null) {
                        if (!line.contains("/system/framework/") && !line.contains("com.android.runtime") && !line.contains("/dev/null") && !line.contains("total 0")) {
                            if (line.length() > 50) {
                                sb.append(line.substring(50));
                                sb.append('\n');
                            } else {
                                sb.append(line);
                                sb.append('\n');
                            }
                            i7++;
                        }
                    }
                }
            } catch (Throwable th) {
                L.e(TAG, th);
            }
        }
        sb.append("total FD:");
        sb.append(i7);
        sb.append("\n");
        return sb.toString();
    }

    public static String formatAge(String str) {
        String date = formatDate(str);
        return (Integer.parseInt(new SimpleDateFormat("yyyy").format(new Date())) - Integer.parseInt(date.split("-")[0])) + "";
    }

    public static String formatDate(String str) {
        try {
            if (TextUtils.isEmpty(str) || "0000-00-00".equals(str)) {
                str = "0000";
            }
            if (str.length() == 4 && "0000".equals(str)) {
                StringBuilder sb = new StringBuilder();
                sb.append(Integer.parseInt(new SimpleDateFormat("yyyy").format(new Date())) - 20);
                sb.append("");
                str = new SimpleDateFormat("yyyy-MM-dd").format(new Date(new SimpleDateFormat("yyyy").parse(sb.toString()).getTime()));
            }
            if (str.length() != 4 || "0000".equals(str)) {
                return str;
            }
            return new SimpleDateFormat("yyyy-MM-dd").format(new Date(new SimpleDateFormat("yyyy").parse(str).getTime()));
        } catch (Exception e7) {
            L.e(TAG, e7);
            return str;
        }
    }

    @NonNull
    public static String getMac() {
        String strTrim;
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(Runtime.getRuntime().exec("cat /sys/class/net/wlan0/address ").getInputStream());
            try {
                LineNumberReader lineNumberReader = new LineNumberReader(inputStreamReader);
                String line = "";
                while (true) {
                    if (line == null) {
                        strTrim = "";
                        break;
                    }
                    line = lineNumberReader.readLine();
                    if (line != null) {
                        strTrim = line.trim();
                        break;
                    }
                }
                try {
                    inputStreamReader.close();
                } catch (Throwable th) {
                    th = th;
                    L.e(TAG, th);
                }
            } catch (Throwable th2) {
                inputStreamReader.close();
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            strTrim = "";
        }
        if ("".equals(strTrim)) {
            try {
                String strLoadFileAsString = loadFileAsString("/sys/class/net/eth0/address");
                return (strLoadFileAsString == null || strLoadFileAsString.length() <= 17) ? strLoadFileAsString : strLoadFileAsString.toUpperCase().substring(0, 17);
            } catch (Throwable th4) {
                L.e(TAG, th4);
            }
        }
        return strTrim;
    }

    public static boolean isOnlyBind() {
        Application applicationA = x.a();
        int i7 = !TextUtils.isEmpty(SpUtil.getString(applicationA, "PHONE", "")) ? 1 : 0;
        if (!TextUtils.isEmpty(SpUtil.getString(applicationA, HttpConstants.OPEN_ID_QQ, ""))) {
            i7++;
        }
        if (!TextUtils.isEmpty(SpUtil.getString(applicationA, HttpConstants.OPEN_ID_WECHAT, ""))) {
            i7++;
        }
        return i7 < 2;
    }

    public static boolean isPhoneCalling(Context context) {
        if (PermissionCheck.checkPermissionGrant(context, "android.permission.READ_PHONE_STATE")) {
            return ((TelephonyManager) context.getSystemService(PalaceGridItemLocal.KEY_PHONE)).getCallState() != 0;
        }
        L.e(TAG, "not have read phone state permission!");
        return false;
    }

    @NonNull
    public static String loadFileAsString(@NonNull String str) throws Exception {
        if (!new File(str).exists()) {
            return "";
        }
        FileReader fileReader = new FileReader(str);
        String strLoadReaderAsString = loadReaderAsString(fileReader);
        fileReader.close();
        return strLoadReaderAsString;
    }

    public static synchronized String loadReaderAsString(StringBuilder sb, @NonNull Reader reader) throws Exception {
        try {
            char[] cArr = new char[4096];
            int i7 = reader.read(cArr);
            while (i7 >= 0) {
                sb.append(cArr, 0, i7);
                i7 = reader.read(cArr);
            }
        } catch (Throwable th) {
            throw th;
        }
        return sb.toString();
    }

    public static String loadReaderAsString(@NonNull Reader reader) throws Exception {
        StringBuilder sb = new StringBuilder();
        loadReaderAsString(sb, reader);
        return sb.toString();
    }
}
