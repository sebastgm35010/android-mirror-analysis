package com.google.android.libraries.navigation.internal.sh;

import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothProfile;

/* JADX INFO: loaded from: classes4.dex */
final class af implements BluetoothProfile.ServiceListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ah f35429a;

    public af(ah ahVar) {
        this.f35429a = ahVar;
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceConnected(int i7, BluetoothProfile bluetoothProfile) {
        if (i7 == 2) {
            int i8 = ah.f35431c;
            synchronized (this.f35429a) {
                ah ahVar = this.f35429a;
                ahVar.f35434a = (BluetoothA2dp) bluetoothProfile;
                ahVar.c();
            }
        }
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceDisconnected(int i7) {
        if (i7 == 2) {
            int i8 = ah.f35431c;
            synchronized (this.f35429a) {
                ah ahVar = this.f35429a;
                ahVar.f35434a = null;
                ahVar.f35435b = 0;
            }
        }
    }
}
