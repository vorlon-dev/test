package p000;

import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class e54 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ zg0 f4080a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MethodChannel.Result f4081b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ g54 f4082c;

    public e54(g54 g54Var, zg0 zg0Var, MethodChannel.Result result) {
        this.f4082c = g54Var;
        this.f4080a = zg0Var;
        this.f4081b = result;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (g54.f5638f) {
            g54.m4050a(this.f4082c, this.f4080a);
        }
        this.f4081b.success(null);
    }
}
