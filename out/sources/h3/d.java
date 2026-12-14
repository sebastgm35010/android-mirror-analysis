package h3;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import com.google.android.gms.maps.model.LatLng;
import com.mapbox.search.result.SearchAddress;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class d implements SensorEventListener {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static d f47789j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static double f47790k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static double f47791l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static double f47792m0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f47793b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private CopyOnWriteArrayList f47794f0 = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private Double f47795g0 = Double.valueOf(0.0d);

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f47796h0 = 0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final LocationListener f47797i0 = new a();

    public class a implements LocationListener {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(Geocoder geocoder, Location location) {
            try {
                List<Address> fromLocation = geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1);
                if (fromLocation.size() > 0) {
                    String countryName = fromLocation.get(0).getCountryName();
                    String locality = fromLocation.get(0).getLocality();
                    L.d("LocationUtils", "location success:" + countryName + SearchAddress.SEPARATOR + locality + SearchAddress.SEPARATOR + location.getLatitude() + SearchAddress.SEPARATOR + location.getLongitude());
                    if (d.this.f47793b != null) {
                        d.this.f47793b.a(countryName, locality, location.getLatitude(), location.getLongitude());
                    }
                }
            } catch (IOException e7) {
                L.e("LocationUtils", "onLocationChanged: IOException" + e7);
            }
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(final Location location) {
            L.d("LocationUtils", "onLocationChanged: " + location.getLatitude() + SearchAddress.SEPARATOR + location.getLongitude());
            final Geocoder geocoder = new Geocoder(x.a(), Locale.getDefault());
            h3.b.k(new Runnable() { // from class: h3.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f47786b.b(geocoder, location);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            L.d("LocationUtils", "onProviderDisabled:" + str);
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
            L.d("LocationUtils", "onProviderEnabled:" + str);
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i7, Bundle bundle) {
            L.d("LocationUtils", "onStatusChanged:" + str + SearchAddress.SEPARATOR + i7);
        }
    }

    public interface b {
        void a(String str, String str2, double d7, double d8);
    }

    public static d b() {
        if (f47789j0 == null) {
            f47789j0 = new d();
        }
        return f47789j0;
    }

    public static LatLng c() {
        if (f47790k0 == 0.0d || f47791l0 == 0.0d) {
            return null;
        }
        return new LatLng(f47790k0, f47791l0);
    }

    public void d() {
        LocationManager locationManager = (LocationManager) x.a().getSystemService(EasyDriveProp.LOC);
        if (locationManager != null) {
            locationManager.removeUpdates(this.f47797i0);
        }
    }

    public void e() {
        LocationManager locationManager = (LocationManager) x.a().getSystemService(EasyDriveProp.LOC);
        if (locationManager != null) {
            if (ContextCompat.checkSelfPermission(x.a(), "android.permission.ACCESS_FINE_LOCATION") == 0 || ContextCompat.checkSelfPermission(x.a(), "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                L.d("LocationUtils", "requestLocation: ");
                locationManager.requestLocationUpdates("network", 1000L, 100.0f, this.f47797i0);
            }
        }
    }

    public void f(b bVar) {
        this.f47793b = bVar;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        double d7 = sensorEvent.values[0];
        if (Math.abs(d7 - this.f47795g0.doubleValue()) > 1.0d) {
            this.f47796h0 = (int) d7;
            if (f47791l0 == 0.0d || f47790k0 == 0.0d) {
                return;
            }
        }
        this.f47795g0 = Double.valueOf(d7);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i7) {
    }
}
