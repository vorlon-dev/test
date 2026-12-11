package p000;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class je0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8369a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f8370b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f8371c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f8372d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f8373e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Bundle f8374f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ ke0 f8375v;

    public je0(ke0 ke0Var, int i, int i2, int i3, int i4, int i5, Bundle bundle) {
        this.f8375v = ke0Var;
        this.f8369a = i;
        this.f8370b = i2;
        this.f8371c = i3;
        this.f8372d = i4;
        this.f8373e = i5;
        this.f8374f = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8375v.f9135b.onActivityLayout(this.f8369a, this.f8370b, this.f8371c, this.f8372d, this.f8373e, this.f8374f);
    }
}
