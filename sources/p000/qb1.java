package p000;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qb1 implements g64 {

    /* JADX INFO: renamed from: a */
    public final TaskCompletionSource f14035a;

    public qb1(TaskCompletionSource taskCompletionSource) {
        this.f14035a = taskCompletionSource;
    }

    @Override // p000.g64
    /* JADX INFO: renamed from: a */
    public final boolean mo4057a(Exception exc) {
        return false;
    }

    @Override // p000.g64
    /* JADX INFO: renamed from: b */
    public final boolean mo4058b(C2838tl c2838tl) {
        int i = c2838tl.f16242b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.f14035a.trySetResult(c2838tl.f16241a);
        return true;
    }
}
