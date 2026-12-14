package net.easyconn.carman;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;
import net.easyconn.carman.system.fragment.DebugFragment;

/* JADX INFO: loaded from: classes7.dex */
public class DebugActivity extends AppCompatActivity {
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(net.easyconn.carman.ec.R.layout.activity_debug);
        DebugFragment debugFragment = new DebugFragment();
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(net.easyconn.carman.ec.R.id.vg_container, debugFragment);
        fragmentTransactionBeginTransaction.commit();
    }
}
