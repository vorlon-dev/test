package p000;

import android.content.Context;
import android.os.Build;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class a94 implements kp1, pm1, ap1 {

    /* JADX INFO: renamed from: a */
    public final ck1 f165a;

    /* JADX INFO: renamed from: b */
    public final cp1 f166b;

    /* JADX INFO: renamed from: c */
    public final c94 f167c;

    /* JADX INFO: renamed from: d */
    public final qt0 f168d;

    /* JADX INFO: renamed from: e */
    public u84 f169e;

    public a94(ck1 ck1Var, cp1 cp1Var, c94 c94Var) {
        ck1Var.getClass();
        cp1Var.getClass();
        c94Var.getClass();
        this.f165a = ck1Var;
        this.f166b = cp1Var;
        this.f167c = c94Var;
        this.f168d = new qt0();
        this.f169e = new u84(mr0.f10746a, new ho4());
        Iterator it = c94Var.m7277i().iterator();
        while (it.hasNext()) {
            m241j((b94) it.next());
        }
        this.f167c.f10081c.mo237d(this);
        ((kz3) this.f166b).mo237d(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m235a(String str, o94 o94Var) {
        o94Var.getClass();
        hp1 hp1VarM10336a = this.f169e.m10336a();
        if (hp1VarM10336a instanceof ho4) {
            p94 p94Var = p94.PUSH;
            if (str == null) {
                str = "";
            }
            m240i(p94Var, str, o94Var);
            return;
        }
        b94 b94Var = ((j84) hp1VarM10336a).f8260a;
        if (str != null) {
            fm2.m3679E(b94Var, "address", str, 12);
        }
        boolean z = false;
        boolean z2 = str == null && o94Var.m8013c();
        if (b94Var.getStatus() == o94.SUBSCRIBED && b94Var.getAddress().length() > 0) {
            z = true;
        }
        if (!z2 || !z) {
            b94Var.m1350I(o94Var);
            return;
        }
        qd2.m9189d("SubscriptionManager: ignoring transient push token status " + o94Var + " (" + o94Var.m8012b() + ").");
    }

    @Override // p000.pm1
    /* JADX INFO: renamed from: b */
    public final void mo236b(gm2 gm2Var, String str) {
        Object next;
        hp1 hp1Var;
        gm2Var.getClass();
        fm2 fm2Var = gm2Var.f6021a;
        str.getClass();
        Iterator it = this.f169e.f16833a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                hp1Var = (hp1) next;
                hp1Var.getClass();
            }
        } while (!fm2Var.equals(((j84) hp1Var).f8260a));
        hp1 hp1Var2 = (hp1) next;
        if (hp1Var2 == null) {
            m241j((b94) fm2Var);
            return;
        }
        if (hp1Var2 instanceof dj3) {
            ((dj3) hp1Var2).f3740b.m9399b(new x84(hp1Var2));
        }
        this.f168d.m9398a(new y84(hp1Var2, gm2Var));
    }

    @Override // p000.al1
    /* JADX INFO: renamed from: d */
    public final void mo237d(Object obj) {
        this.f168d.mo237d((jp1) obj);
    }

    /* JADX INFO: renamed from: i */
    public final void m240i(p94 p94Var, String str, o94 o94Var) {
        String strM10335a;
        if (p94Var != p94.PUSH) {
            u83.f16831a.getClass();
            strM10335a = u83.m10335a(str);
        } else {
            strM10335a = str;
        }
        qd2.m9187b(gc2.DEBUG, "SubscriptionManager.addSubscription(type: " + p94Var + ", address: " + strM10335a + ')');
        b94 b94Var = new b94();
        tk1.f16166a.getClass();
        fm2.m3679E(b94Var, TtmlNode.ATTR_ID, tk1.m10066a(), 12);
        b94Var.m1348G(true);
        b94Var.m1351J(p94Var);
        str.getClass();
        fm2.m3679E(b94Var, "address", str, 12);
        if (o94Var == null) {
            o94Var = o94.SUBSCRIBED;
        }
        b94Var.m1350I(o94Var);
        this.f167c.m7273a(b94Var, "NORMAL");
    }

    /* JADX INFO: renamed from: j */
    public final void m241j(b94 b94Var) {
        hp1 d44Var;
        int i = v84.f17533a[b94Var.getType().ordinal()];
        if (i == 1) {
            d44Var = new d44(b94Var);
        } else if (i == 2) {
            d44Var = new mq0(b94Var);
        } else {
            if (i != 3) {
                C0522cg.m1945e();
                return;
            }
            d44Var = new dj3(b94Var);
        }
        ArrayList arrayList = new ArrayList(this.f169e.f16833a);
        if (b94Var.getType() == p94.PUSH) {
            dj3 dj3Var = (dj3) this.f169e.m10336a();
            qt0 qt0Var = ((dj3) d44Var).f3740b;
            qt0 qt0Var2 = dj3Var.f3740b;
            qt0Var.getClass();
            qt0Var2.getClass();
            synchronized (qt0Var.f14378a) {
                try {
                    Iterator it = qt0Var2.f14378a.iterator();
                    while (it.hasNext()) {
                        qt0Var.mo237d(it.next());
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
            arrayList.remove(dj3Var);
        }
        arrayList.add(d44Var);
        this.f169e = new u84(arrayList, new ho4());
        this.f168d.m9398a(new w84(d44Var));
    }

    /* JADX INFO: renamed from: k */
    public final void m242k(j84 j84Var) {
        qd2.m9187b(gc2.DEBUG, "SubscriptionManager.removeSubscription(subscription: " + j84Var + ')');
        ((lm2) this.f167c).m7280l(j84Var.m6356a(), "NORMAL");
    }

    @Override // p000.ap1
    /* JADX INFO: renamed from: m */
    public final void mo243m() {
        hp1 hp1VarM10336a = this.f169e.m10336a();
        if (hp1VarM10336a instanceof ho4) {
            return;
        }
        b94 b94Var = ((j84) hp1VarM10336a).f8260a;
        o53.f11607a.getClass();
        b94Var.m1349H(o53.m7961a());
        String str = Build.VERSION.RELEASE;
        str.getClass();
        fm2.m3679E(b94Var, "deviceOS", str, 12);
        km0 km0Var = km0.f9341a;
        ViewTreeObserverOnGlobalLayoutListenerC1093a viewTreeObserverOnGlobalLayoutListenerC1093a = (ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f165a;
        Context context = viewTreeObserverOnGlobalLayoutListenerC1093a.f3046e;
        context.getClass();
        km0Var.getClass();
        String strM6879a = km0.m6879a(context);
        if (strM6879a != null) {
            fm2.m3679E(b94Var, "carrier", strM6879a, 12);
        }
        AndroidUtils androidUtils = AndroidUtils.f3031a;
        Context context2 = viewTreeObserverOnGlobalLayoutListenerC1093a.f3046e;
        context2.getClass();
        androidUtils.getClass();
        String strM2591a = AndroidUtils.m2591a(context2);
        if (strM2591a != null) {
            fm2.m3679E(b94Var, "appVersion", strM2591a, 12);
        }
    }

    @Override // p000.pm1
    /* JADX INFO: renamed from: o */
    public final void mo244o(fm2 fm2Var, String str) {
        b94 b94Var = (b94) fm2Var;
        b94Var.getClass();
        str.getClass();
        m241j(b94Var);
    }

    @Override // p000.pm1
    /* JADX INFO: renamed from: p */
    public final void mo245p(fm2 fm2Var, String str) {
        Object next;
        b94 b94Var = (b94) fm2Var;
        b94Var.getClass();
        str.getClass();
        if (b94Var.getType() == p94.PUSH) {
            return;
        }
        Iterator it = this.f169e.f16833a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!nz1.m7903b(((j84) ((hp1) next)).m6356a(), b94Var.getId()));
        hp1 hp1Var = (hp1) next;
        if (hp1Var != null) {
            ArrayList arrayList = new ArrayList(this.f169e.f16833a);
            arrayList.remove(hp1Var);
            this.f169e = new u84(arrayList, new ho4());
            this.f168d.m9398a(new z84(hp1Var));
        }
    }

    @Override // p000.ap1
    /* JADX INFO: renamed from: f */
    public final void mo239f() {
    }

    @Override // p000.ap1
    /* JADX INFO: renamed from: e */
    public final void mo238e(long j) {
    }
}
