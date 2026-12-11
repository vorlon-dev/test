package p000;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class va5 implements ta5 {

    /* JADX INFO: renamed from: a */
    public final ta5 f17566a;

    /* JADX INFO: renamed from: b */
    public final zc2 f17567b;

    public va5(ta5 ta5Var, zc2 zc2Var) {
        lh0.m7228k(ta5Var);
        this.f17566a = ta5Var;
        lh0.m7228k(zc2Var);
        this.f17567b = zc2Var;
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: a */
    public void mo7394a(Status status) {
        try {
            this.f17566a.mo7394a(status);
        } catch (RemoteException e) {
            this.f17567b.m11950b(e, "RemoteException when sending failure result.", new Object[0]);
        }
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: c */
    public final void mo7395c(jf4 jf4Var) {
        try {
            this.f17566a.mo7395c(jf4Var);
        } catch (RemoteException e) {
            this.f17567b.m11950b(e, "RemoteException when sending failure result for mfa", new Object[0]);
        }
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: d */
    public final void mo7396d(by3 by3Var) {
        try {
            this.f17566a.mo7396d(by3Var);
        } catch (RemoteException e) {
            this.f17567b.m11950b(e, "RemoteException when sending failure result with credential", new Object[0]);
        }
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: e */
    public final void mo7397e(kf5 kf5Var) {
        try {
            this.f17566a.mo7397e(kf5Var);
        } catch (RemoteException e) {
            this.f17567b.m11950b(e, "RemoteException when sending revoke token response.", new Object[0]);
        }
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: f */
    public final void mo7398f(ue5 ue5Var, le5 le5Var) {
        try {
            this.f17566a.mo7398f(ue5Var, le5Var);
        } catch (RemoteException e) {
            this.f17567b.m11950b(e, "RemoteException when sending get token and account info user response", new Object[0]);
        }
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: g */
    public final void mo7399g(ff5 ff5Var) {
        try {
            this.f17566a.mo7399g(ff5Var);
        } catch (RemoteException e) {
            this.f17567b.m11950b(e, "RemoteException when sending password reset response.", new Object[0]);
        }
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: h */
    public final void mo7400h(Status status, wa3 wa3Var) {
        try {
            this.f17566a.mo7400h(status, wa3Var);
        } catch (RemoteException e) {
            this.f17567b.m11950b(e, "RemoteException when sending failure result.", new Object[0]);
        }
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: i */
    public final void mo7401i(String str) {
        try {
            this.f17566a.mo7401i(str);
        } catch (RemoteException e) {
            this.f17567b.m11950b(e, "RemoteException when sending set account info response.", new Object[0]);
        }
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: j */
    public final void mo7402j(pe5 pe5Var) {
        try {
            this.f17566a.mo7402j(pe5Var);
        } catch (RemoteException e) {
            this.f17567b.m11950b(e, "RemoteException when sending Play Integrity Producer project response.", new Object[0]);
        }
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: k */
    public final void mo7403k(wa3 wa3Var) {
        try {
            this.f17566a.mo7403k(wa3Var);
        } catch (RemoteException e) {
            this.f17567b.m11950b(e, "RemoteException when sending verification completed response.", new Object[0]);
        }
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: l */
    public final void mo7404l(tf5 tf5Var) {
        try {
            this.f17566a.mo7404l(tf5Var);
        } catch (RemoteException e) {
            this.f17567b.m11950b(e, "RemoteException when sending start mfa enrollment response.", new Object[0]);
        }
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: m */
    public final void mo7405m(od5 od5Var) {
        try {
            this.f17566a.mo7405m(od5Var);
        } catch (RemoteException e) {
            this.f17567b.m11950b(e, "RemoteException when sending create auth uri response.", new Object[0]);
        }
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: n */
    public final void mo7406n(we5 we5Var) {
        try {
            this.f17566a.mo7406n(we5Var);
        } catch (RemoteException e) {
            this.f17567b.m11950b(e, "RemoteException when sending get recaptcha config response.", new Object[0]);
        }
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: o */
    public final void mo7407o(ue5 ue5Var) {
        try {
            this.f17566a.mo7407o(ue5Var);
        } catch (RemoteException e) {
            this.f17567b.m11950b(e, "RemoteException when sending token result.", new Object[0]);
        }
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: zza */
    public final void mo12283zza(String str) {
        try {
            this.f17566a.mo12283zza(str);
        } catch (RemoteException e) {
            this.f17567b.m11950b(e, "RemoteException when sending auto retrieval timeout response.", new Object[0]);
        }
    }

    @Override // p000.ta5
    public void zzb(String str) {
        try {
            this.f17566a.zzb(str);
        } catch (RemoteException e) {
            this.f17567b.m11950b(e, "RemoteException when sending send verification code response.", new Object[0]);
        }
    }

    @Override // p000.ta5
    public final void zza() {
        try {
            this.f17566a.zza();
        } catch (RemoteException e) {
            this.f17567b.m11950b(e, "RemoteException when sending delete account response.", new Object[0]);
        }
    }

    @Override // p000.ta5
    public final void zzb() {
        try {
            this.f17566a.zzb();
        } catch (RemoteException e) {
            this.f17567b.m11950b(e, "RemoteException when sending email verification response.", new Object[0]);
        }
    }
}
