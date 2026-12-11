package p000;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l45 {

    /* JADX INFO: renamed from: a */
    public final int f9676a;

    public l45(int i) {
        this.f9676a = i;
    }

    /* JADX INFO: renamed from: e */
    public static Status m7089e(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo3300a(Status status);

    /* JADX INFO: renamed from: b */
    public abstract void mo3301b(Exception exc);

    /* JADX INFO: renamed from: c */
    public abstract void mo3302c(wx4 wx4Var, boolean z);

    /* JADX INFO: renamed from: d */
    public abstract void mo3303d(l35 l35Var);
}
