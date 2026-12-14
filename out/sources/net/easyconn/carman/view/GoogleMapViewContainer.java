package net.easyconn.carman.view;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import net.easyconn.carman.google.map.view.GoogleMapView;
import net.easyconn.carman.google.map.view.GoogleNaviView;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes8.dex */
public class GoogleMapViewContainer extends FrameLayout {
    private static final String TAG = "GoogleMapViewContainer";
    private Context context;
    private GoogleMapView googleMapView;
    private GoogleNaviView googleNaviView;
    private int type;

    public GoogleMapViewContainer(Context context) {
        super(context);
        this.type = 0;
        this.context = context;
        init();
    }

    private void addGoogleMapView() {
        if (this.googleMapView == null) {
            GoogleMapView googleMapView = new GoogleMapView(this.context);
            this.googleMapView = googleMapView;
            addView(googleMapView);
            this.googleMapView.onCreate(null);
            this.googleMapView.onResume();
        }
    }

    private void addGoogleNaviView() {
        if (this.googleNaviView == null) {
            GoogleNaviView googleNaviView = new GoogleNaviView(this.context);
            this.googleNaviView = googleNaviView;
            addView(googleNaviView);
            this.googleNaviView.onCreate(null);
            this.googleNaviView.onStart();
            this.googleNaviView.onResume();
        }
    }

    private void changeMap() {
        int i7 = this.type;
        if (i7 == 0) {
            GoogleNaviView googleNaviView = this.googleNaviView;
            if (googleNaviView != null) {
                removeView(googleNaviView);
                this.googleNaviView = null;
            }
            addGoogleMapView();
            return;
        }
        if (i7 != 1) {
            return;
        }
        GoogleMapView googleMapView = this.googleMapView;
        if (googleMapView != null) {
            removeView(googleMapView);
            this.googleMapView = null;
        }
        addGoogleNaviView();
    }

    private void init() {
        if (f3.b.j().n()) {
            setGoogleType(1);
        } else {
            setGoogleType(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBus.getDefault().register(this);
    }

    public void onCreate(Bundle bundle) {
    }

    public void onDestroy() {
        GoogleNaviView googleNaviView;
        GoogleMapView googleMapView;
        int i7 = this.type;
        if (i7 == 0 && (googleMapView = this.googleMapView) != null) {
            googleMapView.onDestroy();
        } else {
            if (i7 != 1 || (googleNaviView = this.googleNaviView) == null) {
                return;
            }
            googleNaviView.onDestroy();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(g2.a aVar) {
        if (aVar.b() == 1903) {
            setGoogleType(1);
        }
    }

    public void onPause() {
        GoogleNaviView googleNaviView;
        GoogleMapView googleMapView;
        int i7 = this.type;
        if (i7 == 0 && (googleMapView = this.googleMapView) != null) {
            googleMapView.onPause();
            this.googleMapView.onStop();
        } else {
            if (i7 != 1 || (googleNaviView = this.googleNaviView) == null) {
                return;
            }
            googleNaviView.onPause();
            this.googleNaviView.onStop();
        }
    }

    public void onResume() {
        GoogleNaviView googleNaviView;
        GoogleMapView googleMapView;
        int i7 = this.type;
        if (i7 == 0 && (googleMapView = this.googleMapView) != null) {
            googleMapView.onResume();
        } else {
            if (i7 != 1 || (googleNaviView = this.googleNaviView) == null) {
                return;
            }
            googleNaviView.onResume();
        }
    }

    public void setGoogleType(int i7) {
        this.type = i7;
        changeMap();
    }

    public GoogleMapViewContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.type = 0;
        this.context = context;
        init();
    }
}
