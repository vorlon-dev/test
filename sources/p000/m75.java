package p000;

import android.net.Uri;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaTasksClient;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.internal.C0619a;
import io.ktor.http.auth.AuthScheme;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class m75 implements ta5, Continuation, OnFailureListener, OnSuccessListener, ey5, gn3, e56, InterfaceC2870ue, zg6 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10400a;

    /* JADX INFO: renamed from: b */
    public final Object f10401b;

    public m75(xj0 xj0Var) {
        this.f10400a = 3;
        byte[] bArr = oh5.f11836a;
        if (xj0Var == null) {
            C0522cg.m1954n("output");
            throw null;
        }
        this.f10401b = xj0Var;
        xj0Var.f19021a = this;
    }

    /* JADX INFO: renamed from: p */
    public static void m7391p(C2527ml c2527ml, m75 m75Var, va5 va5Var, ic5 ic5Var, le5 le5Var, ue5 ue5Var) {
        lh0.m7228k(ue5Var);
        lh0.m7228k(le5Var);
        sb5 sb5Var = (sb5) m75Var.f10401b;
        w92 w92Var = new w92(c2527ml, m75Var, va5Var, ic5Var, le5Var, ue5Var);
        jb5 jb5Var = sb5Var.f15332a;
        AbstractC3062yw.m11769E(jb5Var.m1192e("/setAccountInfo", sb5Var.f15337f), c2527ml, w92Var, new pf5(), (w92) jb5Var.f1023b);
    }

    /* JADX INFO: renamed from: q */
    public static void m7392q(C2527ml c2527ml, m75 m75Var, va5 va5Var, ic5 ic5Var, ue5 ue5Var) {
        lh0.m7228k(ue5Var);
        ((sb5) m75Var.f10401b).m9807c(new qo5(ue5Var.f16940b, 8), new w92(c2527ml, m75Var, va5Var, ic5Var, ue5Var));
    }

    /* JADX INFO: renamed from: s */
    public static void m7393s(m75 m75Var, mg5 mg5Var, va5 va5Var, ic5 ic5Var) {
        if (!mg5Var.f10580a && TextUtils.isEmpty(mg5Var.f10575A)) {
            m75Var.m7412w(new ue5(mg5Var.f10582c, mg5Var.f10581b, Long.valueOf(mg5Var.f10583d), AuthScheme.Bearer), mg5Var.f10586v, mg5Var.f10585f, Boolean.valueOf(mg5Var.f10587w), mg5Var.m7476a(), va5Var, ic5Var);
            return;
        }
        wl5 wl5VarM7476a = mg5Var.m7476a();
        String str = mg5Var.f10584e;
        String str2 = mg5Var.f10577C;
        Status status = mg5Var.f10580a ? new Status(17012, null, null, null) : g36.m4036w(mg5Var.f10575A);
        by3 by3Var = new by3();
        by3Var.f1864b = status;
        by3Var.f1865c = wl5VarM7476a;
        by3Var.f1863a = str;
        by3Var.f1866d = str2;
        va5Var.mo7396d(by3Var);
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: a */
    public void mo7394a(Status status) {
        xb5 xb5Var = (xb5) this.f10401b;
        String str = status.f2425b;
        if (str != null) {
            if (str.contains("MISSING_MFA_PENDING_CREDENTIAL")) {
                status = new Status(17081, null, null, null);
            } else if (str.contains("MISSING_MFA_ENROLLMENT_ID")) {
                status = new Status(17082, null, null, null);
            } else if (str.contains("INVALID_MFA_PENDING_CREDENTIAL")) {
                status = new Status(17083, null, null, null);
            } else if (str.contains("MFA_ENROLLMENT_NOT_FOUND")) {
                status = new Status(17084, null, null, null);
            } else if (str.contains("ADMIN_ONLY_OPERATION")) {
                status = new Status(17085, null, null, null);
            } else if (str.contains("UNVERIFIED_EMAIL")) {
                status = new Status(17086, null, null, null);
            } else if (str.contains("SECOND_FACTOR_EXISTS")) {
                status = new Status(17087, null, null, null);
            } else if (str.contains("SECOND_FACTOR_LIMIT_EXCEEDED")) {
                status = new Status(17088, null, null, null);
            } else if (str.contains("UNSUPPORTED_FIRST_FACTOR")) {
                status = new Status(17089, null, null, null);
            } else if (str.contains("EMAIL_CHANGE_NEEDS_VERIFICATION")) {
                status = new Status(17090, null, null, null);
            }
        }
        if (xb5Var.f18861a == 8) {
            xb5Var.f18880t = true;
            m7409t(new f55(3, this, status));
        } else {
            rj5 rj5Var = xb5Var.f18866f;
            if (rj5Var != null) {
                rj5Var.mo4756a(status);
            }
            xb5Var.m11240c(status);
        }
    }

    @Override // p000.gn3
    public void accept(Object obj, Object obj2) {
        fx5 fx5Var = (fx5) ((gx5) obj).m11717m();
        kw5 kw5Var = new kw5((tw5) this.f10401b, (TaskCompletionSource) obj2);
        Parcel parcelM7045S = fx5Var.m7045S();
        zk5.m12013c(parcelM7045S, kw5Var);
        fx5Var.m7046T(parcelM7045S, 27);
    }

    @Override // p000.ey5
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo3483b(String str, int i, Throwable th, byte[] bArr, Map map) {
        ((gu5) this.f10401b).m4328i(i, th, bArr);
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: c */
    public void mo7395c(jf4 jf4Var) {
        xb5 xb5Var = (xb5) this.f10401b;
        xb5Var.f18876p = jf4Var;
        xb5Var.m11240c(g36.m4036w("REQUIRES_SECOND_FACTOR_AUTH"));
    }

    @Override // p000.InterfaceC2870ue
    public ListenableFuture call() {
        ListenableFuture listenableFutureM10623a;
        C0483bl c0483bl = (C0483bl) this.f10401b;
        vw3 vw3Var = (vw3) c0483bl.f1610d;
        try {
            return va1.m10626d(c0483bl.m1514d((Uri) va1.m10624b((ListenableFuture) c0483bl.f1608b)));
        } catch (IOException e) {
            of3 of3Var = (of3) c0483bl.f1612f;
            of3Var.getClass();
            if ((e instanceof u66) || (e.getCause() instanceof u66)) {
                return va1.m10625c(e);
            }
            x96 x96Var = (x96) of3Var.f11791a;
            x96Var.getClass();
            int i = 4;
            if (e.getCause() instanceof pa5) {
                yq1 yq1VarM10626d = va1.m10626d(x96Var.f18812a);
                r86 r86Var = new r86(c0483bl, 2);
                int i2 = ad6.f221a;
                listenableFutureM10623a = va1.m10623a(va1.m10629g(yq1VarM10626d, new u46(i, fb6.m3591a(), r86Var), vw3Var), IOException.class, new j36(e, 5), vm0.f17763a);
            } else {
                listenableFutureM10623a = va1.m10625c(e);
            }
            r86 r86Var2 = new r86(c0483bl, 1);
            int i3 = ad6.f221a;
            return va1.m10629g(listenableFutureM10623a, new u46(i, fb6.m3591a(), r86Var2), vw3Var);
        }
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: d */
    public void mo7396d(by3 by3Var) {
        Status status = (Status) by3Var.f1864b;
        wl5 wl5Var = (wl5) by3Var.f1865c;
        String str = (String) by3Var.f1863a;
        xb5 xb5Var = (xb5) this.f10401b;
        rj5 rj5Var = xb5Var.f18866f;
        if (rj5Var != null) {
            rj5Var.mo4756a(status);
        }
        xb5Var.f18874n = wl5Var;
        xb5Var.f18875o = str;
        rj5 rj5Var2 = xb5Var.f18866f;
        if (rj5Var2 != null) {
            rj5Var2.mo4756a(status);
        }
        xb5Var.m11240c(status);
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: e */
    public void mo7397e(kf5 kf5Var) {
        xb5.m11238f((xb5) this.f10401b);
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: f */
    public void mo7398f(ue5 ue5Var, le5 le5Var) {
        xb5 xb5Var = (xb5) this.f10401b;
        int i = xb5Var.f18861a;
        lh0.m7231n(i == 2, "Unexpected response type: " + i);
        xb5Var.f18870j = ue5Var;
        xb5Var.f18871k = le5Var;
        xb5.m11238f(xb5Var);
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: g */
    public void mo7399g(ff5 ff5Var) {
        xb5 xb5Var = (xb5) this.f10401b;
        int i = xb5Var.f18861a;
        lh0.m7231n(i == 4, "Unexpected response type " + i);
        xb5Var.f18873m = ff5Var;
        xb5.m11238f(xb5Var);
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: h */
    public void mo7400h(Status status, wa3 wa3Var) {
        xb5 xb5Var = (xb5) this.f10401b;
        int i = xb5Var.f18861a;
        lh0.m7231n(i == 2, "Unexpected response type " + i);
        rj5 rj5Var = xb5Var.f18866f;
        if (rj5Var != null) {
            rj5Var.mo4756a(status);
        }
        xb5Var.f18874n = wa3Var;
        xb5Var.f18875o = null;
        rj5 rj5Var2 = xb5Var.f18866f;
        if (rj5Var2 != null) {
            rj5Var2.mo4756a(status);
        }
        xb5Var.m11240c(status);
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: i */
    public void mo7401i(String str) {
        xb5 xb5Var = (xb5) this.f10401b;
        int i = xb5Var.f18861a;
        lh0.m7231n(i == 7, "Unexpected response type " + i);
        xb5.m11238f(xb5Var);
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: j */
    public void mo7402j(pe5 pe5Var) {
        xb5 xb5Var = (xb5) this.f10401b;
        xb5Var.f18878r = pe5Var;
        xb5.m11238f(xb5Var);
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: k */
    public void mo7403k(wa3 wa3Var) {
        xb5 xb5Var = (xb5) this.f10401b;
        int i = xb5Var.f18861a;
        lh0.m7231n(i == 8, "Unexpected response type " + i);
        xb5Var.f18880t = true;
        m7409t(new v45(4, this, wa3Var));
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: l */
    public void mo7404l(tf5 tf5Var) {
        xb5 xb5Var = (xb5) this.f10401b;
        xb5Var.f18879s = tf5Var;
        xb5.m11238f(xb5Var);
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: m */
    public void mo7405m(od5 od5Var) {
        xb5 xb5Var = (xb5) this.f10401b;
        int i = xb5Var.f18861a;
        lh0.m7231n(i == 3, "Unexpected response type " + i);
        xb5Var.f18872l = od5Var;
        xb5.m11238f(xb5Var);
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: n */
    public void mo7406n(we5 we5Var) {
        xb5 xb5Var = (xb5) this.f10401b;
        xb5Var.f18877q = we5Var;
        xb5.m11238f(xb5Var);
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: o */
    public void mo7407o(ue5 ue5Var) {
        xb5 xb5Var = (xb5) this.f10401b;
        int i = xb5Var.f18861a;
        lh0.m7231n(i == 1, "Unexpected response type: " + i);
        xb5Var.f18870j = ue5Var;
        xb5.m11238f(xb5Var);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        long j;
        if (exc instanceof v11) {
            zc2 zc2Var = fj5.f5097f;
            zc2Var.m11953e("Failure to refresh token; scheduling refresh after failure", new Object[0]);
            fj5 fj5Var = (fj5) ((eo3) this.f10401b).f4499c;
            int i = (int) fj5Var.f5100c;
            if (i == 30 || i == 60 || i == 120 || i == 240 || i == 480) {
                j = 2 * fj5Var.f5100c;
            } else {
                j = i != 960 ? 30L : 960L;
            }
            fj5Var.f5100c = j;
            fj5Var.f5099b = (fj5Var.f5100c * 1000) + System.currentTimeMillis();
            zc2Var.m11953e(ba0.m1372k(fj5Var.f5099b, "Scheduling refresh for "), new Object[0]);
            fj5Var.f5101d.postDelayed(fj5Var.f5102e, fj5Var.f5100c * 1000);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        ((TaskCompletionSource) this.f10401b).setResult(new mx5(null, null, (String) obj));
    }

    /* JADX INFO: renamed from: r */
    public void m7408r(String str, ic5 ic5Var) {
        lh0.m7225h(str);
        ue5 ue5VarM10376i = ue5.m10376i(str);
        if (ue5VarM10376i.zzg()) {
            ic5Var.mo224m(ue5VarM10376i);
            return;
        }
        po5 po5Var = new po5(ue5VarM10376i.f16939a);
        sb5 sb5Var = (sb5) this.f10401b;
        f55 f55Var = new f55(2, this, ic5Var);
        jb5 jb5Var = sb5Var.f15334c;
        AbstractC3062yw.m11769E(jb5Var.m1192e("/token", sb5Var.f15337f), po5Var, f55Var, new ue5(), (w92) jb5Var.f1023b);
    }

    /* JADX INFO: renamed from: t */
    public void m7409t(cc5 cc5Var) {
        ((xb5) this.f10401b).f18869i.execute(new eo3(this, cc5Var, 16, false));
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        int i = this.f10400a;
        Object obj = this.f10401b;
        switch (i) {
            case 2:
                hc1 hc1Var = (hc1) task.getResult();
                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(C0618a.m2197f(((i95) ((m21) obj)).f7080c));
                String str = hc1Var.f6497a;
                lh0.m7228k(str);
                return firebaseAuth.m2228n(null, str);
            case 5:
                if (task.isSuccessful()) {
                    return ((RecaptchaTasksClient) task.getResult()).executeTask((RecaptchaAction) obj);
                }
                Exception exception = task.getException();
                lh0.m7228k(exception);
                if (!(exception instanceof ml5)) {
                    return Tasks.forException(exception);
                }
                if (Log.isLoggable("RecaptchaHandler", 4)) {
                    Log.i("RecaptchaHandler", "Ignoring error related to fetching recaptcha config - " + exception.getMessage());
                }
                return Tasks.forResult("");
            default:
                if (!task.isSuccessful()) {
                    Exception exception2 = task.getException();
                    lh0.m7228k(exception2);
                    return Tasks.forException(exception2);
                }
                tf5 tf5Var = (tf5) task.getResult();
                if (!(tf5Var instanceof gg5)) {
                    C0522cg.m1952l(n32.m7633i("Response should be an instance of StartTotpMfaEnrollmentResponse but was ", tf5Var.getClass().getName(), "."));
                    return null;
                }
                gg5 gg5Var = (gg5) tf5Var;
                String str2 = gg5Var.f5898b;
                lh0.m7225h(str2);
                String str3 = gg5Var.f5900d;
                lh0.m7225h(str3);
                int i2 = gg5Var.f5899c;
                int i3 = gg5Var.f5901e;
                long j = gg5Var.f5902f;
                String str4 = gg5Var.f5897a;
                lh0.m7225h(str4);
                return Tasks.forResult(new jm5(str2, str3, i2, i3, j, str4, (FirebaseAuth) obj));
        }
    }

    /* JADX INFO: renamed from: u */
    public void m7410u(rd5 rd5Var, va5 va5Var) {
        sb5 sb5Var = (sb5) this.f10401b;
        r75 r75Var = new r75(this, va5Var, 0);
        sb5Var.getClass();
        jb5 jb5Var = sb5Var.f15332a;
        AbstractC3062yw.m11769E(jb5Var.m1192e("/emailLinkSignin", sb5Var.f15337f), rd5Var, r75Var, new ud5(), (w92) jb5Var.f1023b);
    }

    /* JADX INFO: renamed from: v */
    public void m7411v(wd5 wd5Var, va5 va5Var) {
        sb5 sb5Var = (sb5) this.f10401b;
        q75 q75Var = new q75(this, va5Var, 2);
        sb5Var.getClass();
        jb5 jb5Var = sb5Var.f15333b;
        AbstractC3062yw.m11769E(jb5Var.m1192e("/accounts/mfaSignIn:finalize", sb5Var.f15337f), wd5Var, q75Var, new be5(), (w92) jb5Var.f1023b);
    }

    /* JADX INFO: renamed from: w */
    public void m7412w(ue5 ue5Var, String str, String str2, Boolean bool, wl5 wl5Var, va5 va5Var, ic5 ic5Var) {
        lh0.m7228k(ic5Var);
        lh0.m7228k(va5Var);
        ((sb5) this.f10401b).m9807c(new qo5(ue5Var.f16940b, 8), new kz0(this, ic5Var, str2, str, bool, wl5Var, va5Var, ue5Var));
    }

    /* JADX INFO: renamed from: x */
    public void m7413x(vf5 vf5Var, va5 va5Var) {
        lh0.m7228k(vf5Var);
        sb5 sb5Var = (sb5) this.f10401b;
        wx4 wx4Var = new wx4(this, vf5Var, va5Var);
        sb5Var.getClass();
        if (vf5Var instanceof eg5) {
            String str = ((eg5) vf5Var).f4377c;
            if (!TextUtils.isEmpty(str)) {
                sb5Var.m9809e().f18169f = str;
            }
        }
        jb5 jb5Var = sb5Var.f15333b;
        AbstractC3062yw.m11769E(jb5Var.m1192e("/accounts/mfaEnrollment:start", sb5Var.f15337f), vf5Var, wx4Var, new tf5(), (w92) jb5Var.f1023b);
    }

    /* JADX INFO: renamed from: y */
    public void m7414y(int i, Object obj, gi5 gi5Var) {
        sg5 sg5Var = (sg5) obj;
        xj0 xj0Var = (xj0) this.f10401b;
        xj0Var.mo3091E(i, 2);
        xj0Var.mo3090D(sg5Var.mo7490b(gi5Var));
        gi5Var.mo1974a(sg5Var, this);
    }

    @Override // p000.ta5
    /* JADX INFO: renamed from: zza, reason: collision with other method in class */
    public void mo12283zza(String str) {
        xb5 xb5Var = (xb5) this.f10401b;
        int i = xb5Var.f18861a;
        lh0.m7231n(i == 8, "Unexpected response type " + i);
        xb5Var.f18880t = true;
        m7409t(new ll5(this, str));
    }

    @Override // p000.ta5
    public void zzb(String str) {
        int i = ((xb5) this.f10401b).f18861a;
        lh0.m7231n(i == 8, "Unexpected response type " + i);
        m7409t(new po5(this, str));
    }

    public m75(AppMeasurementSdk appMeasurementSdk, kx4 kx4Var) {
        this.f10400a = 7;
        this.f10401b = kx4Var;
        appMeasurementSdk.m2051a(new fn5(this, 1));
    }

    public m75(C0619a c0619a, TaskCompletionSource taskCompletionSource) {
        this.f10400a = 6;
        this.f10401b = taskCompletionSource;
        Objects.requireNonNull(c0619a);
    }

    public m75(kw5 kw5Var, byte[] bArr) {
        this.f10400a = 9;
        this.f10401b = bArr;
    }

    public /* synthetic */ m75(Object obj, int i) {
        this.f10400a = i;
        this.f10401b = obj;
    }

    public m75(C0017ab c0017ab, RecaptchaAction recaptchaAction) {
        this.f10400a = 5;
        this.f10401b = recaptchaAction;
        Objects.requireNonNull(c0017ab);
    }

    @Override // p000.ta5
    public void zzb() {
        xb5 xb5Var = (xb5) this.f10401b;
        int i = xb5Var.f18861a;
        lh0.m7231n(i == 6, "Unexpected response type " + i);
        xb5.m11238f(xb5Var);
    }

    @Override // p000.zg6
    public Object zza(String str) {
        return ((bh6) this.f10401b).mo1496d(str, null);
    }

    @Override // p000.ta5
    public void zza() {
        xb5 xb5Var = (xb5) this.f10401b;
        int i = xb5Var.f18861a;
        lh0.m7231n(i == 5, "Unexpected response type " + i);
        xb5.m11238f(xb5Var);
    }
}
