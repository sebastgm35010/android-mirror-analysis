package net.easyconn.carman.mirror;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.enums.ShowTrackMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.view.IMirrorCard;
import net.easyconn.carman.common.view.MirrorHomeViewPager;
import net.easyconn.carman.common.view.PagerIndicatorView;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.thirdapp.receiver.InstallAppBroadcastReceiver;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.DrivingModeUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.OverSeaHelper;
import net.easyconn.carman.utils.PageSetting;
import net.easyconn.carman.utils.ScreenUtils;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorHomeCardView extends ConstraintLayout implements x3.b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MirrorHomeViewPager f55591b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private PagerIndicatorView f55592f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final d f55593g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final List f55594h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private x3.b f55595i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f55596j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private MirrorMapBoxCard.d f55597k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final Handler f55598l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private MirrorMapBoxCard f55599m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private MirrorMapBoxCard f55600n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private MirrorMapBoxCard f55601o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private MirrorSpotifyCard f55602p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private MirrorLocalMusicCard f55603q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private MirrorYoutubeCard f55604r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private MirrorPhoneCard f55605s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private MirrorSettingCard f55606t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private MirrorManagerAppCard f55607u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private MirrorGoogleCard f55608v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private MirrorMemberCenterCard f55609w0;

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i7 = message.what;
            if (i7 == 0) {
                removeMessages(0);
                MirrorHomeCardView.this.f55595i0.d(1);
                return;
            }
            if (i7 == 1 || i7 == 2) {
                removeMessages(0);
                sendEmptyMessageDelayed(0, 100L);
            } else if (i7 == 3) {
                removeMessages(3);
                MirrorHomeCardView.this.f55595i0.k();
                MirrorHomeCardView.this.d(false);
            } else {
                if (i7 != 4) {
                    return;
                }
                removeMessages(4);
                MirrorHomeCardView.this.f55595i0.d(0);
                MirrorHomeCardView.this.d(false);
            }
        }
    }

    class b implements MirrorHomeViewPager.c {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i7) {
            MirrorHomeCardView.this.f55592f0.onPageSelected(i7);
        }

        @Override // net.easyconn.carman.common.view.MirrorHomeViewPager.c
        public void onPageScrollStateChanged(int i7) {
        }

        @Override // net.easyconn.carman.common.view.MirrorHomeViewPager.c
        public void onPageScrolled(int i7, float f7, int i8) {
        }

        @Override // net.easyconn.carman.common.view.MirrorHomeViewPager.c
        public void onPageSelected(final int i7) {
            if (MirrorHomeCardView.this.f55592f0 != null) {
                MirrorHomeCardView.this.f55592f0.postDelayed(new Runnable() { // from class: net.easyconn.carman.mirror.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f56235b.b(i7);
                    }
                }, 50L);
            }
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f55612a;

        static {
            int[] iArr = new int[i2.c.values().length];
            f55612a = iArr;
            try {
                iArr[i2.c.MAPBOX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55612a[i2.c.MAPBOX_TRACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f55612a[i2.c.MAPBOX_GROUP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f55612a[i2.c.SPOTIFY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f55612a[i2.c.MUSIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f55612a[i2.c.YOUTOBE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f55612a[i2.c.PHONE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f55612a[i2.c.SETTING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f55612a[i2.c.OTA.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f55612a[i2.c.MANAGER_APP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f55612a[i2.c.GOOGLE_MAP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f55612a[i2.c.MEMBER_CENTER.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f55612a[i2.c.VM.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    class d extends BaseAdapter {
        d() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return MirrorHomeCardView.this.f55594h0.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i7) {
            return MirrorHomeCardView.this.f55594h0.get(i7);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i7) {
            return i7;
        }

        @Override // android.widget.Adapter
        public View getView(int i7, View view, ViewGroup viewGroup) {
            View view2 = (View) MirrorHomeCardView.this.f55594h0.get(i7);
            viewGroup.addView(view2);
            return view2;
        }
    }

    public MirrorHomeCardView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(final int i7, final int i8) {
        L.d("MirrorHomeCardView", "onLayoutChanged() pageCount:" + i7 + " currentItem:" + i8);
        PagerIndicatorView pagerIndicatorView = this.f55592f0;
        if (pagerIndicatorView != null) {
            pagerIndicatorView.post(new Runnable() { // from class: net.easyconn.carman.mirror.v
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56015b.z(i7, i8);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() {
        this.f55598l0.sendEmptyMessage(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C() {
        this.f55591b.setAdapter(this.f55593g0);
    }

    private void H() {
        if (this.f55592f0 == null) {
            return;
        }
        if (getPageSize() == 1) {
            this.f55592f0.setVisibility(8);
        } else {
            this.f55592f0.setVisibility(0);
        }
    }

    private void w() {
        ArrayList<i2.c> homeArray = PageSetting.getHomeArray();
        L.d("MirrorHomeCardView", "addFixCard  array = " + homeArray);
        for (int i7 = 0; i7 < homeArray.size(); i7++) {
            IMirrorCard iMirrorCardB = b(homeArray.get(i7));
            if (iMirrorCardB != null) {
                synchronized (this.f55594h0) {
                    this.f55594h0.add(iMirrorCardB);
                }
            }
        }
    }

    private void x() {
        this.f55591b.setOnLayoutChangedListener(new MirrorHomeViewPager.b() { // from class: net.easyconn.carman.mirror.s
            @Override // net.easyconn.carman.common.view.MirrorHomeViewPager.b
            public final void a(int i7, int i8) {
                this.f56004a.A(i7, i8);
            }
        });
        this.f55591b.setOnPageChangeListener(new b());
        if (getContext() instanceof Activity) {
            Point pointCalculateHomeCardGrid = OrientationManager.calculateHomeCardGrid(false, net.easyconn.carman.common.l.b(), net.easyconn.carman.common.l.c());
            this.f55591b.F(0, pointCalculateHomeCardGrid.y, pointCalculateHomeCardGrid.x);
        } else {
            Point point = net.easyconn.carman.common.base.o0.E;
            if (OrientationManager.get().isLand(getContext())) {
                this.f55591b.F(0, point.y, point.x);
                if (OrientationManager.get().getMirrorRatio() >= 2.6666667f) {
                    this.f55591b.setHorizontalMinPageOffset(0.15f);
                } else {
                    this.f55591b.setHorizontalMinPageOffset(0.35f);
                }
            } else {
                if (OrientationManager.get().getMirrorRatio() <= 0.82191783f) {
                    this.f55591b.setHorizontalMinPageOffset(0.15f);
                } else {
                    this.f55591b.setHorizontalMinPageOffset(0.4f);
                }
                this.f55591b.F(0, point.y, point.x);
            }
        }
        this.f55591b.setAdapter(this.f55593g0);
    }

    private void y() {
        this.f55595i0 = new x3.b(getContext(), this.f55594h0, this);
        if (g5.f.D().M()) {
            synchronized (this.f55594h0) {
                this.f55595i0.h();
            }
        } else {
            g5.f.D().J(new g5.f.o() { // from class: net.easyconn.carman.mirror.u
                @Override // g5.f.o
                public final void onRefreshThirdApp() {
                    this.f56011b.B();
                }
            });
        }
        PageSetting.getInstance().addCardResetListener(this.f55595i0);
        g5.f.D().t(this.f55595i0);
        InstallAppBroadcastReceiver.h(this.f55595i0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(int i7, int i8) {
        if (i7 >= 1 && i8 >= 0) {
            this.f55592f0.createIndicators(i7, i8);
        }
        H();
    }

    public void D() {
        L.d("MirrorHomeCardView", "onPause()");
    }

    public void E() {
        L.d("MirrorHomeCardView", "onResume()");
        L.d("MirrorHomeCardView", "mCardList = " + this.f55594h0);
        synchronized (this.f55594h0) {
            try {
                if (this.f55594h0.size() > 0) {
                    for (IMirrorCard iMirrorCard : this.f55594h0) {
                        if (iMirrorCard != null) {
                            iMirrorCard.onResume();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        H();
    }

    public void F() {
        MirrorMapBoxCard mirrorMapBoxCard = this.f55599m0;
        if (mirrorMapBoxCard != null) {
            mirrorMapBoxCard.refreshVipIcon();
        }
        MirrorSpotifyCard mirrorSpotifyCard = this.f55602p0;
        if (mirrorSpotifyCard != null) {
            mirrorSpotifyCard.refreshVipIcon();
        }
    }

    public void G() {
        this.f55598l0.removeMessages(3);
        this.f55598l0.sendEmptyMessageDelayed(3, 100L);
        F();
    }

    public void I() {
        net.easyconn.carman.common.base.mirror.h.f().q();
        if (this.f55591b.getCurrentItem() != 0) {
            this.f55591b.C(0, true);
        }
    }

    @Override // x3.b.a
    public synchronized IMirrorCard b(i2.c cVar) {
        switch (c.f55612a[cVar.ordinal()]) {
            case 1:
                if (this.f55599m0 == null) {
                    this.f55599m0 = new MirrorMapBoxCard(getContext(), 0);
                }
                this.f55599m0.setOnMapClickListener(this.f55597k0);
                if (Config.isSdk()) {
                    if (m2.e.h().I()) {
                        return this.f55599m0;
                    }
                    return null;
                }
                if (z2.m.c()) {
                    return this.f55599m0;
                }
                return null;
            case 2:
                if (this.f55600n0 == null) {
                    this.f55600n0 = new MirrorMapBoxCard(getContext(), 1);
                }
                this.f55599m0.setOnMapClickListener(this.f55597k0);
                if (CarbitMapSDK.INSTANCE.getShowTrackMode() != ShowTrackMode.ONLINE) {
                    return null;
                }
                if (Config.isSdk()) {
                    if (m2.e.h().I()) {
                        return this.f55600n0;
                    }
                    return null;
                }
                if (z2.m.c()) {
                    return this.f55600n0;
                }
                return null;
            case 3:
                if (this.f55601o0 == null) {
                    this.f55601o0 = new MirrorMapBoxCard(getContext(), 2);
                }
                this.f55601o0.setOnMapClickListener(this.f55597k0);
                if (!CarbitMapSDK.INSTANCE.getGroupEnable()) {
                    return null;
                }
                if (Config.isSdk()) {
                    if (m2.e.h().I()) {
                        return this.f55601o0;
                    }
                    return null;
                }
                if (z2.m.c()) {
                    return this.f55601o0;
                }
                return null;
            case 4:
                if (this.f55602p0 == null) {
                    this.f55602p0 = new MirrorSpotifyCard(getContext());
                }
                if (Config.isSdk()) {
                    if (m2.e.h().O()) {
                        return this.f55602p0;
                    }
                    return null;
                }
                if (OverSeaHelper.isSpotifyOpen(getContext())) {
                    return this.f55602p0;
                }
                return null;
            case 5:
                if (this.f55603q0 == null) {
                    this.f55603q0 = new MirrorLocalMusicCard(getContext());
                }
                if (!Config.isSdk()) {
                    return this.f55603q0;
                }
                if (m2.e.h().G()) {
                    return this.f55603q0;
                }
                return null;
            case 6:
                if (this.f55604r0 == null) {
                    this.f55604r0 = new MirrorYoutubeCard(getContext());
                }
                if (Config.isSdk()) {
                    if (m2.e.b().l()) {
                        return this.f55604r0;
                    }
                    return null;
                }
                if (OverSeaHelper.isShowYoutube(getContext())) {
                    return this.f55604r0;
                }
                return null;
            case 7:
                if (this.f55605s0 == null) {
                    this.f55605s0 = new MirrorPhoneCard(getContext());
                }
                return this.f55605s0;
            case 8:
                if (this.f55606t0 == null) {
                    this.f55606t0 = new MirrorSettingCard(getContext());
                }
                return getContext() instanceof Activity ? this.f55606t0 : null;
            case 9:
                return null;
            case 10:
                if (this.f55607u0 == null) {
                    this.f55607u0 = new MirrorManagerAppCard(getContext());
                }
                return this.f55607u0;
            case 11:
                if (!Config.isSdk()) {
                    if (!net.easyconn.carman.sdk_communication.b0.f0() || this.f55608v0 != null) {
                        return null;
                    }
                    this.f55608v0 = new MirrorGoogleCard(getContext());
                    AppInfo appInfo = new AppInfo();
                    appInfo.setName(getContext().getString(R.string.tts_map));
                    appInfo.setPackage_name(MirrorGoogleCard.PACKAGE_NAME);
                    this.f55608v0.setAppInfo(appInfo);
                    return this.f55608v0;
                }
                if (!m2.e.h().E() || m2.e.h().F()) {
                    return null;
                }
                if (this.f55608v0 == null) {
                    this.f55608v0 = new MirrorGoogleCard(getContext());
                    AppInfo appInfo2 = new AppInfo();
                    appInfo2.setName(getContext().getString(R.string.tts_map));
                    appInfo2.setPackage_name(MirrorGoogleCard.PACKAGE_NAME);
                    this.f55608v0.setAppInfo(appInfo2);
                    return this.f55608v0;
                }
                break;
            case 12:
                break;
            default:
                return null;
        }
        if (this.f55609w0 == null) {
            this.f55609w0 = new MirrorMemberCenterCard(getContext());
        }
        if (Config.isSdk()) {
            return null;
        }
        if (z2.m.c() || (y3.c.b() && !y3.c.a())) {
            return this.f55609w0;
        }
        return null;
    }

    @Override // x3.b.a
    public void d(boolean z6) {
        L.ps("MirrorHomeCardView", "onAccomplish() moveToEnd:" + z6);
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f56007b.C();
            }
        });
    }

    public int getCurrentItem() {
        return this.f55591b.getCurrentItem();
    }

    public int getPageSize() {
        return this.f55591b.getPageCount();
    }

    public void onDestroy() {
        L.d("MirrorHomeCardView", "onDestroy()");
        MirrorHomeViewPager mirrorHomeViewPager = this.f55591b;
        if (mirrorHomeViewPager != null) {
            mirrorHomeViewPager.setOnPageChangeListener(null);
            this.f55591b.setOnLayoutChangedListener(null);
        }
        synchronized (this.f55594h0) {
            try {
                if (this.f55594h0.size() > 0) {
                    Iterator it = this.f55594h0.iterator();
                    while (it.hasNext()) {
                        ((IMirrorCard) it.next()).onDestroy();
                    }
                    this.f55594h0.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(g2.a aVar) {
        if (aVar == null || aVar.b() != 2013) {
            return;
        }
        L.d("MirrorHomeCardView", "EVENT_UPDATE_HOME_STATE is phone = " + (getContext() instanceof Activity));
        this.f55598l0.sendEmptyMessage(3);
    }

    public void setOnMapClickListener(MirrorMapBoxCard.d dVar) {
        this.f55597k0 = dVar;
        MirrorMapBoxCard mirrorMapBoxCard = this.f55599m0;
        if (mirrorMapBoxCard != null) {
            mirrorMapBoxCard.setOnMapClickListener(dVar);
        }
        MirrorMapBoxCard mirrorMapBoxCard2 = this.f55600n0;
        if (mirrorMapBoxCard2 != null) {
            mirrorMapBoxCard2.setOnMapClickListener(dVar);
        }
        MirrorMapBoxCard mirrorMapBoxCard3 = this.f55601o0;
        if (mirrorMapBoxCard3 != null) {
            mirrorMapBoxCard3.setOnMapClickListener(dVar);
        }
    }

    public void v() {
        L.d("MirrorHomeCardView", "drivingMode is: " + DrivingModeUtils.getDrivingMode(getContext()));
        for (IMirrorCard iMirrorCard : this.f55594h0) {
            if (iMirrorCard.getCardType() == i2.c.GOOGLE_MAP || iMirrorCard.getCardType() == i2.c.APP) {
                iMirrorCard.checkDrivingMode();
            }
        }
    }

    public MirrorHomeCardView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f55593g0 = new d();
        this.f55594h0 = new ArrayList();
        this.f55596j0 = false;
        this.f55598l0 = new a(Looper.getMainLooper());
        if (OrientationManager.get().isLand(getContext())) {
            View.inflate(context, net.easyconn.carman.ec.R.layout.mirror_home_card_view_land, this);
        } else {
            View.inflate(context, net.easyconn.carman.ec.R.layout.mirror_home_card_view_port, this);
        }
        this.f55591b = (MirrorHomeViewPager) findViewById(net.easyconn.carman.ec.R.id.view_pager);
        if ((context instanceof Activity) && Config.isSdk()) {
            this.f55591b.setPadding(0, 0, 0, ScreenUtils.dp2px(context, 20));
        }
        this.f55592f0 = (PagerIndicatorView) findViewById(net.easyconn.carman.ec.R.id.indicator_view);
        w();
        y();
        x();
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        H();
    }
}
