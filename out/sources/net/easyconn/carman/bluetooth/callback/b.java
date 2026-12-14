package net.easyconn.carman.bluetooth.callback;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.os.RemoteException;
import net.easyconn.carman.bluetooth.bean.IDevice;
import net.easyconn.carman.bluetooth.bean.IDmaDevice;
import net.easyconn.carman.bluetooth.bean.IErrorEvent;
import net.easyconn.carman.bluetooth.bean.ITPMSDevice;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IWrcCallback f53995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IHudCallback f53996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ITPMSCallback f53997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private IDmaCallback f53998e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f53994a = b.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f53999f = new d();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f54000g = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f54001h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private BinderC0277b f54002i = new BinderC0277b();

    public class a extends IDmaCallback.Stub {
        public a() {
        }

        @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback.Stub, net.easyconn.carman.bluetooth.callback.IDmaCallback
        public void onDeviceConnected(IDevice iDevice) {
        }

        @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback.Stub, net.easyconn.carman.bluetooth.callback.IDmaCallback
        public void onDeviceDisconnected(IDevice iDevice, int i7) {
        }

        @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback.Stub, net.easyconn.carman.bluetooth.callback.IDmaCallback
        public void onError(IErrorEvent iErrorEvent) {
        }

        @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback.Stub, net.easyconn.carman.bluetooth.callback.IDmaCallback
        public void onRecordAudio(byte[] bArr) {
        }

        @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback.Stub, net.easyconn.carman.bluetooth.callback.IDmaCallback
        public void onScanDevice(IDevice iDevice, boolean z6) {
        }

        @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback.Stub, net.easyconn.carman.bluetooth.callback.IDmaCallback
        public void onScanError(String str) {
        }

        @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback.Stub, net.easyconn.carman.bluetooth.callback.IDmaCallback
        public void onStartRecord() {
        }

        @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback.Stub, net.easyconn.carman.bluetooth.callback.IDmaCallback
        public void onStartScan() {
        }

        @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback.Stub, net.easyconn.carman.bluetooth.callback.IDmaCallback
        public void onStopRecord() {
        }

        @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback.Stub, net.easyconn.carman.bluetooth.callback.IDmaCallback
        public void onStopScan() {
        }

        @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback.Stub, net.easyconn.carman.bluetooth.callback.IDmaCallback
        public void onVerifySuccess(IDmaDevice iDmaDevice) {
        }
    }

    /* JADX INFO: renamed from: net.easyconn.carman.bluetooth.callback.b$b, reason: collision with other inner class name */
    public class BinderC0277b extends IHudCallback.Stub {
        public BinderC0277b() {
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onBonded(BluetoothDevice bluetoothDevice, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
            try {
                if (b.this.f53996c != null) {
                    b.this.f53996c.onBonded(bluetoothDevice, bluetoothGattCharacteristic, z6);
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onBondingFailed(BluetoothDevice bluetoothDevice, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            try {
                if (b.this.f53996c != null) {
                    b.this.f53996c.onBondingFailed(bluetoothDevice, bluetoothGattCharacteristic);
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onBondingRequired(BluetoothDevice bluetoothDevice, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            try {
                if (b.this.f53996c != null) {
                    b.this.f53996c.onBondingRequired(bluetoothDevice, bluetoothGattCharacteristic);
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onCharacteristicChanged(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i7, boolean z6) {
            try {
                if (b.this.f53996c != null) {
                    b.this.f53996c.onCharacteristicChanged(bluetoothGattCharacteristic, bArr, i7, z6);
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onCharacteristicRead(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            try {
                if (b.this.f53996c != null) {
                    b.this.f53996c.onCharacteristicRead(bluetoothGattCharacteristic);
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onCharacteristicWrite(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            try {
                if (b.this.f53996c != null) {
                    b.this.f53996c.onCharacteristicWrite(bluetoothGattCharacteristic);
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onDeviceConnected(IDevice iDevice, BluetoothDevice bluetoothDevice) {
            try {
                if (b.this.f53996c != null) {
                    b.this.f53996c.onDeviceConnected(iDevice, bluetoothDevice);
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onDeviceDisconnected(IDevice iDevice, int i7) {
            try {
                if (b.this.f53996c != null) {
                    b.this.f53996c.onDeviceDisconnected(iDevice, i7);
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onError(IErrorEvent iErrorEvent) {
            try {
                if (b.this.f53996c != null) {
                    b.this.f53996c.onError(iErrorEvent);
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onReadDeviceInfo(IDevice iDevice) {
            try {
                if (b.this.f53996c != null) {
                    b.this.f53996c.onReadDeviceInfo(iDevice);
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onScanDevice(IDevice iDevice, boolean z6) {
            try {
                if (b.this.f53996c != null) {
                    b.this.f53996c.onScanDevice(iDevice, z6);
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onScanError(String str) {
            try {
                if (b.this.f53996c != null) {
                    b.this.f53996c.onScanError(str);
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onServicesDiscovered(IDevice iDevice, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
            try {
                if (b.this.f53996c != null) {
                    b.this.f53996c.onServicesDiscovered(iDevice, bluetoothGattCharacteristic, z6);
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onStartScan() {
            try {
                if (b.this.f53996c != null) {
                    b.this.f53996c.onStartScan();
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IHudCallback.Stub, net.easyconn.carman.bluetooth.callback.IHudCallback
        public void onStopScan() {
            try {
                if (b.this.f53996c != null) {
                    b.this.f53996c.onStopScan();
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }
    }

    public class c extends ITPMSCallback.Stub {
        public c() {
        }

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback.Stub, net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public void onDeviceActionError(int i7) {
        }

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback.Stub, net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public void onDeviceConnected(IDevice iDevice) {
        }

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback.Stub, net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public void onDeviceDisconnected(IDevice iDevice, int i7) {
        }

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback.Stub, net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public void onDeviceNoConnected() {
        }

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback.Stub, net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public void onError(IErrorEvent iErrorEvent) {
        }

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback.Stub, net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public void onReadDeviceInfo(ITPMSDevice iTPMSDevice) {
        }

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback.Stub, net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public void onScanDevice(IDevice iDevice, boolean z6) {
        }

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback.Stub, net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public void onScanError(String str) {
        }

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback.Stub, net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public void onStartScan() {
        }

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback.Stub, net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public void onStopScan() {
        }

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback.Stub, net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public void onTyreChange(boolean z6) {
        }

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback.Stub, net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public void onTyreDataChanged(ITPMSDevice iTPMSDevice) {
        }

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback.Stub, net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public void onTyreStudySuccess(ITPMSDevice iTPMSDevice) {
        }
    }

    public class d extends IWrcCallback.Stub {
        public d() {
        }

        public IWrcCallback n() {
            return b.this.f53995b;
        }

        @Override // net.easyconn.carman.bluetooth.callback.IWrcCallback.Stub, net.easyconn.carman.bluetooth.callback.IWrcCallback
        public void onDeviceConnected(IDevice iDevice) {
            try {
                if (b.this.f53995b != null) {
                    b.this.f53995b.onDeviceConnected(iDevice);
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IWrcCallback.Stub, net.easyconn.carman.bluetooth.callback.IWrcCallback
        public void onDeviceDisconnected(IDevice iDevice, int i7) {
            try {
                if (b.this.f53995b != null) {
                    b.this.f53995b.onDeviceDisconnected(iDevice, i7);
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IWrcCallback.Stub, net.easyconn.carman.bluetooth.callback.IWrcCallback
        public void onError(IErrorEvent iErrorEvent) {
            try {
                if (b.this.f53995b != null) {
                    b.this.f53995b.onError(iErrorEvent);
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IWrcCallback.Stub, net.easyconn.carman.bluetooth.callback.IWrcCallback
        public void onReadDeviceInfo(IDevice iDevice) {
            try {
                if (b.this.f53995b != null) {
                    b.this.f53995b.onReadDeviceInfo(iDevice);
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IWrcCallback.Stub, net.easyconn.carman.bluetooth.callback.IWrcCallback
        public void onRegisterNotification(IDevice iDevice) {
            try {
                if (b.this.f53995b != null) {
                    b.this.f53995b.onRegisterNotification(iDevice);
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IWrcCallback.Stub, net.easyconn.carman.bluetooth.callback.IWrcCallback
        public void onScanDevice(IDevice iDevice, boolean z6) {
            try {
                if (b.this.f53995b != null) {
                    b.this.f53995b.onScanDevice(iDevice, z6);
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IWrcCallback.Stub, net.easyconn.carman.bluetooth.callback.IWrcCallback
        public void onScanError(String str) {
            try {
                if (b.this.f53995b != null) {
                    b.this.f53995b.onScanError(str);
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IWrcCallback.Stub, net.easyconn.carman.bluetooth.callback.IWrcCallback
        public void onStartScan() {
            try {
                if (b.this.f53995b != null) {
                    b.this.f53995b.onStartScan();
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IWrcCallback.Stub, net.easyconn.carman.bluetooth.callback.IWrcCallback
        public void onStopScan() {
            try {
                if (b.this.f53995b != null) {
                    b.this.f53995b.onStopScan();
                }
            } catch (RemoteException e7) {
                w1.b.c(b.this.f53994a, e7);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IWrcCallback.Stub, net.easyconn.carman.bluetooth.callback.IWrcCallback
        public boolean onWrcKeyEvent(int i7, int i8) {
            if (b.this.f53995b != null) {
                return b.this.f53995b.onWrcKeyEvent(i7, i8);
            }
            w1.b.h(b.this.f53994a, "mWrcCallback is null!");
            return false;
        }
    }

    public BinderC0277b d() {
        return this.f54002i;
    }

    public void e(IDmaCallback iDmaCallback) {
        this.f53998e = iDmaCallback;
    }

    public void f(IHudCallback iHudCallback) {
        this.f53996c = iHudCallback;
    }

    public void g(ITPMSCallback iTPMSCallback) {
        this.f53997d = iTPMSCallback;
    }

    public void h(IWrcCallback iWrcCallback) {
        this.f53995b = iWrcCallback;
    }

    public d i() {
        return this.f53999f;
    }
}
