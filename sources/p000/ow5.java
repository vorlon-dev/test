package p000;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ow5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f12977a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f12978b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f12979c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f12980d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Bundle f12981e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f12982f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ boolean f12983v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ boolean f12984w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ zx5 f12985x;

    public ow5(zx5 zx5Var, String str, String str2, long j, long j2, Bundle bundle, boolean z, boolean z2, boolean z3) {
        this.f12977a = str;
        this.f12978b = str2;
        this.f12979c = j;
        this.f12980d = j2;
        this.f12981e = bundle;
        this.f12982f = z;
        this.f12983v = z2;
        this.f12984w = z3;
        this.f12985x = zx5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f12985x.m12100X(this.f12977a, this.f12978b, this.f12979c, this.f12980d, this.f12981e, this.f12982f, this.f12983v, this.f12984w);
    }
}
