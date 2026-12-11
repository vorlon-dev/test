package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pl4 extends mz1 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f13522c = 1;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ql4 f13523d;

    /* JADX INFO: renamed from: e */
    public final Object f13524e;

    public pl4(ql4 ql4Var, Callable callable) {
        this.f13523d = ql4Var;
        callable.getClass();
        this.f13524e = callable;
    }

    @Override // p000.mz1
    /* JADX INFO: renamed from: a */
    public final void mo7598a(Throwable th) {
        int i = this.f13522c;
        ql4 ql4Var = this.f13523d;
        switch (i) {
            case 0:
                ql4Var.m10224m(th);
                break;
            default:
                ql4Var.m10224m(th);
                break;
        }
    }

    @Override // p000.mz1
    /* JADX INFO: renamed from: b */
    public final void mo7599b(Object obj) {
        int i = this.f13522c;
        ql4 ql4Var = this.f13523d;
        switch (i) {
            case 0:
                ql4Var.m10225n((ListenableFuture) obj);
                break;
            default:
                ql4Var.m10223l(obj);
                break;
        }
    }

    @Override // p000.mz1
    /* JADX INFO: renamed from: d */
    public final boolean mo7601d() {
        int i = this.f13522c;
        ql4 ql4Var = this.f13523d;
        switch (i) {
            case 0:
                break;
        }
        return ql4Var.isDone();
    }

    @Override // p000.mz1
    /* JADX INFO: renamed from: e */
    public final Object mo7602e() {
        int i = this.f13522c;
        Object obj = this.f13524e;
        switch (i) {
            case 0:
                InterfaceC2870ue interfaceC2870ue = (InterfaceC2870ue) obj;
                ListenableFuture listenableFutureCall = interfaceC2870ue.call();
                jd1.m6449u(listenableFutureCall, interfaceC2870ue, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s");
                return listenableFutureCall;
            default:
                return ((Callable) obj).call();
        }
    }

    @Override // p000.mz1
    /* JADX INFO: renamed from: f */
    public final String mo7603f() {
        switch (this.f13522c) {
            case 0:
                return ((InterfaceC2870ue) this.f13524e).toString();
            default:
                return ((Callable) this.f13524e).toString();
        }
    }

    public pl4(ql4 ql4Var, InterfaceC2870ue interfaceC2870ue) {
        this.f13523d = ql4Var;
        interfaceC2870ue.getClass();
        this.f13524e = interfaceC2870ue;
    }
}
