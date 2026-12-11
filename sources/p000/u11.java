package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.firebase.C0618a;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class u11 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16665a;

    /* JADX INFO: renamed from: b */
    public boolean f16666b;

    /* JADX INFO: renamed from: c */
    public final Object f16667c;

    /* JADX INFO: renamed from: d */
    public Object f16668d;

    /* JADX INFO: renamed from: e */
    public Object f16669e;

    public u11(mj4 mj4Var, boolean z) {
        this.f16665a = 2;
        this.f16669e = mj4Var;
        this.f16668d = new AtomicReference(null);
        this.f16666b = z;
        this.f16667c = new AtomicMarkableReference(new f52(z ? 8192 : 1024), false);
    }

    /* JADX INFO: renamed from: a */
    public void m10229a(long j, String str) {
        m10232d(str, String.valueOf(j));
    }

    /* JADX INFO: renamed from: b */
    public void m10230b(Object obj, String str) {
        lx4 lx4Var = new lx4(20);
        ((lx4) this.f16669e).f10257d = lx4Var;
        this.f16669e = lx4Var;
        lx4Var.f10256c = obj;
        lx4Var.f10255b = str;
    }

    /* JADX INFO: renamed from: c */
    public void m10231c(String str, boolean z) {
        m10232d(str, String.valueOf(z));
    }

    /* JADX INFO: renamed from: d */
    public void m10232d(String str, String str2) {
        vm2 vm2Var = new vm2(20);
        ((lx4) this.f16669e).f10257d = vm2Var;
        this.f16669e = vm2Var;
        vm2Var.f10256c = str2;
        vm2Var.f10255b = str;
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m10233e() {
        try {
            if (this.f16666b) {
                return;
            }
            Boolean boolM10235g = m10235g();
            this.f16668d = boolM10235g;
            if (boolM10235g == null) {
                gt0 gt0Var = new gt0() { // from class: t11
                    @Override // p000.gt0
                    /* JADX INFO: renamed from: a */
                    public final void mo1851a(bt0 bt0Var) {
                        u11 u11Var = this.f15791a;
                        if (u11Var.m10234f()) {
                            FirebaseMessaging firebaseMessaging = (FirebaseMessaging) u11Var.f16669e;
                            if (firebaseMessaging.m2570j(firebaseMessaging.m2565e())) {
                                synchronized (firebaseMessaging) {
                                    if (!firebaseMessaging.f2901k) {
                                        firebaseMessaging.m2569i(0L);
                                    }
                                }
                            }
                        }
                    }
                };
                ct0 ct0Var = (ct0) ((i84) this.f16667c);
                ct0Var.m2788b(ct0Var.f3257c, gt0Var);
            }
            this.f16666b = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public synchronized boolean m10234f() {
        Boolean bool;
        try {
            m10233e();
            bool = (Boolean) this.f16668d;
        } catch (Throwable th) {
            throw th;
        }
        return bool != null ? bool.booleanValue() : ((FirebaseMessaging) this.f16669e).f2891a.m2205k();
    }

    /* JADX INFO: renamed from: g */
    public Boolean m10235g() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        C0618a c0618a = ((FirebaseMessaging) this.f16669e).f2891a;
        c0618a.m2200a();
        Context context = c0618a.f2641a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
        if (sharedPreferences.contains("auto_init")) {
            return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public boolean m10236h(String str, String str2) {
        synchronized (this) {
            try {
                if (!((f52) ((AtomicMarkableReference) this.f16667c).getReference()).m3546b(str, str2)) {
                    return false;
                }
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) this.f16667c;
                atomicMarkableReference.set((f52) atomicMarkableReference.getReference(), true);
                vl2 vl2Var = new vl2(this, 19);
                AtomicReference atomicReference = (AtomicReference) this.f16668d;
                while (!atomicReference.compareAndSet(null, vl2Var)) {
                    if (atomicReference.get() != null) {
                        return true;
                    }
                }
                ((gd0) ((mj4) this.f16669e).f10652b).f5783b.m3047d(vl2Var);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public String m10237i() {
        if (!this.f16666b) {
            this.f16666b = true;
            bt5 bt5Var = (bt5) this.f16669e;
            this.f16668d = bt5Var.m1640S().getString((String) this.f16667c, null);
        }
        return (String) this.f16668d;
    }

    /* JADX INFO: renamed from: j */
    public void m10238j(String str) {
        SharedPreferences.Editor editorEdit = ((bt5) this.f16669e).m1640S().edit();
        editorEdit.putString((String) this.f16667c, str);
        editorEdit.apply();
        this.f16668d = str;
    }

    public String toString() {
        switch (this.f16665a) {
            case 1:
                boolean z = this.f16666b;
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.f16667c);
                sb.append('{');
                String str = "";
                for (lx4 lx4Var = (lx4) ((lx4) this.f16668d).f10257d; lx4Var != null; lx4Var = (lx4) lx4Var.f10257d) {
                    Object obj = lx4Var.f10256c;
                    if ((lx4Var instanceof vm2) || obj != null || !z) {
                        sb.append(str);
                        String str2 = (String) lx4Var.f10255b;
                        if (str2 != null) {
                            sb.append(str2);
                            sb.append('=');
                        }
                        if (obj == null || !obj.getClass().isArray()) {
                            sb.append(obj);
                        } else {
                            String strDeepToString = Arrays.deepToString(new Object[]{obj});
                            sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                        }
                        str = ", ";
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public u11(bt5 bt5Var, String str) {
        this.f16665a = 4;
        this.f16669e = bt5Var;
        lh0.m7225h(str);
        this.f16667c = str;
    }

    public u11(String str) {
        this.f16665a = 1;
        lx4 lx4Var = new lx4(20);
        this.f16668d = lx4Var;
        this.f16669e = lx4Var;
        this.f16666b = false;
        this.f16667c = str;
    }

    public u11(C2635p c2635p, x82 x82Var, sw0[] sw0VarArr, boolean z) {
        this.f16665a = 3;
        this.f16669e = c2635p;
        this.f16667c = x82Var;
        this.f16668d = sw0VarArr;
        this.f16666b = z;
    }

    public u11(FirebaseMessaging firebaseMessaging, i84 i84Var) {
        this.f16665a = 0;
        this.f16669e = firebaseMessaging;
        this.f16667c = i84Var;
    }
}
