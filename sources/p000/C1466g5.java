package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.C0618a;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: g5 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1466g5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5611a;

    /* JADX INFO: renamed from: b */
    public boolean f5612b;

    /* JADX INFO: renamed from: c */
    public boolean f5613c;

    /* JADX INFO: renamed from: d */
    public Object f5614d;

    /* JADX INFO: renamed from: e */
    public Object f5615e;

    /* JADX INFO: renamed from: f */
    public Object f5616f;

    /* JADX INFO: renamed from: g */
    public Object f5617g;

    /* JADX INFO: renamed from: h */
    public Object f5618h;

    /* JADX INFO: renamed from: i */
    public Object f5619i;

    public C1466g5(C0618a c0618a) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        this.f5611a = 1;
        Object obj = new Object();
        this.f5616f = obj;
        this.f5617g = new TaskCompletionSource();
        this.f5612b = false;
        this.f5613c = false;
        this.f5619i = new TaskCompletionSource();
        c0618a.m2200a();
        Context context = c0618a.f2641a;
        this.f5615e = c0618a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.crashlytics", 0);
        this.f5614d = sharedPreferences;
        if (sharedPreferences.contains("firebase_crashlytics_collection_enabled")) {
            this.f5613c = false;
            boolValueOf = Boolean.valueOf(sharedPreferences.getBoolean("firebase_crashlytics_collection_enabled", true));
        } else {
            boolValueOf = null;
        }
        if (boolValueOf == null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                boolValueOf2 = (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) ? null : Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("FirebaseCrashlytics", "Could not read data collection permission from manifest", e);
            }
            if (boolValueOf2 == null) {
                this.f5613c = false;
                boolValueOf = null;
            } else {
                this.f5613c = true;
                boolValueOf = Boolean.valueOf(Boolean.TRUE.equals(boolValueOf2));
            }
        }
        this.f5618h = boolValueOf;
        synchronized (obj) {
            try {
                if (m4045a()) {
                    ((TaskCompletionSource) this.f5617g).trySetResult(null);
                    this.f5612b = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m4045a() {
        boolean zM2205k;
        Boolean bool = (Boolean) this.f5618h;
        if (bool != null) {
            zM2205k = bool.booleanValue();
        } else {
            try {
                zM2205k = ((C0618a) this.f5615e).m2205k();
            } catch (IllegalStateException unused) {
                zM2205k = false;
            }
        }
        m4046b(zM2205k);
        return zM2205k;
    }

    /* JADX INFO: renamed from: b */
    public void m4046b(boolean z) {
        String str;
        String str2 = z ? "ENABLED" : "DISABLED";
        if (((Boolean) this.f5618h) == null) {
            str = "global Firebase setting";
        } else {
            str = this.f5613c ? "firebase_crashlytics_collection_enabled manifest flag" : "API";
        }
        String strM10664q = vc4.m10664q("Crashlytics automatic data collection ", str2, " by ", str, ".");
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", strM10664q, null);
        }
    }

    public String toString() {
        switch (this.f5611a) {
            case 2:
                Map map = (Map) this.f5619i;
                Long l = (Long) this.f5618h;
                Long l2 = (Long) this.f5617g;
                Long l3 = (Long) this.f5616f;
                Long l4 = (Long) this.f5615e;
                ArrayList arrayList = new ArrayList();
                if (this.f5612b) {
                    arrayList.add("isRegularFile");
                }
                if (this.f5613c) {
                    arrayList.add("isDirectory");
                }
                if (l4 != null) {
                    arrayList.add("byteCount=" + l4);
                }
                if (l3 != null) {
                    arrayList.add("createdAt=" + l3);
                }
                if (l2 != null) {
                    arrayList.add("lastModifiedAt=" + l2);
                }
                if (l != null) {
                    arrayList.add("lastAccessedAt=" + l);
                }
                if (!map.isEmpty()) {
                    arrayList.add("extras=" + map);
                }
                return h10.m4367I0(arrayList, ", ", "FileMetadata(", ")", null, 56);
            default:
                return super.toString();
        }
    }

    public C1466g5() {
        this.f5611a = 0;
        this.f5613c = false;
    }

    public C1466g5(boolean z, boolean z2, da3 da3Var, Long l, Long l2, Long l3, Long l4, Map map) {
        this.f5611a = 2;
        map.getClass();
        this.f5612b = z;
        this.f5613c = z2;
        this.f5614d = da3Var;
        this.f5615e = l;
        this.f5616f = l2;
        this.f5617g = l3;
        this.f5618h = l4;
        this.f5619i = jh2.m6514T(map);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1466g5(boolean z, boolean z2, da3 da3Var, Long l, Long l2, Long l3, Long l4) {
        this(z, z2, da3Var, l, l2, l3, l4, nr0.f11321a);
        this.f5611a = 2;
    }
}
