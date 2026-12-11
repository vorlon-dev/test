package p000;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xd1 {

    /* JADX INFO: renamed from: a */
    public final String f18910a;

    /* JADX INFO: renamed from: b */
    public final String f18911b;

    public xd1(Context context) {
        String packageName = context.getPackageName();
        lh0.m7225h(packageName);
        this.f18910a = packageName;
        try {
            byte[] bArrM9088p = q65.m9088p(context, packageName);
            if (bArrM9088p != null) {
                this.f18911b = pd6.m8866g(bArrM9088p);
            } else {
                vc4.m10669v("single cert required: ", packageName, "FBA-PackageInfo");
                this.f18911b = null;
            }
        } catch (PackageManager.NameNotFoundException unused) {
            vc4.m10669v("no pkg: ", packageName, "FBA-PackageInfo");
            this.f18911b = null;
        }
    }

    public xd1(String str) {
        this.f18910a = "LibraryVersion";
        this.f18911b = (str == null || str.length() <= 0) ? null : str;
    }
}
