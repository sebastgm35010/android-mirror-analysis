package net.easyconn.carman.thirdapp.entity;

import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public class AppListFixEntity implements Comparable<AppListFixEntity> {

    @DrawableRes
    private int drawableRes;
    private int fixPosition;
    private boolean isAdded;
    private String tittle;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.fixPosition == ((AppListFixEntity) obj).fixPosition;
    }

    public int getDrawableRes() {
        return this.drawableRes;
    }

    public int getFixPosition() {
        return this.fixPosition;
    }

    public String getTittle() {
        return this.tittle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.fixPosition));
    }

    public boolean isAdded() {
        return this.isAdded;
    }

    public void setAdded(boolean z6) {
        this.isAdded = z6;
    }

    public void setDrawableRes(int i7) {
        this.drawableRes = i7;
    }

    public void setFixPosition(int i7) {
        this.fixPosition = i7;
    }

    public void setTittle(String str) {
        this.tittle = str;
    }

    @NonNull
    public String toString() {
        return "AppListFixEntity{isAdded=" + this.isAdded + ", tittle='" + this.tittle + "', fixPosition=" + this.fixPosition + '}';
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull AppListFixEntity appListFixEntity) {
        return this.fixPosition - appListFixEntity.fixPosition;
    }
}
