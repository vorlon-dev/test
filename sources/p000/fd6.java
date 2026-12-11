package p000;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fd6 extends le4 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f4964b;

    @Override // p000.le4
    /* JADX INFO: renamed from: a */
    public final long mo3601a() {
        switch (this.f4964b) {
            case 0:
                return SystemClock.elapsedRealtimeNanos();
            default:
                return SystemClock.elapsedRealtime() * 1000000;
        }
    }
}
