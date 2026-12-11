package p000;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class k45 extends u35 {

    /* JADX INFO: renamed from: b */
    public final nc4 f8943b;

    /* JADX INFO: renamed from: c */
    public final TaskCompletionSource f8944c;

    /* JADX INFO: renamed from: d */
    public final jc4 f8945d;

    public k45(int i, nc4 nc4Var, TaskCompletionSource taskCompletionSource, jc4 jc4Var) {
        super(i);
        this.f8944c = taskCompletionSource;
        this.f8943b = nc4Var;
        this.f8945d = jc4Var;
        if (i == 2 && nc4Var.f11098b) {
            C0522cg.m1952l("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // p000.l45
    /* JADX INFO: renamed from: a */
    public final void mo3300a(Status status) {
        this.f8945d.getClass();
        this.f8944c.trySetException(status.f2426c != null ? new to3(status) : new C2865u9(status));
    }

    @Override // p000.l45
    /* JADX INFO: renamed from: b */
    public final void mo3301b(Exception exc) {
        this.f8944c.trySetException(exc);
    }

    @Override // p000.l45
    /* JADX INFO: renamed from: c */
    public final void mo3302c(wx4 wx4Var, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Map map = (Map) wx4Var.f18596c;
        TaskCompletionSource taskCompletionSource = this.f8944c;
        map.put(taskCompletionSource, boolValueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new se3(wx4Var, taskCompletionSource));
    }

    @Override // p000.l45
    /* JADX INFO: renamed from: d */
    public final void mo3303d(l35 l35Var) throws DeadObjectException {
        TaskCompletionSource taskCompletionSource = this.f8944c;
        try {
            nc4 nc4Var = this.f8943b;
            ((gn3) ((nc4) nc4Var.f11100d).f11100d).accept(l35Var.f9651b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            mo3300a(l45.m7089e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override // p000.u35
    /* JADX INFO: renamed from: f */
    public final sw0[] mo4422f(l35 l35Var) {
        return this.f8943b.f11097a;
    }

    @Override // p000.u35
    /* JADX INFO: renamed from: g */
    public final boolean mo4423g(l35 l35Var) {
        return this.f8943b.f11098b;
    }

    @Override // p000.u35
    /* JADX INFO: renamed from: h */
    public final int mo4424h(l35 l35Var) {
        return this.f8943b.f11099c;
    }
}
