package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class p33 {

    /* JADX INFO: renamed from: a */
    public static final p33 f13108a = new p33();

    /* JADX INFO: renamed from: p33$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2641a extends qe0 {

        /* JADX INFO: renamed from: a */
        public final String f13109a;

        /* JADX INFO: renamed from: b */
        public final boolean f13110b;

        /* JADX INFO: renamed from: c */
        public final Context f13111c;

        public C2641a(String str, boolean z, Context context) {
            str.getClass();
            context.getClass();
            this.f13109a = str;
            this.f13110b = z;
            this.f13111c = context;
        }

        @Override // p000.qe0
        public final void onCustomTabsServiceConnected(ComponentName componentName, le0 le0Var) {
            te0 te0Var;
            sk1 sk1Var = le0Var.f9845a;
            componentName.getClass();
            try {
                sk1Var.mo490P();
            } catch (RemoteException unused) {
            }
            ke0 ke0Var = new ke0(null);
            try {
                te0Var = !sk1Var.mo492n(ke0Var) ? null : new te0(sk1Var, ke0Var, le0Var.f9846b);
            } catch (RemoteException unused2) {
            }
            if (te0Var == null) {
                return;
            }
            Uri uri = Uri.parse(this.f13109a);
            try {
                te0Var.f16054b.mo488I(te0Var.f16055c, uri, te0Var.m10009a(null), null);
            } catch (RemoteException unused3) {
            }
            if (this.f13110b) {
                ne0 ne0VarM7472a = new me0(te0Var).m7472a();
                Intent intent = ne0VarM7472a.f11114a;
                intent.setData(uri);
                intent.addFlags(268435456);
                this.f13111c.startActivity(intent, ne0VarM7472a.f11115b);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            componentName.getClass();
        }
    }

    private p33() {
    }
}
