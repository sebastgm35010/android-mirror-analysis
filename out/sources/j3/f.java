package j3;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.L;
import okhttp3.Cache;
import okhttp3.ConnectionPool;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f48432a = 10;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f48433b = 36000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static OkHttpClient.Builder f48435d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static ConcurrentHashMap f48434c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Gson f48436e = new GsonBuilder().setDateFormat(EasyDriveProp.DATEFORMATE).create();

    private static Retrofit a(String str) {
        Cache cache = new Cache(new File(x.a().getCacheDir(), "carbit"), f48433b);
        g.c cVarB = g.b();
        l3.d.b bVarK = new l3.d.b().i(L.isDebug()).l(l3.b.BASIC).h(4).j("OKHTTP Request").k("OKHTTP Response");
        l3.e.f53341e = bVarK;
        f48435d = new OkHttpClient.Builder().cache(cache);
        Iterator it = d.f48427a.a().iterator();
        while (it.hasNext()) {
            f48435d.addInterceptor((Interceptor) it.next());
        }
        OkHttpClient.Builder builderAddInterceptor = f48435d.addInterceptor(new k3.b()).sslSocketFactory(cVarB.f48439a, cVarB.f48440b).hostnameVerifier(g.f48438b).addInterceptor(bVarK.b());
        long j7 = f48432a;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f48435d = builderAddInterceptor.connectTimeout(j7, timeUnit).writeTimeout(f48432a, timeUnit).connectionPool(new ConnectionPool(8, 15L, timeUnit));
        return new Retrofit.Builder().baseUrl(str).client(f48435d.build()).addConverterFactory(GsonConverterFactory.create(f48436e)).build();
    }

    public static Retrofit b(String str) {
        Retrofit retrofit = (Retrofit) f48434c.get(str);
        if (retrofit != null) {
            return retrofit;
        }
        Retrofit retrofitA = a(str);
        f48434c.put(str, retrofitA);
        return retrofitA;
    }
}
