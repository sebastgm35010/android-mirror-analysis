package a3;

import android.app.Application;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.libraries.navigation.NavigationApi;
import com.google.android.libraries.navigation.Navigator;
import com.google.android.libraries.navigation.environment.NavApiEnvironmentManager;
import com.google.android.libraries.navigation.environment.ak;
import com.google.android.libraries.navigation.internal.wg.f;
import com.google.android.libraries.navigation.internal.ys.p;
import com.google.android.libraries.places.api.Places;
import h3.d;
import h3.i;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {

    public class a implements NavigationApi.NavigatorListener {
        @Override // com.google.android.libraries.navigation.NavigationApi.NavigatorListener
        public void onError(int i7) {
            L.d("PlaceInit", "onError: " + i7);
        }

        @Override // com.google.android.libraries.navigation.NavigationApi.NavigatorListener
        public void onNavigatorReady(Navigator navigator) {
            L.d("PlaceInit", "onNavigatorReady: ");
        }
    }

    public static void b(Application application) {
        NavigationApi.getNavigator(application, new a());
        if (ContextCompat.checkSelfPermission(x.a(), "android.permission.ACCESS_FINE_LOCATION") == 0 && ContextCompat.checkSelfPermission(x.a(), "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            d.b().d();
            d.b().e();
        }
        d.b().f(new d.b() { // from class: a3.b
            @Override // h3.d.b
            public final void a(String str, String str2, double d7, double d8) {
                c.d(str, str2, d7, d8);
            }
        });
    }

    public static void c(Application application) {
        String string;
        try {
            string = application.getPackageManager().getApplicationInfo(application.getPackageName(), 128).metaData.getString("com.google.android.geo.API_KEY");
        } catch (PackageManager.NameNotFoundException e7) {
            L.d("PlaceInit", "init: " + e7.getMessage());
            string = "";
        }
        if (string == null || TextUtils.isEmpty(string)) {
            L.d("PlaceInit", "init: apiKey is null");
            return;
        }
        Places.initializeWithNewPlacesApiEnabled(application, string);
        MapsInitializer.initialize(application);
        boolean z6 = application.getApplicationContext().getSharedPreferences("share_data", 0).getBoolean("KEY_MAP_NAVI_API", false);
        L.d("PlaceInit", "init: isTermsAccepted = " + z6);
        if (!z6) {
            ak orCreate = NavApiEnvironmentManager.getOrCreate(application);
            orCreate.bk().a(p.f40873v);
            f fVar = (f) orCreate.v();
            f.b(fVar.f38655b.a());
            fVar.f38658e.set(true);
            f.b(fVar.f38655b.c(1));
            fVar.f38658e.set(true);
            fVar.f38657d.d(null);
        }
        i.f47803a.g(application);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(String str, String str2, double d7, double d8) {
        d.f47790k0 = d7;
        d.f47791l0 = d8;
        d.b().d();
        d.b().f(null);
    }
}
