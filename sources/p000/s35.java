package p000;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class s35 implements OnCompleteListener {

    /* JADX INFO: renamed from: a */
    public final he1 f15167a;

    /* JADX INFO: renamed from: b */
    public final int f15168b;

    /* JADX INFO: renamed from: c */
    public final C2910v9 f15169c;

    /* JADX INFO: renamed from: d */
    public final long f15170d;

    /* JADX INFO: renamed from: e */
    public final long f15171e;

    public s35(he1 he1Var, int i, C2910v9 c2910v9, long j, long j2) {
        this.f15167a = he1Var;
        this.f15168b = i;
        this.f15169c = c2910v9;
        this.f15170d = j;
        this.f15171e = j2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0031 A[RETURN] */
    /* JADX INFO: renamed from: a */
    public static q60 m9733a(l35 l35Var, AbstractC3053yn abstractC3053yn, int i) {
        ev5 ev5Var = abstractC3053yn.f19851B;
        q60 q60Var = ev5Var == null ? null : ev5Var.f4619d;
        if (q60Var != null && q60Var.f13873b) {
            int[] iArr = q60Var.f13875d;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = q60Var.f13877f;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] != i) {
                            i2++;
                        }
                    }
                    if (l35Var.f9661w < q60Var.f13876e) {
                        return q60Var;
                    }
                } else if (l35Var.f9661w < q60Var.f13876e) {
                    return q60Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (l35Var.f9661w < q60Var.f13876e) {
                        return q60Var;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long j;
        long j2;
        he1 he1Var = this.f15167a;
        if (he1Var.m4503f()) {
            hr3 hr3Var = (hr3) gr3.m4280u().f6099b;
            if (hr3Var == null || hr3Var.f6760b) {
                l35 l35Var = (l35) he1Var.f6567y.get(this.f15169c);
                if (l35Var != null) {
                    od1 od1Var = l35Var.f9651b;
                    if (od1Var instanceof AbstractC3053yn) {
                        od1 od1Var2 = od1Var;
                        long j3 = this.f15170d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        int i7 = od1Var2.f19874v;
                        if (hr3Var != null) {
                            z &= hr3Var.f6761c;
                            i = hr3Var.f6762d;
                            i3 = hr3Var.f6763e;
                            i2 = hr3Var.f6759a;
                            if (od1Var2.f19851B != null && !od1Var2.m11719s()) {
                                q60 q60VarM9733a = m9733a(l35Var, od1Var2, this.f15168b);
                                if (q60VarM9733a == null) {
                                    return;
                                }
                                boolean z2 = q60VarM9733a.f13874c && j3 > 0;
                                i3 = q60VarM9733a.f13876e;
                                z = z2;
                            }
                        } else {
                            i = 5000;
                            i2 = 0;
                            i3 = 100;
                        }
                        int i8 = i;
                        int iElapsedRealtime = -1;
                        if (task.isSuccessful()) {
                            i5 = 0;
                        } else if (task.isCanceled()) {
                            i6 = -1;
                            i5 = 100;
                        } else {
                            Exception exception = task.getException();
                            if (exception instanceof C2865u9) {
                                Status status = ((C2865u9) exception).getStatus();
                                i4 = status.f2424a;
                                n60 n60Var = status.f2427d;
                                if (n60Var != null) {
                                    i5 = i4;
                                    i6 = n60Var.f10988b;
                                }
                            } else {
                                i4 = ChromeCustomTabsActivity.NO_HISTORY_CHROME_CUSTOM_TAB_REQUEST_CODE;
                            }
                            i5 = i4;
                            i6 = -1;
                        }
                        if (z) {
                            long j4 = this.f15171e;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j4);
                            j2 = jCurrentTimeMillis;
                            j = j3;
                        } else {
                            j = 0;
                            j2 = 0;
                        }
                        t35 t35Var = new t35(new tl2(this.f15168b, i5, i6, j, j2, null, null, i7, iElapsedRealtime), i2, i8, i3);
                        pm2 pm2Var = he1Var.f6556C;
                        pm2Var.sendMessage(pm2Var.obtainMessage(18, t35Var));
                    }
                }
            }
        }
    }
}
