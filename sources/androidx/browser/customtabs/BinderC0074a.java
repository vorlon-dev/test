package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.List;
import p000.AbstractC2985x2;
import p000.C2872ug;
import p000.dk1;
import p000.ek1;
import p000.ke0;
import p000.oe0;
import p000.pk1;
import p000.r55;
import p000.rk1;
import p000.sk1;
import p000.ue0;
import p000.yk1;
import p000.zk1;

/* JADX INFO: renamed from: androidx.browser.customtabs.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC0074a extends rk1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CustomTabsService f621b;

    public BinderC0074a(CustomTabsService customTabsService) {
        this.f621b = customTabsService;
        attachInterface(this, sk1.f15500i);
    }

    /* JADX INFO: renamed from: b */
    public static PendingIntent m485b(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("android.support.customtabs.extra.SESSION_ID");
        bundle.remove("android.support.customtabs.extra.SESSION_ID");
        return pendingIntent;
    }

    @Override // p000.sk1
    /* JADX INFO: renamed from: F */
    public final boolean mo486F(pk1 pk1Var, IBinder iBinder, Bundle bundle) {
        zk1 zk1Var;
        if (iBinder == null) {
            zk1Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(zk1.f20595j);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof zk1)) {
                yk1 yk1Var = new yk1();
                yk1Var.f19807a = iBinder;
                zk1Var = yk1Var;
            } else {
                zk1Var = (zk1) iInterfaceQueryLocalInterface;
            }
        }
        r55 r55Var = new r55(zk1Var, 12);
        return this.f621b.setEngagementSignalsCallback(new ue0(pk1Var, m485b(bundle)), r55Var, bundle);
    }

    @Override // p000.sk1
    /* JADX INFO: renamed from: H */
    public final boolean mo487H(pk1 pk1Var, Uri uri) {
        return this.f621b.requestPostMessageChannel(new ue0(pk1Var, null), uri, null, new Bundle());
    }

    @Override // p000.sk1
    /* JADX INFO: renamed from: I */
    public final boolean mo488I(pk1 pk1Var, Uri uri, Bundle bundle, List list) {
        return this.f621b.mayLaunchUrl(new ue0(pk1Var, m485b(bundle)), uri, bundle, list);
    }

    @Override // p000.sk1
    /* JADX INFO: renamed from: L */
    public final boolean mo489L(pk1 pk1Var, Bundle bundle) {
        return this.f621b.isEngagementSignalsApiAvailable(new ue0(pk1Var, m485b(bundle)), bundle);
    }

    @Override // p000.sk1
    /* JADX INFO: renamed from: P */
    public final boolean mo490P() {
        return this.f621b.warmup(0L);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m491c(ek1 ek1Var, Bundle bundle) {
        C2872ug c2872ug = new C2872ug(ek1Var, m485b(bundle));
        try {
            oe0 oe0Var = new oe0(this, c2872ug, 1);
            synchronized (this.f621b.mDeathRecipientMap) {
                ((dk1) ek1Var).f3753a.linkToDeath(oe0Var, 0);
                this.f621b.mDeathRecipientMap.put(((dk1) ek1Var).f3753a, oe0Var);
            }
            return this.f621b.registerAuthTabSession(c2872ug);
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // p000.sk1
    /* JADX INFO: renamed from: n */
    public final boolean mo492n(ke0 ke0Var) {
        return m495u(ke0Var, null);
    }

    @Override // p000.sk1
    /* JADX INFO: renamed from: q */
    public final boolean mo493q(pk1 pk1Var, int i, Uri uri, Bundle bundle) {
        return this.f621b.validateRelationship(new ue0(pk1Var, m485b(bundle)), i, uri, bundle);
    }

    @Override // p000.sk1
    /* JADX INFO: renamed from: t */
    public final boolean mo494t(pk1 pk1Var, Bundle bundle) {
        return this.f621b.updateVisuals(new ue0(pk1Var, m485b(bundle)), bundle);
    }

    /* JADX INFO: renamed from: u */
    public final boolean m495u(pk1 pk1Var, PendingIntent pendingIntent) {
        ue0 ue0Var = new ue0(pk1Var, pendingIntent);
        try {
            oe0 oe0Var = new oe0(this, ue0Var, 0);
            synchronized (this.f621b.mDeathRecipientMap) {
                pk1Var.asBinder().linkToDeath(oe0Var, 0);
                this.f621b.mDeathRecipientMap.put(pk1Var.asBinder(), oe0Var);
            }
            return this.f621b.newSession(ue0Var);
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // p000.sk1
    /* JADX INFO: renamed from: w */
    public final boolean mo496w(pk1 pk1Var, Uri uri, Bundle bundle) {
        Uri uri2;
        ue0 ue0Var = new ue0(pk1Var, m485b(bundle));
        if (bundle == null) {
            uri2 = null;
        } else {
            uri2 = Build.VERSION.SDK_INT >= 33 ? (Uri) AbstractC2985x2.m11160g(bundle, "target_origin") : (Uri) bundle.getParcelable("target_origin");
        }
        return this.f621b.requestPostMessageChannel(ue0Var, uri, uri2, bundle);
    }

    @Override // p000.sk1
    /* JADX INFO: renamed from: y */
    public final int mo497y(pk1 pk1Var, String str, Bundle bundle) {
        return this.f621b.postMessage(new ue0(pk1Var, m485b(bundle)), str, bundle);
    }
}
