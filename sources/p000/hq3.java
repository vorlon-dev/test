package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class hq3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6746a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ jq3 f6747b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ wx4 f6748c;

    public /* synthetic */ hq3(wx4 wx4Var, jq3 jq3Var, int i) {
        this.f6746a = i;
        this.f6748c = wx4Var;
        this.f6747b = jq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f6746a;
        wx4 wx4Var = this.f6748c;
        switch (i) {
            case 0:
                ((uf2) wx4Var.f18596c).f16963b.execute(new RunnableC0022af(this, 20));
                break;
            default:
                uf2 uf2Var = (uf2) wx4Var.f18596c;
                al2 al2Var = uf2.f16954E;
                uf2Var.m10386r(this.f6747b);
                break;
        }
    }
}
