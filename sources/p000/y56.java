package p000;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import com.google.android.gms.internal.measurement.AbstractC0536a;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class y56 {

    /* JADX INFO: renamed from: j */
    public static final Object f19430j = new Object();

    /* JADX INFO: renamed from: k */
    public static final Object f19431k = new Object();

    /* JADX INFO: renamed from: a */
    public final Context f19432a;

    /* JADX INFO: renamed from: b */
    public final x94 f19433b;

    /* JADX INFO: renamed from: c */
    public final x94 f19434c;

    /* JADX INFO: renamed from: d */
    public final x94 f19435d;

    /* JADX INFO: renamed from: e */
    public final x94 f19436e;

    /* JADX INFO: renamed from: f */
    public final x94 f19437f;

    /* JADX INFO: renamed from: g */
    public final Uri f19438g;

    /* JADX INFO: renamed from: h */
    public volatile w06 f19439h;

    /* JADX INFO: renamed from: i */
    public final Uri f19440i;

    public y56(Context context, x94 x94Var, x94 x94Var2, x94 x94Var3) {
        this.f19432a = context;
        this.f19434c = x94Var;
        this.f19433b = x94Var3;
        this.f19435d = x94Var2;
        Pattern pattern = r66.f14619a;
        C0017ab c0017ab = new C0017ab(context);
        c0017ab.m301q("phenotype_storage_info");
        c0017ab.m305u("storage-info.pb");
        this.f19438g = c0017ab.m306v();
        C0017ab c0017ab2 = new C0017ab(context);
        c0017ab2.m301q("phenotype_storage_info");
        c0017ab2.m305u("device-encrypted-storage-info.pb");
        Set set = r66.f14622d;
        im4.m4974D(set.contains("directboot-files"), "The only supported locations are %s: %s", set, "directboot-files");
        c0017ab2.f180b = "directboot-files";
        this.f19440i = c0017ab2.m306v();
        int i = 1;
        this.f19436e = jd1.m6414T(new fy5(this, i));
        this.f19437f = jd1.m6414T(new ky5(x94Var, i));
    }

    /* JADX INFO: renamed from: a */
    public final void m11490a() {
        if (!AbstractC0536a.m2050b(this.f19432a) || m11492c().m10809x() + 86400000 >= System.currentTimeMillis()) {
            yq1 yq1Var = yq1.f19927b;
            return;
        }
        um2 um2Var = (um2) this.f19434c.get();
        um2Var.getClass();
        ListenableFuture listenableFutureM10627e = va1.m10627e((ListenableFuture) this.f19437f.get());
        int i = w31.f18045w;
        va1.m10629g(listenableFutureM10627e instanceof w31 ? (w31) listenableFutureM10627e : new z51(listenableFutureM10627e), new j36(this, 2), um2Var);
    }

    /* JADX INFO: renamed from: b */
    public final h56 m11491b() {
        w06 w06VarM11492c = m11492c();
        return new h56(w06VarM11492c.m10807v(), ir1.m5735l(w06VarM11492c.m10798A()), w06VarM11492c.m10806u(), w06VarM11492c.m10808w(), (w06VarM11492c.m10799B() && w06VarM11492c.m10800C().m1312u() == ((long) Build.VERSION.SDK_INT)) ? w06VarM11492c.m10800C().m1311t() : "", ir1.m5735l(w06VarM11492c.m10810y()), ir1.m5735l(w06VarM11492c.m10811z()), w06VarM11492c.m10805t(), w06VarM11492c.m10802E(), w06VarM11492c.m10801D(), w06VarM11492c.m10803F());
    }

    /* JADX INFO: renamed from: c */
    public final w06 m11492c() {
        w06 w06VarM10797H;
        w06 w06Var = this.f19439h;
        if (w06Var != null) {
            return w06Var;
        }
        synchronized (f19430j) {
            w06VarM10797H = this.f19439h;
            if (w06VarM10797H == null) {
                w06VarM10797H = w06.m10797H();
                if (AbstractC0536a.m2050b(this.f19432a)) {
                    qb5 qb5Var = (qb5) w06VarM10797H.mo285s(7);
                    o95 o95Var = o95.f11676a;
                    int i = q85.f13994a;
                    o95 o95Var2 = o95.f11677b;
                    StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().build());
                    try {
                        InputStream inputStreamM11687T = ym4.m11687T(((l66) this.f19435d.get()).m7106b(this.f19438g));
                        try {
                            aa5 aa5VarM11541a = ((y95) qb5Var).m11541a(inputStreamM11687T, o95Var2);
                            if (inputStreamM11687T != null) {
                                inputStreamM11687T.close();
                            }
                            w06 w06Var2 = (w06) aa5VarM11541a;
                            StrictMode.setThreadPolicy(threadPolicy);
                            w06VarM10797H = w06Var2;
                        } catch (Throwable th) {
                            if (inputStreamM11687T != null) {
                                try {
                                    inputStreamM11687T.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    } catch (IOException unused) {
                        StrictMode.setThreadPolicy(threadPolicy);
                    } catch (Throwable th3) {
                        StrictMode.setThreadPolicy(threadPolicy);
                        throw th3;
                    }
                    this.f19439h = w06VarM10797H;
                }
            }
        }
        return w06VarM10797H;
    }
}
