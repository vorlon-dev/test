package androidx.work;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.coroutines.Continuation;
import p000.C2631ow;
import p000.ExecutorC2514ma;
import p000.b04;
import p000.g36;
import p000.h12;
import p000.in0;
import p000.k61;
import p000.kj0;
import p000.s12;
import p000.s80;
import p000.ta0;
import p000.u30;
import p000.v82;
import p000.ym4;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class CoroutineWorker extends v82 {

    /* JADX INFO: renamed from: e */
    public final h12 f986e;

    /* JADX INFO: renamed from: f */
    public final b04 f987f;

    /* JADX INFO: renamed from: v */
    public final kj0 f988v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.f986e = g36.m4015a();
        b04 b04Var = new b04();
        this.f987f = b04Var;
        b04Var.mo2193a(new k61(this, 17), (ExecutorC2514ma) workerParameters.f995e.f8403b);
        this.f988v = in0.f7320a;
    }

    @Override // p000.v82
    /* JADX INFO: renamed from: a */
    public final ListenableFuture mo1167a() {
        h12 h12VarM4015a = g36.m4015a();
        s80 s80VarM10266a = u30.m10266a(this.f988v.plus(h12VarM4015a));
        s12 s12Var = new s12(h12VarM4015a);
        ym4.m11704s(s80VarM10266a, null, new C2631ow(s12Var, this, (Continuation) null, 2), 3);
        return s12Var;
    }

    @Override // p000.v82
    /* JADX INFO: renamed from: c */
    public final void mo1168c() {
        this.f987f.cancel(false);
    }

    @Override // p000.v82
    /* JADX INFO: renamed from: d */
    public final b04 mo1169d() {
        ym4.m11704s(u30.m10266a(this.f988v.plus(this.f986e)), null, new ta0(this, null, 0), 3);
        return this.f987f;
    }

    /* JADX INFO: renamed from: g */
    public abstract Object mo1170g(z80 z80Var);
}
