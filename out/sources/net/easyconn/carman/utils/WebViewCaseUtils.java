package net.easyconn.carman.utils;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class WebViewCaseUtils {
    public static WebViewCaseUtils instance;
    private float newScale = 1.0f;
    private Map<String, Integer> mMap = new HashMap();

    public static WebViewCaseUtils getInstance() {
        if (instance == null) {
            synchronized (WebViewCaseUtils.class) {
                try {
                    if (instance == null) {
                        instance = new WebViewCaseUtils();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    public static boolean isMvWebView(String str) {
        return str.isEmpty() || str.contains("www.youtube.com") || str.contains("www.tiktok.com");
    }

    public float getNewScale() {
        return this.newScale;
    }

    public int getWebScale(String str) {
        return (this.mMap.size() <= 0 || !this.mMap.containsKey(str)) ? (int) (this.newScale * 100.0f) : this.mMap.get(str).intValue();
    }

    public void setNewScale(float f7) {
        this.newScale = f7;
    }

    public void setWebScale(String str, int i7) {
        this.mMap.put(str, Integer.valueOf(i7));
    }
}
