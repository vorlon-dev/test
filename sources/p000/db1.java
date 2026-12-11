package p000;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class db1 {

    /* JADX INFO: renamed from: a */
    public final Context f3564a;

    /* JADX INFO: renamed from: b */
    public final Intent f3565b;

    /* JADX INFO: renamed from: c */
    public final boolean f3566c;

    public db1(Context context, Intent intent, boolean z) {
        context.getClass();
        this.f3564a = context;
        this.f3565b = intent;
        this.f3566c = z;
    }

    /* JADX INFO: renamed from: a */
    public final Intent m2955a() {
        Intent intent = this.f3565b;
        if (intent != null) {
            return intent;
        }
        if (this.f3566c) {
            Context context = this.f3564a;
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage != null) {
                launchIntentForPackage.setPackage(null);
                launchIntentForPackage.setFlags(270532608);
                return launchIntentForPackage;
            }
        }
        return null;
    }
}
