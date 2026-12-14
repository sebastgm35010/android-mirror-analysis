package g3;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.MapStyleOptions;
import h3.i;
import net.easyconn.carman.google.map.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.TranslucentStatusUtil;

/* JADX INFO: loaded from: classes7.dex */
public class f implements i.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f47662b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private GoogleMap f47663f0 = null;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ViewGroup f47664g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private View f47665h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final ViewGroup.OnHierarchyChangeListener f47666i0;

    public class a implements ViewGroup.OnHierarchyChangeListener {
        public a() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            L.d("GoogleMapPresenter", "onChildViewAdded");
            if (f.this.f47665h0 != null) {
                f.this.f47665h0.bringToFront();
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            L.d("GoogleMapPresenter", "onChildViewRemoved");
            if (f.this.f47665h0 != null) {
                f.this.f47665h0.bringToFront();
            }
        }
    }

    public f(Context context, ViewGroup viewGroup) {
        a aVar = new a();
        this.f47666i0 = aVar;
        this.f47662b = context;
        this.f47664g0 = viewGroup;
        if (viewGroup != null) {
            viewGroup.setOnHierarchyChangeListener(aVar);
        }
        View view = new View(context);
        this.f47665h0 = view;
        view.setElevation(20.0f);
        i.f47803a.k(this);
    }

    public Context b() {
        return this.f47662b;
    }

    public void c() {
        i.f47803a.q(this);
        if (this.f47665h0 != null) {
            this.f47665h0 = null;
        }
    }

    public void d(GoogleMap googleMap) {
        View view;
        Context context;
        int i7;
        ViewGroup viewGroup;
        if (googleMap == null) {
            Log.e("GoogleMapPresenter", "updateMapTheme error,This map is NULL");
            return;
        }
        this.f47663f0 = googleMap;
        if (i.f47803a.h()) {
            try {
                googleMap.setMapStyle(MapStyleOptions.loadRawResourceStyle(b(), R.raw.map_style_night));
            } catch (Exception e7) {
                Log.e("GoogleMapPresenter", "setMapStyle error:", e7);
            }
            View view2 = this.f47665h0;
            if (view2 != null) {
                if (view2.getParent() == null && (viewGroup = this.f47664g0) != null) {
                    viewGroup.addView(this.f47665h0, new ViewGroup.LayoutParams(-1, -1));
                }
                view = this.f47665h0;
                context = this.f47662b;
                i7 = R.color.c_s1_google;
                view.setBackgroundColor(ContextCompat.getColor(context, i7));
                this.f47665h0.bringToFront();
            }
        } else {
            googleMap.setMapStyle(null);
            view = this.f47665h0;
            if (view != null) {
                context = this.f47662b;
                i7 = android.R.color.transparent;
                view.setBackgroundColor(ContextCompat.getColor(context, i7));
                this.f47665h0.bringToFront();
            }
        }
        if (b() instanceof Activity) {
            TranslucentStatusUtil.setTextDark(b(), !i.f47803a.h());
        }
    }

    @Override // h3.i.a
    public void onThemeChanged(i.b bVar) {
        d(this.f47663f0);
    }
}
