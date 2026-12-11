package p000;

import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class he0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6545a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Uri f6546b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f6547c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Bundle f6548d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ke0 f6549e;

    public he0(ke0 ke0Var, int i, Uri uri, boolean z, Bundle bundle) {
        this.f6549e = ke0Var;
        this.f6545a = i;
        this.f6546b = uri;
        this.f6547c = z;
        this.f6548d = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6549e.f9135b.onRelationshipValidationResult(this.f6545a, this.f6546b, this.f6547c, this.f6548d);
    }
}
