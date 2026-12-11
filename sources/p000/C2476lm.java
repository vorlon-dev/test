package p000;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;

/* JADX INFO: renamed from: lm */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2476lm extends t12 {

    /* JADX INFO: renamed from: w */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f10066w = AtomicReferenceFieldUpdater.newUpdater(C2476lm.class, Object.class, "_disposer$volatile");
    private volatile /* synthetic */ Object _disposer$volatile;

    /* JADX INFO: renamed from: e */
    public final C2891uv f10067e;

    /* JADX INFO: renamed from: f */
    public on0 f10068f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ C2569nm f10069v;

    public C2476lm(C2569nm c2569nm, C2891uv c2891uv) {
        this.f10069v = c2569nm;
        this.f10067e = c2891uv;
    }

    @Override // p000.t12
    /* JADX INFO: renamed from: i */
    public final boolean mo3502i() {
        return false;
    }

    @Override // p000.t12
    /* JADX INFO: renamed from: j */
    public final void mo3503j(Throwable th) throws zm0 {
        C2891uv c2891uv = this.f10067e;
        if (th != null) {
            po5 po5VarM10471C = c2891uv.m10471C(new i40(th, false), null);
            if (po5VarM10471C != null) {
                c2891uv.mo3442d(po5VarM10471C);
                C2529mm c2529mm = (C2529mm) f10066w.get(this);
                if (c2529mm != null) {
                    c2529mm.m7532b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C2569nm.f11265b;
        C2569nm c2569nm = this.f10069v;
        if (atomicIntegerFieldUpdater.decrementAndGet(c2569nm) == 0) {
            lk0[] lk0VarArr = c2569nm.f11266a;
            ArrayList arrayList = new ArrayList(lk0VarArr.length);
            for (lk0 lk0Var : lk0VarArr) {
                arrayList.add(lk0Var.getCompleted());
            }
            c2891uv.resumeWith(Result.m12273constructorimpl(arrayList));
        }
    }
}
