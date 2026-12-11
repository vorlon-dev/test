package p000;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class nj1 {

    /* JADX INFO: renamed from: a */
    public int f11184a;

    /* JADX INFO: renamed from: b */
    public int f11185b;

    /* JADX INFO: renamed from: c */
    public final Object f11186c;

    public nj1(int i, int i2) {
        this.f11186c = null;
        this.f11184a = i;
        int i3 = i2 & 7;
        this.f11185b = i3 == 0 ? 8 : i3;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050 A[Catch: all -> 0x002e, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x0025, B:14:0x0030, B:16:0x0037, B:18:0x0049, B:26:0x006a, B:21:0x0050, B:23:0x0063, B:29:0x006e, B:33:0x007d), top: B:38:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    /* JADX INFO: renamed from: a */
    public synchronized int m7741a() {
        List<ResolveInfo> listQueryBroadcastReceivers;
        int i = this.f11185b;
        if (i != 0) {
            return i;
        }
        Context context = (Context) this.f11186c;
        PackageManager packageManager = context.getPackageManager();
        if (cy4.m2831a(context).f19476a.getPackageManager().checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("Metadata", "Google Play services missing or without correct permission.");
            return 0;
        }
        int i2 = 1;
        if (pd6.m8834A()) {
            Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
            intent.setPackage("com.google.android.gms");
            listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
            if (listQueryBroadcastReceivers != null) {
            }
            Log.w("Metadata", "Failed to resolve IID implementation package, falling back");
            if (true != pd6.m8834A()) {
                i2 = 2;
            }
            this.f11185b = i2;
            return i2;
        }
        Intent intent2 = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent2, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            Intent intent3 = new Intent("com.google.iid.TOKEN_REQUEST");
            intent3.setPackage("com.google.android.gms");
            listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent3, 0);
            if (listQueryBroadcastReceivers != null || listQueryBroadcastReceivers.isEmpty()) {
                Log.w("Metadata", "Failed to resolve IID implementation package, falling back");
                if (true != pd6.m8834A()) {
                    i2 = 2;
                }
                this.f11185b = i2;
                return i2;
            }
            i2 = 2;
        }
        this.f11185b = i2;
        return i2;
    }

    /* JADX INFO: renamed from: b */
    public synchronized int m7742b() {
        PackageInfo packageInfoM11532b;
        if (this.f11184a == 0) {
            try {
                packageInfoM11532b = cy4.m2831a((Context) this.f11186c).m11532b(0, "com.google.android.gms");
            } catch (PackageManager.NameNotFoundException e) {
                Log.w("Metadata", "Failed to find package ".concat(e.toString()));
                packageInfoM11532b = null;
            }
            if (packageInfoM11532b != null) {
                this.f11184a = packageInfoM11532b.versionCode;
            }
        }
        return this.f11184a;
    }

    public nj1() {
        this.f11186c = new nj1[256];
        this.f11184a = 0;
        this.f11185b = 0;
    }

    public nj1(Context context) {
        this.f11185b = 0;
        this.f11186c = context;
    }
}
