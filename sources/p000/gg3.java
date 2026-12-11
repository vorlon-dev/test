package p000;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gg3 implements f72 {
    public static final eg3 Companion = new eg3();

    /* JADX INFO: renamed from: x */
    public static final gg3 f5866x = new gg3();

    /* JADX INFO: renamed from: a */
    public int f5867a;

    /* JADX INFO: renamed from: b */
    public int f5868b;

    /* JADX INFO: renamed from: e */
    public Handler f5871e;

    /* JADX INFO: renamed from: c */
    public boolean f5869c = true;

    /* JADX INFO: renamed from: d */
    public boolean f5870d = true;

    /* JADX INFO: renamed from: f */
    public final i72 f5872f = new i72(this);

    /* JADX INFO: renamed from: v */
    public final vl2 f5873v = new vl2(this, 7);

    /* JADX INFO: renamed from: w */
    public final r55 f5874w = new r55(this, 21);

    /* JADX INFO: renamed from: a */
    public final void m4158a() {
        int i = this.f5868b + 1;
        this.f5868b = i;
        if (i == 1) {
            if (this.f5869c) {
                this.f5872f.m4832e(u62.ON_RESUME);
                this.f5869c = false;
            } else {
                Handler handler = this.f5871e;
                handler.getClass();
                handler.removeCallbacks(this.f5873v);
            }
        }
    }

    @Override // p000.f72
    public final w62 getLifecycle() {
        return this.f5872f;
    }
}
