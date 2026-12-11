package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ya4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final Runnable f19557a;

    /* JADX INFO: renamed from: b */
    public boolean f19558b;

    /* JADX INFO: renamed from: c */
    public boolean f19559c;

    public ya4(Runnable runnable) {
        this.f19557a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f19558b) {
            return;
        }
        this.f19559c = true;
        this.f19557a.run();
    }
}
