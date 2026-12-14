package com.huawei.hms.ml.scan;

import com.huawei.hms.scankit.util.b;

/* JADX INFO: loaded from: classes5.dex */
public class HmsScanAnalyzerOptions {
    public final int mode;
    public final boolean photoMode;
    public final int viewType;

    public static class Creator {
        private int type = 0;
        private boolean photoMode = false;
        private int viewType = 0;

        public HmsScanAnalyzerOptions create() {
            return new HmsScanAnalyzerOptions(this.type, this.photoMode, this.viewType);
        }

        public Creator setHmsScanTypes(int i7, int... iArr) {
            int iA = b.a(i7);
            this.type = iA;
            if (iArr != null && iArr.length > 0) {
                this.type = b.b(iA);
                for (int i8 : iArr) {
                    this.type = b.b(i8) | this.type;
                }
            }
            return this;
        }

        public Creator setPhotoMode(boolean z6) {
            this.photoMode = z6;
            return this;
        }

        public Creator setViewType(int i7) {
            this.viewType = i7;
            return this;
        }
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    public int hashCode() {
        return super.hashCode();
    }

    private HmsScanAnalyzerOptions(int i7, boolean z6, int i8) {
        this.mode = i7;
        this.photoMode = z6;
        this.viewType = i8;
    }
}
