package p000;

import android.app.job.JobParameters;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.AssetManager;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.measurement.internal.C0538b;
import com.google.firebase.auth.FirebaseAuth;
import io.flutter.plugins.firebase.auth.AuthStateChannelStreamHandler;
import io.flutter.plugins.firebase.auth.IdTokenChannelStreamHandler;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xx5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19271a;

    /* JADX INFO: renamed from: b */
    public Object f19272b;

    /* JADX INFO: renamed from: c */
    public Object f19273c;

    public xx5(FirebaseAuth firebaseAuth, C2833tg c2833tg) {
        this.f19271a = 8;
        this.f19272b = c2833tg;
        Objects.requireNonNull(firebaseAuth);
        this.f19273c = firebaseAuth;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        switch (this.f19271a) {
            case 0:
                gu5 gu5Var = (gu5) ((zx5) this.f19272b).f19021a;
                jr5 jr5VarM4333r = gu5Var.m4333r();
                String str = (String) this.f19273c;
                String str2 = jr5VarM4333r.f8650G;
                if (str2 != null && !str2.equals(str)) {
                    i = 1;
                }
                jr5VarM4333r.f8650G = str;
                if (i != 0) {
                    gu5Var.m4333r().m6578T();
                    return;
                }
                return;
            case 1:
                a16 a16Var = (a16) this.f19273c;
                zq5 zq5Var = a16Var.f29d;
                gu5 gu5Var2 = (gu5) a16Var.f19021a;
                if (zq5Var == null) {
                    cs5 cs5Var = gu5Var2.f6170f;
                    gu5.m4323m(cs5Var);
                    cs5Var.f3248f.m12035a("Failed to send current screen to service");
                    return;
                }
                try {
                    oy5 oy5Var = (oy5) this.f19272b;
                    if (oy5Var == null) {
                        zq5Var.mo5776r(null, null, 0L, gu5Var2.f6165a.getPackageName());
                    } else {
                        zq5Var.mo5776r(oy5Var.f13026a, oy5Var.f13027b, oy5Var.f13028c, gu5Var2.f6165a.getPackageName());
                    }
                    a16Var.m103b0();
                    return;
                } catch (RemoteException e) {
                    cs5 cs5Var2 = ((gu5) a16Var.f19021a).f6170f;
                    gu5.m4323m(cs5Var2);
                    cs5Var2.f3248f.m12036b(e, "Failed to send current screen to the service");
                    return;
                }
            case 2:
                ((r06) this.f19273c).f14508c.m101Z((ComponentName) this.f19272b);
                return;
            case 3:
                v56 v56Var = (v56) this.f19273c;
                s36 s36Var = (s36) this.f19272b;
                int i2 = v56Var.f17477a;
                synchronized (s36Var) {
                    SparseArray sparseArray = s36Var.f15176e;
                    v56 v56Var2 = (v56) sparseArray.get(i2);
                    if (v56Var2 != null) {
                        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 20);
                        sb.append("Timing out request: ");
                        sb.append(i2);
                        Log.w("MessengerIpcClient", sb.toString());
                        sparseArray.remove(i2);
                        v56Var2.m10586c(new ow3("Timed out waiting for response", (Throwable) null));
                        s36Var.m9737d();
                    }
                    break;
                }
                return;
            case 4:
                a16 a16Var2 = ((r06) this.f19273c).f14508c;
                a16Var2.f29d = null;
                if (((n60) this.f19272b).f10988b != 7777) {
                    a16Var2.m105d0();
                    return;
                }
                if (a16Var2.f32v == null) {
                    a16Var2.f32v = Executors.newScheduledThreadPool(1);
                }
                a16Var2.f32v.schedule(new k35(this, 7), ((Long) tq5.f16387Z.m9898a(null)).longValue(), TimeUnit.MILLISECONDS);
                return;
            case 5:
                C0538b c0538b = (C0538b) this.f19272b;
                c0538b.m2076W();
                Runnable runnable = (Runnable) this.f19273c;
                c0538b.mo2084c().mo1242N();
                if (c0538b.f2462E == null) {
                    c0538b.f2462E = new ArrayList();
                }
                c0538b.f2462E.add(runnable);
                c0538b.m2112q();
                return;
            case 6:
                o16 o16Var = (o16) this.f19272b;
                JobParameters jobParameters = (JobParameters) this.f19273c;
                Log.v("FA", "[sgtm] AppMeasurementJobService processed last Scion upload request.");
                ((h16) o16Var.f11540a).zzb(jobParameters, false);
                return;
            case 7:
                Context context = ((ay5) this.f19272b).f1217b;
                zm3 zm3VarM7545a = po5.f13569D;
                if (zm3VarM7545a == null) {
                    synchronized (po5.f13568C) {
                        zm3VarM7545a = po5.f13569D;
                        if (zm3VarM7545a == null) {
                            mr1 mr1VarM7815a = nr1.m7815a();
                            try {
                                String[] list = context.getAssets().list("phenotype");
                                if (list != null) {
                                    int length = list.length;
                                    while (i < length) {
                                        String str3 = list[i];
                                        if (str3.endsWith("_package_metadata.binarypb")) {
                                            try {
                                                AssetManager assets = context.getAssets();
                                                StringBuilder sb2 = new StringBuilder(str3.length() + 10);
                                                sb2.append("phenotype/");
                                                sb2.append(str3);
                                                InputStream inputStreamOpen = assets.open(sb2.toString());
                                                try {
                                                    o95 o95Var = o95.f11676a;
                                                    int i3 = q85.f13994a;
                                                    po5 po5Var = new po5(context, l46.m7090v(inputStreamOpen, o95.f11677b));
                                                    mr1VarM7815a.m7546b(po5Var.f13580b, po5Var);
                                                    if (inputStreamOpen != null) {
                                                        inputStreamOpen.close();
                                                    }
                                                } catch (Throwable th) {
                                                    if (inputStreamOpen != null) {
                                                        try {
                                                            inputStreamOpen.close();
                                                        } catch (Throwable th2) {
                                                            th.addSuppressed(th2);
                                                        }
                                                        break;
                                                    }
                                                    throw th;
                                                }
                                            } catch (pa5 e2) {
                                                StringBuilder sb3 = new StringBuilder(str3.length() + 45);
                                                sb3.append("Unable to read Phenotype PackageMetadata for ");
                                                sb3.append(str3);
                                                Log.e("PackageInfo", sb3.toString(), e2);
                                            }
                                        }
                                        i++;
                                    }
                                }
                            } catch (IOException e3) {
                                Log.e("PackageInfo", "Unable to read Phenotype PackageMetadata from assets.", e3);
                            }
                            zm3VarM7545a = mr1VarM7815a.m7545a(true);
                            po5.f13569D = zm3VarM7545a;
                        }
                        break;
                    }
                }
                String str4 = (String) this.f19273c;
                if (zm3VarM7545a.containsKey(str4)) {
                    return;
                }
                StringBuilder sb4 = new StringBuilder(str4.length() + 173);
                sb4.append("Config package ");
                sb4.append(str4);
                sb4.append(" cannot use FILE backing without declarative registration. See go/phenotype-android-integration#phenotype for more information. This will lead to stale flags.");
                Log.e("FilePhenotypeFlags", sb4.toString());
                return;
            case 8:
                C2833tg c2833tg = (C2833tg) this.f19272b;
                AuthStateChannelStreamHandler.onListen$lambda$0(c2833tg.f16075a, c2833tg.f16076b, c2833tg.f16077c, (FirebaseAuth) this.f19273c);
                return;
            case 9:
                this.f19272b = null;
                this.f19273c = null;
                return;
            default:
                FirebaseAuth firebaseAuth = (FirebaseAuth) this.f19272b;
                Iterator it = firebaseAuth.f2658d.iterator();
                while (it.hasNext()) {
                    ((l01) ((hq1) it.next())).f9564a.lambda$new$0((jz1) this.f19273c);
                }
                Iterator it2 = firebaseAuth.f2656b.iterator();
                while (it2.hasNext()) {
                    gq1 gq1Var = (gq1) ((h01) it2.next());
                    IdTokenChannelStreamHandler.onListen$lambda$0(gq1Var.f6077a, gq1Var.f6078b, gq1Var.f6079c, firebaseAuth);
                }
                return;
        }
    }

    public /* synthetic */ xx5(int i, Object obj, Object obj2) {
        this.f19271a = i;
        this.f19272b = obj;
        this.f19273c = obj2;
    }

    public /* synthetic */ xx5(r06 r06Var, Parcelable parcelable, int i) {
        this.f19271a = i;
        this.f19272b = parcelable;
        this.f19273c = r06Var;
    }

    public /* synthetic */ xx5() {
        this.f19271a = 9;
    }

    public xx5(a16 a16Var, oy5 oy5Var) {
        this.f19271a = 1;
        this.f19272b = oy5Var;
        Objects.requireNonNull(a16Var);
        this.f19273c = a16Var;
    }

    public xx5(o16 o16Var, C0538b c0538b, Runnable runnable) {
        this.f19271a = 5;
        this.f19272b = c0538b;
        this.f19273c = runnable;
    }
}
