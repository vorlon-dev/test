package p000;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ob1 implements g64 {

    /* JADX INFO: renamed from: a */
    public final fq4 f11708a;

    /* JADX INFO: renamed from: b */
    public final TaskCompletionSource f11709b;

    public ob1(fq4 fq4Var, TaskCompletionSource taskCompletionSource) {
        this.f11708a = fq4Var;
        this.f11709b = taskCompletionSource;
    }

    @Override // p000.g64
    /* JADX INFO: renamed from: a */
    public final boolean mo4057a(Exception exc) {
        this.f11709b.trySetException(exc);
        return true;
    }

    @Override // p000.g64
    /* JADX INFO: renamed from: b */
    public final boolean mo4058b(C2838tl c2838tl) {
        if (c2838tl.f16242b == 4 && !this.f11708a.m3841a(c2838tl)) {
            String str = c2838tl.f16243c;
            if (str != null) {
                this.f11709b.setResult(new C2419kl(str, c2838tl.f16245e, c2838tl.f16246f));
                return true;
            }
            C0522cg.m1954n("Null token");
        }
        return false;
    }
}
