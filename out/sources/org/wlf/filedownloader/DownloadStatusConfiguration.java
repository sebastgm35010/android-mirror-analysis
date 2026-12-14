package org.wlf.filedownloader;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.wlf.filedownloader.util.CollectionUtil;
import org.wlf.filedownloader.util.UrlUtil;

/* JADX INFO: loaded from: classes8.dex */
public class DownloadStatusConfiguration {
    private Builder mBuilder;

    public static class Builder {
        private boolean mAutoRelease;
        private Set<String> mListenUrls;

        @NonNull
        public Builder addListenUrl(String str) {
            if (UrlUtil.isUrl(str)) {
                if (this.mListenUrls == null) {
                    this.mListenUrls = new HashSet();
                }
                this.mListenUrls.add(str);
            }
            return this;
        }

        @NonNull
        public Builder addListenUrls(@NonNull List<String> list) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (UrlUtil.isUrl(str)) {
                    arrayList.add(str);
                }
            }
            if (!CollectionUtil.isEmpty(arrayList)) {
                if (this.mListenUrls == null) {
                    this.mListenUrls = new HashSet();
                }
                this.mListenUrls.addAll(arrayList);
            }
            return this;
        }

        @NonNull
        public DownloadStatusConfiguration build() {
            return new DownloadStatusConfiguration(this);
        }

        @NonNull
        public Builder configAutoRelease(boolean z6) {
            this.mAutoRelease = z6;
            return this;
        }
    }

    @Nullable
    public Set<String> getListenUrls() {
        Builder builder = this.mBuilder;
        if (builder == null) {
            return null;
        }
        return builder.mListenUrls;
    }

    public boolean isAutoRelease() {
        Builder builder = this.mBuilder;
        if (builder == null) {
            return false;
        }
        return builder.mAutoRelease;
    }

    private DownloadStatusConfiguration(Builder builder) {
        this.mBuilder = builder;
    }
}
