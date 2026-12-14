package com.carbit.carboxcore.proxy;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.carbit.carbox.CBCore.x.LlLLL;

/* JADX INFO: loaded from: classes.dex */
public class InvalidActivity extends Activity {
    public InvalidActivity() {
        LlLLL.m693O8oO888("InvalidActivity", "InvalidActivity");
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        LlLLL.m693O8oO888("InvalidActivity", "onCreate:");
        super.onCreate(bundle);
        setResult(0);
        finish();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        LlLLL.m693O8oO888("InvalidActivity", "onDestroy:");
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        LlLLL.m693O8oO888("InvalidActivity", "onNewIntent:");
        super.onNewIntent(intent);
    }

    @Override // android.app.Activity
    public void onPause() {
        LlLLL.m693O8oO888("InvalidActivity", "onPause:");
        super.onPause();
    }

    @Override // android.app.Activity
    public void onResume() {
        LlLLL.m693O8oO888("InvalidActivity", "onResume:");
        super.onResume();
    }

    @Override // android.app.Activity
    public void onStart() {
        LlLLL.m693O8oO888("InvalidActivity", "onStart:");
        super.onStart();
    }

    @Override // android.app.Activity
    public void onStop() {
        LlLLL.m693O8oO888("InvalidActivity", "onStop:");
        super.onStop();
    }
}
