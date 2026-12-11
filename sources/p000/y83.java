package p000;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Binder;
import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class y83 {

    /* JADX INFO: renamed from: a */
    public final Context f19476a;

    public y83(Context context) {
        this.f19476a = context;
    }

    /* JADX INFO: renamed from: a */
    public final ApplicationInfo m11531a(int i, String str) {
        return this.f19476a.getPackageManager().getApplicationInfo(str, i);
    }

    /* JADX INFO: renamed from: b */
    public final PackageInfo m11532b(int i, String str) {
        return this.f19476a.getPackageManager().getPackageInfo(str, i);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m11533c() {
        String nameForUid;
        int callingUid = Binder.getCallingUid();
        int iMyUid = Process.myUid();
        Context context = this.f19476a;
        if (callingUid == iMyUid) {
            return rx1.m9693f(context);
        }
        if (!pd6.m8834A() || (nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid())) == null) {
            return false;
        }
        return context.getPackageManager().isInstantApp(nameForUid);
    }
}
