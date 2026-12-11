package p000;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import androidx.webkit.ProxyConfig;
import io.flutter.plugin.common.MethodChannel;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kz0 implements fw0, ic5 {

    /* JADX INFO: renamed from: a */
    public final Object f9544a;

    /* JADX INFO: renamed from: b */
    public Object f9545b;

    /* JADX INFO: renamed from: c */
    public final Object f9546c;

    /* JADX INFO: renamed from: d */
    public final Object f9547d;

    /* JADX INFO: renamed from: e */
    public final Object f9548e;

    /* JADX INFO: renamed from: f */
    public final Object f9549f;

    /* JADX INFO: renamed from: v */
    public Object f9550v;

    public kz0(Context context) {
        String string;
        String str = ((C2612ok) dg3.f3671a.m3086c(context)).f11880a;
        this.f9544a = str;
        File filesDir = context.getFilesDir();
        this.f9545b = filesDir;
        if (str.isEmpty()) {
            string = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            sb.append(str.length() > 40 ? u30.m10257P(str) : str.replaceAll("[^a-zA-Z0-9.]", "_"));
            string = sb.toString();
        }
        File file = new File(filesDir, string);
        m7006f(file);
        this.f9546c = file;
        File file2 = new File(file, "open-sessions");
        m7006f(file2);
        this.f9547d = file2;
        File file3 = new File(file, "reports");
        m7006f(file3);
        this.f9548e = file3;
        File file4 = new File(file, "priority-reports");
        m7006f(file4);
        this.f9549f = file4;
        File file5 = new File(file, "native-reports");
        m7006f(file5);
        this.f9550v = file5;
    }

    /* JADX INFO: renamed from: a */
    public static final void m7004a(kz0 kz0Var, Intent intent) {
        MethodChannel.Result result;
        Activity activity = (Activity) kz0Var.f9545b;
        if (activity != null) {
            activity.startActivityForResult(intent, 22643);
            return;
        }
        intent.addFlags(268435456);
        e14 e14Var = (e14) kz0Var.f9546c;
        if (e14Var.f4023b.compareAndSet(false, true) && (result = e14Var.f4022a) != null) {
            result.success("dev.fluttercommunity.plus/share/unavailable");
            e14Var.f4022a = null;
        }
        ((Context) kz0Var.f9544a).startActivity(intent);
    }

    /* JADX INFO: renamed from: c */
    public static String m7005c(String str) {
        return (str == null || !o74.m7975V0(str, "/", false)) ? ProxyConfig.MATCH_ALL_SCHEMES : str.substring(0, o74.m7984e1(str, "/", 0, false, 6));
    }

    /* JADX INFO: renamed from: f */
    public static synchronized void m7006f(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return;
                }
                String str = "Unexpected non-directory file: " + file + "; deleting file and creating new directory.";
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str, null);
                }
                file.delete();
            }
            if (!file.mkdirs()) {
                Log.e("FirebaseCrashlytics", "Could not create Crashlytics-specific directory: " + file, null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m7007g(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                m7007g(file2);
            }
        }
        return file.delete();
    }

    /* JADX INFO: renamed from: h */
    public static List m7008h(Object[] objArr) {
        return objArr == null ? Collections.EMPTY_LIST : Arrays.asList(objArr);
    }

    /* JADX INFO: renamed from: b */
    public void m7009b(String str) {
        File file = new File((File) this.f9545b, str);
        if (file.exists() && m7007g(file)) {
            String str2 = "Deleted previous Crashlytics file system: " + file.getPath();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str2, null);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public File m7010d(String str, String str2) {
        File file = new File((File) this.f9547d, str);
        file.mkdirs();
        return new File(file, str2);
    }

    /* JADX INFO: renamed from: e */
    public File m7011e() {
        Context context = (Activity) this.f9545b;
        if (context == null) {
            context = (Context) this.f9544a;
        }
        return new File(context.getCacheDir(), "share_plus");
    }

    @Override // p000.th3
    public Object get() {
        return new C2527ml((Context) ((th3) this.f9544a).get(), (hl2) ((th3) this.f9545b).get(), (gs3) ((th3) this.f9546c).get(), (lx4) ((lx4) this.f9547d).get(), (Executor) ((th3) this.f9548e).get(), (gs3) ((th3) this.f9549f).get(), new dl4(2), new dl4(1), (gs3) ((th3) this.f9550v).get());
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: m */
    public void mo224m(pb5 pb5Var) {
        String str = (String) this.f9546c;
        String str2 = (String) this.f9544a;
        List list = ((he5) pb5Var).f6579a.f8380a;
        if (list == null || list.isEmpty()) {
            ((ic5) this.f9545b).mo12158zza("No users.");
            return;
        }
        le5 le5Var = (le5) list.get(0);
        je5 je5Var = le5Var.f9857f;
        List list2 = je5Var != null ? je5Var.f8380a : null;
        if (list2 != null && !list2.isEmpty()) {
            if (TextUtils.isEmpty(str2)) {
                ((af5) list2.get(0)).f271e = str;
            } else {
                for (int i = 0; i < list2.size(); i++) {
                    if (((af5) list2.get(i)).f270d.equals(str2)) {
                        ((af5) list2.get(i)).f271e = str;
                        break;
                    }
                }
            }
        }
        le5Var.f9861j = ((Boolean) this.f9547d).booleanValue();
        le5Var.f9862k = (wl5) this.f9548e;
        ((va5) this.f9549f).mo7398f((ue5) this.f9550v, le5Var);
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: zza */
    public void mo12158zza(String str) {
        ((ic5) this.f9545b).mo12158zza(str);
    }

    public kz0(Set set, C1478ge c1478ge, String str, String str2, u24 u24Var) {
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f9545b = setUnmodifiableSet;
        Map map = c1478ge == null ? Collections.EMPTY_MAP : c1478ge;
        this.f9547d = map;
        this.f9544a = str;
        this.f9548e = str2;
        this.f9549f = u24Var == null ? u24.f16683a : u24Var;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        if (!it.hasNext()) {
            this.f9546c = Collections.unmodifiableSet(hashSet);
        } else {
            it.next().getClass();
            xh2.m11303i();
            throw null;
        }
    }

    public kz0(Context context, e14 e14Var) {
        e14Var.getClass();
        this.f9544a = context;
        this.f9545b = null;
        this.f9546c = e14Var;
        w94 w94VarM7221a = lh0.m7221a();
        kj0 kj0Var = in0.f7320a;
        this.f9547d = u30.m10266a(rl5.m9600t(w94VarM7221a, mf2.f10544a.f13406d));
        this.f9548e = cj0.f2297b.mo1983L(1, null);
        this.f9549f = new bb4(new C2465le(this, 25));
        this.f9550v = new bb4(new ep3(11));
    }

    public kz0(th3 th3Var, th3 th3Var2, th3 th3Var3, lx4 lx4Var, th3 th3Var4, th3 th3Var5, th3 th3Var6) {
        this.f9544a = th3Var;
        this.f9545b = th3Var2;
        this.f9546c = th3Var3;
        this.f9547d = lx4Var;
        this.f9548e = th3Var4;
        this.f9549f = th3Var5;
        this.f9550v = th3Var6;
    }

    public kz0(m75 m75Var, ic5 ic5Var, String str, String str2, Boolean bool, wl5 wl5Var, va5 va5Var, ue5 ue5Var) {
        this.f9545b = ic5Var;
        this.f9544a = str;
        this.f9546c = str2;
        this.f9547d = bool;
        this.f9548e = wl5Var;
        this.f9549f = va5Var;
        this.f9550v = ue5Var;
    }
}
