package net.easyconn.carman.google.map;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.libraries.navigation.environment.NavApiEnvironmentManager;
import com.google.android.libraries.navigation.environment.ak;
import com.google.android.libraries.navigation.internal.wg.f;
import com.google.android.libraries.navigation.internal.ys.p;
import d3.e;
import f3.b;

/* JADX INFO: loaded from: classes7.dex */
public class GoogleDialogActivity extends AppCompatActivity implements e {
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        b.j().g(this);
        ak orCreate = NavApiEnvironmentManager.getOrCreate(getApplication());
        orCreate.bk().a(p.f40873v);
        f fVar = (f) orCreate.v();
        f.b(fVar.f38655b.a());
        fVar.f38658e.set(true);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        b.j().z(this);
    }
}
