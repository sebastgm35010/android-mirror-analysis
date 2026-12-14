package org.wlf.filedownloader;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.wlf.filedownloader.base.BaseDownloadConfigBuilder;
import org.wlf.filedownloader.base.WLFLog;
import org.wlf.filedownloader.util.CollectionUtil;
import org.wlf.filedownloader.util.MapUtil;
import org.wlf.filedownloader.util.UrlUtil;

/* JADX INFO: loaded from: classes8.dex */
public class DownloadConfiguration {
    public static final String DEFAULT_REQUEST_METHOD = "GET";
    private InnerBuilder mBuilder;
    private static final String TAG = FileDownloadConfiguration.class.getSimpleName();
    private static final String NULL_KEY_FOR_URL = DownloadConfiguration.class + "_temp_key_for_null";

    public static class Builder extends InnerBuilder {
        public Builder() {
            super();
        }

        @Override // org.wlf.filedownloader.DownloadConfiguration.InnerBuilder
        @NonNull
        public /* bridge */ /* synthetic */ InnerBuilder addHeaders(@NonNull Map map) {
            return addHeaders((Map<String, String>) map);
        }

        @Override // org.wlf.filedownloader.DownloadConfiguration.InnerBuilder
        @NonNull
        public /* bridge */ /* synthetic */ DownloadConfiguration build() {
            return super.build();
        }

        @Override // org.wlf.filedownloader.DownloadConfiguration.InnerBuilder
        @NonNull
        public Builder addHeader(String str, String str2) {
            super.addHeader(str, str2);
            return this;
        }

        @Override // org.wlf.filedownloader.DownloadConfiguration.InnerBuilder
        @NonNull
        public Builder addHeaders(@NonNull Map<String, String> map) {
            super.addHeaders(map);
            return this;
        }

        @Override // org.wlf.filedownloader.DownloadConfiguration.InnerBuilder
        @NonNull
        public Builder configRequestMethod(String str) {
            super.configRequestMethod(str);
            return this;
        }

        @Override // org.wlf.filedownloader.DownloadConfiguration.InnerBuilder
        @NonNull
        public Builder replaceHeader(String str, String str2) {
            super.replaceHeader(str, str2);
            return this;
        }

        @Override // org.wlf.filedownloader.DownloadConfiguration.InnerBuilder, org.wlf.filedownloader.base.BaseDownloadConfigBuilder
        @NonNull
        public Builder configConnectTimeout(int i7) {
            super.configConnectTimeout(i7);
            return this;
        }

        @Override // org.wlf.filedownloader.DownloadConfiguration.InnerBuilder, org.wlf.filedownloader.base.BaseDownloadConfigBuilder
        @NonNull
        public Builder configRetryDownloadTimes(int i7) {
            super.configRetryDownloadTimes(i7);
            return this;
        }
    }

    private static class InnerBuilder extends BaseDownloadConfigBuilder {

        @NonNull
        private Map<String, Integer> mConnectTimeout;

        @NonNull
        private Map<String, String> mRequestMethod;

        @NonNull
        private Map<String, Integer> mRetryDownloadTimes;

        @NonNull
        private Map<String, Map<String, String>> mUrlHeaders;

        private InnerBuilder() {
            this.mUrlHeaders = new HashMap();
            this.mRetryDownloadTimes = new HashMap();
            this.mConnectTimeout = new HashMap();
            this.mRequestMethod = new HashMap();
        }

        private void addOrReplaceWithUrl(String str, String str2, String str3, boolean z6) {
            if (!UrlUtil.isUrl(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            Map<String, String> map = this.mUrlHeaders.get(str);
            if (map == null) {
                map = new HashMap<>();
                this.mUrlHeaders.put(str, map);
            }
            if (!z6) {
                if (map.containsKey(str2)) {
                    return;
                }
                map.put(str2, str3);
            } else if (map.containsKey(str2)) {
                map.remove(str2);
                map.put(str2, str3);
            }
        }

        @NonNull
        protected InnerBuilder addHeader(String str, String str2) {
            addOrReplaceWithUrl(DownloadConfiguration.NULL_KEY_FOR_URL, str, str2, false);
            return this;
        }

        @NonNull
        protected InnerBuilder addHeaderWithUrl(String str, String str2, String str3) {
            addOrReplaceWithUrl(str, str2, str3, false);
            return this;
        }

        @NonNull
        protected InnerBuilder addHeaders(@NonNull Map<String, String> map) {
            addHeadersWithUrl(DownloadConfiguration.NULL_KEY_FOR_URL, map);
            return this;
        }

        @NonNull
        protected InnerBuilder addHeadersWithUrl(String str, @NonNull Map<String, String> map) {
            if (UrlUtil.isUrl(str) && !MapUtil.isEmpty(map)) {
                Map<String, String> map2 = this.mUrlHeaders.get(str);
                if (map2 == null) {
                    map2 = new HashMap<>();
                    this.mUrlHeaders.put(str, map2);
                }
                map2.putAll(map);
            }
            return this;
        }

        @NonNull
        public DownloadConfiguration build() {
            return new DownloadConfiguration(this);
        }

        @NonNull
        protected InnerBuilder configConnectTimeoutWithUrl(String str, int i7) {
            if (!UrlUtil.isUrl(str)) {
                WLFLog.i(DownloadConfiguration.TAG, "configConnectTimeout 配置连接超时时间失败，connectTimeout：" + i7);
            } else if (i7 >= 5000 && i7 <= 120000) {
                this.mConnectTimeout.put(str, Integer.valueOf(i7));
            } else if (i7 > 120000) {
                this.mConnectTimeout.put(str, Integer.valueOf(BaseDownloadConfigBuilder.MAX_CONNECT_TIMEOUT));
            } else if (i7 < 5000) {
                this.mConnectTimeout.put(str, 5000);
            } else {
                WLFLog.i(DownloadConfiguration.TAG, "configConnectTimeout 配置连接超时时间失败，connectTimeout：" + i7);
            }
            return this;
        }

        @NonNull
        protected InnerBuilder configRequestMethod(String str) {
            configRequestMethodWithUrl(DownloadConfiguration.NULL_KEY_FOR_URL, str);
            return this;
        }

        @NonNull
        protected InnerBuilder configRequestMethodWithUrl(String str, String str2) {
            if (TextUtils.isEmpty(str2)) {
                WLFLog.i(DownloadConfiguration.TAG, "configRequestMethodWithUrl 配置请求方法失败，requestMethod：" + str2);
            } else {
                this.mRequestMethod.put(str, str2);
            }
            return this;
        }

        @NonNull
        protected InnerBuilder configRetryDownloadTimesWithUrl(String str, int i7) {
            if (!UrlUtil.isUrl(str)) {
                WLFLog.i(DownloadConfiguration.TAG, "configRetryDownloadTimes 配置下载失败重试次数失败，retryDownloadTimes：" + i7);
            } else if (i7 >= 0 && i7 <= 10) {
                this.mRetryDownloadTimes.put(str, Integer.valueOf(i7));
            } else if (i7 > 10) {
                this.mRetryDownloadTimes.put(str, 10);
            } else if (i7 < 0) {
                this.mRetryDownloadTimes.put(str, 0);
            } else {
                WLFLog.i(DownloadConfiguration.TAG, "configRetryDownloadTimes 配置下载失败重试次数失败，retryDownloadTimes：" + i7);
            }
            return this;
        }

        @NonNull
        protected InnerBuilder replaceHeader(String str, String str2) {
            addOrReplaceWithUrl(DownloadConfiguration.NULL_KEY_FOR_URL, str, str2, true);
            return this;
        }

        @NonNull
        protected InnerBuilder replaceHeaderWithUrl(String str, String str2, String str3) {
            addOrReplaceWithUrl(str, str2, str3, true);
            return this;
        }

        @Override // org.wlf.filedownloader.base.BaseDownloadConfigBuilder
        @NonNull
        public InnerBuilder configConnectTimeout(int i7) {
            configConnectTimeoutWithUrl(DownloadConfiguration.NULL_KEY_FOR_URL, i7);
            return this;
        }

        @Override // org.wlf.filedownloader.base.BaseDownloadConfigBuilder
        @NonNull
        public InnerBuilder configRetryDownloadTimes(int i7) {
            configRetryDownloadTimesWithUrl(DownloadConfiguration.NULL_KEY_FOR_URL, i7);
            return this;
        }
    }

    public static class MultiBuilder extends InnerBuilder {
        public MultiBuilder() {
            super();
        }

        @Override // org.wlf.filedownloader.DownloadConfiguration.InnerBuilder
        @NonNull
        public /* bridge */ /* synthetic */ InnerBuilder addHeaders(@NonNull Map map) {
            return addHeaders((Map<String, String>) map);
        }

        @Override // org.wlf.filedownloader.DownloadConfiguration.InnerBuilder
        @NonNull
        public /* bridge */ /* synthetic */ InnerBuilder addHeadersWithUrl(String str, @NonNull Map map) {
            return addHeadersWithUrl(str, (Map<String, String>) map);
        }

        @Override // org.wlf.filedownloader.DownloadConfiguration.InnerBuilder
        @NonNull
        public /* bridge */ /* synthetic */ DownloadConfiguration build() {
            return super.build();
        }

        @Override // org.wlf.filedownloader.DownloadConfiguration.InnerBuilder
        @NonNull
        public MultiBuilder addHeader(String str, String str2) {
            super.addHeader(str, str2);
            return this;
        }

        @Override // org.wlf.filedownloader.DownloadConfiguration.InnerBuilder
        @NonNull
        public MultiBuilder addHeaderWithUrl(String str, String str2, String str3) {
            super.addHeaderWithUrl(str, str2, str3);
            return this;
        }

        @Override // org.wlf.filedownloader.DownloadConfiguration.InnerBuilder
        @NonNull
        public MultiBuilder addHeaders(@NonNull Map<String, String> map) {
            super.addHeaders(map);
            return this;
        }

        @Override // org.wlf.filedownloader.DownloadConfiguration.InnerBuilder
        @NonNull
        public MultiBuilder addHeadersWithUrl(String str, @NonNull Map<String, String> map) {
            super.addHeadersWithUrl(str, map);
            return this;
        }

        @Override // org.wlf.filedownloader.DownloadConfiguration.InnerBuilder
        @NonNull
        public MultiBuilder configConnectTimeoutWithUrl(String str, int i7) {
            super.configConnectTimeoutWithUrl(str, i7);
            return this;
        }

        @Override // org.wlf.filedownloader.DownloadConfiguration.InnerBuilder
        @NonNull
        public MultiBuilder configRequestMethod(String str) {
            super.configRequestMethod(str);
            return this;
        }

        @Override // org.wlf.filedownloader.DownloadConfiguration.InnerBuilder
        @NonNull
        public MultiBuilder configRequestMethodWithUrl(String str, String str2) {
            super.configRequestMethodWithUrl(str, str2);
            return this;
        }

        @Override // org.wlf.filedownloader.DownloadConfiguration.InnerBuilder
        @NonNull
        public MultiBuilder configRetryDownloadTimesWithUrl(String str, int i7) {
            super.configRetryDownloadTimesWithUrl(str, i7);
            return this;
        }

        @Override // org.wlf.filedownloader.DownloadConfiguration.InnerBuilder
        @NonNull
        public MultiBuilder replaceHeader(String str, String str2) {
            super.replaceHeader(str, str2);
            return this;
        }

        @Override // org.wlf.filedownloader.DownloadConfiguration.InnerBuilder
        @NonNull
        public MultiBuilder replaceHeaderWithUrl(String str, String str2, String str3) {
            super.replaceHeaderWithUrl(str, str2, str3);
            return this;
        }

        @Override // org.wlf.filedownloader.DownloadConfiguration.InnerBuilder, org.wlf.filedownloader.base.BaseDownloadConfigBuilder
        @NonNull
        public MultiBuilder configConnectTimeout(int i7) {
            super.configConnectTimeout(i7);
            return this;
        }

        @Override // org.wlf.filedownloader.DownloadConfiguration.InnerBuilder, org.wlf.filedownloader.base.BaseDownloadConfigBuilder
        @NonNull
        public MultiBuilder configRetryDownloadTimes(int i7) {
            super.configRetryDownloadTimes(i7);
            return this;
        }
    }

    private void initNullKeyForUrlInternal(String str, boolean z6) {
        InnerBuilder innerBuilder;
        if (!UrlUtil.isUrl(str) || (innerBuilder = this.mBuilder) == null) {
            return;
        }
        if (innerBuilder.mUrlHeaders != null) {
            Map<String, String> headers = getHeaders(NULL_KEY_FOR_URL);
            Map<String, String> headers2 = getHeaders(str);
            HashMap map = new HashMap();
            if (!MapUtil.isEmpty(headers)) {
                if (z6) {
                    this.mBuilder.mUrlHeaders.remove(str);
                    map.putAll(headers);
                } else if (MapUtil.isEmpty(headers2)) {
                    map.putAll(headers);
                } else {
                    this.mBuilder.mUrlHeaders.remove(str);
                    map.putAll(headers);
                    map.putAll(headers2);
                }
                WLFLog.e("wlf", "初始化headers：" + map.size());
                this.mBuilder.mUrlHeaders.put(str, map);
            }
        }
        if (this.mBuilder.mRetryDownloadTimes != null) {
            int retryDownloadTimes = getRetryDownloadTimes(str);
            int retryDownloadTimes2 = getRetryDownloadTimes(NULL_KEY_FOR_URL);
            if (z6) {
                if (retryDownloadTimes != 0) {
                    this.mBuilder.mRetryDownloadTimes.remove(str);
                    this.mBuilder.mRetryDownloadTimes.put(str, Integer.valueOf(retryDownloadTimes2));
                } else if (!this.mBuilder.mRetryDownloadTimes.containsKey(str)) {
                    this.mBuilder.mRetryDownloadTimes.put(str, Integer.valueOf(retryDownloadTimes2));
                }
            } else if (!this.mBuilder.mRetryDownloadTimes.containsKey(str)) {
                this.mBuilder.mRetryDownloadTimes.put(str, Integer.valueOf(retryDownloadTimes2));
            }
        }
        if (this.mBuilder.mConnectTimeout != null) {
            int connectTimeout = getConnectTimeout(str);
            int connectTimeout2 = getConnectTimeout(NULL_KEY_FOR_URL);
            if (z6) {
                if (connectTimeout != 15000) {
                    this.mBuilder.mConnectTimeout.remove(str);
                    this.mBuilder.mConnectTimeout.put(str, Integer.valueOf(connectTimeout2));
                } else if (!this.mBuilder.mConnectTimeout.containsKey(str)) {
                    this.mBuilder.mConnectTimeout.put(str, Integer.valueOf(connectTimeout2));
                }
            } else if (!this.mBuilder.mConnectTimeout.containsKey(str)) {
                this.mBuilder.mConnectTimeout.put(str, Integer.valueOf(connectTimeout2));
            }
        }
        if (this.mBuilder.mRequestMethod != null) {
            String requestMethod = getRequestMethod(str);
            String requestMethod2 = getRequestMethod(NULL_KEY_FOR_URL);
            if (!z6) {
                if (this.mBuilder.mRequestMethod.containsKey(str)) {
                    return;
                }
                this.mBuilder.mRequestMethod.put(str, requestMethod2);
            } else if (!"GET".equalsIgnoreCase(requestMethod)) {
                this.mBuilder.mRequestMethod.remove(str);
                this.mBuilder.mRequestMethod.put(str, requestMethod2);
            } else {
                if (this.mBuilder.mRequestMethod.containsKey(str)) {
                    return;
                }
                this.mBuilder.mRequestMethod.put(str, requestMethod2);
            }
        }
    }

    public int getConnectTimeout(String str) {
        InnerBuilder innerBuilder;
        Integer num;
        if (!UrlUtil.isUrl(str) || (innerBuilder = this.mBuilder) == null || innerBuilder.mConnectTimeout == null || (num = (Integer) this.mBuilder.mConnectTimeout.get(str)) == null) {
            return 15000;
        }
        return num.intValue();
    }

    @Nullable
    public Map<String, String> getHeaders(String str) {
        InnerBuilder innerBuilder;
        if (!UrlUtil.isUrl(str) || (innerBuilder = this.mBuilder) == null || innerBuilder.mUrlHeaders == null) {
            return null;
        }
        return (Map) this.mBuilder.mUrlHeaders.get(str);
    }

    public String getRequestMethod(String str) {
        InnerBuilder innerBuilder;
        if (!UrlUtil.isUrl(str) || (innerBuilder = this.mBuilder) == null || innerBuilder.mRequestMethod == null) {
            return "GET";
        }
        String str2 = (String) this.mBuilder.mRequestMethod.get(str);
        return TextUtils.isEmpty(str2) ? "GET" : str2;
    }

    public int getRetryDownloadTimes(String str) {
        InnerBuilder innerBuilder;
        Integer num;
        if (!UrlUtil.isUrl(str) || (innerBuilder = this.mBuilder) == null || innerBuilder.mRetryDownloadTimes == null || (num = (Integer) this.mBuilder.mRetryDownloadTimes.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    void initNullKeyForUrl(String str) {
        initNullKeyForUrlInternal(str, false);
    }

    void initNullKeyForUrls(@NonNull List<String> list) {
        if (CollectionUtil.isEmpty(list) || this.mBuilder == null) {
            return;
        }
        WLFLog.e("wlf", "初始化urls：" + list.size());
        for (String str : list) {
            if (UrlUtil.isUrl(str)) {
                initNullKeyForUrlInternal(str, false);
            }
        }
    }

    private DownloadConfiguration(InnerBuilder innerBuilder) {
        this.mBuilder = innerBuilder;
    }
}
