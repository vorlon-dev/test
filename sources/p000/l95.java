package p000;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.measurement.internal.C0538b;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.common.util.concurrent.ListenableFuture;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class l95 implements Continuation, InterfaceC2870ue, hg6, zg6 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9749a;

    /* JADX INFO: renamed from: b */
    public Object f9750b;

    public l95(C0538b c0538b) {
        this.f9749a = 5;
        this.f9750b = c0538b.f2458A;
    }

    /* JADX INFO: renamed from: d */
    public static l95 m7112d(String str) {
        return new l95((TextUtils.isEmpty(str) || str.length() > 1) ? pv5.UNINITIALIZED : vv5.m10741e(str.charAt(0)), 4);
    }

    @Override // p000.hg6
    /* JADX INFO: renamed from: a */
    public Iterator mo3551a(f55 f55Var, CharSequence charSequence) {
        return new yc6(f55Var, charSequence, (os5) this.f9750b, 1);
    }

    /* JADX INFO: renamed from: b */
    public void m7113b(String str, String str2, Bundle bundle) {
        switch (this.f9749a) {
            case 6:
                boolean zIsEmpty = TextUtils.isEmpty(str);
                zx5 zx5Var = (zx5) this.f9750b;
                if (!zIsEmpty) {
                    zx5Var.getClass();
                    C0522cg.m1953m("Unexpected call on client side");
                } else {
                    zx5Var.m12095S(TtmlNode.TEXT_EMPHASIS_AUTO, "_err", bundle);
                }
                break;
            default:
                boolean zIsEmpty2 = TextUtils.isEmpty(str);
                C0538b c0538b = (C0538b) this.f9750b;
                if (!zIsEmpty2) {
                    c0538b.mo2084c().m1249X(new RunnableC2679q(this, str, str2, bundle, 15));
                } else {
                    gu5 gu5Var = c0538b.f2458A;
                    if (gu5Var != null) {
                        cs5 cs5Var = gu5Var.f6170f;
                        gu5.m4323m(cs5Var);
                        cs5Var.f3248f.m12036b(str2, "AppId not known when logging event");
                    }
                }
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m7114c() {
        gu5 gu5Var = (gu5) this.f9750b;
        try {
            y83 y83VarM2831a = cy4.m2831a(gu5Var.f6165a);
            if (y83VarM2831a != null) {
                return y83VarM2831a.m11532b(128, "com.android.vending").versionCode >= 80837300;
            }
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3244C.m12035a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e) {
            cs5 cs5Var2 = gu5Var.f6170f;
            gu5.m4323m(cs5Var2);
            cs5Var2.f3244C.m12036b(e, "Failed to retrieve Play Store version for Install Referrer");
            return false;
        }
    }

    @Override // p000.InterfaceC2870ue
    public ListenableFuture call() {
        C0483bl c0483bl = (C0483bl) this.f9750b;
        r86 r86Var = new r86(c0483bl, 3);
        int i = ad6.f221a;
        return va1.m10627e(va1.m10629g((ListenableFuture) c0483bl.f1608b, new u46(4, fb6.m3591a(), r86Var), (vw3) c0483bl.f1610d));
    }

    /* JADX INFO: renamed from: e */
    public void m7115e(int i, Object obj, yb5 yb5Var) {
        j95 j95Var = (j95) this.f9750b;
        o85 o85Var = (o85) obj;
        j95Var.mo247d(i, 2);
        j95Var.mo261r(o85Var.mo276c(yb5Var));
        yb5Var.mo7163e(o85Var, this);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        bg5 bg5Var = (bg5) this.f9750b;
        if (bg5Var.f1531d == null) {
            return task;
        }
        if (task.isSuccessful()) {
            InterfaceC2792sg interfaceC2792sg = (InterfaceC2792sg) task.getResult();
            return Tasks.forResult(new wc6(((wc6) interfaceC2792sg).f18232a, ((wc6) interfaceC2792sg).f18233b, bg5Var.f1531d));
        }
        Exception exception = task.getException();
        if (exception instanceof s01) {
            ((s01) exception).f15102b = bg5Var.f1531d;
        }
        return Tasks.forException(exception);
    }

    @Override // p000.zg6
    public Object zza(String str) {
        bh6 bh6Var = (bh6) this.f9750b;
        String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL"};
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 2; i++) {
            Provider provider = Security.getProvider(strArr[i]);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        Iterator it = arrayList.iterator();
        Exception exc = null;
        while (it.hasNext()) {
            try {
                return bh6Var.mo1496d(str, (Provider) it.next());
            } catch (Exception e) {
                if (exc == null) {
                    exc = e;
                }
            }
        }
        return bh6Var.mo1496d(str, null);
    }

    public /* synthetic */ l95() {
        this.f9749a = 9;
    }

    public /* synthetic */ l95(Object obj, int i) {
        this.f9749a = i;
        this.f9750b = obj;
    }

    public l95(j95 j95Var) {
        this.f9749a = 0;
        this.f9750b = j95Var;
        j95Var.f8293a = this;
    }
}
