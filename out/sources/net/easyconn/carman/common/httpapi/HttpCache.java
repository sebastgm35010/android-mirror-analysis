package net.easyconn.carman.common.httpapi;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class HttpCache {
    public static final String TAG = "HttpCache";

    @NonNull
    private static HttpCache sInstance = new HttpCache();
    private final Map<String, CacheEntry> mCache = Collections.synchronizedMap(new HashMap());
    private final Map<String, Long> mExpire = Collections.synchronizedMap(new HashMap());

    public static class CacheEntry {
        public Object JSonObject;
        public String RawString;

        public CacheEntry(Object obj, String str) {
            this.JSonObject = obj;
            this.RawString = str;
        }
    }

    private HttpCache() {
    }

    @NonNull
    public static HttpCache getInstance() {
        return sInstance;
    }

    public void cleanExpireEntry() {
        ArrayList<String> arrayList = new ArrayList();
        synchronized (this.mExpire) {
            try {
                for (Map.Entry<String, Long> entry : this.mExpire.entrySet()) {
                    if (System.currentTimeMillis() > entry.getValue().longValue()) {
                        arrayList.add(entry.getKey());
                    }
                }
                if (!arrayList.isEmpty()) {
                    for (String str : arrayList) {
                        this.mExpire.remove(str);
                        this.mCache.remove(str);
                    }
                }
                if (this.mExpire.size() != 0 || arrayList.size() != 0) {
                    L.e(TAG, "Clean , total:" + this.mExpire.size() + ",remove:" + arrayList.size());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void clearByApiName(@NonNull HttpApiBase httpApiBase) {
        try {
            String str = httpApiBase.getApiName() + "\n";
            ArrayList<String> arrayList = new ArrayList();
            synchronized (this.mExpire) {
                try {
                    for (String str2 : this.mExpire.keySet()) {
                        if (str2.startsWith(str)) {
                            arrayList.add(str2);
                        }
                    }
                    if (arrayList.size() > 0) {
                        for (String str3 : arrayList) {
                            this.mCache.remove(str3);
                            this.mExpire.remove(str3);
                            L.d(TAG, "remove:" + str3);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e7) {
            L.e(TAG, e7);
        }
    }

    @Nullable
    public CacheEntry get(@NonNull HttpApiBase httpApiBase) {
        try {
            String httpCacheKey = httpApiBase.getHttpCacheKey();
            synchronized (this.mExpire) {
                try {
                    if (!this.mExpire.containsKey(httpCacheKey)) {
                        return null;
                    }
                    Long l6 = this.mExpire.get(httpCacheKey);
                    if (l6 == null || System.currentTimeMillis() >= l6.longValue()) {
                        this.mCache.remove(httpCacheKey);
                        this.mExpire.remove(httpCacheKey);
                        return null;
                    }
                    L.e(TAG, "get response from cache:" + httpCacheKey);
                    return this.mCache.get(httpCacheKey);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e7) {
            L.e(TAG, e7);
        }
    }

    public void put(@NonNull HttpApiBase httpApiBase, long j7, Object obj, @Nullable String str) {
        try {
            String httpCacheKey = httpApiBase.getHttpCacheKey();
            if (str == null || str.length() <= 0 || j7 <= 0) {
                return;
            }
            synchronized (this.mExpire) {
                try {
                    this.mCache.put(httpCacheKey, new CacheEntry(obj, str));
                    this.mExpire.put(httpCacheKey, Long.valueOf(System.currentTimeMillis() + j7));
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e7) {
            L.e(TAG, e7);
        }
    }
}
