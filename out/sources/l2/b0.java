package l2;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.music.constant.MusicConstant;
import net.easyconn.carman.utils.L;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f53265a = "b0";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f53266b = Collections.synchronizedList(new ArrayList());

    public static synchronized void a(Context context, String str) {
        try {
            List list = f53266b;
            if (!list.contains(str)) {
                list.add(str);
            }
            String string = "";
            if (list.size() > 0) {
                try {
                    JSONArray jSONArray = new JSONArray(Integer.valueOf(list.size()));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        jSONArray.put((String) it.next());
                    }
                    string = jSONArray.toString();
                } catch (JSONException e7) {
                    e7.printStackTrace();
                }
            }
            i(context, "LocalMusicFormatUnsupportFiles", string);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized boolean b(Context context, String str) {
        if (f53266b.isEmpty()) {
            try {
                String strH = h(context, "LocalMusicFormatUnsupportFiles", "");
                if (!TextUtils.isEmpty(strH)) {
                    JSONArray jSONArray = new JSONArray(strH);
                    for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                        String strOptString = jSONArray.optString(i7);
                        if (strOptString != null && strOptString.length() > 0) {
                            f53266b.add(strOptString);
                        }
                    }
                }
            } catch (Exception e7) {
                L.e(f53265a, e7);
            }
        }
        return !f53266b.contains(str);
    }

    public static String c(Context context) {
        String strH = h(context, "mCurrentAudioSource", MusicConstant.LOCAL_MUSIC);
        L.i(f53265a, "getAudioSource audioSource=" + strH);
        return strH;
    }

    public static int d(Context context, String str, int i7) {
        return f(context).getInt(str, i7);
    }

    public static long e(Context context, String str, long j7) {
        return f(context).getLong(str, j7);
    }

    private static SharedPreferences f(Context context) {
        if (context == null) {
            context = net.easyconn.carman.common.base.x.a();
        }
        return context.getSharedPreferences("share_music_data", 0);
    }

    private static SharedPreferences.Editor g(Context context) {
        return context.getSharedPreferences("share_music_data", 0).edit();
    }

    public static String h(Context context, String str, String str2) {
        return f(context).getString(str, str2);
    }

    public static void i(Context context, String str, Object obj) {
        SharedPreferences.Editor editorG = g(context);
        if (obj instanceof String) {
            editorG.putString(str, (String) obj);
        } else if (obj instanceof Integer) {
            editorG.putInt(str, ((Integer) obj).intValue());
        } else if (obj instanceof Boolean) {
            editorG.putBoolean(str, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Float) {
            editorG.putFloat(str, ((Float) obj).floatValue());
        } else if (obj instanceof Long) {
            editorG.putLong(str, ((Long) obj).longValue());
        } else {
            editorG.putString(str, obj.toString());
        }
        editorG.commit();
    }

    public static void j(Context context, String str) {
        g(context).remove(str).commit();
    }

    public static void k(Context context, String str) {
        i(context, "mCurrentAudioSource", str);
        L.i(f53265a, "saveAudioSource audioSource=" + str);
    }
}
