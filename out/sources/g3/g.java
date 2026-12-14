package g3;

import com.google.android.gms.maps.LocationSource;

/* JADX INFO: loaded from: classes7.dex */
public class g implements LocationSource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LocationSource.OnLocationChangedListener f47668a;

    public void a(LocationSource.OnLocationChangedListener onLocationChangedListener) {
        this.f47668a = onLocationChangedListener;
    }

    @Override // com.google.android.gms.maps.LocationSource
    public void activate(LocationSource.OnLocationChangedListener onLocationChangedListener) {
        this.f47668a = onLocationChangedListener;
    }

    @Override // com.google.android.gms.maps.LocationSource
    public void deactivate() {
        this.f47668a = null;
    }
}
