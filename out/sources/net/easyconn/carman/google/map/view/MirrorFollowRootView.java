package net.easyconn.carman.google.map.view;

import android.content.Context;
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
import net.easyconn.carman.google.map.layer.MirrorFollowDriver;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorFollowRootView extends FrameLayout {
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
            MirrorFollowRootView.this.onTopViewChange(baseFloatChildView);
        }

        @Override // g3.h
        public ViewGroup b() {
            return MirrorFollowRootView.this;
        }

        @Override // g3.h
        public void c(BaseFloatChildView baseFloatChildView) {
            L.d("MirrorFollowRootView", "onViewAdd  = " + baseFloatChildView);
            MirrorFollowRootView.this.onTopViewChange(baseFloatChildView);
        }
    }

    public MirrorFollowRootView(@NonNull Context context) {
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
        notifyTopViewChanges(baseFloatChildView);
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
            this.floatRootViewPresenter = null;
        }
        List<Object> list = this.viewChangeListeners;
        if (list != null) {
            list.clear();
            this.viewChangeListeners = null;
        }
    }

    public void onItemClick(int i7) {
        g3.e eVar = this.floatRootViewPresenter;
        if (eVar == null || eVar.j() == null) {
            return;
        }
        this.floatRootViewPresenter.j().u(i7);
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

    public void onSearchClick() {
        g3.e eVar = this.floatRootViewPresenter;
        if (eVar == null || eVar.j() == null) {
            return;
        }
        this.floatRootViewPresenter.j().B();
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

    public MirrorFollowRootView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MirrorFollowRootView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, 0);
    }

    public MirrorFollowRootView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        this.viewChangeListeners = new ArrayList();
        this.view = null;
        g3.e eVar = new g3.e(new a());
        this.floatRootViewPresenter = eVar;
        MirrorFollowDriver mirrorFollowDriver = new MirrorFollowDriver(context);
        this.view = mirrorFollowDriver;
        eVar.e(mirrorFollowDriver);
    }
}
