package net.easyconn.carman.speech;

import android.app.Service;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Binder;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.text.TextUtils;
import com.google.auth.Credentials;
import com.google.auth.oauth2.AccessToken;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.speech.v1.RecognitionConfig;
import com.google.cloud.speech.v1.RecognizeResponse;
import com.google.cloud.speech.v1.SpeechGrpc;
import com.google.cloud.speech.v1.StreamingRecognitionConfig;
import com.google.cloud.speech.v1.StreamingRecognitionResult;
import com.google.cloud.speech.v1.StreamingRecognizeRequest;
import com.google.cloud.speech.v1.StreamingRecognizeResponse;
import com.google.protobuf.ByteString;
import io.grpc.CallOptions;
import io.grpc.Channel;
import io.grpc.ClientCall;
import io.grpc.ClientInterceptor;
import io.grpc.ClientInterceptors;
import io.grpc.ManagedChannel;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.NameResolver;
import io.grpc.Status;
import io.grpc.StatusException;
import io.grpc.internal.DnsNameResolverProvider;
import io.grpc.internal.GrpcUtil;
import io.grpc.okhttp.OkHttpChannelProvider;
import io.grpc.stub.StreamObserver;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class SpeechService extends Service {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final List f57177l0 = Collections.singletonList("https://www.googleapis.com/auth/cloud-platform");

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static Handler f57178m0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private SpeechGrpc.SpeechStub f57181g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Runnable f57182h0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private StreamObserver f57184j0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f57179b = new e(this, null);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final ArrayList f57180f0 = new ArrayList();

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final StreamObserver f57183i0 = new a();

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final Runnable f57185k0 = new b();

    class a implements StreamObserver {
        a() {
        }

        @Override // io.grpc.stub.StreamObserver
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(RecognizeResponse recognizeResponse) {
        }

        @Override // io.grpc.stub.StreamObserver
        public void onCompleted() {
            L.i("SpeechService", "API completed.");
        }

        @Override // io.grpc.stub.StreamObserver
        public void onError(Throwable th) {
            L.e("SpeechService", th, "Error calling the API.");
        }
    }

    class b implements Runnable {
        b() {
        }

        private void a(AccessToken accessToken) {
            L.d("SpeechService", "fetchSpeechGrpc start");
            SpeechService.this.f57181g0 = SpeechGrpc.newStub(new OkHttpChannelProvider().builderForAddress("speech.googleapis.com", GrpcUtil.DEFAULT_PORT_SSL).nameResolverFactory((NameResolver.Factory) new DnsNameResolverProvider()).intercept(new c(new GoogleCredentials(accessToken).createScoped(SpeechService.f57177l0))).build());
            if (SpeechService.f57178m0 == null || accessToken == null) {
                return;
            }
            SpeechService.f57178m0.removeCallbacksAndMessages(null);
            long jMax = Math.max((accessToken.getExpirationTime().getTime() - System.currentTimeMillis()) - 60000, 1800000L);
            SpeechService.f57178m0.postDelayed(this, jMax);
            L.d("SpeechService", "refresh fetch token time delay: " + jMax);
        }

        @Override // java.lang.Runnable
        public void run() {
            L.d("SpeechService", "mFetchAccessTokenRunnable start");
            SharedPreferences sharedPreferences = SpeechService.this.getSharedPreferences("SpeechService", 0);
            String string = sharedPreferences.getString("access_token_value", null);
            long j7 = sharedPreferences.getLong("access_token_expiration_time", -1L);
            if (string != null && j7 > 0 && j7 > System.currentTimeMillis() + 1800000) {
                a(new AccessToken(string, new Date(j7)));
                return;
            }
            try {
                AccessToken accessTokenRefreshAccessToken = GoogleCredentials.fromStream(SpeechService.this.getResources().openRawResource(R.raw.credentials)).createScoped(SpeechService.f57177l0).refreshAccessToken();
                sharedPreferences.edit().putString("access_token_value", accessTokenRefreshAccessToken.getTokenValue()).putLong("access_token_expiration_time", accessTokenRefreshAccessToken.getExpirationTime().getTime()).apply();
                a(accessTokenRefreshAccessToken);
            } catch (IOException e7) {
                L.e("SpeechService", e7, "Failed to obtain access token.");
            }
        }
    }

    private static class c implements ClientInterceptor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Credentials f57188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Metadata f57189b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Map f57190c;

        class a extends ClientInterceptors.CheckedForwardingClientCall {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Channel f57191a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MethodDescriptor f57192b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(ClientCall clientCall, Channel channel, MethodDescriptor methodDescriptor) {
                super(clientCall);
                this.f57191a = channel;
                this.f57192b = methodDescriptor;
            }

            @Override // io.grpc.ClientInterceptors.CheckedForwardingClientCall
            protected void checkedStart(ClientCall.Listener listener, Metadata metadata) throws StatusException {
                Metadata metadata2;
                URI uriJ = c.this.j(this.f57191a, this.f57192b);
                synchronized (this) {
                    try {
                        Map mapH = c.this.h(uriJ);
                        if (c.this.f57190c == null || c.this.f57190c != mapH) {
                            c.this.f57190c = mapH;
                            c cVar = c.this;
                            cVar.f57189b = c.k(cVar.f57190c);
                        }
                        metadata2 = c.this.f57189b;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                metadata.merge(metadata2);
                delegate().start(listener, metadata);
            }
        }

        c(Credentials credentials) {
            this.f57188a = credentials;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Map h(URI uri) throws StatusException {
            try {
                return this.f57188a.getRequestMetadata(uri);
            } catch (IOException e7) {
                throw Status.UNAUTHENTICATED.withCause(e7).asException();
            }
        }

        private URI i(URI uri) throws StatusException {
            try {
                return new URI(uri.getScheme(), uri.getUserInfo(), uri.getHost(), -1, uri.getPath(), uri.getQuery(), uri.getFragment());
            } catch (URISyntaxException e7) {
                throw Status.UNAUTHENTICATED.withDescription("Unable to construct service URI after removing port").withCause(e7).asException();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public URI j(Channel channel, MethodDescriptor methodDescriptor) throws StatusException {
            String strAuthority = channel.authority();
            if (strAuthority == null) {
                throw Status.UNAUTHENTICATED.withDescription("Channel has no authority").asException();
            }
            try {
                URI uri = new URI("https", strAuthority, "/" + MethodDescriptor.extractFullServiceName(methodDescriptor.getFullMethodName()), null, null);
                return uri.getPort() == 443 ? i(uri) : uri;
            } catch (URISyntaxException e7) {
                throw Status.UNAUTHENTICATED.withDescription("Unable to construct service URI for auth").withCause(e7).asException();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Metadata k(Map map) {
            Metadata metadata = new Metadata();
            if (map != null) {
                for (String str : map.keySet()) {
                    Metadata.Key keyOf = Metadata.Key.of(str, Metadata.ASCII_STRING_MARSHALLER);
                    Iterator it = ((List) map.get(str)).iterator();
                    while (it.hasNext()) {
                        metadata.put(keyOf, (String) it.next());
                    }
                }
            }
            return metadata;
        }

        @Override // io.grpc.ClientInterceptor
        public ClientCall interceptCall(MethodDescriptor methodDescriptor, CallOptions callOptions, Channel channel) {
            return new a(channel.newCall(methodDescriptor, callOptions), channel, methodDescriptor);
        }
    }

    public interface d {
        void a(String str, boolean z6, long j7);

        void b(long j7);
    }

    private class e extends Binder {
        private e() {
        }

        SpeechService a() {
            return SpeechService.this;
        }

        /* synthetic */ e(SpeechService speechService, a aVar) {
            this();
        }
    }

    private class f implements StreamObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f57195a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f57196b;

        f(long j7) {
            this.f57196b = j7;
        }

        @Override // io.grpc.stub.StreamObserver
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onNext(StreamingRecognizeResponse streamingRecognizeResponse) {
            if (streamingRecognizeResponse.getResultsCount() > 0) {
                StreamingRecognitionResult results = streamingRecognizeResponse.getResults(0);
                results.getIsFinal();
                if (results.getAlternativesCount() > 0) {
                    this.f57195a = results.getAlternatives(0).getTranscript();
                }
            }
            Iterator it = SpeechService.this.f57180f0.iterator();
            while (it.hasNext()) {
                ((d) it.next()).a(this.f57195a, false, this.f57196b);
            }
            if (SpeechService.this.f57182h0 != null) {
                net.easyconn.carman.j.i().n(SpeechService.this.f57182h0);
            }
        }

        @Override // io.grpc.stub.StreamObserver
        public void onCompleted() {
            L.i("SpeechService", "API completed. text is: " + this.f57195a);
            Iterator it = SpeechService.this.f57180f0.iterator();
            while (it.hasNext()) {
                ((d) it.next()).a(this.f57195a, true, this.f57196b);
            }
            this.f57195a = null;
            if (SpeechService.this.f57182h0 != null) {
                net.easyconn.carman.j.i().n(SpeechService.this.f57182h0);
            }
        }

        @Override // io.grpc.stub.StreamObserver
        public void onError(Throwable th) {
            L.e("SpeechService", th, "Error calling the API.");
            this.f57195a = null;
            Iterator it = SpeechService.this.f57180f0.iterator();
            while (it.hasNext()) {
                ((d) it.next()).b(this.f57196b);
            }
            if (SpeechService.this.f57182h0 != null) {
                net.easyconn.carman.j.i().n(SpeechService.this.f57182h0);
            }
        }
    }

    private class g implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f f57198b;

        g(f fVar) {
            this.f57198b = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            L.d("SpeechService", "timeoutRunnable run");
            Iterator it = SpeechService.this.f57180f0.iterator();
            while (it.hasNext()) {
                ((d) it.next()).b(this.f57198b.f57196b);
            }
            this.f57198b.f57196b = 0L;
        }
    }

    public static SpeechService h(IBinder iBinder) {
        return ((e) iBinder).a();
    }

    private String i() {
        Locale locale = Locale.getDefault();
        L.d("SpeechService", "language is: " + locale.getLanguage() + ", country is: " + locale.getCountry());
        Locale locale2 = Locale.SIMPLIFIED_CHINESE;
        return (TextUtils.equals(locale2.getCountry(), locale.getCountry()) && TextUtils.equals(locale2.getLanguage(), locale.getLanguage())) ? "zh-CN" : "en-US";
    }

    public void e(d dVar) {
        this.f57180f0.add(dVar);
    }

    public void f() {
        f57178m0.removeCallbacksAndMessages(null);
        f57178m0.post(this.f57185k0);
    }

    public void g() {
        StreamObserver streamObserver = this.f57184j0;
        if (streamObserver == null) {
            return;
        }
        try {
            try {
                streamObserver.onCompleted();
            } catch (Exception e7) {
                L.e("SpeechService", e7);
                StreamObserver streamObserver2 = this.f57184j0;
                if (streamObserver2 != null) {
                    streamObserver2.onError(e7);
                }
            }
        } finally {
            this.f57184j0 = null;
            L.d("SpeechService", "finishRecognizing");
        }
    }

    public SpeechGrpc.SpeechStub j() {
        return this.f57181g0;
    }

    public void k(byte[] bArr, int i7) {
        StreamObserver streamObserver = this.f57184j0;
        if (streamObserver == null) {
            return;
        }
        try {
            streamObserver.onNext(StreamingRecognizeRequest.newBuilder().setAudioContent(ByteString.copyFrom(bArr, 0, i7)).build());
        } catch (Exception e7) {
            L.e("SpeechService", e7);
        }
    }

    public void l(d dVar) {
        this.f57180f0.remove(dVar);
    }

    public void m(int i7, long j7) {
        if (this.f57181g0 == null) {
            L.w("SpeechService", "API not ready. Ignoring the request.");
            return;
        }
        f fVar = new f(j7);
        StreamObserver<StreamingRecognizeRequest> streamObserverStreamingRecognize = this.f57181g0.streamingRecognize(fVar);
        this.f57184j0 = streamObserverStreamingRecognize;
        streamObserverStreamingRecognize.onNext(StreamingRecognizeRequest.newBuilder().setStreamingConfig(StreamingRecognitionConfig.newBuilder().setConfig(RecognitionConfig.newBuilder().setLanguageCode(i()).setEncoding(RecognitionConfig.AudioEncoding.LINEAR16).setSampleRateHertz(i7).build()).setInterimResults(true).setSingleUtterance(true).build()).build());
        L.d("SpeechService", "startRecognizing: " + i7);
        if (this.f57182h0 != null) {
            net.easyconn.carman.j.i().n(this.f57182h0);
        }
        this.f57182h0 = new g(fVar);
        net.easyconn.carman.j.i().g(this.f57182h0, 30000);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f57179b;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        HandlerThread handlerThread = new HandlerThread("SpeechServiceThread");
        handlerThread.start();
        f57178m0 = new Handler(handlerThread.getLooper());
        f();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        f57178m0.removeCallbacksAndMessages(null);
        f57178m0.getLooper().quit();
        f57178m0 = null;
        SpeechGrpc.SpeechStub speechStub = this.f57181g0;
        if (speechStub != null) {
            ManagedChannel managedChannel = (ManagedChannel) speechStub.getChannel();
            if (managedChannel != null && !managedChannel.isShutdown()) {
                try {
                    managedChannel.shutdown().awaitTermination(5L, TimeUnit.SECONDS);
                } catch (InterruptedException e7) {
                    L.e("SpeechService", e7, "Error shutting down the gRPC channel.");
                }
            }
            this.f57181g0 = null;
        }
    }
}
