package androidx.browser.trusted;

import android.os.Binder;
import p000.rp1;
import p000.sp1;

/* JADX INFO: renamed from: androidx.browser.trusted.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC0075a extends rp1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ TrustedWebActivityService f622a;

    public BinderC0075a(TrustedWebActivityService trustedWebActivityService) {
        this.f622a = trustedWebActivityService;
        attachInterface(this, sp1.f15626o);
    }

    /* JADX INFO: renamed from: b */
    public final void m498b() {
        TrustedWebActivityService trustedWebActivityService = this.f622a;
        int i = trustedWebActivityService.mVerifiedUid;
        if (i != -1) {
            if (i != Binder.getCallingUid()) {
                throw new SecurityException("Caller is not verified as Trusted Web Activity provider.");
            }
        } else {
            trustedWebActivityService.getPackageManager().getPackagesForUid(Binder.getCallingUid());
            trustedWebActivityService.getTokenStore();
            throw null;
        }
    }
}
