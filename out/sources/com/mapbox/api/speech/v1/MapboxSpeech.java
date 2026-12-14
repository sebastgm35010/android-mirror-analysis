package com.mapbox.api.speech.v1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.mapbox.core.MapboxService;
import com.mapbox.core.exceptions.ServicesException;
import com.mapbox.core.utils.TextUtils;
import java.util.logging.Logger;
import okhttp3.Cache;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class MapboxSpeech extends MapboxService<ResponseBody, SpeechService> {
    private static final Logger LOGGER = Logger.getLogger(MapboxSpeech.class.getName());

    @AutoValue.Builder
    public static abstract class Builder {
        public abstract Builder accessToken(@NonNull String str);

        abstract MapboxSpeech autoBuild();

        public abstract Builder baseUrl(@NonNull String str);

        public MapboxSpeech build() {
            MapboxSpeech mapboxSpeechAutoBuild = autoBuild();
            if (TextUtils.isEmpty(mapboxSpeechAutoBuild.instruction())) {
                throw new ServicesException("Non-null, non-empty instruction text is required.");
            }
            return mapboxSpeechAutoBuild;
        }

        public abstract Builder cache(Cache cache);

        public abstract Builder instruction(@NonNull String str);

        public abstract Builder interceptor(Interceptor interceptor);

        public abstract Builder language(String str);

        public abstract Builder networkInterceptor(Interceptor interceptor);

        public abstract Builder outputType(String str);

        public abstract Builder textType(String str);
    }

    protected MapboxSpeech() {
        super(SpeechService.class);
    }

    public static Builder builder() {
        return new AutoValue_MapboxSpeech.Builder().baseUrl("https://api.mapbox.com");
    }

    @NonNull
    abstract String accessToken();

    @Override // com.mapbox.core.MapboxService
    protected abstract String baseUrl();

    @Nullable
    abstract Cache cache();

    @Override // com.mapbox.core.MapboxService
    public synchronized OkHttpClient getOkHttpClient() {
        try {
            if (this.okHttpClient == null) {
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                if (isEnableDebug()) {
                    HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
                    httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BASIC);
                    builder.addInterceptor(httpLoggingInterceptor);
                }
                if (cache() != null) {
                    builder.cache(cache());
                }
                if (interceptor() != null) {
                    builder.addInterceptor(interceptor());
                }
                if (networkInterceptor() != null) {
                    builder.addNetworkInterceptor(networkInterceptor());
                }
                this.okHttpClient = builder.build();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.okHttpClient;
    }

    @Override // com.mapbox.core.MapboxService
    protected Call<ResponseBody> initializeCall() {
        return getService().getCall(instruction(), textType(), language(), outputType(), accessToken());
    }

    @NonNull
    abstract String instruction();

    @Nullable
    abstract Interceptor interceptor();

    @Nullable
    abstract String language();

    @Nullable
    abstract Interceptor networkInterceptor();

    @Nullable
    abstract String outputType();

    @Nullable
    abstract String textType();
}
