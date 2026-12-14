package com.carbit.carbox.CBCore.e;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.x.iILLL1;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.e.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class IiL implements lLi1LL {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    @NonNull
    public final Context f244O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final List<I1I> f245O8 = new ArrayList();

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    @NonNull
    public final String f246Ooo;

    public IiL(@NonNull Context context, @NonNull String str) {
        this.f244O8oO888 = context;
        this.f246Ooo = str;
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo194O8oO888(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("dir", str);
        bundle.putString("name", str2);
        int i7 = m201O8oO888("options", "createFile", bundle).getInt("code", -1);
        LlLLL.m693O8oO888("ProviderFileManager", "createFile() dir:" + str + ", name:" + str2 + ", code:" + i7);
        if (i7 == 0) {
            this.f245O8.clear();
        }
        return i7 == 0 || i7 == 1;
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    @Nullable
    /* JADX INFO: renamed from: 〇O8 */
    public I1I mo196O8(String str) {
        return m200O8oO888(mo191O8oO888(), (String) null, str);
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    /* JADX INFO: renamed from: 〇Ooo */
    public boolean mo198Ooo(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("name", str);
        int i7 = m201O8oO888("options", "delete", bundle).getInt("code", -1);
        LlLLL.m693O8oO888("ProviderFileManager", "delete() name:" + str + ", code:" + i7);
        if (i7 == 0) {
            this.f245O8.clear();
        }
        return i7 == 0;
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final List<I1I> m202o0o0(String str) {
        ArrayList arrayList = new ArrayList();
        Bundle bundle = new Bundle();
        bundle.putString("name", str);
        Bundle bundleM201O8oO888 = m201O8oO888("options", "listFiles", bundle);
        int i7 = bundleM201O8oO888.getInt("code", -1);
        LlLLL.m693O8oO888("ProviderFileManager", "listFiles() name:" + str + ", code:" + i7);
        if (i7 == 0) {
            try {
                JSONArray jSONArray = new JSONArray(bundleM201O8oO888.getString("files"));
                LlLLL.m697Ooo("ProviderFileManager", "listFiles() " + jSONArray.toString(2));
                for (int i8 = 0; i8 < jSONArray.length(); i8++) {
                    I1I i1iM164O8oO888 = I1I.m164O8oO888(jSONArray.optJSONObject(i8));
                    if (i1iM164O8oO888 != null) {
                        arrayList.add(i1iM164O8oO888);
                    }
                }
            } catch (JSONException e7) {
                e7.printStackTrace();
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Bundle m201O8oO888(String str, String str2, Bundle bundle) {
        return this.f244O8oO888.getContentResolver().call(Uri.parse(String.format("content://%s/carbox/%s/data/app", this.f246Ooo, "_c_A_r_b_o_X")), str, str2, bundle);
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    @Nullable
    /* JADX INFO: renamed from: 〇Ooo */
    public I1I mo197Ooo(String str, String str2) {
        return m200O8oO888(mo191O8oO888(), str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    private I1I m199O8oO888(List<I1I> list, String str) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        for (I1I i1i : list) {
            if (i1i.f233O8oO888.equals(str)) {
                return i1i;
            }
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    private I1I m200O8oO888(List<I1I> list, String str, String str2) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        for (I1I i1i : list) {
            if (str != null && str.length() > 0 && i1i.f235Ooo && i1i.f233O8oO888.equals(str)) {
                return m199O8oO888(i1i.Oo0, str2);
            }
            if (i1i.f233O8oO888.equals(str2)) {
                return i1i;
            }
        }
        return null;
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    @NonNull
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public synchronized List<I1I> mo191O8oO888() {
        if (this.f245O8.size() > 0) {
            return new ArrayList(this.f245O8);
        }
        List<I1I> listM202o0o0 = m202o0o0("/");
        this.f245O8.addAll(listM202o0o0);
        return listM202o0o0;
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo193O8oO888(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("name", str);
        int i7 = m201O8oO888("options", "mkdirs", bundle).getInt("code", -1);
        LlLLL.m693O8oO888("ProviderFileManager", "mkdirs() name:" + str + ", code:" + i7);
        if (i7 == 0) {
            this.f245O8.clear();
        }
        return i7 == 0;
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    @Nullable
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public byte[] mo195O8oO888(I1I i1i) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.f244O8oO888.getContentResolver().openFileDescriptor(i1i.f236o0o0, "rw");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
            byte[] bArrM721Ooo = iILLL1.m721Ooo(fileInputStream);
            fileInputStream.close();
            return bArrM721Ooo;
        } catch (IOException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    @Override // com.carbit.carbox.CBCore.e.lLi1LL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo192O8oO888(I1I i1i, byte[] bArr) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.f244O8oO888.getContentResolver().openFileDescriptor(i1i.f236o0o0, "rw");
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                FileOutputStream fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                fileOutputStream.write(bArr);
                fileOutputStream.flush();
                fileOutputStream.close();
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
    }
}
