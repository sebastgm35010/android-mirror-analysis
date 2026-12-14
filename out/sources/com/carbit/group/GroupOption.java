package com.carbit.group;

import android.annotation.SuppressLint;
import android.app.Application;
import android.webkit.URLUtil;
import androidx.core.util.Preconditions;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001\u0012B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001e\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u001e\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/carbit/group/GroupOption;", "", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "(Landroid/app/Application;)V", "getApplication", "()Landroid/app/Application;", "<set-?>", "", "baseUrl", "getBaseUrl", "()Ljava/lang/String;", "buildNumber", "getBuildNumber", "channel", "getChannel", "project", "getProject", "Builder", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupOption {

    @NotNull
    private final Application application;

    @NotNull
    private String baseUrl;

    @NotNull
    private String buildNumber;

    @NotNull
    private String channel;

    @NotNull
    private String project;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\n\u001a\u00020\u000bH\u0007J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0006J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0006J\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/carbit/group/GroupOption$Builder;", "", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "(Landroid/app/Application;)V", "baseUrl", "", "buildNumber", "channel", "project", "build", "Lcom/carbit/group/GroupOption;", "setBaseUrl", "url", "setBuildNumber", "setChannel", "setProject", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @NotNull
        private final Application application;

        @NotNull
        private String baseUrl;

        @NotNull
        private String buildNumber;

        @NotNull
        private String channel;

        @NotNull
        private String project;

        public Builder(@NotNull Application application) {
            Intrinsics.j(application, "application");
            this.application = application;
            this.baseUrl = "https://stalkiesdk.carbit.cn";
            this.project = "carbitmap";
            this.buildNumber = "";
            this.channel = "";
        }

        @SuppressLint({"RestrictedApi"})
        @NotNull
        public final GroupOption build() {
            Preconditions.checkNotNull(this.application);
            Preconditions.checkStringNotEmpty(this.baseUrl);
            if (!URLUtil.isNetworkUrl(this.baseUrl)) {
                throw new RuntimeException("baseUrl must start with http:// or https://");
            }
            Preconditions.checkStringNotEmpty(this.project);
            Preconditions.checkNotNull(this.buildNumber);
            Preconditions.checkNotNull(this.channel);
            GroupOption groupOption = new GroupOption(this.application, null);
            groupOption.baseUrl = this.baseUrl;
            groupOption.project = this.project;
            groupOption.buildNumber = this.buildNumber;
            groupOption.channel = this.channel;
            return groupOption;
        }

        @NotNull
        public final Builder setBaseUrl(@NotNull String url) {
            Intrinsics.j(url, "url");
            this.baseUrl = url;
            return this;
        }

        @NotNull
        public final Builder setBuildNumber(@NotNull String buildNumber) {
            Intrinsics.j(buildNumber, "buildNumber");
            this.buildNumber = buildNumber;
            return this;
        }

        @NotNull
        public final Builder setChannel(@NotNull String channel) {
            Intrinsics.j(channel, "channel");
            this.channel = channel;
            return this;
        }

        @NotNull
        public final Builder setProject(@NotNull String project) {
            Intrinsics.j(project, "project");
            this.project = project;
            return this;
        }
    }

    public /* synthetic */ GroupOption(Application application, DefaultConstructorMarker defaultConstructorMarker) {
        this(application);
    }

    @NotNull
    public final Application getApplication() {
        return this.application;
    }

    @NotNull
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    @NotNull
    public final String getBuildNumber() {
        return this.buildNumber;
    }

    @NotNull
    public final String getChannel() {
        return this.channel;
    }

    @NotNull
    public final String getProject() {
        return this.project;
    }

    private GroupOption(Application application) {
        this.application = application;
        this.baseUrl = "";
        this.project = "";
        this.buildNumber = "";
        this.channel = "";
    }
}
