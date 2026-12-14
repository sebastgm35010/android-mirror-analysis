package net.easyconn.carman;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowInsets;
import android.widget.Toast;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.umeng.analytics.pro.bc;
import java.util.Set;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.base.BaseMainActivity;
import net.easyconn.carman.common.receiver.LocaleLanguageChangeReceiver;
import net.easyconn.carman.fragment.PermissionSlideFragment;
import net.easyconn.carman.utils.ChannelAndConfig;
import net.easyconn.carman.utils.ConfigUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.LocationPermissionCallback;
import net.easyconn.carman.utils.LocationPermissionManager;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.utils.TranslucentStatusUtil;

/* JADX INFO: loaded from: classes7.dex */
public class MainActivity extends BaseMainActivity {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final String f53694m0 = "MainActivity";

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static long f53695n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static int f53696o0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private String f53699g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private String f53700h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public String f53701i0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private LocaleLanguageChangeReceiver f53704l0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f53697b = false;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f53698f0 = false;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final PermissionSlideFragment.b f53702j0 = new a();

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final LocaleLanguageChangeReceiver.a f53703k0 = new c();

    class a implements PermissionSlideFragment.b {
        a() {
        }

        @Override // net.easyconn.carman.fragment.PermissionSlideFragment.b
        public void a() {
            MainActivity.this.finish();
        }

        @Override // net.easyconn.carman.fragment.PermissionSlideFragment.b
        public void c() {
            MainActivity.this.C();
        }

        @Override // net.easyconn.carman.fragment.PermissionSlideFragment.b
        public void d() {
            MainActivity.this.finish();
        }
    }

    class b implements LocationPermissionCallback {
        b() {
        }

        @Override // net.easyconn.carman.utils.LocationPermissionCallback
        public void onRequestPermissionResult(boolean z6, boolean z7) {
            L.d(MainActivity.f53694m0, "onRequestPermissionResult() standardOk: " + z6 + ", backgroundOk = " + z7);
            MainActivity.this.f53697b = false;
            MainActivity.this.v();
        }
    }

    class c implements LocaleLanguageChangeReceiver.a {
        c() {
        }

        @Override // net.easyconn.carman.common.receiver.LocaleLanguageChangeReceiver.a
        public void languageChanged() {
            L.d(MainActivity.f53694m0, "languageChanged");
            MainActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ WindowInsets A(View view, WindowInsets windowInsets) {
        int systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
        View viewFindViewById = findViewById(R.id.fl_container);
        viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingRight(), systemWindowInsetBottom);
        return windowInsets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() {
        if (SpUtil.getBoolean(this, "sp_permission_slide_pager", false)) {
            v();
            return;
        }
        BaseFragment baseFragmentX = x();
        if (baseFragmentX instanceof PermissionSlideFragment) {
            ((PermissionSlideFragment) baseFragmentX).O(this.f53702j0);
        } else {
            p(new PermissionSlideFragment(this.f53702j0));
        }
    }

    private void D(Fragment fragment) {
        try {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            int backStackEntryCount = supportFragmentManager.getBackStackEntryCount();
            if (backStackEntryCount != 0) {
                for (int i7 = backStackEntryCount - 1; i7 > 0; i7--) {
                    if (TextUtils.equals(fragment instanceof BaseFragment ? ((BaseFragment) fragment).getSelfTag() : fragment.getClass().getSimpleName(), supportFragmentManager.getBackStackEntryAt(i7).getName())) {
                        return;
                    }
                    supportFragmentManager.popBackStack();
                }
            }
        } catch (Exception e7) {
            L.e(f53694m0, e7);
        }
    }

    private boolean E(Intent intent, boolean z6) {
        Set<String> setKeySet;
        L.d(f53694m0, "processIntent() fromOnCreate: " + z6);
        Bundle extras = intent.getExtras();
        if (extras != null && (setKeySet = extras.keySet()) != null) {
            for (String str : setKeySet) {
                Object obj = extras.get(str);
                L.d(f53694m0, "key: " + str + " value: " + obj);
            }
        }
        this.f53699g0 = intent.getStringExtra(bc.aL);
        String stringExtra = intent.getStringExtra("m");
        this.f53700h0 = stringExtra;
        if (stringExtra != null && stringExtra.length() > 0) {
            ChannelAndConfig.initChannel(this, this.f53700h0);
        }
        if (f53696o0 <= 0) {
            return true;
        }
        finish();
        AccessoryManager.f().g(this, intent, z6);
        return false;
    }

    private void F() {
        if (this.f53704l0 == null) {
            this.f53704l0 = new LocaleLanguageChangeReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
            if (Build.VERSION.SDK_INT >= 26) {
                registerReceiver(this.f53704l0, intentFilter, 2);
            } else {
                registerReceiver(this.f53704l0, intentFilter);
            }
        }
    }

    public static void G(Activity activity) {
        Intent intent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
        intent.setData(Uri.parse("package:" + activity.getPackageName()));
        if (intent.resolveActivity(activity.getPackageManager()) != null) {
            activity.startActivityForResult(intent, 125);
        }
    }

    private void I() {
        LocaleLanguageChangeReceiver localeLanguageChangeReceiver = this.f53704l0;
        if (localeLanguageChangeReceiver != null) {
            unregisterReceiver(localeLanguageChangeReceiver);
            this.f53704l0 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        L.d(f53694m0, "checkRequestIgnoreBatteryPermission() isRequestIgnoreBatteryPermission: " + this.f53698f0);
        if (this.f53698f0) {
            return;
        }
        if (y(this)) {
            z();
        } else {
            this.f53698f0 = true;
            G(this);
        }
    }

    private void w() {
        L.d(f53694m0, "checkRequestPermission() isRequestLocationPermission: " + this.f53697b);
        if (this.f53697b) {
            return;
        }
        LocationPermissionManager locationPermissionManager = LocationPermissionManager.INSTANCE;
        if (locationPermissionManager.hasLocationPermission(this)) {
            v();
        } else {
            this.f53697b = true;
            locationPermissionManager.requestLocationPermissionBySplash(this, new b());
        }
    }

    private BaseFragment x() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        int backStackEntryCount = supportFragmentManager.getBackStackEntryCount();
        if (backStackEntryCount == 0) {
            return null;
        }
        return (BaseFragment) supportFragmentManager.findFragmentByTag(supportFragmentManager.getBackStackEntryAt(backStackEntryCount - 1).getName());
    }

    public static boolean y(Context context) {
        String packageName = context.getPackageName();
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null || powerManager.isIgnoringBatteryOptimizations(packageName)) {
            return true;
        }
        Intent intent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
        intent.setData(Uri.parse("package:" + packageName));
        return intent.resolveActivity(context.getPackageManager()) == null;
    }

    private void z() {
        L.d(f53694m0, "initEnv........");
        H();
    }

    public void C() {
        SpUtil.put(this, "sp_permission_slide_pager", Boolean.TRUE);
        w();
    }

    public void H() {
        f53696o0++;
        f53695n0 = SystemClock.currentThreadTimeMillis();
        Intent intent = new Intent(this, (Class<?>) HomeActivity.class);
        if (!TextUtils.isEmpty(this.f53701i0) && !this.f53701i0.equalsIgnoreCase("0")) {
            intent.putExtra("startMode", this.f53701i0);
        }
        intent.putExtra(TypedValues.TransitionType.S_FROM, this.f53700h0);
        startActivity(intent);
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i7, int i8, Intent intent) {
        super.onActivityResult(i7, i8, intent);
        if (i7 == 125) {
            this.f53698f0 = false;
            if (i8 != -1 && !PermissionCheck.hasIgnoreBatteryOptimization(this)) {
                Toast.makeText(this, net.easyconn.carman.common.R.string.refuse_battery_ignore_warn, 0).show();
            }
            z();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        BaseFragment baseFragmentX = x();
        if (baseFragmentX == null || baseFragmentX.onBackPressed()) {
            return;
        }
        getSupportFragmentManager().popBackStack();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        net.easyconn.carman.common.l.d(this);
        F();
        LocaleLanguageChangeReceiver.b(this.f53703k0);
        ConfigUtils.getInstance().init("_Full", "54e51b834", 559, "net.easyconn.carman.wws", false, true, false, true);
        if (E(getIntent(), true)) {
            if (f53696o0 <= 0) {
                setContentView(R.layout.activity_welcome);
                getWindow().getDecorView().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: net.easyconn.carman.e1
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                        return this.f55192a.A(view, windowInsets);
                    }
                });
                TranslucentStatusUtil.setTransparent(this);
                TranslucentStatusUtil.setTextDark((Context) this, false);
                getWindow().getDecorView().postDelayed(new Runnable() { // from class: net.easyconn.carman.f1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f55231b.B();
                    }
                }, 300L);
                return;
            }
            BaseFragment baseFragmentX = x();
            if (baseFragmentX != null) {
                L.w(f53694m0, "return because has topFragment: " + baseFragmentX);
                return;
            }
            if (this.f53697b) {
                L.w(f53694m0, "return because isRequestLocationPermission true");
            } else if (this.f53698f0) {
                L.w(f53694m0, "return because isRequestIgnoreBatteryPermission true");
            } else {
                finish();
                startActivity(new Intent(getApplicationContext(), (Class<?>) HomeActivity.class));
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        I();
        LocaleLanguageChangeReceiver.c(this.f53703k0);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        E(intent, false);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        SpUtil.put(this, "BUILD_FLAVOR", "_Full");
    }

    @Override // net.easyconn.carman.common.base.BaseMainActivity
    public synchronized void p(Fragment fragment) {
        try {
            if (fragment.isAdded()) {
                D(fragment);
            } else {
                FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                String selfTag = fragment instanceof BaseFragment ? ((BaseFragment) fragment).getSelfTag() : fragment.getClass().getSimpleName();
                fragmentTransactionBeginTransaction.add(R.id.fl_container, fragment, selfTag);
                fragmentTransactionBeginTransaction.addToBackStack(selfTag);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
