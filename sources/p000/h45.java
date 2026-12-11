package p000;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class h45 extends u35 {

    /* JADX INFO: renamed from: b */
    public final TaskCompletionSource f6346b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f6347c;

    /* JADX INFO: renamed from: d */
    public final Object f6348d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h45(w82 w82Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.f6347c = 1;
        this.f6348d = w82Var;
    }

    @Override // p000.l45
    /* JADX INFO: renamed from: a */
    public final void mo3300a(Status status) {
        this.f6346b.trySetException(new C2865u9(status));
    }

    @Override // p000.l45
    /* JADX INFO: renamed from: b */
    public final void mo3301b(Exception exc) {
        this.f6346b.trySetException(exc);
    }

    @Override // p000.l45
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ void mo3302c(wx4 wx4Var, boolean z) {
        int i = this.f6347c;
    }

    @Override // p000.l45
    /* JADX INFO: renamed from: d */
    public final void mo3303d(l35 l35Var) throws DeadObjectException {
        try {
            m4425k(l35Var);
        } catch (DeadObjectException e) {
            mo3300a(l45.m7089e(e));
            throw e;
        } catch (RemoteException e2) {
            mo3300a(l45.m7089e(e2));
        } catch (RuntimeException e3) {
            this.f6346b.trySetException(e3);
        }
    }

    @Override // p000.u35
    /* JADX INFO: renamed from: f */
    public final sw0[] mo4422f(l35 l35Var) {
        int i = this.f6347c;
        Object obj = this.f6348d;
        switch (i) {
            case 0:
                return (sw0[]) ((y35) obj).f19366a.f16668d;
            default:
                y35 y35Var = (y35) l35Var.f9655f.get((w82) obj);
                if (y35Var == null) {
                    return null;
                }
                return (sw0[]) y35Var.f19366a.f16668d;
        }
    }

    @Override // p000.u35
    /* JADX INFO: renamed from: g */
    public final boolean mo4423g(l35 l35Var) {
        int i = this.f6347c;
        Object obj = this.f6348d;
        switch (i) {
            case 0:
                return ((y35) obj).f19366a.f16666b;
            default:
                y35 y35Var = (y35) l35Var.f9655f.get((w82) obj);
                return y35Var != null && y35Var.f19366a.f16666b;
        }
    }

    @Override // p000.u35
    /* JADX INFO: renamed from: h */
    public final int mo4424h(l35 l35Var) {
        switch (this.f6347c) {
            case 0:
                return 0;
            default:
                return ((y35) l35Var.f9655f.get((w82) this.f6348d)) != null ? 0 : -1;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m4425k(l35 l35Var) {
        switch (this.f6347c) {
            case 0:
                y35 y35Var = (y35) this.f6348d;
                u11 u11Var = y35Var.f19366a;
                ((jf4) ((C2635p) u11Var.f16669e).f13039b).accept(l35Var.f9651b, this.f6346b);
                w82 w82Var = ((x82) u11Var.f16667c).f18791b;
                if (w82Var != null) {
                    l35Var.f9655f.put(w82Var, y35Var);
                }
                break;
            default:
                y35 y35Var2 = (y35) l35Var.f9655f.remove((w82) this.f6348d);
                if (y35Var2 == null) {
                    this.f6346b.trySetResult(Boolean.FALSE);
                } else {
                    ((ep5) ((C2635p) y35Var2.f19367b.f14600b).f13040c).accept(l35Var.f9651b, this.f6346b);
                    ((x82) y35Var2.f19366a.f16667c).f18791b = null;
                }
                break;
        }
    }

    public h45(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.f6346b = taskCompletionSource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h45(y35 y35Var, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.f6347c = 0;
        this.f6348d = y35Var;
    }

    /* JADX INFO: renamed from: i */
    private final /* bridge */ /* synthetic */ void m4420i(wx4 wx4Var, boolean z) {
    }

    /* JADX INFO: renamed from: j */
    private final /* bridge */ /* synthetic */ void m4421j(wx4 wx4Var, boolean z) {
    }
}
