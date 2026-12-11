package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class cz1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3331a = 1;

    /* JADX INFO: renamed from: b */
    public boolean f3332b;

    /* JADX INFO: renamed from: c */
    public final Object f3333c;

    /* JADX INFO: renamed from: d */
    public final Object f3334d;

    public cz1(i72 i72Var, u62 u62Var) {
        i72Var.getClass();
        u62Var.getClass();
        this.f3333c = i72Var;
        this.f3334d = u62Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f3331a;
        Object obj = this.f3334d;
        Object obj2 = this.f3333c;
        switch (i) {
            case 0:
                ((iz1) obj).f7663t.m11322j((ez1) obj2, this.f3332b);
                break;
            default:
                if (!this.f3332b) {
                    ((i72) obj2).m4832e((u62) obj);
                    this.f3332b = true;
                }
                break;
        }
    }

    public cz1(iz1 iz1Var, ez1 ez1Var, boolean z) {
        this.f3334d = iz1Var;
        this.f3333c = ez1Var;
        this.f3332b = z;
    }
}
