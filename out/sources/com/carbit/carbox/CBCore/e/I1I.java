package com.carbit.carbox.CBCore.e;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.mapbox.maps.plugin.locationcomponent.ModelSourceWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class I1I {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public String f233O8oO888;
    public List<I1I> Oo0 = new ArrayList();

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public String f234O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public boolean f235Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public Uri f236o0o0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public int f237oO;

    @Nullable
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static I1I m164O8oO888(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        I1I i1i = new I1I();
        i1i.f233O8oO888 = jSONObject.optString("name");
        i1i.f235Ooo = jSONObject.optBoolean("isDirectory");
        i1i.f237oO = jSONObject.optInt("size");
        i1i.f234O8 = jSONObject.optString(FileDownloadModel.PATH);
        i1i.f236o0o0 = Uri.parse(jSONObject.optString(ModelSourceWrapper.URL));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("files");
        if (jSONArrayOptJSONArray != null) {
            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                I1I i1iM164O8oO888 = m164O8oO888(jSONArrayOptJSONArray.optJSONObject(i7));
                if (i1iM164O8oO888 != null) {
                    i1i.Oo0.add(i1iM164O8oO888);
                }
            }
        }
        return i1i;
    }

    @NonNull
    public String toString() {
        try {
            return m165O8oO888().toString(2);
        } catch (JSONException e7) {
            e7.printStackTrace();
            return "";
        }
    }

    @NonNull
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public JSONObject m165O8oO888() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.f233O8oO888);
            jSONObject.put("isDirectory", this.f235Ooo);
            jSONObject.put("size", this.f237oO);
            jSONObject.put(FileDownloadModel.PATH, this.f234O8);
            jSONObject.put(ModelSourceWrapper.URL, this.f236o0o0);
            List<I1I> list = this.Oo0;
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator<I1I> it = this.Oo0.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().m165O8oO888());
                }
                jSONObject.put("files", jSONArray);
            }
        } catch (JSONException e7) {
            e7.printStackTrace();
        }
        return jSONObject;
    }
}
