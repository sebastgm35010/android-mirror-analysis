package net.easyconn.carman.google.map.view;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.libraries.navigation.Navigator;
import com.google.android.libraries.navigation.internal.zi.q;
import g3.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.google.map.base.BaseFloatChildView;
import net.easyconn.carman.google.map.layer.MirrorNaviDriver;
import net.easyconn.carman.google.map.layer.MirrorRoutesDriver;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorNaviRootView extends FrameLayout {
    public static final String TAG = "MirrorFollowRootView";
    private g3.e floatRootViewPresenter;

    @Nullable
    private BaseFloatChildView view;
    private List<Object> viewChangeListeners;

    public class a implements h {
        public a() {
        }

        @Override // g3.h
        public void a(BaseFloatChildView baseFloatChildView) {
            L.d("MirrorFollowRootView", "onViewRemove = " + baseFloatChildView);
            MirrorNaviRootView.this.onTopViewChange(baseFloatChildView);
        }

        @Override // g3.h
        public ViewGroup b() {
            return MirrorNaviRootView.this;
        }

        @Override // g3.h
        public void c(BaseFloatChildView baseFloatChildView) {
            L.d("MirrorFollowRootView", "onViewAdd  = " + baseFloatChildView);
            MirrorNaviRootView.this.onTopViewChange(baseFloatChildView);
        }
    }

    public MirrorNaviRootView(@NonNull Context context) {
        this(context, null);
    }

    private void notifyTopViewChanges(BaseFloatChildView baseFloatChildView) {
        synchronized (this.viewChangeListeners) {
            try {
                Iterator<Object> it = this.viewChangeListeners.iterator();
                while (it.hasNext()) {
                    q.a(it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onTopViewChange(BaseFloatChildView baseFloatChildView) {
    }

    public boolean onBackPressed() {
        BaseFloatChildView baseFloatChildView = this.view;
        if (baseFloatChildView != null) {
            return baseFloatChildView.t();
        }
        return false;
    }

    public void onDestroy() {
        L.d("MirrorFollowRootView", "onDestroy");
        if (this.view != null) {
            this.view = null;
        }
        g3.e eVar = this.floatRootViewPresenter;
        if (eVar != null) {
            eVar.q();
            this.floatRootViewPresenter.o();
            this.floatRootViewPresenter = null;
        }
        List<Object> list = this.viewChangeListeners;
        if (list != null) {
            list.clear();
            this.viewChangeListeners = null;
        }
    }

    public void onMapLoaded() {
        g3.e eVar = this.floatRootViewPresenter;
        if (eVar == null || eVar.j() == null) {
            return;
        }
        this.floatRootViewPresenter.j().v();
    }

    public void onNavigationDestroy() {
        g3.e eVar = this.floatRootViewPresenter;
        if (eVar == null || eVar.j() == null) {
            return;
        }
        this.floatRootViewPresenter.j().w();
    }

    public void onNavigatorReady() {
        g3.e eVar = this.floatRootViewPresenter;
        if (eVar == null || eVar.j() == null) {
            return;
        }
        this.floatRootViewPresenter.j().x();
    }

    public void onPause() {
        if (this.floatRootViewPresenter.j() != null) {
            this.floatRootViewPresenter.j().y();
        }
        BaseFloatChildView baseFloatChildView = this.view;
        if (baseFloatChildView != null) {
            baseFloatChildView.y();
        }
    }

    public void onResume() {
        BaseFloatChildView baseFloatChildView = this.view;
        if (baseFloatChildView != null) {
            baseFloatChildView.A();
        }
        if (this.floatRootViewPresenter.j() != null) {
            this.floatRootViewPresenter.j().A();
        }
    }

    public void setGoogleMap(GoogleMap googleMap) {
        g3.e eVar = this.floatRootViewPresenter;
        if (eVar != null) {
            eVar.s(googleMap);
        }
    }

    public void setNavigator(Navigator navigator) {
        g3.e eVar = this.floatRootViewPresenter;
        if (eVar != null) {
            eVar.t(navigator);
        }
    }

    public MirrorNaviRootView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MirrorNaviRootView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, 0);
    }

    public MirrorNaviRootView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        this.viewChangeListeners = new ArrayList();
        this.view = null;
        this.floatRootViewPresenter = new g3.e(new a());
        if (f3.b.j().l() != null && f3.b.j().l().isGuidanceRunning()) {
            g3.e eVar = this.floatRootViewPresenter;
            MirrorNaviDriver mirrorNaviDriver = new MirrorNaviDriver(context);
            this.view = mirrorNaviDriver;
            eVar.e(mirrorNaviDriver);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("endPoint_id", f3.b.j().m());
        bundle.putParcelable("endPoint_latlng", f3.b.j().k());
        bundle.putString("endPoint_address", f3.b.j().h());
        bundle.putDouble("endPoint_distance", f3.b.j().i());
        g3.e eVar2 = this.floatRootViewPresenter;
        MirrorRoutesDriver mirrorRoutesDriver = new MirrorRoutesDriver(context);
        this.view = mirrorRoutesDriver;
        eVar2.f(mirrorRoutesDriver, bundle);
    }
}
