package com.mapbox.navigation.base.options;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u000fB\u0011\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u00020\u0003H\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/base/options/HistoryRecorderOptions;", "", "fileDirectory", "", "(Ljava/lang/String;)V", "getFileDirectory", "()Ljava/lang/String;", "equals", "", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/base/options/HistoryRecorderOptions$Builder;", "toString", "Builder", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class HistoryRecorderOptions {

    @Nullable
    private final String fileDirectory;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0003\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/base/options/HistoryRecorderOptions$Builder;", "", "()V", "fileDirectory", "", "build", "Lcom/mapbox/navigation/base/options/HistoryRecorderOptions;", "filePath", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @Nullable
        private String fileDirectory;

        @NotNull
        public final HistoryRecorderOptions build() {
            return new HistoryRecorderOptions(this.fileDirectory, null);
        }

        @NotNull
        public final Builder fileDirectory(@Nullable String filePath) {
            this.fileDirectory = filePath;
            return this;
        }
    }

    public /* synthetic */ HistoryRecorderOptions(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(HistoryRecorderOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other != null) {
            return Intrinsics.e(this.fileDirectory, ((HistoryRecorderOptions) other).fileDirectory);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.options.HistoryRecorderOptions");
    }

    @Nullable
    public final String getFileDirectory() {
        return this.fileDirectory;
    }

    public int hashCode() {
        String str = this.fileDirectory;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @NotNull
    public final Builder toBuilder() {
        Builder builder = new Builder();
        builder.fileDirectory(getFileDirectory());
        return builder;
    }

    @NotNull
    public String toString() {
        return "HistoryRecorderOptions(fileDirectory=" + ((Object) this.fileDirectory) + ')';
    }

    private HistoryRecorderOptions(String str) {
        this.fileDirectory = str;
    }
}
