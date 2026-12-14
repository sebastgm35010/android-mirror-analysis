package com.easyconn.epsdk;

/* JADX INFO: loaded from: classes3.dex */
public interface IEPCallBack {
    void onAudioRecordData(byte[] bArr);

    void onBtnCode(EPTypes.EPBtnCode ePBtnCode, EPTypes.EPBtnEventType ePBtnEventType);

    void onEPFTPClientStatus(int i7, EPTypes.EPFTPClientInfo ePFTPClientInfo);

    void onEPFTPDownLoadFileStatus(EPTypes.EPFTPTransportInfo ePFTPTransportInfo);

    void onEPFTPUploadFileStatus(EPTypes.EPFTPTransportInfo ePFTPTransportInfo);

    void onLogPrint(int i7, String str);

    void onPXCConnectStatus(int i7, EPTypes.EPClientInfo ePClientInfo);

    void onRequestPXCPermission(String str);
}
