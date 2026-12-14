package com.carbit.carbox.CBCore.h;

import android.content.ComponentName;
import android.content.Intent;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.entity.am.RunningTaskInfo;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.h.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class iILLL1 {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int f431O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final String f432O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final int f433Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public Intent f434o0o0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public final List<ILil> f435oO = new LinkedList();

    public iILLL1(int i7, int i8, String str) {
        this.f431O8oO888 = i7;
        this.f433Ooo = i8;
        this.f432O8 = str;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m303O8oO888(ILil iLil) {
        LlLLL.m693O8oO888("TaskRecord", "addTopActivity: id=" + this.f431O8oO888 + ", record=" + iLil);
        this.f435oO.add(iLil);
    }

    public String toString() {
        return "TaskRecord{id=" + this.f431O8oO888 + ", userId=" + this.f433Ooo + ", taskAffinity='" + this.f432O8 + "', rootIntent=" + this.f434o0o0 + ", activities.size=" + this.f435oO.size() + '}';
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public boolean m304O8() {
        Iterator<ILil> it = this.f435oO.iterator();
        while (it.hasNext()) {
            if (!it.next().f419o0O0O) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public ILil m305Ooo() {
        for (int size = this.f435oO.size() - 1; size >= 0; size--) {
            ILil iLil = this.f435oO.get(size);
            if (!iLil.f419o0O0O) {
                return iLil;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public RunningTaskInfo m302O8oO888() {
        int size = this.f435oO.size();
        if (size <= 0) {
            return null;
        }
        for (int i7 = size - 1; i7 >= 0; i7--) {
            ILil iLil = this.f435oO.get(i7);
            if (!iLil.f419o0O0O) {
                ComponentName componentName = iLil.f418oO;
                int i8 = this.f431O8oO888;
                Intent intent = this.f434o0o0;
                return new RunningTaskInfo(i8, intent, intent.getComponent(), componentName);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m306Ooo(ILil iLil) {
        LlLLL.m693O8oO888("TaskRecord", "removeActivity: id=" + this.f431O8oO888 + ", record=" + iLil);
        this.f435oO.remove(iLil);
    }
}
