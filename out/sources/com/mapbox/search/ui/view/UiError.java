package com.mapbox.search.ui.view;

import com.mapbox.search.common.SearchRequestException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b&\u0018\u0000 \u00042\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\b"}, d2 = {"Lcom/mapbox/search/ui/view/UiError;", "", "()V", "ClientError", "Companion", "NoInternetConnectionError", "ServerError", "UnknownError", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class UiError {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/search/ui/view/UiError$ClientError;", "Lcom/mapbox/search/ui/view/UiError;", "()V", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class ClientError extends UiError {

        @NotNull
        public static final ClientError INSTANCE = new ClientError();

        private ClientError() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/ui/view/UiError$Companion;", "", "()V", "createFromException", "Lcom/mapbox/search/ui/view/UiError;", "e", "Ljava/lang/Exception;", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final UiError createFromException(@NotNull Exception e7) {
            Intrinsics.j(e7, "e");
            if (e7 instanceof IOException) {
                return NoInternetConnectionError.INSTANCE;
            }
            boolean z6 = e7 instanceof SearchRequestException;
            if (z6 && ((SearchRequestException) e7).isServerError()) {
                return ServerError.INSTANCE;
            }
            return (z6 && ((SearchRequestException) e7).isClientError()) ? ClientError.INSTANCE : UnknownError.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/search/ui/view/UiError$NoInternetConnectionError;", "Lcom/mapbox/search/ui/view/UiError;", "()V", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class NoInternetConnectionError extends UiError {

        @NotNull
        public static final NoInternetConnectionError INSTANCE = new NoInternetConnectionError();

        private NoInternetConnectionError() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/search/ui/view/UiError$ServerError;", "Lcom/mapbox/search/ui/view/UiError;", "()V", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class ServerError extends UiError {

        @NotNull
        public static final ServerError INSTANCE = new ServerError();

        private ServerError() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/search/ui/view/UiError$UnknownError;", "Lcom/mapbox/search/ui/view/UiError;", "()V", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class UnknownError extends UiError {

        @NotNull
        public static final UnknownError INSTANCE = new UnknownError();

        private UnknownError() {
        }
    }

    @JvmStatic
    @NotNull
    public static final UiError createFromException(@NotNull Exception exc) {
        return INSTANCE.createFromException(exc);
    }
}
