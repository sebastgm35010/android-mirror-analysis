package com.carbit.carboxcore.app;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.IL1Iii;
import com.carbit.carboxcore.R;

/* JADX INFO: loaded from: classes.dex */
public class StubActivity extends AppCompatActivity {
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        LlLLL.m695O8("StubActivity", "FAN:VS:[createVirtualDisplay:onCreate][savedInstanceState=" + bundle + "][000]");
        super.onCreate(bundle);
        setContentView(R.layout.activity_stub);
        IL1Iii.m795OO8().m537();
    }
}
