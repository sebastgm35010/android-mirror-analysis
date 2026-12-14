package com.huawei.hms.hmsscankit;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.OrientationEventListener;
import android.view.ViewGroup;
import android.view.Window;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.ml.scan.HmsScanBase;
import com.huawei.hms.scankit.R;

/* JADX INFO: loaded from: classes5.dex */
public class ScanKitActivity extends Activity {
    private static final String TAG = "ScanKitActivity";
    private int lastRotation = Integer.MAX_VALUE;
    private OrientationEventListener mOrientationListener;
    private RemoteView remoteView;

    private void startOrientationChangeListener() {
        OrientationEventListener orientationEventListener = new OrientationEventListener(this) { // from class: com.huawei.hms.hmsscankit.ScanKitActivity.2
            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int i7) {
                try {
                    int rotation = ScanKitActivity.this.getWindowManager().getDefaultDisplay().getRotation();
                    if (Math.abs(ScanKitActivity.this.lastRotation - rotation) == 2) {
                        ScanKitActivity.this.recreate();
                        StringBuilder sb = new StringBuilder();
                        sb.append("onOrientationChanged: currentRotation");
                        sb.append(rotation);
                        Log.i(ScanKitActivity.TAG, sb.toString());
                    }
                    ScanKitActivity.this.lastRotation = rotation;
                } catch (RuntimeException unused) {
                    Log.e(ScanKitActivity.TAG, "onOrientationChanged: RuntimeException");
                }
            }
        };
        this.mOrientationListener = orientationEventListener;
        orientationEventListener.enable();
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i7, int i8, Intent intent) {
        super.onActivityResult(i7, i8, intent);
        this.remoteView.onActivityResult(i7, i8, intent);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        int intExtra;
        int i7;
        int i8;
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.scankit_layout);
        int intExtra2 = 0;
        try {
            if (getIntent() != null) {
                intExtra = getIntent().getIntExtra(HmsScanBase.SCAN_FORMAT_FLAG, 0);
                try {
                    intExtra2 = getIntent().getIntExtra(HmsScanBase.SCAN_VIEW_FLAG, 0);
                } catch (NullPointerException unused) {
                    com.huawei.hms.scankit.util.a.c(TAG, "getIntExtra can not get");
                }
                i7 = intExtra2;
                i8 = intExtra;
            } else {
                i8 = 0;
                i7 = 0;
            }
        } catch (NullPointerException unused2) {
            intExtra = 0;
        }
        RemoteView remoteView = new RemoteView((Activity) this, false, i8, (Rect) null, i7);
        this.remoteView = remoteView;
        remoteView.setOnResultCallback(new OnResultCallback() { // from class: com.huawei.hms.hmsscankit.ScanKitActivity.1
            @Override // com.huawei.hms.hmsscankit.OnResultCallback
            public void onResult(HmsScan[] hmsScanArr) {
                HmsScan hmsScan;
                if (hmsScanArr == null || hmsScanArr.length <= 0 || (hmsScan = hmsScanArr[0]) == null || TextUtils.isEmpty(hmsScan.originalValue)) {
                    return;
                }
                Log.i(ScanKitActivity.TAG, "onResult: obtain scanResult");
                Intent intent = new Intent();
                intent.putExtra(ScanUtil.RESULT, hmsScanArr[0]);
                ScanKitActivity.this.setResult(-1, intent);
                ScanKitActivity.this.finish();
            }
        });
        this.remoteView.onCreate(bundle);
        ((ViewGroup) findViewById(R.id.ll_top)).addView(this.remoteView);
        int i9 = Build.VERSION.SDK_INT;
        boolean zIsInMultiWindowMode = isInMultiWindowMode();
        Window window = getWindow();
        if (window != null) {
            window.addFlags(201326592);
            if (zIsInMultiWindowMode) {
                window.clearFlags(134217728);
            }
        }
        if (i9 >= 28) {
            startOrientationChangeListener();
        }
        Log.i(TAG, "ScankitActivity on create");
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.remoteView.onDestroy();
        Log.i(TAG, "ScankitActivity onDestroy");
        OrientationEventListener orientationEventListener = this.mOrientationListener;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.remoteView.onPause();
        Log.i(TAG, "ScankitActivity onPause");
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i7, String[] strArr, int[] iArr) {
        this.remoteView.onRequestPermissionsResult(i7, strArr, iArr, this);
        super.onRequestPermissionsResult(i7, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.remoteView.onResume();
        Log.i(TAG, "ScankitActivity onResume");
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        this.remoteView.onStart();
        Log.i(TAG, "ScankitActivity onStart");
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.remoteView.onStop();
        Log.i(TAG, "ScankitActivity onStop");
    }
}
