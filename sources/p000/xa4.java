package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xa4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ya4 f18847a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ uk0 f18848b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f18849c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ dd0 f18850d;

    public xa4(dd0 dd0Var, ya4 ya4Var, uk0 uk0Var, long j) {
        this.f18850d = dd0Var;
        this.f18847a = ya4Var;
        this.f18848b = uk0Var;
        this.f18849c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18850d.execute(this.f18847a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f18848b.toString());
        sb.append("(scheduled in SynchronizationContext with delay of ");
        return n32.m7635k(sb, this.f18849c, ")");
    }
}
