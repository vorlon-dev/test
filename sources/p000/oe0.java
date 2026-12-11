package p000;

import android.os.IBinder;
import androidx.browser.customtabs.BinderC0074a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oe0 implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11772a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BinderC0074a f11773b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f11774c;

    public /* synthetic */ oe0(BinderC0074a binderC0074a, Object obj, int i) {
        this.f11772a = i;
        this.f11773b = binderC0074a;
        this.f11774c = obj;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        int i = this.f11772a;
        Object obj = this.f11774c;
        BinderC0074a binderC0074a = this.f11773b;
        switch (i) {
            case 0:
                binderC0074a.f621b.cleanUpSession((ue0) obj);
                break;
            default:
                binderC0074a.f621b.cleanUpSession((C2872ug) obj);
                break;
        }
    }
}
