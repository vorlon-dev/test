package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: py */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2677py extends t12 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f13752e;

    /* JADX INFO: renamed from: f */
    public final C2891uv f13753f;

    public /* synthetic */ C2677py(C2891uv c2891uv, int i) {
        this.f13752e = i;
        this.f13753f = c2891uv;
    }

    @Override // p000.t12
    /* JADX INFO: renamed from: i */
    public final boolean mo3502i() {
        switch (this.f13752e) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // p000.t12
    /* JADX INFO: renamed from: j */
    public final void mo3503j(Throwable th) {
        int i = this.f13752e;
        C2891uv c2891uv = this.f13753f;
        switch (i) {
            case 0:
                Throwable thMo10239p = c2891uv.mo10239p(m9923h());
                if (c2891uv.m10482v()) {
                    Continuation continuation = c2891uv.f17264d;
                    continuation.getClass();
                    an0 an0Var = (an0) continuation;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = an0.f437w;
                    while (true) {
                        Object obj = atomicReferenceFieldUpdater.get(an0Var);
                        po5 po5Var = oq4.f12852b;
                        if (nz1.m7903b(obj, po5Var)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(an0Var, po5Var, thMo10239p)) {
                                if (atomicReferenceFieldUpdater.get(an0Var) != po5Var) {
                                }
                            }
                            break;
                        } else if (obj instanceof Throwable) {
                            break;
                        } else {
                            while (true) {
                                if (!atomicReferenceFieldUpdater.compareAndSet(an0Var, obj, null)) {
                                    if (atomicReferenceFieldUpdater.get(an0Var) != obj) {
                                    }
                                }
                            }
                        }
                    }
                }
                c2891uv.cancel(thMo10239p);
                if (!c2891uv.m10482v()) {
                    c2891uv.m10475n();
                }
                break;
            default:
                c2891uv.resumeWith(Result.m12273constructorimpl(Unit.INSTANCE));
                break;
        }
    }
}
