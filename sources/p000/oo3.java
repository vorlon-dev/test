package p000;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class oo3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12815a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ po3 f12816b;

    public /* synthetic */ oo3(po3 po3Var, int i) {
        this.f12815a = i;
        this.f12816b = po3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f12815a;
        int i2 = 0;
        po3 po3Var = this.f12816b;
        switch (i) {
            case 0:
                if (!po3Var.f13562f) {
                    po3Var.f13563g = null;
                } else {
                    long jM8756a = po3Var.f13561e - po3Var.f13560d.m8756a();
                    if (jM8756a <= 0) {
                        po3Var.f13562f = false;
                        po3Var.f13563g = null;
                        po3Var.f13559c.run();
                    } else {
                        po3Var.f13563g = po3Var.f13557a.schedule(new oo3(po3Var, 1), jM8756a, TimeUnit.NANOSECONDS);
                    }
                }
                break;
            default:
                po3Var.f13558b.execute(new oo3(po3Var, i2));
                break;
        }
    }
}
