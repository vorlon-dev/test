package p000;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Color;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import java.util.WeakHashMap;
import kotlin.AbstractC2425a;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ut1 {
    public static final C2886a Companion = new C2886a(null);

    /* JADX INFO: renamed from: w */
    public static final int f17165w = Color.parseColor("#BB000000");

    /* JADX INFO: renamed from: x */
    public static final int f17166x;

    /* JADX INFO: renamed from: a */
    public WebView f17167a;

    /* JADX INFO: renamed from: b */
    public final et1 f17168b;

    /* JADX INFO: renamed from: c */
    public final boolean f17169c;

    /* JADX INFO: renamed from: d */
    public final boolean f17170d;

    /* JADX INFO: renamed from: e */
    public h13 f17171e;

    /* JADX INFO: renamed from: f */
    public Activity f17172f;

    /* JADX INFO: renamed from: g */
    public int f17173g;

    /* JADX INFO: renamed from: h */
    public final int f17174h;

    /* JADX INFO: renamed from: i */
    public final int f17175i;

    /* JADX INFO: renamed from: j */
    public final int f17176j;

    /* JADX INFO: renamed from: k */
    public final int f17177k;

    /* JADX INFO: renamed from: l */
    public final ju4.EnumC2386c f17178l;

    /* JADX INFO: renamed from: m */
    public final double f17179m;

    /* JADX INFO: renamed from: n */
    public final boolean f17180n;

    /* JADX INFO: renamed from: o */
    public boolean f17181o;

    /* JADX INFO: renamed from: p */
    public boolean f17182p;

    /* JADX INFO: renamed from: q */
    public RelativeLayout f17183q;

    /* JADX INFO: renamed from: r */
    public lo0 f17184r;

    /* JADX INFO: renamed from: s */
    public nu4 f17185s;

    /* JADX INFO: renamed from: t */
    public boolean f17186t;

    /* JADX INFO: renamed from: u */
    public boolean f17187u;

    /* JADX INFO: renamed from: v */
    public final C2887b f17188v;

    /* JADX INFO: renamed from: ut1$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2887b implements g13 {
        public C2887b() {
        }
    }

    static {
        ct4.f3260a.getClass();
        f17166x = ct4.m2790a(4);
    }

    public ut1(WebView webView, et1 et1Var, boolean z, boolean z2) {
        et1Var.getClass();
        boolean z3 = et1Var.f4571b;
        this.f17167a = webView;
        this.f17168b = et1Var;
        this.f17169c = z;
        this.f17170d = z2;
        this.f17173g = et1Var.f4576g;
        ct4.f3260a.getClass();
        this.f17174h = ct4.m2790a(24);
        this.f17175i = ct4.m2790a(24);
        this.f17176j = ct4.m2790a(24);
        this.f17177k = ct4.m2790a(24);
        ju4.EnumC2386c enumC2386c = et1Var.f4574e;
        enumC2386c.getClass();
        this.f17178l = enumC2386c;
        Double d = et1Var.f4575f;
        this.f17179m = d == null ? 0.0d : d.doubleValue();
        int i = ku4.f9471a[enumC2386c.ordinal()];
        this.f17180n = !(i == 1 || i == 2);
        this.f17188v = new C2887b();
        boolean z4 = et1Var.f4572c;
        this.f17176j = z3 ? ct4.m2790a(24) : 0;
        this.f17177k = z3 ? ct4.m2790a(24) : 0;
        this.f17174h = z4 ? ct4.m2790a(24) : 0;
        this.f17175i = z4 ? ct4.m2790a(24) : 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0089, code lost:
    
        if (r10.m10433f(r0) == r1) goto L35;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m10428a(p000.ut1 r10, p000.z80 r11) {
        /*
            r10.getClass()
            boolean r0 = r11 instanceof p000.gu1
            if (r0 == 0) goto L16
            r0 = r11
            gu1 r0 = (p000.gu1) r0
            int r1 = r0.f6140d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f6140d = r1
            goto L1b
        L16:
            gu1 r0 = new gu1
            r0.<init>(r10, r11)
        L1b:
            java.lang.Object r11 = r0.f6138b
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.f6140d
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L39
            if (r2 != r4) goto L32
            ut1 r10 = r0.f6137a
            kotlin.AbstractC2425a.m6890b(r11)
            goto L8c
        L32:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r10)
            r10 = 0
            return r10
        L39:
            ut1 r10 = r0.f6137a
            kotlin.AbstractC2425a.m6890b(r11)
            goto L60
        L3f:
            kotlin.AbstractC2425a.m6890b(r11)
            double r6 = r10.f17179m
            r8 = 0
            int r11 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r11 <= 0) goto L94
            boolean r11 = r10.f17186t
            if (r11 == 0) goto L4f
            goto L94
        L4f:
            r10.f17186t = r5
            long r6 = (long) r6
            r8 = 1000(0x3e8, double:4.94E-321)
            long r6 = r6 * r8
            r0.f6137a = r10
            r0.f6140d = r5
            java.lang.Object r11 = p000.t93.m9976k(r6, r0)
            if (r11 != r1) goto L60
            goto L8b
        L60:
            boolean r11 = r10.f17187u
            if (r11 == 0) goto L69
            r10.f17187u = r3
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L69:
            nu4 r11 = r10.f17185s
            if (r11 == 0) goto L7d
            ju4 r11 = r11.f11403b
            ol1 r2 = r11.f8719d
            at1 r11 = r11.f8716a
            wj1 r2 = (p000.wj1) r2
            uj1 r6 = new uj1
            r6.<init>(r11)
            r2.m9398a(r6)
        L7d:
            android.app.Activity r11 = r10.f17172f
            if (r11 == 0) goto L8f
            r0.f6137a = r10
            r0.f6140d = r4
            java.lang.Object r11 = r10.m10433f(r0)
            if (r11 != r1) goto L8c
        L8b:
            return r1
        L8c:
            r10.f17186t = r3
            goto L91
        L8f:
            r10.f17181o = r5
        L91:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L94:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ut1.m10428a(ut1, z80):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public static ValueAnimator m10429b(RelativeLayout relativeLayout, int i, int i2, wt1 wt1Var) {
        n33.f10950a.getClass();
        relativeLayout.getClass();
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(400L);
        valueAnimator.setIntValues(i, i2);
        valueAnimator.setEvaluator(new ArgbEvaluator());
        valueAnimator.addUpdateListener(new w72(relativeLayout, 1));
        if (wt1Var != null) {
            valueAnimator.addListener(wt1Var);
        }
        return valueAnimator;
    }

    /* JADX INFO: renamed from: c */
    public final void m10430c() {
        m10436i();
        nu4 nu4Var = this.f17185s;
        if (nu4Var != null) {
            nu4Var.m7867a();
        }
    }

    /* JADX INFO: renamed from: d */
    public final lo0.C2481b m10431d(int i, ju4.EnumC2386c enumC2386c, boolean z) {
        lo0.C2481b c2481b = new lo0.C2481b();
        c2481b.f10107d = this.f17175i;
        int i2 = this.f17176j;
        c2481b.f10105b = i2;
        c2481b.f10110g = z;
        c2481b.f10108e = i;
        m10435h();
        int i3 = vt1.f17857a[enumC2386c.ordinal()];
        int i4 = f17166x;
        if (i3 != 1) {
            int i5 = this.f17177k;
            if (i3 == 2) {
                c2481b.f10104a = m10435h() - i;
                c2481b.f10106c = i5 + i4;
            } else if (i3 == 3) {
                int iM10435h = (m10435h() / 2) - (i / 2);
                c2481b.f10106c = i4 + iM10435h;
                c2481b.f10105b = iM10435h;
                c2481b.f10104a = iM10435h;
            } else if (i3 == 4) {
                int iM10435h2 = m10435h() - (i5 + i2);
                c2481b.f10108e = iM10435h2;
                int iM10435h3 = (m10435h() / 2) - (iM10435h2 / 2);
                c2481b.f10106c = i4 + iM10435h3;
                c2481b.f10105b = iM10435h3;
                c2481b.f10104a = iM10435h3;
            }
        } else {
            c2481b.f10106c = i2 - i4;
        }
        c2481b.f10109f = enumC2386c == ju4.EnumC2386c.TOP_BANNER ? 0 : 1;
        return c2481b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005a, code lost:
    
        if (m10438k(r8, r0) == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0079, code lost:
    
        if (r7.m10432e(r8, r0) == r1) goto L32;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m10432e(android.app.Activity r8, p000.z80 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof p000.yt1
            if (r0 == 0) goto L13
            r0 = r9
            yt1 r0 = (p000.yt1) r0
            int r1 = r0.f20002e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f20002e = r1
            goto L18
        L13:
            yt1 r0 = new yt1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f20000c
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.f20002e
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L42
            if (r2 == r6) goto L3e
            if (r2 == r5) goto L36
            if (r2 != r4) goto L30
            kotlin.AbstractC2425a.m6890b(r9)
            goto L7c
        L30:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r7)
            return r3
        L36:
            android.app.Activity r8 = r0.f19999b
            ut1 r7 = r0.f19998a
            kotlin.AbstractC2425a.m6890b(r9)
            goto L6f
        L3e:
            kotlin.AbstractC2425a.m6890b(r9)
            goto L5d
        L42:
            kotlin.AbstractC2425a.m6890b(r9)
            com.onesignal.common.AndroidUtils r9 = com.onesignal.common.AndroidUtils.f3031a
            r9.getClass()
            boolean r9 = com.onesignal.common.AndroidUtils.m2596f(r8)
            if (r9 == 0) goto L60
            android.widget.RelativeLayout r9 = r7.f17183q
            if (r9 != 0) goto L60
            r0.f20002e = r6
            java.lang.Object r7 = r7.m10438k(r8, r0)
            if (r7 != r1) goto L5d
            goto L7b
        L5d:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L60:
            r0.f19998a = r7
            r0.f19999b = r8
            r0.f20002e = r5
            r5 = 200(0xc8, double:9.9E-322)
            java.lang.Object r9 = p000.t93.m9976k(r5, r0)
            if (r9 != r1) goto L6f
            goto L7b
        L6f:
            r0.f19998a = r3
            r0.f19999b = r3
            r0.f20002e = r4
            java.lang.Object r7 = r7.m10432e(r8, r0)
            if (r7 != r1) goto L7c
        L7b:
            return r1
        L7c:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ut1.m10432e(android.app.Activity, z80):java.lang.Object");
    }

    /* JADX INFO: renamed from: f */
    public final Object m10433f(z80 z80Var) {
        lo0 lo0Var = this.f17184r;
        if (lo0Var == null) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.INFO, "No host presenter to trigger dismiss animation, counting as dismissed already", null);
            this.f17183q = null;
            this.f17184r = null;
            this.f17167a = null;
            return Unit.INSTANCE;
        }
        lo0Var.f10102c = true;
        fs4 fs4Var = lo0Var.f10101b;
        fs4Var.getClass();
        int left = lo0Var.getLeft();
        lo0.C2481b c2481b = lo0Var.f10103d;
        c2481b.getClass();
        int i = c2481b.f10112i;
        fs4Var.f5381q = lo0Var;
        fs4Var.f5366b = -1;
        if (!fs4Var.m3876e(left, i, 0, 0) && fs4Var.f5365a == 0 && fs4Var.f5381q != null) {
            fs4Var.f5381q = null;
        }
        WeakHashMap weakHashMap = cs4.f3237a;
        lo0Var.postInvalidateOnAnimation();
        Object objM10434g = m10434g(z80Var);
        return objM10434g == vz1.getCOROUTINE_SUSPENDED() ? objM10434g : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m10434g(z80 z80Var) {
        zt1 zt1Var;
        if (z80Var instanceof zt1) {
            zt1Var = (zt1) z80Var;
            int i = zt1Var.f20740d;
            if ((i & Integer.MIN_VALUE) != 0) {
                zt1Var.f20740d = i - Integer.MIN_VALUE;
            } else {
                zt1Var = new zt1(this, z80Var);
            }
        } else {
            zt1Var = new zt1(this, z80Var);
        }
        Object objM11266h = zt1Var.f20738b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = zt1Var.f20740d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM11266h);
            au1 au1Var = new au1(this, null);
            zt1Var.f20737a = this;
            zt1Var.f20740d = 1;
            objM11266h = xd4.m11266h(au1Var, zt1Var);
            if (objM11266h == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = zt1Var.f20737a;
            AbstractC2425a.m6890b(objM11266h);
        }
        if (((Unit) objM11266h) == null) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "Could not animate the in app message dismiss, counting it as dismissed", null);
            nu4 nu4Var = this.f17185s;
            if (nu4Var != null) {
                nu4Var.m7867a();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: h */
    public final int m10435h() {
        Activity activity = this.f17172f;
        if (activity == null) {
            return 0;
        }
        ct4.f3260a.getClass();
        return ct4.m2792c(activity);
    }

    /* JADX INFO: renamed from: i */
    public final void m10436i() {
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "InAppMessageView.removeAllViews()", null);
        h13 h13Var = this.f17171e;
        if (h13Var != null) {
            h13Var.f6285b = Boolean.TRUE;
        }
        if (this.f17186t) {
            this.f17187u = true;
        }
        lo0 lo0Var = this.f17184r;
        if (lo0Var != null) {
            lo0Var.removeAllViews();
        }
        h13 h13Var2 = this.f17171e;
        if (h13Var2 != null) {
            h13Var2.dismiss();
        }
        this.f17183q = null;
        this.f17184r = null;
        this.f17167a = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: j */
    public final Object m10437j(Activity activity, ju4.EnumC2386c enumC2386c, RelativeLayout.LayoutParams layoutParams, RelativeLayout.LayoutParams layoutParams2, lo0.C2481b c2481b, z80 z80Var) {
        du1 du1Var;
        if (z80Var instanceof du1) {
            du1Var = (du1) z80Var;
            int i = du1Var.f3908c;
            if ((i & Integer.MIN_VALUE) != 0) {
                du1Var.f3908c = i - Integer.MIN_VALUE;
            } else {
                du1Var = new du1(this, z80Var);
            }
        } else {
            du1Var = new du1(this, z80Var);
        }
        Object objM11266h = du1Var.f3906a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = du1Var.f3908c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM11266h);
            eu1 eu1Var = new eu1(this, layoutParams, activity, layoutParams2, c2481b, enumC2386c, null);
            du1Var.f3908c = 1;
            objM11266h = xd4.m11266h(eu1Var, du1Var);
            if (objM11266h == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objM11266h);
        }
        Boolean bool = (Boolean) objM11266h;
        if (bool == null) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "Could not show the in app message, the main thread is unavailable", null);
        }
        return Boolean.valueOf(nz1.m7903b(bool, Boolean.TRUE));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: k */
    public final Object m10438k(Activity activity, z80 z80Var) {
        fu1 fu1Var;
        Exception exc;
        if (z80Var instanceof fu1) {
            fu1Var = (fu1) z80Var;
            int i = fu1Var.f5408d;
            if ((i & Integer.MIN_VALUE) != 0) {
                fu1Var.f5408d = i - Integer.MIN_VALUE;
            } else {
                fu1Var = new fu1(this, z80Var);
            }
        } else {
            fu1Var = new fu1(this, z80Var);
        }
        fu1 fu1Var2 = fu1Var;
        Object objM10437j = fu1Var2.f5406b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = fu1Var2.f5408d;
        RelativeLayout.LayoutParams layoutParams = null;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(objM10437j);
                this.f17172f = activity;
                try {
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, this.f17173g);
                    layoutParams2.addRule(13);
                    boolean z = this.f17180n;
                    ju4.EnumC2386c enumC2386c = this.f17178l;
                    if (z) {
                        layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                        int i3 = vt1.f17857a[enumC2386c.ordinal()];
                        if (i3 == 1) {
                            layoutParams.addRule(10);
                            layoutParams.addRule(14);
                        } else if (i3 == 2) {
                            layoutParams.addRule(12);
                            layoutParams.addRule(14);
                        } else if (i3 == 3 || i3 == 4) {
                            layoutParams.addRule(13);
                        }
                    }
                    RelativeLayout.LayoutParams layoutParams3 = layoutParams;
                    lo0.C2481b c2481bM10431d = m10431d(this.f17173g, enumC2386c, this.f17169c);
                    fu1Var2.f5405a = this;
                    fu1Var2.f5408d = 1;
                    try {
                        objM10437j = m10437j(activity, enumC2386c, layoutParams2, layoutParams3, c2481bM10431d, fu1Var2);
                        if (objM10437j == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this = this;
                    } catch (Exception e) {
                        exc = e;
                        this = this;
                        qd2 qd2Var = qd2.f14085a;
                        qd2.m9188c(gc2.ERROR, "Could not show the in app message", exc);
                        this.m10430c();
                    }
                } catch (Exception e2) {
                    e = e2;
                    exc = e;
                    qd2 qd2Var2 = qd2.f14085a;
                    qd2.m9188c(gc2.ERROR, "Could not show the in app message", exc);
                    this.m10430c();
                    return Unit.INSTANCE;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = fu1Var2.f5405a;
                AbstractC2425a.m6890b(objM10437j);
            }
            if (!((Boolean) objM10437j).booleanValue()) {
                this.m10430c();
            }
        } catch (Exception e3) {
            e = e3;
        }
        return Unit.INSTANCE;
    }

    public final String toString() {
        return "InAppMessageView{currentActivity=" + this.f17172f + ", pageWidth=-1, pageHeight=" + this.f17173g + ", displayDuration=" + this.f17179m + ", hasBackground=" + this.f17180n + ", shouldDismissWhenActive=" + this.f17181o + ", isDragging=" + this.f17182p + ", disableDragDismiss=" + this.f17169c + ", displayLocation=" + this.f17178l + ", webView=" + this.f17167a + '}';
    }

    /* JADX INFO: renamed from: ut1$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2886a {
        public /* synthetic */ C2886a(si0 si0Var) {
            this();
        }

        private C2886a() {
        }
    }
}
