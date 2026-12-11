package p000;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import com.google.android.gms.internal.measurement.AbstractC0536a;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.AbstractCollection;
import java.util.List;
import java.util.logging.Level;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class j56 {

    /* JADX INFO: renamed from: d */
    public static Boolean f8203d;

    /* JADX INFO: renamed from: a */
    public final ay5 f8204a;

    /* JADX INFO: renamed from: b */
    public final Uri f8205b;

    /* JADX INFO: renamed from: c */
    public final String f8206c;

    public j56(ay5 ay5Var, String str) {
        this.f8204a = ay5Var;
        this.f8206c = str;
        Context context = ay5Var.f1217b;
        Pattern pattern = r66.f14619a;
        C0017ab c0017ab = new C0017ab(context);
        c0017ab.m301q("phenotype");
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 4);
        sb.append("/");
        sb.append(str);
        sb.append(".pb");
        c0017ab.m305u(sb.toString());
        this.f8205b = c0017ab.m306v();
    }

    /* JADX INFO: renamed from: a */
    public final C2635p m6312a() {
        String strSubstring;
        int i;
        r16 r16Var;
        r16 r16Var2;
        String str = this.f8206c;
        ay5 ay5Var = this.f8204a;
        x94 x94Var = ay5Var.f1221f;
        if (!AbstractC0536a.m2050b(ay5Var.f1217b)) {
            return new C2635p(n56.m7657A(), new tj3(3, 17, 3));
        }
        if (f8203d == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                f8203d = Boolean.valueOf(Process.isIsolated());
            } else {
                try {
                    Object objInvoke = Process.class.getMethod("isIsolated", null).invoke(Process.class, null);
                    objInvoke.getClass();
                    f8203d = (Boolean) objInvoke;
                } catch (ReflectiveOperationException unused) {
                    f8203d = Boolean.FALSE;
                }
            }
        }
        if (f8203d.booleanValue()) {
            return new C2635p(n56.m7657A(), new tj3(3, 18, 3));
        }
        h56 h56VarM11491b = ay5Var.f1222g.m11491b();
        v85 v85Var = h56VarM11491b.f6375c;
        k85 k85Var = k85.FILE;
        C1478ge c1478ge = wx5.f18597a;
        int iIndexOf = str.indexOf("#");
        if (iIndexOf >= 0) {
            strSubstring = str.substring(0, iIndexOf);
        } else {
            if (str.contains("@")) {
                C0522cg.m1952l("Invalid package name: ".concat(str));
                return null;
            }
            strSubstring = str;
        }
        if (!h56VarM11491b.f6380h) {
            i = 14;
        } else if (!h56VarM11491b.f6373a || !h56VarM11491b.f6374b.contains(k85Var)) {
            i = 3;
        } else if (v85Var.mo9762b() != 0) {
            List list = h56VarM11491b.f6378f;
            if (list.isEmpty() || list.contains(strSubstring)) {
                i = h56VarM11491b.f6379g.contains(strSubstring) ? 6 : 0;
            } else {
                i = 5;
            }
        } else {
            i = 4;
        }
        if (i != 0) {
            r16Var2 = new r16(null, new tj3(i));
        } else {
            try {
                String str2 = h56VarM11491b.f6377e;
                if (str2.isEmpty()) {
                    t63 t63Var = (t63) ay5Var.f1223h.get();
                    if (t63Var.mo4754b()) {
                        str2 = ((ApplicationInfo) t63Var.mo4753a()).dataDir;
                    } else {
                        g36.m4014E(Level.WARNING, ay5Var.m1297a(), null, "Unable to get GMS application info, using defaults.", new Object[0]);
                        r16Var = new r16(n06.f10917c, new tj3(3, 7, 3));
                        r16Var2 = r16Var;
                    }
                }
                String str3 = File.separator;
                String str4 = h56VarM11491b.f6376d;
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
                sb.append(str2);
                sb.append(str3);
                sb.append(str4);
                String string = sb.toString();
                jf4 jf4Var = new jf4(v85Var, str);
                Uri.Builder builderScheme = new Uri.Builder().scheme(Constants.FILE);
                String string2 = jf4Var.m6486p().toString();
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + string.length() + String.valueOf(str3).length() + string2.length());
                sb2.append(str3);
                sb2.append(string);
                sb2.append(str3);
                sb2.append(string2);
                Uri uriBuild = builderScheme.appendEncodedPath(sb2.toString()).build();
                StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().build());
                try {
                    try {
                        r16 r16Var3 = new r16((n06) ((l66) x94Var.get()).m7105a(uriBuild, new kf0(h56VarM11491b.f6383k.m9018t())), new tj3(5, 2, 3));
                        StrictMode.setThreadPolicy(threadPolicy);
                        r16Var2 = r16Var3;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(threadPolicy);
                        throw th;
                    }
                } catch (FileNotFoundException unused2) {
                    g36.m4014E(Level.INFO, ay5Var.m1297a(), null, "Shared storage file not found for %s", str);
                    r16Var2 = new r16(null, new tj3(8));
                    StrictMode.setThreadPolicy(threadPolicy);
                } catch (pa5 e) {
                    g36.m4014E(Level.SEVERE, ay5Var.m1297a(), e, "Failed to parse snapshot from shared storage for %s", str);
                    r16Var2 = new r16(null, new tj3(9));
                    StrictMode.setThreadPolicy(threadPolicy);
                }
            } catch (Exception e2) {
                g36.m4014E(Level.WARNING, ay5Var.m1297a(), e2, "Failed to read shared file for %s", str);
                r16Var = new r16(n06.f10917c, new tj3(3, 10, 3));
            }
        }
        tj3 tj3Var = r16Var2.f14524b;
        n06 n06Var = r16Var2.f14523a;
        if (n06Var != null) {
            return new C2635p(n06Var, tj3Var);
        }
        int i2 = tj3Var.f16148c;
        try {
            l66 l66Var = (l66) x94Var.get();
            Uri uri = this.f8205b;
            qb5 qb5Var = (qb5) n56.m7657A().mo285s(7);
            o95 o95Var = o95.f11676a;
            int i3 = q85.f13994a;
            o95 o95Var2 = o95.f11677b;
            InputStream inputStreamM11687T = ym4.m11687T(l66Var.m7106b(uri));
            try {
                aa5 aa5VarM11541a = ((y95) qb5Var).m11541a(inputStreamM11687T, o95Var2);
                if (inputStreamM11687T != null) {
                    inputStreamM11687T.close();
                }
                return new C2635p((n56) aa5VarM11541a, new tj3(4, i2, 3));
            } catch (Throwable th2) {
                if (inputStreamM11687T != null) {
                    try {
                        inputStreamM11687T.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (IOException | RuntimeException unused3) {
            g36.m4014E(Level.INFO, ay5Var.m1297a(), null, "Unable to retrieve flag snapshot for %s, using defaults.", str);
            return m6313b() ? new C2635p(n06.f10917c, new tj3(3, 16, 3)) : new C2635p(n56.m7657A(), new tj3(3, 11, 3));
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m6313b() {
        w06 w06VarM11492c = this.f8204a.f1222g.m11492c();
        return w06VarM11492c.m10807v() && ((AbstractCollection) w06VarM11492c.m10798A()).contains(k85.FILE);
    }
}
