package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class yl2 implements fp1 {
    /* JADX INFO: renamed from: a */
    public abstract boolean mo9862a();

    /* JADX INFO: renamed from: b */
    public abstract void mo9863b();

    @Override // p000.fp1
    public final void start() {
        if (mo9862a()) {
            qd2.m9189d("Recovering missing push subscription ID in the config model store.");
            mo9863b();
        }
    }
}
