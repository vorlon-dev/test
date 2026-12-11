package p000;

import android.window.BackEvent;

/* JADX INFO: renamed from: rm */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2751rm {
    public static final C2708qm Companion = new C2708qm();

    /* JADX INFO: renamed from: a */
    public final float f14872a;

    /* JADX INFO: renamed from: b */
    public final float f14873b;

    /* JADX INFO: renamed from: c */
    public final float f14874c;

    /* JADX INFO: renamed from: d */
    public final int f14875d;

    public C2751rm(BackEvent backEvent) {
        C2783s9 c2783s9 = C2783s9.f15251a;
        float fM9775d = c2783s9.m9775d(backEvent);
        float fM9776e = c2783s9.m9776e(backEvent);
        float fM9773b = c2783s9.m9773b(backEvent);
        int iM9774c = c2783s9.m9774c(backEvent);
        this.f14872a = fM9775d;
        this.f14873b = fM9776e;
        this.f14874c = fM9773b;
        this.f14875d = iM9774c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackEventCompat{touchX=");
        sb.append(this.f14872a);
        sb.append(", touchY=");
        sb.append(this.f14873b);
        sb.append(", progress=");
        sb.append(this.f14874c);
        sb.append(", swipeEdge=");
        return ba0.m1378q(sb, this.f14875d, '}');
    }
}
