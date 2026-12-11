package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class er2 implements InterfaceC2810sv, mt4 {

    /* JADX INFO: renamed from: a */
    public final C2891uv f4539a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ fr2 f4540b;

    public er2(fr2 fr2Var, C2891uv c2891uv) {
        this.f4540b = fr2Var;
        this.f4539a = c2891uv;
    }

    @Override // p000.InterfaceC2810sv
    /* JADX INFO: renamed from: a */
    public final po5 mo3439a(Object obj, da1 da1Var) {
        fr2 fr2Var = this.f4540b;
        C2849tv c2849tv = new C2849tv(fr2Var, this);
        po5 po5VarM10471C = this.f4539a.m10471C((Unit) obj, c2849tv);
        if (po5VarM10471C != null) {
            fr2.f5342g.set(fr2Var, null);
        }
        return po5VarM10471C;
    }

    @Override // p000.mt4
    /* JADX INFO: renamed from: b */
    public final void mo3440b(zv3 zv3Var, int i) {
        this.f4539a.mo3440b(zv3Var, i);
    }

    @Override // p000.InterfaceC2810sv
    /* JADX INFO: renamed from: c */
    public final void mo3441c(Object obj, da1 da1Var) throws zm0 {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = fr2.f5342g;
        fr2 fr2Var = this.f4540b;
        atomicReferenceFieldUpdater.set(fr2Var, null);
        C2771s c2771s = new C2771s(fr2Var, this);
        C2891uv c2891uv = this.f4539a;
        c2891uv.m10484z((Unit) obj, c2891uv.f2360c, new C2849tv(c2771s, 0));
    }

    @Override // p000.InterfaceC2810sv
    public final boolean cancel(Throwable th) {
        return this.f4539a.cancel(th);
    }

    @Override // p000.InterfaceC2810sv
    /* JADX INFO: renamed from: d */
    public final void mo3442d(Object obj) throws zm0 {
        this.f4539a.mo3442d(obj);
    }

    @Override // kotlin.coroutines.Continuation
    public final fa0 getContext() {
        return this.f4539a.f17265e;
    }

    @Override // p000.InterfaceC2810sv
    public final boolean isCancelled() {
        return this.f4539a.isCancelled();
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        this.f4539a.resumeWith(obj);
    }
}
