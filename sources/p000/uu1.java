package p000;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.AbstractC2425a;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class uu1 implements tl1, fp1, jp1, ep1, nl1, op1, ap1, bk1, yl1 {

    /* JADX INFO: renamed from: A */
    public final ll1 f17210A;

    /* JADX INFO: renamed from: B */
    public final np1 f17211B;

    /* JADX INFO: renamed from: C */
    public final ml4 f17212C;

    /* JADX INFO: renamed from: D */
    public final ml1 f17213D;

    /* JADX INFO: renamed from: E */
    public final ol1 f17214E;

    /* JADX INFO: renamed from: F */
    public final zl1 f17215F;

    /* JADX INFO: renamed from: G */
    public final mp1 f17216G;

    /* JADX INFO: renamed from: H */
    public final lk1 f17217H;

    /* JADX INFO: renamed from: I */
    public final a42 f17218I;

    /* JADX INFO: renamed from: J */
    public final rq1 f17219J;

    /* JADX INFO: renamed from: K */
    public final qt0 f17220K;

    /* JADX INFO: renamed from: L */
    public final qt0 f17221L;

    /* JADX INFO: renamed from: M */
    public List f17222M;

    /* JADX INFO: renamed from: N */
    public final LinkedHashSet f17223N;

    /* JADX INFO: renamed from: O */
    public final LinkedHashSet f17224O;

    /* JADX INFO: renamed from: P */
    public final LinkedHashSet f17225P;

    /* JADX INFO: renamed from: Q */
    public final LinkedHashSet f17226Q;

    /* JADX INFO: renamed from: R */
    public final ArrayList f17227R;

    /* JADX INFO: renamed from: S */
    public final fr2 f17228S;

    /* JADX INFO: renamed from: T */
    public final ArrayList f17229T;

    /* JADX INFO: renamed from: U */
    public final fr2 f17230U;

    /* JADX INFO: renamed from: V */
    public volatile Long f17231V;

    /* JADX INFO: renamed from: W */
    public volatile String f17232W;

    /* JADX INFO: renamed from: X */
    public volatile yr3 f17233X;

    /* JADX INFO: renamed from: Y */
    public boolean f17234Y;

    /* JADX INFO: renamed from: Z */
    public final Set f17235Z;

    /* JADX INFO: renamed from: a */
    public final ck1 f17236a;

    /* JADX INFO: renamed from: a0 */
    public final C2889a f17237a0;

    /* JADX INFO: renamed from: b */
    public final cp1 f17238b;

    /* JADX INFO: renamed from: c */
    public final wl1 f17239c;

    /* JADX INFO: renamed from: d */
    public final g60 f17240d;

    /* JADX INFO: renamed from: e */
    public final yp1 f17241e;

    /* JADX INFO: renamed from: f */
    public final mq1 f17242f;

    /* JADX INFO: renamed from: v */
    public final kp1 f17243v;

    /* JADX INFO: renamed from: w */
    public final eo1 f17244w;

    /* JADX INFO: renamed from: x */
    public final yv1 f17245x;

    /* JADX INFO: renamed from: y */
    public final ul1 f17246y;

    /* JADX INFO: renamed from: z */
    public final vl1 f17247z;

    /* JADX INFO: renamed from: uu1$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2889a implements ep1 {
        public C2889a() {
        }

        @Override // p000.ep1
        /* JADX INFO: renamed from: b */
        public final void mo3433b(gm2 gm2Var, String str) {
            gm2Var.getClass();
            str.getClass();
            if (gm2Var.f6023c.equals("onesignal_id")) {
                Object obj = gm2Var.f6024d;
                obj.getClass();
                Object obj2 = gm2Var.f6025e;
                obj2.getClass();
                String str2 = (String) obj2;
                tk1.f16166a.getClass();
                if (!v74.m10604R0((String) obj, "local-", false) || v74.m10604R0(str2, "local-", false)) {
                    return;
                }
                xd4.m11264f(true, new tu1(uu1.this, str2, null));
            }
        }

        @Override // p000.ep1
        /* JADX INFO: renamed from: p */
        public final void mo3434p(fm2 fm2Var, String str) {
            ((lq1) fm2Var).getClass();
            str.getClass();
            uu1.this.f17232W = null;
            uu1.this.f17233X = null;
        }
    }

    public uu1(ck1 ck1Var, cp1 cp1Var, wl1 wl1Var, g60 g60Var, yp1 yp1Var, mq1 mq1Var, kp1 kp1Var, eo1 eo1Var, yv1 yv1Var, ul1 ul1Var, vl1 vl1Var, ll1 ll1Var, np1 np1Var, ml4 ml4Var, ml1 ml1Var, ol1 ol1Var, zl1 zl1Var, mp1 mp1Var, lk1 lk1Var, a42 a42Var, rq1 rq1Var) {
        ck1Var.getClass();
        cp1Var.getClass();
        wl1Var.getClass();
        g60Var.getClass();
        yp1Var.getClass();
        mq1Var.getClass();
        kp1Var.getClass();
        eo1Var.getClass();
        yv1Var.getClass();
        ul1Var.getClass();
        vl1Var.getClass();
        ll1Var.getClass();
        np1Var.getClass();
        ml4Var.getClass();
        ml1Var.getClass();
        ol1Var.getClass();
        zl1Var.getClass();
        mp1Var.getClass();
        lk1Var.getClass();
        a42Var.getClass();
        rq1Var.getClass();
        this.f17236a = ck1Var;
        this.f17238b = cp1Var;
        this.f17239c = wl1Var;
        this.f17240d = g60Var;
        this.f17241e = yp1Var;
        this.f17242f = mq1Var;
        this.f17243v = kp1Var;
        this.f17244w = eo1Var;
        this.f17245x = yv1Var;
        this.f17246y = ul1Var;
        this.f17247z = vl1Var;
        this.f17210A = ll1Var;
        this.f17211B = np1Var;
        this.f17212C = ml4Var;
        this.f17213D = ml1Var;
        this.f17214E = ol1Var;
        this.f17215F = zl1Var;
        this.f17216G = mp1Var;
        this.f17217H = lk1Var;
        this.f17218I = a42Var;
        this.f17219J = rq1Var;
        this.f17220K = new qt0();
        this.f17221L = new qt0();
        this.f17222M = new ArrayList();
        this.f17223N = new LinkedHashSet();
        this.f17224O = new LinkedHashSet();
        this.f17225P = new LinkedHashSet();
        this.f17226Q = new LinkedHashSet();
        this.f17227R = new ArrayList();
        this.f17228S = new fr2();
        this.f17229T = new ArrayList();
        this.f17230U = new fr2();
        Set setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        setSynchronizedSet.getClass();
        this.f17235Z = setSynchronizedSet;
        this.f17237a0 = new C2889a();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: A */
    public static final Object m10440A(uu1 uu1Var, at1 at1Var, jt1 jt1Var, z80 z80Var) {
        su1 su1Var;
        String strM10665r;
        LinkedHashSet linkedHashSet = uu1Var.f17225P;
        if (z80Var instanceof su1) {
            su1Var = (su1) z80Var;
            int i = su1Var.f15704e;
            if ((i & Integer.MIN_VALUE) != 0) {
                su1Var.f15704e = i - Integer.MIN_VALUE;
            } else {
                su1Var = new su1(uu1Var, z80Var);
            }
        } else {
            su1Var = new su1(uu1Var, z80Var);
        }
        su1 su1Var2 = su1Var;
        Object obj = su1Var2.f15702c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = su1Var2.f15704e;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            ys1 ys1Var = ys1.f19985a;
            zl1 zl1Var = uu1Var.f17215F;
            ys1Var.getClass();
            String strM11739a = ys1.m11739a(at1Var, zl1Var);
            if (strM11739a == null) {
                return Unit.INSTANCE;
            }
            String str = jt1Var.f8693a;
            strM10665r = vc4.m10665r(new StringBuilder(), at1Var.f1080a, str);
            if (linkedHashSet.contains(strM10665r)) {
                String strM7632h = n32.m7632h("InAppMessagesManager: Already sent page impression for id: ", str);
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.VERBOSE, strM7632h, null);
                return Unit.INSTANCE;
            }
            linkedHashSet.add(strM10665r);
            try {
                ll1 ll1Var = uu1Var.f17210A;
                String appId = ((e60) uu1Var.f17240d.m10556a()).getAppId();
                String strM6356a = ((j84) ((a94) uu1Var.f17243v).f169e.m10336a()).m6356a();
                String str2 = at1Var.f1080a;
                su1Var2.f15700a = uu1Var;
                su1Var2.f15701b = strM10665r;
                su1Var2.f15704e = 1;
                if (((qs1) ll1Var).m9359l(appId, strM6356a, strM11739a, str2, str, su1Var2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (C2924vm unused) {
                uu1Var.f17225P.remove(strM10665r);
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str3 = su1Var2.f15701b;
            uu1 uu1Var2 = su1Var2.f15700a;
            try {
                AbstractC2425a.m6890b(obj);
                strM10665r = str3;
                uu1Var = uu1Var2;
            } catch (C2924vm unused2) {
                strM10665r = str3;
                uu1Var = uu1Var2;
                uu1Var.f17225P.remove(strM10665r);
            }
        }
        ul1 ul1Var = uu1Var.f17246y;
        ((jf3) ((qv1) ul1Var).f14414a).m6472c("OneSignal", "PREFS_OS_PAGE_IMPRESSIONED_IAMS", uu1Var.f17225P);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: t */
    public static final Object m10441t(uu1 uu1Var, at1 at1Var, ArrayList arrayList, pa4 pa4Var) {
        uu1Var.getClass();
        if (arrayList.isEmpty()) {
            return Unit.INSTANCE;
        }
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "InAppMessagesManager.beginProcessingPrompts: IAM showing prompts from IAM: " + at1Var, null);
        ((rs1) uu1Var.f17213D).m9643a();
        Object objM10456K = uu1Var.m10456K(at1Var, arrayList, pa4Var);
        return objM10456K == vz1.getCOROUTINE_SUSPENDED() ? objM10456K : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0155  */
    /* JADX WARN: Code duplicated, block: B:62:0x0165 A[Catch: all -> 0x01bb, TryCatch #1 {all -> 0x01bb, blocks: (B:60:0x015d, B:62:0x0165, B:63:0x0180, B:65:0x0186, B:68:0x01a0, B:71:0x01bd, B:72:0x01c2), top: B:88:0x015d }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0186 A[Catch: all -> 0x01bb, TryCatch #1 {all -> 0x01bb, blocks: (B:60:0x015d, B:62:0x0165, B:63:0x0180, B:65:0x0186, B:68:0x01a0, B:71:0x01bd, B:72:0x01c2), top: B:88:0x015d }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:88:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0130, code lost:
    
        if (r1 == r3) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x014d, code lost:
    
        if (r1 == r3) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01d0, code lost:
    
        if (r0.m10448C(r9) == r3) goto L76;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x0165, please report this as an issue */
    /* JADX INFO: renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m10442u(p000.uu1 r20, p000.yr3 r21, p000.z80 r22) {
        /*
            Method dump skipped, instruction units count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.uu1.m10442u(uu1, yr3, z80):java.lang.Object");
    }

    /* JADX INFO: renamed from: v */
    public static final void m10443v(uu1 uu1Var, dt1 dt1Var) {
        ck1 ck1Var = uu1Var.f17236a;
        String str = dt1Var.f3894d;
        if (str == null || str.length() <= 0) {
            return;
        }
        bt1 bt1Var = dt1Var.f3893c;
        if (bt1Var != bt1.BROWSER) {
            if (bt1Var == bt1.IN_APP_WEBVIEW) {
                p33 p33Var = p33.f13108a;
                Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var).f3046e;
                context.getClass();
                p33Var.getClass();
                le0.m7184a(context, "com.android.chrome", new p33.C2641a(str, true, context));
                return;
            }
            return;
        }
        AndroidUtils androidUtils = AndroidUtils.f3031a;
        Context context2 = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var).f3046e;
        context2.getClass();
        androidUtils.getClass();
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = nz1.m7911j(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        Uri uri = Uri.parse(str.subSequence(i, length + 1).toString());
        uri.getClass();
        context2.startActivity(AndroidUtils.m2599i(uri));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX INFO: renamed from: w */
    public static final Object m10444w(uu1 uu1Var, String str, ArrayList arrayList, z80 z80Var) {
        pu1 pu1Var;
        uu1 uu1Var2;
        Iterator it;
        uu1Var.getClass();
        if (z80Var instanceof pu1) {
            pu1Var = (pu1) z80Var;
            int i = pu1Var.f13689e;
            if ((i & Integer.MIN_VALUE) != 0) {
                pu1Var.f13689e = i - Integer.MIN_VALUE;
            } else {
                pu1Var = new pu1(uu1Var, z80Var);
            }
        } else {
            pu1Var = new pu1(uu1Var, z80Var);
        }
        Object obj = pu1Var.f13687c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = pu1Var.f13689e;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            ((ow1) uu1Var.f17239c).m8711h(str);
            uu1Var2 = uu1Var;
            it = arrayList.iterator();
        } else {
            if (i2 != 1 && i2 != 2 && i2 != 3) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = pu1Var.f13686b;
            uu1 uu1Var3 = pu1Var.f13685a;
            AbstractC2425a.m6890b(obj);
            uu1Var2 = uu1Var3;
        }
        while (it.hasNext()) {
            it1 it1Var = (it1) it.next();
            String str2 = it1Var.f7522a;
            if (it1Var.f7524c) {
                eo1 eo1Var = uu1Var2.f17244w;
                pu1Var.f13685a = uu1Var2;
                pu1Var.f13686b = it;
                pu1Var.f13689e = 1;
                r73 r73Var = (r73) eo1Var;
                if (r73Var.m9476h(str2, ((ow1) r73Var.f14635a).m8709d(), pu1Var) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                float f = it1Var.f7523b;
                if (f > 0.0f) {
                    eo1 eo1Var2 = uu1Var2.f17244w;
                    pu1Var.f13685a = uu1Var2;
                    pu1Var.f13686b = it;
                    pu1Var.f13689e = 2;
                    r73 r73Var2 = (r73) eo1Var2;
                    if (r73Var2.m9474d(str2, f, 0L, ((ow1) r73Var2.f14635a).m8709d(), pu1Var) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    eo1 eo1Var3 = uu1Var2.f17244w;
                    pu1Var.f13685a = uu1Var2;
                    pu1Var.f13686b = it;
                    pu1Var.f13689e = 3;
                    r73 r73Var3 = (r73) eo1Var3;
                    if (r73Var3.m9474d(str2, 0.0f, 0L, ((ow1) r73Var3.f14635a).m8709d(), pu1Var) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: x */
    public static final Object m10445x(uu1 uu1Var, at1 at1Var, dt1 dt1Var, pa4 pa4Var) {
        qt0 qt0Var = uu1Var.f17221L;
        if (!h10.m4393w0(qt0Var.f14378a)) {
            return Unit.INSTANCE;
        }
        ((ow1) uu1Var.f17239c).m8711h(at1Var.f1080a);
        Object objM11266h = xd4.m11266h(new pt0(qt0Var, new qu1(new ct1(at1Var, dt1Var), null), null), pa4Var);
        return objM11266h == vz1.getCOROUTINE_SUSPENDED() ? objM11266h : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: y */
    public static final Object m10446y(uu1 uu1Var, at1 at1Var, dt1 dt1Var, z80 z80Var) {
        ru1 ru1Var;
        String str;
        LinkedHashSet linkedHashSet = uu1Var.f17226Q;
        if (z80Var instanceof ru1) {
            ru1Var = (ru1) z80Var;
            int i = ru1Var.f15021f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ru1Var.f15021f = i - Integer.MIN_VALUE;
            } else {
                ru1Var = new ru1(uu1Var, z80Var);
            }
        } else {
            ru1Var = new ru1(uu1Var, z80Var);
        }
        ru1 ru1Var2 = ru1Var;
        Object obj = ru1Var2.f15019d;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = ru1Var2.f15021f;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            ys1 ys1Var = ys1.f19985a;
            zl1 zl1Var = uu1Var.f17215F;
            ys1Var.getClass();
            String strM11739a = ys1.m11739a(at1Var, zl1Var);
            Set set = at1Var.f1083d;
            if (strM11739a == null) {
                return Unit.INSTANCE;
            }
            str = dt1Var.f3891a;
            if ((!at1Var.f1084e.f15003f || str == null || set.contains(str)) && h10.m4394x0(linkedHashSet, str)) {
                return Unit.INSTANCE;
            }
            if (str != null) {
                linkedHashSet.add(str);
                set.add(str);
            }
            try {
                ll1 ll1Var = uu1Var.f17210A;
                String appId = ((e60) uu1Var.f17240d.m10556a()).getAppId();
                String strM6356a = ((j84) ((a94) uu1Var.f17243v).f169e.m10336a()).m6356a();
                String str2 = at1Var.f1080a;
                boolean z = dt1Var.f3898h;
                ru1Var2.f15016a = uu1Var;
                ru1Var2.f15017b = at1Var;
                ru1Var2.f15018c = str;
                ru1Var2.f15021f = 1;
                if (((qs1) ll1Var).m9357j(appId, strM6356a, strM11739a, str2, str, z, ru1Var2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (C2924vm unused) {
                LinkedHashSet linkedHashSet2 = uu1Var.f17226Q;
                im4.m4982a(linkedHashSet2);
                linkedHashSet2.remove(str);
                if (str != null) {
                    at1Var.getClass();
                    at1Var.f1083d.remove(str);
                }
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str3 = ru1Var2.f15018c;
            at1Var = ru1Var2.f15017b;
            uu1 uu1Var2 = ru1Var2.f15016a;
            try {
                AbstractC2425a.m6890b(obj);
                str = str3;
                uu1Var = uu1Var2;
            } catch (C2924vm unused2) {
                str = str3;
                uu1Var = uu1Var2;
                LinkedHashSet linkedHashSet3 = uu1Var.f17226Q;
                im4.m4982a(linkedHashSet3);
                linkedHashSet3.remove(str);
                if (str != null) {
                    at1Var.getClass();
                    at1Var.f1083d.remove(str);
                }
            }
        }
        ul1 ul1Var = uu1Var.f17246y;
        ((jf3) ((qv1) ul1Var).f14414a).m6472c("OneSignal", "PREFS_OS_CLICKED_CLICK_IDS_IAMS", uu1Var.f17226Q);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b7 A[Catch: all -> 0x00bd, TryCatch #0 {all -> 0x00bd, blocks: (B:33:0x009c, B:35:0x00b7, B:45:0x00eb, B:38:0x00c0, B:40:0x00c6, B:41:0x00cc, B:43:0x00d0, B:44:0x00d6), top: B:70:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c0 A[Catch: all -> 0x00bd, TryCatch #0 {all -> 0x00bd, blocks: (B:33:0x009c, B:35:0x00b7, B:45:0x00eb, B:38:0x00c0, B:40:0x00c6, B:41:0x00cc, B:43:0x00d0, B:44:0x00d6), top: B:70:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c6 A[Catch: all -> 0x00bd, TryCatch #0 {all -> 0x00bd, blocks: (B:33:0x009c, B:35:0x00b7, B:45:0x00eb, B:38:0x00c0, B:40:0x00c6, B:41:0x00cc, B:43:0x00d0, B:44:0x00d6), top: B:70:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00cc A[Catch: all -> 0x00bd, TryCatch #0 {all -> 0x00bd, blocks: (B:33:0x009c, B:35:0x00b7, B:45:0x00eb, B:38:0x00c0, B:40:0x00c6, B:41:0x00cc, B:43:0x00d0, B:44:0x00d6), top: B:70:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0 A[Catch: all -> 0x00bd, TryCatch #0 {all -> 0x00bd, blocks: (B:33:0x009c, B:35:0x00b7, B:45:0x00eb, B:38:0x00c0, B:40:0x00c6, B:41:0x00cc, B:43:0x00d0, B:44:0x00d6), top: B:70:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d6 A[Catch: all -> 0x00bd, TryCatch #0 {all -> 0x00bd, blocks: (B:33:0x009c, B:35:0x00b7, B:45:0x00eb, B:38:0x00c0, B:40:0x00c6, B:41:0x00cc, B:43:0x00d0, B:44:0x00d6), top: B:70:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:51:0x0109  */
    /* JADX WARN: Code duplicated, block: B:54:0x010e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0129  */
    /* JADX WARN: Code duplicated, block: B:61:0x0131  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0123, code lost:
    
        if (r0.m10454I((p000.at1) r13, r1) == r2) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0150, code lost:
    
        if (r0.m10451F((p000.at1) r13, true, r1) == r2) goto L63;
     */
    /* JADX INFO: renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m10447B(p000.z80 r14) {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.uu1.m10447B(z80):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: C */
    public final Object m10448C(z80 z80Var) {
        ku1 ku1Var;
        uu1 uu1Var;
        Iterator it;
        if (z80Var instanceof ku1) {
            ku1Var = (ku1) z80Var;
            int i = ku1Var.f9467e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ku1Var.f9467e = i - Integer.MIN_VALUE;
            } else {
                ku1Var = new ku1(this, z80Var);
            }
        } else {
            ku1Var = new ku1(this, z80Var);
        }
        Object obj = ku1Var.f9465c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = ku1Var.f9467e;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, "InAppMessagesManager.evaluateInAppMessages()", null);
            ArrayList arrayList = new ArrayList();
            synchronized (this.f17222M) {
                try {
                    for (at1 at1Var : this.f17222M) {
                        if (((kl4) this.f17211B).m6867a(at1Var)) {
                            m10455J(at1Var);
                            if (!this.f17223N.contains(at1Var.f1080a)) {
                                Date date = at1Var.f1089j;
                                if (!(date == null ? false : date.before(new Date()))) {
                                    arrayList.add(at1Var);
                                }
                            }
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it2 = arrayList.iterator();
            uu1Var = this;
            it = it2;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = ku1Var.f9464b;
            uu1 uu1Var2 = ku1Var.f9463a;
            AbstractC2425a.m6890b(obj);
            uu1Var = uu1Var2;
        }
        while (it.hasNext()) {
            at1 at1Var2 = (at1) it.next();
            ku1Var.f9463a = uu1Var;
            ku1Var.f9464b = it;
            ku1Var.f9467e = 1;
            if (uu1Var.m10454I(at1Var2, ku1Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: D */
    public final Object m10449D(String str, String str2, yr3 yr3Var, nu1 nu1Var, z80 z80Var) {
        lu1 lu1Var;
        boolean zM9628a;
        yr3 yr3Var2;
        uu1 uu1Var;
        boolean z;
        String str3;
        if (z80Var instanceof lu1) {
            lu1Var = (lu1) z80Var;
            int i = lu1Var.f10189f;
            if ((i & Integer.MIN_VALUE) != 0) {
                lu1Var.f10189f = i - Integer.MIN_VALUE;
            } else {
                lu1Var = new lu1(this, z80Var);
            }
        } else {
            lu1Var = new lu1(this, z80Var);
        }
        lu1 lu1Var2 = lu1Var;
        Object objM9356g = lu1Var2.f10187d;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = lu1Var2.f10189f;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM9356g);
            zM9628a = this.f17219J.m9628a();
            String externalId = ((lq1) this.f17242f.m10556a()).getExternalId();
            nl4 nl4Var = (!zM9628a || externalId == null) ? new nl4("onesignal_id", ((lq1) this.f17242f.m10556a()).getOnesignalId(), null) : new nl4("external_id", externalId, this.f17218I.m159b(externalId));
            String str4 = (String) nl4Var.f11262a;
            String str5 = (String) nl4Var.f11263b;
            String str6 = (String) nl4Var.f11264c;
            if (!zM9628a || externalId == null) {
                yr3Var2 = yr3Var;
            } else {
                this.f17232W = externalId;
                yr3Var2 = yr3Var;
                this.f17233X = yr3Var2;
            }
            try {
                ll1 ll1Var = this.f17210A;
                lu1Var2.f10184a = this;
                lu1Var2.f10185b = externalId;
                lu1Var2.f10186c = zM9628a;
                lu1Var2.f10189f = 1;
                objM9356g = ((qs1) ll1Var).m9356g(str, str4, str5, str2, yr3Var2, nu1Var, str6, lu1Var2);
                if (objM9356g == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str3 = externalId;
                List list = (List) objM9356g;
                this.f17232W = null;
                this.f17233X = null;
                return list;
            } catch (C2924vm e) {
                e = e;
                uu1Var = this;
                z = zM9628a;
                str3 = externalId;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = lu1Var2.f10186c;
            str3 = lu1Var2.f10185b;
            uu1Var = lu1Var2.f10184a;
            try {
                AbstractC2425a.m6890b(objM9356g);
                zM9628a = z;
                this = uu1Var;
                try {
                    List list2 = (List) objM9356g;
                    this.f17232W = null;
                    this.f17233X = null;
                    return list2;
                } catch (C2924vm e2) {
                    e = e2;
                    uu1Var = this;
                    z = zM9628a;
                }
            } catch (C2924vm e3) {
                e = e3;
            }
        }
        if (!z || str3 == null) {
            qd2.m9189d("InAppMessagesManager: IAM fetch returned " + e.f17760a + ": " + e.f17761b);
        } else {
            String str7 = "InAppMessagesManager: IAM fetch returned " + e.f17760a + ", awaiting JWT refresh for " + str3;
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.INFO, str7, null);
            uu1Var.f17231V = null;
        }
        return null;
    }

    /* JADX INFO: renamed from: E */
    public final void m10450E(List list, boolean z) {
        synchronized (this.f17222M) {
            try {
                for (at1 at1Var : this.f17222M) {
                    boolean zContains = this.f17229T.contains(at1Var);
                    boolean zM6868e = ((kl4) this.f17211B).m6868e(at1Var, list);
                    boolean zM6869f = ((kl4) this.f17211B).m6869f(at1Var);
                    if (!at1Var.f1087h && zContains && (zM6868e || (z && zM6869f))) {
                        qd2 qd2Var = qd2.f14085a;
                        qd2.m9188c(gc2.DEBUG, "InAppMessagesManager.makeRedisplayMessagesAvailableWithTriggers: Trigger changed for message: " + at1Var, null);
                        at1Var.f1087h = true;
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007a, code lost:
    
        if (m10453H(r9, r0) == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e2, code lost:
    
        if (r8.m10447B(r0) == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f7, code lost:
    
        if (r8.m10448C(r0) == r1) goto L42;
     */
    /* JADX INFO: renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m10451F(p000.at1 r9, boolean r10, p000.z80 r11) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.uu1.m10451F(at1, boolean, z80):java.lang.Object");
    }

    /* JADX INFO: renamed from: G */
    public final void m10452G(String str) {
        str.getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "InAppMessagesManager.onTriggerChanged(newTriggerKey: " + str + ')', null);
        m10450E(jd1.m6413S(str), true);
        xd4.m11264f(false, new gv1(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: H */
    public final Object m10453H(at1 at1Var, z80 z80Var) throws Throwable {
        lv1 lv1Var;
        if (z80Var instanceof lv1) {
            lv1Var = (lv1) z80Var;
            int i = lv1Var.f10208e;
            if ((i & Integer.MIN_VALUE) != 0) {
                lv1Var.f10208e = i - Integer.MIN_VALUE;
            } else {
                lv1Var = new lv1(this, z80Var);
            }
        } else {
            lv1Var = new lv1(this, z80Var);
        }
        Object obj = lv1Var.f10206c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = lv1Var.f10208e;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            rt1 rt1Var = at1Var.f1084e;
            rt1Var.f14999b = jCurrentTimeMillis;
            rt1Var.f15000c++;
            at1Var.f1087h = false;
            at1Var.f1086g = true;
            lv1Var.f10204a = this;
            lv1Var.f10205b = at1Var;
            lv1Var.f10208e = 1;
            rv1 rv1Var = (rv1) this.f17247z;
            ContentValues contentValues = new ContentValues();
            contentValues.put("message_id", at1Var.f1080a);
            rt1 rt1Var2 = at1Var.f1084e;
            contentValues.put("display_quantity", new Integer(rt1Var2.f15000c));
            contentValues.put("last_display", new Long(rt1Var2.f14999b));
            contentValues.put("click_ids", at1Var.f1083d.toString());
            contentValues.put("displayed_in_session", Boolean.valueOf(at1Var.f1086g));
            kj0 kj0Var = in0.f7320a;
            Object objM11678K = ym4.m11678K(cj0.f2297b, new xv1(rv1Var, contentValues, at1Var, null), lv1Var);
            if (objM11678K != vz1.getCOROUTINE_SUSPENDED()) {
                objM11678K = Unit.INSTANCE;
            }
            if (objM11678K == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            at1Var = lv1Var.f10205b;
            this = lv1Var.f10204a;
            AbstractC2425a.m6890b(obj);
        }
        ul1 ul1Var = this.f17246y;
        ArrayList arrayList = this.f17229T;
        ((jf3) ((qv1) ul1Var).f14414a).m6472c("OneSignal", "PREFS_OS_IAM_LAST_DISMISSED_TIME", this.f17245x.f20034c);
        int iIndexOf = arrayList.indexOf(at1Var);
        if (iIndexOf != -1) {
            arrayList.set(iIndexOf, at1Var);
        } else {
            arrayList.add(at1Var);
        }
        qd2.m9188c(gc2.DEBUG, "InAppMessagesManager.persistInAppMessage: " + at1Var + " with msg array data: " + arrayList, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009d, code lost:
    
        if (r7.m10447B(r1) == r2) goto L29;
     */
    /* JADX INFO: renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m10454I(p000.at1 r8, p000.z80 r9) {
        /*
            r7 = this;
            java.lang.String r0 = "InAppMessagesManager.queueMessageForDisplay: In app message with id: "
            boolean r1 = r9 instanceof p000.mv1
            if (r1 == 0) goto L15
            r1 = r9
            mv1 r1 = (p000.mv1) r1
            int r2 = r1.f10824f
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f10824f = r2
            goto L1a
        L15:
            mv1 r1 = new mv1
            r1.<init>(r7, r9)
        L1a:
            java.lang.Object r9 = r1.f10822d
            java.lang.Object r2 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r3 = r1.f10824f
            r4 = 1
            r5 = 2
            r6 = 0
            if (r3 == 0) goto L42
            if (r3 == r4) goto L36
            if (r3 != r5) goto L30
            kotlin.AbstractC2425a.m6890b(r9)
            goto La0
        L30:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r7)
            return r6
        L36:
            fr2 r7 = r1.f10821c
            at1 r8 = r1.f10820b
            uu1 r3 = r1.f10819a
            kotlin.AbstractC2425a.m6890b(r9)
            r9 = r7
            r7 = r3
            goto L56
        L42:
            kotlin.AbstractC2425a.m6890b(r9)
            r1.f10819a = r7
            r1.f10820b = r8
            fr2 r9 = r7.f17228S
            r1.f10821c = r9
            r1.f10824f = r4
            java.lang.Object r3 = r9.m3855d(r1)
            if (r3 != r2) goto L56
            goto L9f
        L56:
            java.util.ArrayList r3 = r7.f17227R     // Catch: java.lang.Throwable -> L8a
            boolean r3 = r3.contains(r8)     // Catch: java.lang.Throwable -> L8a
            if (r3 != 0) goto L8c
            yv1 r3 = r7.f17245x     // Catch: java.lang.Throwable -> L8a
            java.lang.String r3 = r3.f20033b     // Catch: java.lang.Throwable -> L8a
            java.lang.String r4 = r8.f1080a     // Catch: java.lang.Throwable -> L8a
            boolean r3 = p000.nz1.m7903b(r3, r4)     // Catch: java.lang.Throwable -> L8a
            if (r3 != 0) goto L8c
            java.util.ArrayList r3 = r7.f17227R     // Catch: java.lang.Throwable -> L8a
            r3.add(r8)     // Catch: java.lang.Throwable -> L8a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8a
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r8 = r8.f1080a     // Catch: java.lang.Throwable -> L8a
            r3.append(r8)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r8 = ", added to the queue"
            r3.append(r8)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r8 = r3.toString()     // Catch: java.lang.Throwable -> L8a
            qd2 r0 = p000.qd2.f14085a     // Catch: java.lang.Throwable -> L8a
            gc2 r0 = p000.gc2.DEBUG     // Catch: java.lang.Throwable -> L8a
            p000.qd2.m9188c(r0, r8, r6)     // Catch: java.lang.Throwable -> L8a
            goto L8c
        L8a:
            r7 = move-exception
            goto La3
        L8c:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8a
            r9.m3857f(r6)
            r1.f10819a = r6
            r1.f10820b = r6
            r1.f10821c = r6
            r1.f10824f = r5
            java.lang.Object r7 = r7.m10447B(r1)
            if (r7 != r2) goto La0
        L9f:
            return r2
        La0:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        La3:
            r9.m3857f(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.uu1.m10454I(at1, z80):java.lang.Object");
    }

    /* JADX INFO: renamed from: J */
    public final void m10455J(at1 at1Var) {
        boolean z;
        String str = at1Var.f1080a;
        rt1 rt1Var = at1Var.f1084e;
        LinkedHashSet linkedHashSet = this.f17223N;
        boolean zContains = linkedHashSet.contains(str);
        ArrayList arrayList = this.f17229T;
        int iIndexOf = arrayList.indexOf(at1Var);
        if (!zContains || iIndexOf == -1) {
            return;
        }
        at1 at1Var2 = (at1) arrayList.get(iIndexOf);
        rt1 rt1Var2 = at1Var2.f1084e;
        rt1Var.getClass();
        rt1Var2.getClass();
        rt1Var.f14999b = rt1Var2.f14999b;
        rt1Var.f15000c = rt1Var2.f15000c;
        at1Var.f1086g = at1Var2.f1086g;
        boolean zM6869f = ((kl4) this.f17211B).m6869f(at1Var);
        boolean z2 = at1Var.f1086g;
        if (zM6869f) {
            z = !z2;
        } else {
            z = at1Var.f1087h || (!z2 && at1Var.f1082c.isEmpty());
        }
        qd2 qd2Var = qd2.f14085a;
        gc2 gc2Var = gc2.DEBUG;
        qd2.m9188c(gc2Var, "InAppMessagesManager.setDataForRedisplay: " + at1Var + " triggerHasChanged: " + z, null);
        if (z) {
            long j = rt1Var.f15002e;
            if (rt1Var.f14999b >= 0) {
                ((se4) rt1Var.f14998a).getClass();
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                long j2 = jCurrentTimeMillis - rt1Var.f14999b;
                qd2.m9188c(gc2Var, "OSInAppMessage lastDisplayTime: " + rt1Var.f14999b + " currentTimeInSeconds: " + jCurrentTimeMillis + " diffInSeconds: " + j2 + " displayDelay: " + j, null);
                if (j2 < j) {
                    gc2Var = gc2Var;
                    return;
                }
            }
            gc2Var = gc2Var;
            boolean z3 = rt1Var.f15000c < rt1Var.f15001d;
            qd2.m9188c(gc2Var, "OSInAppMessage shouldDisplayAgain: " + z3, null);
            if (z3) {
                qd2.m9188c(gc2Var, "InAppMessagesManager.setDataForRedisplay message available for redisplay: " + str, null);
                linkedHashSet.remove(str);
                this.f17224O.remove(str);
                LinkedHashSet linkedHashSet2 = this.f17225P;
                linkedHashSet2.clear();
                ((jf3) ((qv1) this.f17246y).f14414a).m6472c("OneSignal", "PREFS_OS_PAGE_IMPRESSIONED_IAMS", linkedHashSet2);
                at1Var.f1083d.clear();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:25:0x0099  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:42:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[LOOP:0: B:18:0x0050->B:44:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0099 -> B:16:0x0042). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: K */
    public final java.lang.Object m10456K(p000.at1 r10, java.util.List r11, p000.z80 r12) {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.uu1.m10456K(at1, java.util.List, z80):java.lang.Object");
    }

    @Override // p000.tl1
    /* JADX INFO: renamed from: a */
    public final void mo404a(rl1 rl1Var) {
        rl1Var.getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "InAppMessagesManager.removeLifecycleListener(listener: " + rl1Var + ')', null);
        this.f17220K.m9400e(rl1Var);
    }

    @Override // p000.ep1
    /* JADX INFO: renamed from: b */
    public final void mo3433b(gm2 gm2Var, String str) {
        gm2Var.getClass();
        str.getClass();
        if (gm2Var.f6023c.equals("appId")) {
            xd4.m11264f(true, new ou1(this, null));
        }
    }

    @Override // p000.tl1
    /* JADX INFO: renamed from: c */
    public final void mo405c(Map map) {
        map.getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "InAppMessagesManager.addTriggers(triggers: " + map + ')', null);
        if (im4.m4994m("addTriggers", map, true)) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            StringBuilder sb = new StringBuilder("InAppMessagesManager.addTrigger(key: ");
            sb.append(str);
            sb.append(", value: ");
            qd2.m9188c(gc2.DEBUG, ba0.m1379r(sb, str2, ')'), null);
            if (!im4.m4997p(str, "addTrigger: key")) {
                synchronized (this.f17235Z) {
                    try {
                        if (!this.f17234Y) {
                            qd2.m9188c(gc2.VERBOSE, "InAppMessagesManager: Tracking trigger added early on cold start: ".concat(str), null);
                            this.f17235Z.add(str);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ll4 ll4Var = (ll4) this.f17212C.m7276f(str);
                if (ll4Var != null) {
                    fm2.m3683t(ll4Var, "value", str2, 4);
                } else {
                    ll4 ll4Var2 = new ll4();
                    fm2.m3679E(ll4Var2, TtmlNode.ATTR_ID, str, 12);
                    fm2.m3679E(ll4Var2, Constants.KEY, str, 12);
                    fm2.m3683t(ll4Var2, "value", str2, 4);
                    this.f17212C.m7273a(ll4Var2, "NORMAL");
                }
            }
        }
    }

    @Override // p000.tl1
    /* JADX INFO: renamed from: d */
    public final void mo406d(ql1 ql1Var) {
        ql1Var.getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "InAppMessagesManager.removeClickListener(listener: " + ql1Var + ')', null);
        this.f17221L.m9400e(ql1Var);
    }

    @Override // p000.tl1
    /* JADX INFO: renamed from: g */
    public final void mo407g(boolean z) {
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "InAppMessagesManager.setPaused(value: " + z + ')', null);
        yv1 yv1Var = this.f17245x;
        boolean z2 = yv1Var.f20032a;
        yv1Var.f20032a = z;
        if (z && yv1Var.f20033b != null) {
            xd4.m11265g(new iv1(this, null));
        }
        if (!z2 || z) {
            return;
        }
        xd4.m11264f(false, new kv1(this, null));
    }

    @Override // p000.jp1
    /* JADX INFO: renamed from: h */
    public final void mo4967h(hp1 hp1Var, gm2 gm2Var) {
        hp1Var.getClass();
        gm2Var.getClass();
        if ((hp1Var instanceof po1) && gm2Var.f6022b.equals(TtmlNode.ATTR_ID)) {
            xd4.m11264f(true, new ou1(this, null));
        }
    }

    @Override // p000.tl1
    /* JADX INFO: renamed from: i */
    public final void mo408i() {
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "InAppMessagesManager.clearTriggers()", null);
        synchronized (this.f17235Z) {
            try {
                if (!this.f17234Y) {
                    this.f17235Z.clear();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f17212C.m7275e("NORMAL");
    }

    @Override // p000.tl1
    /* JADX INFO: renamed from: j */
    public final void mo409j(Collection collection) {
        collection.getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "InAppMessagesManager.removeTriggers(keys: " + collection + ')', null);
        if (im4.m4998q("removeTriggers: key", collection)) {
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            mo410n((String) it.next());
        }
    }

    @Override // p000.jp1
    /* JADX INFO: renamed from: k */
    public final void mo4968k(hp1 hp1Var) {
        hp1Var.getClass();
    }

    @Override // p000.jp1
    /* JADX INFO: renamed from: l */
    public final void mo4969l(hp1 hp1Var) {
        hp1Var.getClass();
    }

    @Override // p000.ap1
    /* JADX INFO: renamed from: m */
    public final void mo243m() {
        Iterator it = this.f17229T.iterator();
        while (it.hasNext()) {
            ((at1) it.next()).f1086g = false;
        }
        xd4.m11264f(true, new ou1(this, null));
    }

    @Override // p000.tl1
    /* JADX INFO: renamed from: n */
    public final void mo410n(String str) {
        str.getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "InAppMessagesManager.removeTrigger(key: " + str + ')', null);
        if (im4.m4997p(str, "removeTrigger: key")) {
            return;
        }
        synchronized (this.f17235Z) {
            try {
                if (!this.f17234Y) {
                    this.f17235Z.remove(str);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f17212C.m7280l(str, "NORMAL");
    }

    @Override // p000.ep1
    /* JADX INFO: renamed from: p */
    public final void mo3434p(fm2 fm2Var, String str) {
        ((e60) fm2Var).getClass();
        str.getClass();
        xd4.m11264f(true, new ou1(this, null));
    }

    @Override // p000.tl1
    /* JADX INFO: renamed from: q */
    public final void mo411q(rl1 rl1Var) {
        rl1Var.getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "InAppMessagesManager.addLifecycleListener(listener: " + rl1Var + ')', null);
        this.f17220K.mo237d(rl1Var);
    }

    @Override // p000.tl1
    /* JADX INFO: renamed from: r */
    public final void mo412r(ql1 ql1Var) {
        ql1Var.getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "InAppMessagesManager.addClickListener(listener: " + ql1Var + ')', null);
        this.f17221L.mo237d(ql1Var);
    }

    @Override // p000.tl1
    /* JADX INFO: renamed from: s */
    public final boolean mo413s() {
        return this.f17245x.f20032a;
    }

    @Override // p000.fp1
    public final void start() {
        lo1 lo1Var = ((qv1) this.f17246y).f14414a;
        Set setM6471b = ((jf3) lo1Var).m6471b("PREFS_OS_DISPLAYED_IAMS");
        if (setM6471b != null) {
            this.f17223N.addAll(setM6471b);
        }
        Long l = (Long) ((jf3) lo1Var).m6470a("OneSignal", "PREFS_OS_IAM_LAST_DISMISSED_TIME", Long.TYPE, null);
        if (l != null) {
            this.f17245x.f20034c = l;
        }
        ((a94) this.f17243v).mo237d(this);
        this.f17240d.f17448b.mo237d(this);
        ((qt0) this.f17214E).mo237d(this);
        ((kl4) this.f17211B).mo237d(this);
        ((kz3) this.f17238b).mo237d(this);
        ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f17236a).m2605b(this);
        C2889a c2889a = this.f17237a0;
        c2889a.getClass();
        this.f17242f.f17448b.mo237d(c2889a);
        this.f17218I.f74d.mo237d(this);
        xd4.m11264f(true, new pv1(this, null));
    }

    @Override // p000.ap1
    /* JADX INFO: renamed from: f */
    public final void mo239f() {
    }

    @Override // p000.bk1
    /* JADX INFO: renamed from: o */
    public final void mo324o() {
    }

    @Override // p000.ap1
    /* JADX INFO: renamed from: e */
    public final void mo238e(long j) {
    }

    @Override // p000.bk1
    /* JADX INFO: renamed from: z */
    public final void mo325z(boolean z) {
    }
}
