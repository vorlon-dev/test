package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h92 {

    /* JADX INFO: renamed from: a */
    public final a23 f6439a;

    /* JADX INFO: renamed from: b */
    public boolean f6440b;

    /* JADX INFO: renamed from: c */
    public int f6441c = -1;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ i92 f6442d;

    public h92(i92 i92Var, a23 a23Var) {
        this.f6442d = i92Var;
        this.f6439a = a23Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m4447a(boolean z) {
        if (z == this.f6440b) {
            return;
        }
        this.f6440b = z;
        int i = z ? 1 : -1;
        i92 i92Var = this.f6442d;
        int i2 = i92Var.f7062c;
        i92Var.f7062c = i + i2;
        if (!i92Var.f7063d) {
            i92Var.f7063d = true;
            while (true) {
                try {
                    int i3 = i92Var.f7062c;
                    if (i2 == i3) {
                        break;
                    }
                    boolean z2 = i2 == 0 && i3 > 0;
                    boolean z3 = i2 > 0 && i3 == 0;
                    if (z2) {
                        i92Var.mo4865e();
                    } else if (z3) {
                        i92Var.mo4866f();
                    }
                    i2 = i3;
                } catch (Throwable th) {
                    i92Var.f7063d = false;
                    throw th;
                }
            }
            i92Var.f7063d = false;
        }
        if (this.f6440b) {
            i92Var.m4863c(this);
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean mo4079d(f72 f72Var) {
        return false;
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo3577e();

    /* JADX INFO: renamed from: c */
    public void mo4078c() {
    }
}
