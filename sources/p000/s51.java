package p000;

import android.app.Notification;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class s51 {

    /* JADX INFO: renamed from: a */
    public final int f15198a;

    /* JADX INFO: renamed from: b */
    public final int f15199b;

    /* JADX INFO: renamed from: c */
    public final Notification f15200c;

    public s51(int i, int i2, Notification notification) {
        this.f15198a = i;
        this.f15200c = notification;
        this.f15199b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s51.class != obj.getClass()) {
            return false;
        }
        s51 s51Var = (s51) obj;
        if (this.f15198a == s51Var.f15198a && this.f15199b == s51Var.f15199b) {
            return this.f15200c.equals(s51Var.f15200c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f15200c.hashCode() + (((this.f15198a * 31) + this.f15199b) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f15198a + ", mForegroundServiceType=" + this.f15199b + ", mNotification=" + this.f15200c + '}';
    }
}
