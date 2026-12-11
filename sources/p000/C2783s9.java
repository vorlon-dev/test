package p000;

import android.window.BackEvent;

/* JADX INFO: renamed from: s9 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2783s9 {

    /* JADX INFO: renamed from: a */
    public static final C2783s9 f15251a = new C2783s9();

    /* JADX INFO: renamed from: a */
    public final BackEvent m9772a(float f, float f2, float f3, int i) {
        return new BackEvent(f, f2, f3, i);
    }

    /* JADX INFO: renamed from: b */
    public final float m9773b(BackEvent backEvent) {
        backEvent.getClass();
        return backEvent.getProgress();
    }

    /* JADX INFO: renamed from: c */
    public final int m9774c(BackEvent backEvent) {
        backEvent.getClass();
        return backEvent.getSwipeEdge();
    }

    /* JADX INFO: renamed from: d */
    public final float m9775d(BackEvent backEvent) {
        backEvent.getClass();
        return backEvent.getTouchX();
    }

    /* JADX INFO: renamed from: e */
    public final float m9776e(BackEvent backEvent) {
        backEvent.getClass();
        return backEvent.getTouchY();
    }
}
