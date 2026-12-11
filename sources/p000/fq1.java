package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fq1 {

    /* JADX INFO: renamed from: g */
    public static final Pattern f5323g = Pattern.compile("[^\\p{Alnum}]");

    /* JADX INFO: renamed from: h */
    public static final String f5324h = Pattern.quote("/");

    /* JADX INFO: renamed from: a */
    public final zm5 f5325a;

    /* JADX INFO: renamed from: b */
    public final Context f5326b;

    /* JADX INFO: renamed from: c */
    public final String f5327c;

    /* JADX INFO: renamed from: d */
    public final m11 f5328d;

    /* JADX INFO: renamed from: e */
    public final C1466g5 f5329e;

    /* JADX INFO: renamed from: f */
    public C1574il f5330f;

    public fq1(Context context, String str, m11 m11Var, C1466g5 c1466g5) {
        if (context == null) {
            C0522cg.m1952l("appContext must not be null");
            throw null;
        }
        if (str == null) {
            C0522cg.m1952l("appIdentifier must not be null");
            throw null;
        }
        this.f5326b = context;
        this.f5327c = str;
        this.f5328d = m11Var;
        this.f5329e = c1466g5;
        this.f5325a = new zm5(4);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized String m3837a(SharedPreferences sharedPreferences, String str) {
        String lowerCase;
        lowerCase = f5323g.matcher(UUID.randomUUID().toString()).replaceAll("").toLowerCase(Locale.US);
        String str2 = "Created new Crashlytics installation ID: " + lowerCase + " for FID: " + str;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str2, null);
        }
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    /* JADX INFO: renamed from: b */
    public final i11 m3838b(boolean z) {
        String str;
        fd0 fd0Var = gd0.Companion;
        fd0Var.getClass();
        String str2 = null;
        if (!((Boolean) new ed0(0, fd0Var, fd0.class, "isNotMainThread", "isNotMainThread()Z", 0, 2).invoke()).booleanValue()) {
            String str3 = "Must not be called on a main thread, was called on " + fd0.m3598a() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str3, null);
            }
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        m11 m11Var = this.f5328d;
        if (z) {
            try {
                str = ((C2419kl) Tasks.await(((l11) m11Var).m7029e(), 10000L, timeUnit)).f9322a;
            } catch (Exception e) {
                Log.w("FirebaseCrashlytics", "Error getting Firebase authentication token.", e);
                str = null;
            }
        } else {
            str = null;
        }
        try {
            str2 = (String) Tasks.await(((l11) m11Var).m7028c(), 10000L, timeUnit);
        } catch (Exception e2) {
            Log.w("FirebaseCrashlytics", "Error getting Firebase installation id.", e2);
        }
        return new i11(str2, str);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized C1574il m3839c() {
        String str;
        C1574il c1574il = this.f5330f;
        if (c1574il != null && (c1574il.f7288b != null || !this.f5329e.m4045a())) {
            return this.f5330f;
        }
        sn5 sn5Var = sn5.f15607d;
        sn5Var.m9890q("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.f5326b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        sn5Var.m9890q("Cached Firebase Installation ID: " + string);
        if (this.f5329e.m4045a()) {
            i11 i11VarM3838b = m3838b(false);
            sn5Var.m9890q("Fetched Firebase Installation ID: " + i11VarM3838b.f6906a);
            if (i11VarM3838b.f6906a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                i11VarM3838b = new i11(str, null);
            }
            if (Objects.equals(i11VarM3838b.f6906a, string)) {
                this.f5330f = new C1574il(sharedPreferences.getString("crashlytics.installation.id", null), i11VarM3838b.f6906a, i11VarM3838b.f6907b);
            } else {
                this.f5330f = new C1574il(m3837a(sharedPreferences, i11VarM3838b.f6906a), i11VarM3838b.f6906a, i11VarM3838b.f6907b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f5330f = new C1574il(m3837a(sharedPreferences, "SYN_" + UUID.randomUUID().toString()), null, null);
        } else {
            this.f5330f = new C1574il(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        sn5Var.m9890q("Install IDs: " + this.f5330f);
        return this.f5330f;
    }

    /* JADX INFO: renamed from: d */
    public final String m3840d() {
        String str;
        zm5 zm5Var = this.f5325a;
        Context context = this.f5326b;
        synchronized (zm5Var) {
            try {
                if (zm5Var.f20644b == null) {
                    String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                    if (installerPackageName == null) {
                        installerPackageName = "";
                    }
                    zm5Var.f20644b = installerPackageName;
                }
                str = "".equals(zm5Var.f20644b) ? null : zm5Var.f20644b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
