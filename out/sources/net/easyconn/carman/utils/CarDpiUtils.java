package net.easyconn.carman.utils;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class CarDpiUtils {
    private static final Map<String, Integer> dpiMap = new HashMap();

    @Nullable
    public static String geFileFromAssets(@Nullable Context context, @NonNull String str) {
        if (context != null && !"".equals(str)) {
            StringBuilder sb = new StringBuilder("");
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(context.getResources().getAssets().open(str));
                try {
                    BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            return sb.toString();
                        }
                        sb.append(line);
                    }
                } finally {
                    inputStreamReader.close();
                }
            } catch (IOException e7) {
                L.e("CarDpiUtils", e7);
            }
        }
        return null;
    }

    public static int getDpiFromChannel(String str) {
        if (dpiMap.isEmpty()) {
            String strGeFileFromAssets = geFileFromAssets(net.easyconn.carman.common.base.x.a(), "ec_dpi.json");
            if (TextUtils.isEmpty(strGeFileFromAssets)) {
                return -1;
            }
            try {
                JSONObject jSONObject = new JSONObject(strGeFileFromAssets);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    int iOptInt = jSONObject.optInt(next);
                    if (iOptInt != 0) {
                        dpiMap.put(next, Integer.valueOf(iOptInt));
                    }
                }
                L.d("CarDpiUtils", "getDpiFromChannel: dpiMap=" + dpiMap.size());
            } catch (JSONException e7) {
                L.e("CarDpiUtils", e7);
            }
        }
        Integer num = dpiMap.get(str);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }
}
