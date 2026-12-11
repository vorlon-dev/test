package p000;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class e45 extends l45 {

    /* JADX INFO: renamed from: b */
    public final o55 f4073b;

    public e45(o55 o55Var) {
        super(1);
        this.f4073b = o55Var;
    }

    @Override // p000.l45
    /* JADX INFO: renamed from: a */
    public final void mo3300a(Status status) {
        try {
            this.f4073b.m7963j(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // p000.l45
    /* JADX INFO: renamed from: b */
    public final void mo3301b(Exception exc) {
        String simpleName = exc.getClass().getSimpleName();
        String localizedMessage = exc.getLocalizedMessage();
        try {
            this.f4073b.m7963j(new Status(10, n32.m7636l(new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length()), simpleName, ": ", localizedMessage), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // p000.l45
    /* JADX INFO: renamed from: c */
    public final void mo3302c(wx4 wx4Var, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Map map = (Map) wx4Var.f18595b;
        o55 o55Var = this.f4073b;
        map.put(o55Var, boolValueOf);
        o55Var.m2035a(new u45(wx4Var, o55Var));
    }

    @Override // p000.l45
    /* JADX INFO: renamed from: d */
    public final void mo3303d(l35 l35Var) throws DeadObjectException {
        try {
            o55 o55Var = this.f4073b;
            od1 od1Var = l35Var.f9651b;
            o55Var.getClass();
            try {
                o55Var.m7962i(od1Var);
            } catch (DeadObjectException e) {
                o55Var.m7963j(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                o55Var.m7963j(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            mo3301b(e3);
        }
    }
}
