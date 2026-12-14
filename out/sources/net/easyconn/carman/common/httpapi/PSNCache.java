package net.easyconn.carman.common.httpapi;

/* JADX INFO: loaded from: classes7.dex */
public class PSNCache {
    private static PSNCache cache;
    private String psnKey;

    public static PSNCache getCache() {
        if (cache == null) {
            synchronized (PSNCache.class) {
                try {
                    if (cache == null) {
                        cache = new PSNCache();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return cache;
    }

    protected String getPsnKey() {
        return "47A2194F9404843DCF23E632D1446A47";
    }

    public void preInit(String str) {
        this.psnKey = str;
    }
}
