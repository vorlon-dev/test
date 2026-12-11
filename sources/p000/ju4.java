package p000;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Locale;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ju4 implements zj1 {
    public static final C2384a Companion = new C2384a(null);

    /* JADX INFO: renamed from: r */
    public static final int f8715r;

    /* JADX INFO: renamed from: a */
    public final at1 f8716a;

    /* JADX INFO: renamed from: b */
    public Activity f8717b;

    /* JADX INFO: renamed from: c */
    public final et1 f8718c;

    /* JADX INFO: renamed from: d */
    public final ol1 f8719d;

    /* JADX INFO: renamed from: e */
    public final ck1 f8720e;

    /* JADX INFO: renamed from: f */
    public final sl1 f8721f;

    /* JADX INFO: renamed from: g */
    public final fr2 f8722g;

    /* JADX INFO: renamed from: h */
    public volatile i13 f8723h;

    /* JADX INFO: renamed from: i */
    public volatile ut1 f8724i;

    /* JADX INFO: renamed from: j */
    public String f8725j;

    /* JADX INFO: renamed from: k */
    public volatile Integer f8726k;

    /* JADX INFO: renamed from: l */
    public final Object f8727l;

    /* JADX INFO: renamed from: m */
    public volatile boolean f8728m;

    /* JADX INFO: renamed from: n */
    public boolean f8729n;

    /* JADX INFO: renamed from: o */
    public boolean f8730o;

    /* JADX INFO: renamed from: p */
    public volatile boolean f8731p;

    /* JADX INFO: renamed from: q */
    public vs1 f8732q;

    /* JADX INFO: renamed from: ju4$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class C2385b {
        public C2385b() {
        }

        /* JADX INFO: renamed from: a */
        public final void m6599a(JSONObject jSONObject) throws JSONException {
            JSONObject jSONObject2 = jSONObject.getJSONObject(TtmlNode.TAG_BODY);
            jSONObject2.getClass();
            String strM4190D = gk5.m4190D(TtmlNode.ATTR_ID, jSONObject2);
            ju4.this.f8731p = jSONObject2.getBoolean("close");
            if (ju4.this.f8716a.f1090k) {
                dt1 dt1Var = new dt1(jSONObject2, ju4.this.f8721f);
                ju4 ju4Var = ju4.this;
                ((wj1) ju4Var.f8719d).m9398a(new qj1(ju4Var.f8716a, dt1Var));
            } else if (strM4190D != null) {
                dt1 dt1Var2 = new dt1(jSONObject2, ju4.this.f8721f);
                ju4 ju4Var2 = ju4.this;
                ((wj1) ju4Var2.f8719d).m9398a(new pj1(ju4Var2.f8716a, dt1Var2));
            }
            if (ju4.this.f8731p) {
                ju4 ju4Var3 = ju4.this;
                ju4Var3.getClass();
                xd4.m11264f(false, new lu4(ju4Var3, null));
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m6600b(JSONObject jSONObject) {
            boolean z;
            if (ju4.this.f8728m) {
                return;
            }
            EnumC2386c enumC2386cValueOf = EnumC2386c.FULL_SCREEN;
            try {
                if (jSONObject.has("displayLocation") && !nz1.m7903b(jSONObject.get("displayLocation"), "")) {
                    String strOptString = jSONObject.optString("displayLocation", "FULL_SCREEN");
                    strOptString.getClass();
                    Locale locale = Locale.getDefault();
                    locale.getClass();
                    String upperCase = strOptString.toUpperCase(locale);
                    upperCase.getClass();
                    enumC2386cValueOf = EnumC2386c.valueOf(upperCase);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            int iM6595g = -1;
            if (enumC2386cValueOf != EnumC2386c.FULL_SCREEN) {
                try {
                    ju4 ju4Var = ju4.this;
                    Activity activity = ju4Var.f8717b;
                    JSONObject jSONObject2 = jSONObject.getJSONObject("pageMetaData");
                    jSONObject2.getClass();
                    iM6595g = ju4Var.m6595g(activity, jSONObject2);
                } catch (JSONException unused) {
                }
            }
            try {
                z = jSONObject.getBoolean("dragToDismissDisabled");
            } catch (JSONException unused2) {
                z = false;
            }
            ju4 ju4Var2 = ju4.this;
            et1 et1Var = ju4Var2.f8718c;
            et1Var.f4574e = enumC2386cValueOf;
            et1Var.f4576g = iM6595g;
            synchronized (ju4Var2.f8727l) {
                if (ju4Var2.f8728m) {
                    return;
                }
                i13 i13Var = ju4Var2.f8723h;
                if (i13Var == null) {
                    return;
                }
                ju4Var2.f8726k = Integer.valueOf(ju4Var2.f8718c.f4576g);
                AndroidUtils androidUtils = AndroidUtils.f3031a;
                Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ju4Var2.f8720e).f3046e;
                context.getClass();
                androidUtils.getClass();
                ut1 ut1Var = new ut1(i13Var, ju4Var2.f8718c, z, AndroidUtils.m2592b(context, "com.onesignal.inAppMessageHideGrayOverlay"));
                ju4Var2.f8724i = ut1Var;
                ut1Var.f17185s = new nu4(ju4Var2, ju4Var2);
                Unit unit = Unit.INSTANCE;
                ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ju4Var2.f8720e).m2604a(ju4Var2);
                synchronized (ju4Var2.f8727l) {
                    if (ju4Var2.f8728m) {
                        ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ju4Var2.f8720e).f3042a.m9400e(ju4Var2);
                    }
                }
            }
        }

        @JavascriptInterface
        public final void postMessage(String str) {
            ut1 ut1Var;
            str.getClass();
            try {
                String strConcat = "OSJavaScriptInterface:postMessage: ".concat(str);
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.DEBUG, strConcat, null);
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("type");
                if (string != null) {
                    switch (string.hashCode()) {
                        case -1484226720:
                            if (string.equals("page_change")) {
                                jt1 jt1Var = new jt1(jSONObject);
                                ju4 ju4Var = ju4.this;
                                ((wj1) ju4Var.f8719d).m9398a(new rj1(ju4Var.f8716a, jt1Var));
                            }
                            break;
                        case -934437708:
                            string.equals("resize");
                            break;
                        case 42998156:
                            if (string.equals("rendering_complete")) {
                                m6600b(jSONObject);
                            }
                            break;
                        case 1851145598:
                            if (string.equals("action_taken") && (ut1Var = ju4.this.f8724i) != null && !ut1Var.f17182p) {
                                m6599a(jSONObject);
                            }
                            break;
                        default:
                            break;
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ju4$c[], still in use, count: 1, list:
  (r0v1 ju4$c[]) from 0x0030: CONSTRUCTOR (r0v1 ju4$c[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:49) call: hs0.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: ju4$c */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class EnumC2386c {
        TOP_BANNER,
        BOTTOM_BANNER,
        CENTER_MODAL,
        FULL_SCREEN;

        private static final /* synthetic */ gs0 $ENTRIES;

        static {
            $ENTRIES = new hs0(enumC2386cArr);
        }

        private EnumC2386c() {
            super(str, i);
        }

        public static EnumC2386c valueOf(String str) {
            return (EnumC2386c) Enum.valueOf(EnumC2386c.class, str);
        }

        public static EnumC2386c[] values() {
            return (EnumC2386c[]) $VALUES.clone();
        }
    }

    static {
        ct4.f3260a.getClass();
        f8715r = ct4.m2790a(24);
    }

    public ju4(at1 at1Var, Activity activity, et1 et1Var, ol1 ol1Var, ck1 ck1Var, sl1 sl1Var) {
        at1Var.getClass();
        activity.getClass();
        et1Var.getClass();
        ol1Var.getClass();
        ck1Var.getClass();
        sl1Var.getClass();
        this.f8716a = at1Var;
        this.f8717b = activity;
        this.f8718c = et1Var;
        this.f8719d = ol1Var;
        this.f8720e = ck1Var;
        this.f8721f = sl1Var;
        this.f8722g = new fr2();
        this.f8727l = new Object();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006a, code lost:
    
        if (r7.m6598j(null, r0) == r1) goto L42;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m6590b(p000.ju4 r7, p000.z80 r8) {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof p000.mu4
            if (r0 == 0) goto L16
            r0 = r8
            mu4 r0 = (p000.mu4) r0
            int r1 = r0.f10814e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f10814e = r1
            goto L1b
        L16:
            mu4 r0 = new mu4
            r0.<init>(r7, r8)
        L1b:
            java.lang.Object r8 = r0.f10812c
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.f10814e
            r3 = 3
            r4 = 1
            r5 = 2
            r6 = 0
            if (r2 == 0) goto L48
            if (r2 == r4) goto L44
            if (r2 == r5) goto L3e
            if (r2 != r3) goto L38
            i13 r7 = r0.f10811b
            ju4 r0 = r0.f10810a
            kotlin.AbstractC2425a.m6890b(r8)
            goto Laa
        L38:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r7)
            return r6
        L3e:
            ju4 r7 = r0.f10810a
            kotlin.AbstractC2425a.m6890b(r8)
            goto L88
        L44:
            kotlin.AbstractC2425a.m6890b(r8)
            goto L6d
        L48:
            kotlin.AbstractC2425a.m6890b(r8)
            ut1 r8 = r7.f8724i
            boolean r2 = r7.f8728m
            if (r2 != 0) goto Lb8
            if (r8 == 0) goto Lb8
            i13 r2 = r7.f8723h
            if (r2 != 0) goto L58
            goto Lb8
        L58:
            ju4$c r8 = r8.f17178l
            ju4$c r2 = p000.ju4.EnumC2386c.FULL_SCREEN
            if (r8 != r2) goto L70
            et1 r8 = r7.f8718c
            boolean r8 = r8.f4573d
            if (r8 != 0) goto L70
            r0.f10814e = r4
            java.lang.Object r7 = r7.m6598j(r6, r0)
            if (r7 != r1) goto L6d
            goto La7
        L6d:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L70:
            qd2 r8 = p000.qd2.f14085a
            gc2 r8 = p000.gc2.DEBUG
            java.lang.String r2 = "In app message new activity, calculate height and show "
            p000.qd2.m9188c(r8, r2, r6)
            ck1 r8 = r7.f8720e
            r0.f10810a = r7
            r0.f10814e = r5
            com.onesignal.core.internal.application.impl.a r8 = (com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a) r8
            java.lang.Object r8 = r8.m2612i(r0)
            if (r8 != r1) goto L88
            goto La7
        L88:
            i13 r8 = r7.f8723h
            boolean r2 = r7.f8728m
            if (r2 != 0) goto Lb5
            if (r8 != 0) goto L91
            goto Lb5
        L91:
            android.app.Activity r2 = r7.f8717b
            r7.m6596h(r2, r8)
            r0.f10810a = r7
            r0.f10811b = r8
            r0.f10814e = r3
            vu4 r2 = new vu4
            r2.<init>(r7, r6)
            java.lang.Object r0 = p000.xd4.m11266h(r2, r0)
            if (r0 != r1) goto La8
        La7:
            return r1
        La8:
            r0 = r7
            r7 = r8
        Laa:
            wu4 r8 = new wu4
            r1 = 4
            r8.<init>(r0, r1)
            java.lang.String r0 = "getPageMetaData()"
            r7.evaluateJavascript(r0, r8)
        Lb5:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        Lb8:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ju4.m6590b(ju4, z80):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public static String m6591c(String str) {
        if (str == null || str.length() == 0) {
            return "<empty>";
        }
        String strReplace = str.replace('\n', ' ');
        strReplace.getClass();
        String strReplace2 = strReplace.replace('\r', ' ');
        strReplace2.getClass();
        return strReplace2.length() <= 200 ? strReplace2 : o74.m7972E1(200, strReplace2).concat("…");
    }

    /* JADX INFO: renamed from: e */
    public static String m6592e(et1 et1Var, Activity activity) {
        String strConcat;
        et1Var.getClass();
        activity.getClass();
        String str = et1Var.f4570a;
        if (str == null || str.length() == 0) {
            qd2.m9189d("In-app message HTML is empty.");
            strConcat = "";
        } else {
            String strM7971D1 = o74.m7971D1(str, "<!-- onesignal-safe-area -->");
            ct4.f3260a.getClass();
            int[] iArrM2791b = ct4.m2791b(activity);
            strConcat = strM7971D1.concat(String.format("\n\n<!-- onesignal-safe-area -->\n<script>\n    if (typeof setSafeAreaInsets === 'function') { setSafeAreaInsets(%s); }\n</script>", Arrays.copyOf(new Object[]{String.format("{\n   top: %d,\n   bottom: %d,\n   right: %d,\n   left: %d,\n}", Arrays.copyOf(new Object[]{Integer.valueOf(iArrM2791b[0]), Integer.valueOf(iArrM2791b[1]), Integer.valueOf(iArrM2791b[2]), Integer.valueOf(iArrM2791b[3])}, 4))}, 1)));
            et1Var.f4570a = strConcat;
        }
        Charset charsetForName = Charset.forName("UTF-8");
        charsetForName.getClass();
        byte[] bytes = strConcat.getBytes(charsetForName);
        bytes.getClass();
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        strEncodeToString.getClass();
        return strEncodeToString;
    }

    @Override // p000.zj1
    /* JADX INFO: renamed from: a */
    public final void mo3043a(Activity activity) {
        activity.getClass();
        String str = this.f8725j;
        this.f8717b = activity;
        this.f8725j = activity.getLocalClassName();
        String strM7636l = n32.m7636l(new StringBuilder("In app message activity available currentActivityName: "), this.f8725j, " lastActivityName: ", str);
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, strM7636l, null);
        xd4.m11265g(new su4(str, this, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m6593d(z80 z80Var) {
        pu4 pu4Var;
        if (z80Var instanceof pu4) {
            pu4Var = (pu4) z80Var;
            int i = pu4Var.f13697d;
            if ((i & Integer.MIN_VALUE) != 0) {
                pu4Var.f13697d = i - Integer.MIN_VALUE;
            } else {
                pu4Var = new pu4(this, z80Var);
            }
        } else {
            pu4Var = new pu4(this, z80Var);
        }
        Object obj = pu4Var.f13695b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = pu4Var.f13697d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            synchronized (this.f8727l) {
                if (this.f8728m) {
                    return Unit.INSTANCE;
                }
                this.f8728m = true;
                this.f8731p = true;
                ut1 ut1Var = this.f8724i;
                Unit unit = Unit.INSTANCE;
                ((wj1) this.f8719d).m9398a(new uj1(this.f8716a));
                if (ut1Var != null) {
                    pu4Var.f13694a = this;
                    pu4Var.f13697d = 1;
                    if (ut1Var.m10433f(pu4Var) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = pu4Var.f13694a;
            AbstractC2425a.m6890b(obj);
        }
        this.m6594f();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: f */
    public final void m6594f() {
        bm3 bm3Var = new bm3();
        synchronized (this.f8727l) {
            this.f8728m = true;
            this.f8731p = true;
            if (this.f8729n) {
                return;
            }
            this.f8729n = true;
            boolean z = this.f8730o;
            this.f8730o = true;
            ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f8720e).f3042a.m9400e(this);
            bm3Var.f1638a = this.f8724i;
            this.f8724i = null;
            i13 i13Var = this.f8723h;
            this.f8723h = null;
            vs1 vs1Var = this.f8732q;
            this.f8732q = null;
            Unit unit = Unit.INSTANCE;
            if (bm3Var.f1638a != null) {
                ru4 ru4Var = new ru4(bm3Var);
                AndroidUtils.f3031a.getClass();
                if (AndroidUtils.m2597g()) {
                    ru4Var.invoke();
                } else {
                    new Handler(Looper.getMainLooper()).post(new gh1(ru4Var, 1));
                }
            }
            if (i13Var != null) {
                ou4 ou4Var = new ou4(i13Var);
                AndroidUtils.f3031a.getClass();
                if (AndroidUtils.m2597g()) {
                    ou4Var.invoke();
                } else {
                    new Handler(Looper.getMainLooper()).post(new gh1(ou4Var, 1));
                }
            }
            if (!z) {
                ((wj1) this.f8719d).m9398a(new sj1(this.f8716a));
            }
            if (vs1Var != null) {
                vs1Var.invoke();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final int m6595g(Activity activity, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rect");
        int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("height", -1) : -1;
        if (iOptInt < 0) {
            qd2.m9189d("pageRectToViewHeight could not get page height (missing/invalid 'rect.height'); snippet=".concat(m6591c(jSONObject.toString())));
            return -1;
        }
        ct4 ct4Var = ct4.f3260a;
        ct4Var.getClass();
        int iM2790a = ct4.m2790a(iOptInt);
        String strM7629e = n32.m7629e(iM2790a, "getPageHeightData:pxHeight: ");
        qd2 qd2Var = qd2.f14085a;
        gc2 gc2Var = gc2.DEBUG;
        qd2.m9188c(gc2Var, strM7629e, null);
        int i = this.f8718c.f4573d ? 0 : f8715r * 2;
        ct4Var.getClass();
        int iM2792c = ct4.m2792c(activity) - i;
        if (iM2790a <= iM2792c) {
            return iM2790a;
        }
        qd2.m9188c(gc2Var, "getPageHeightData:pxHeight is over screen max: " + iM2792c, null);
        return iM2792c;
    }

    /* JADX INFO: renamed from: h */
    public final void m6596h(Activity activity, i13 i13Var) {
        int iWidth;
        et1 et1Var = this.f8718c;
        boolean z = et1Var.f4573d;
        int i = f8715r;
        if (z) {
            ct4.f3260a.getClass();
            activity.getClass();
            View decorView = activity.getWindow().getDecorView();
            decorView.getClass();
            iWidth = decorView.getWidth();
        } else {
            ct4.f3260a.getClass();
            activity.getClass();
            Rect rect = new Rect();
            activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            iWidth = rect.width() - (i * 2);
        }
        int i2 = et1Var.f4573d ? 0 : i * 2;
        ct4.f3260a.getClass();
        i13Var.layout(0, 0, iWidth, ct4.m2792c(activity) - i2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m6597i(Activity activity, String str, boolean z, z80 z80Var) {
        tu4 tu4Var;
        i13 i13Var;
        boolean z2;
        if (z80Var instanceof tu4) {
            tu4Var = (tu4) z80Var;
            int i = tu4Var.f16510v;
            if ((i & Integer.MIN_VALUE) != 0) {
                tu4Var.f16510v = i - Integer.MIN_VALUE;
            } else {
                tu4Var = new tu4(this, z80Var);
            }
        } else {
            tu4Var = new tu4(this, z80Var);
        }
        Object obj = tu4Var.f16508e;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = tu4Var.f16510v;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            if (this.f8728m) {
                return Unit.INSTANCE;
            }
            if (qd2.m9186a(gc2.DEBUG)) {
                WebView.setWebContentsDebuggingEnabled(true);
            }
            i13Var = new i13(activity);
            i13Var.setOverScrollMode(2);
            i13Var.setVerticalScrollBarEnabled(false);
            i13Var.setHorizontalScrollBarEnabled(false);
            WebSettings settings = i13Var.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setAllowFileAccess(false);
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
            settings.setMixedContentMode(1);
            i13Var.addJavascriptInterface(new C2385b(), "OSAndroid");
            if (z) {
                i13Var.setSystemUiVisibility(1792);
                if (Build.VERSION.SDK_INT >= 30) {
                    i13Var.setFitsSystemWindows(false);
                }
            }
            synchronized (this.f8727l) {
                if (this.f8728m) {
                    ou4 ou4Var = new ou4(i13Var);
                    AndroidUtils.f3031a.getClass();
                    if (AndroidUtils.m2597g()) {
                        ou4Var.invoke();
                    } else {
                        new Handler(Looper.getMainLooper()).post(new gh1(ou4Var, 1));
                    }
                    z2 = false;
                } else {
                    this.f8723h = i13Var;
                    z2 = true;
                }
            }
            if (!z2) {
                return Unit.INSTANCE;
            }
            ((wj1) this.f8719d).m9398a(new vj1(this.f8716a));
            ck1 ck1Var = this.f8720e;
            tu4Var.f16504a = this;
            tu4Var.f16505b = activity;
            tu4Var.f16506c = str;
            tu4Var.f16507d = i13Var;
            tu4Var.f16510v = 1;
            if (((ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var).m2612i(tu4Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i13 i13Var2 = tu4Var.f16507d;
            str = tu4Var.f16506c;
            activity = tu4Var.f16505b;
            ju4 ju4Var = tu4Var.f16504a;
            AbstractC2425a.m6890b(obj);
            i13Var = i13Var2;
            this = ju4Var;
        }
        synchronized (this.f8727l) {
            try {
                boolean z3 = this.f8723h == i13Var;
                if (this.f8728m || !z3) {
                    if (z3) {
                        this.f8723h = null;
                    }
                    ou4 ou4Var2 = new ou4(i13Var);
                    AndroidUtils.f3031a.getClass();
                    if (AndroidUtils.m2597g()) {
                        ou4Var2.invoke();
                    } else {
                        new Handler(Looper.getMainLooper()).post(new gh1(ou4Var2, 1));
                    }
                } else {
                    this.m6596h(activity, i13Var);
                    i13Var.loadData(str, "text/html; charset=utf-8", "base64");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00fa A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #0 {all -> 0x0051, blocks: (B:22:0x004c, B:75:0x011d, B:77:0x0127, B:80:0x0134, B:81:0x0137, B:27:0x0063, B:63:0x00f6, B:65:0x00fa, B:68:0x0102, B:71:0x0117), top: B:95:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0102 A[Catch: all -> 0x0051, TRY_ENTER, TryCatch #0 {all -> 0x0051, blocks: (B:22:0x004c, B:75:0x011d, B:77:0x0127, B:80:0x0134, B:81:0x0137, B:27:0x0063, B:63:0x00f6, B:65:0x00fa, B:68:0x0102, B:71:0x0117), top: B:95:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0116  */
    /* JADX WARN: Code duplicated, block: B:71:0x0117 A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:22:0x004c, B:75:0x011d, B:77:0x0127, B:80:0x0134, B:81:0x0137, B:27:0x0063, B:63:0x00f6, B:65:0x00fa, B:68:0x0102, B:71:0x0117), top: B:95:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x011b  */
    /* JADX WARN: Code duplicated, block: B:74:0x011c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0127 A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:22:0x004c, B:75:0x011d, B:77:0x0127, B:80:0x0134, B:81:0x0137, B:27:0x0063, B:63:0x00f6, B:65:0x00fa, B:68:0x0102, B:71:0x0117), top: B:95:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0133  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:80:0x0134 A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:22:0x004c, B:75:0x011d, B:77:0x0127, B:80:0x0134, B:81:0x0137, B:27:0x0063, B:63:0x00f6, B:65:0x00fa, B:68:0x0102, B:71:0x0117), top: B:95:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0137 A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #0 {all -> 0x0051, blocks: (B:22:0x004c, B:75:0x011d, B:77:0x0127, B:80:0x0134, B:81:0x0137, B:27:0x0063, B:63:0x00f6, B:65:0x00fa, B:68:0x0102, B:71:0x0117), top: B:95:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x013c  */
    /* JADX INFO: renamed from: j */
    public final Object m6598j(Integer num, z80 z80Var) throws Throwable {
        uu4 uu4Var;
        Throwable th;
        Object obj;
        fr2 fr2Var;
        dr2 dr2Var;
        ut1 ut1Var;
        dr2 dr2Var2;
        ju4 ju4Var;
        dr2 dr2Var3;
        ut1 ut1Var2;
        Object objM10432e;
        ut1 ut1Var3;
        dr2 dr2Var4;
        Object objM10434g;
        if (z80Var instanceof uu4) {
            uu4Var = (uu4) z80Var;
            int i = uu4Var.f17260f;
            if ((i & Integer.MIN_VALUE) != 0) {
                uu4Var.f17260f = i - Integer.MIN_VALUE;
            } else {
                uu4Var = new uu4(this, z80Var);
            }
        } else {
            uu4Var = new uu4(this, z80Var);
        }
        Object obj2 = uu4Var.f17258d;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = uu4Var.f17260f;
        try {
            try {
                if (i2 == 0) {
                    AbstractC2425a.m6890b(obj2);
                    fr2Var = this.f8722g;
                    uu4Var.f17255a = this;
                    uu4Var.f17256b = num;
                    uu4Var.f17257c = fr2Var;
                    uu4Var.f17260f = 1;
                    if (fr2Var.m3855d(uu4Var) != coroutine_suspended) {
                    }
                    dr2Var = fr2Var;
                    return coroutine_suspended;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            obj = (dr2) uu4Var.f17255a;
                            try {
                                AbstractC2425a.m6890b(obj2);
                                obj = obj;
                                Unit unit = Unit.INSTANCE;
                                ((fr2) obj).m3857f(null);
                                return Unit.INSTANCE;
                            } catch (Throwable th2) {
                                th = th2;
                                ((fr2) obj).m3857f(null);
                                throw th;
                            }
                        }
                        ut1Var3 = (ut1) uu4Var.f17256b;
                        dr2 dr2Var5 = (dr2) uu4Var.f17255a;
                        AbstractC2425a.m6890b(obj2);
                        dr2Var4 = dr2Var5;
                        uu4Var.f17255a = dr2Var4;
                        uu4Var.f17256b = null;
                        uu4Var.f17260f = 4;
                        if (ut1Var3.f17181o) {
                            ut1Var3.f17181o = false;
                            objM10434g = ut1Var3.m10434g(uu4Var);
                            if (objM10434g == vz1.getCOROUTINE_SUSPENDED()) {
                                objM10434g = Unit.INSTANCE;
                            }
                        } else {
                            objM10434g = Unit.INSTANCE;
                        }
                        if (objM10434g != coroutine_suspended) {
                            obj = dr2Var4;
                            Unit unit2 = Unit.INSTANCE;
                            ((fr2) obj).m3857f(null);
                            return Unit.INSTANCE;
                        }
                        dr2Var = fr2Var;
                        return coroutine_suspended;
                    }
                    ut1Var2 = (ut1) uu4Var.f17257c;
                    dr2 dr2Var6 = (dr2) uu4Var.f17256b;
                    ju4Var = (ju4) uu4Var.f17255a;
                    AbstractC2425a.m6890b(obj2);
                    dr2Var3 = dr2Var6;
                    ut1Var = ut1Var2;
                    this = ju4Var;
                    dr2Var2 = dr2Var3;
                    if (this.f8728m) {
                        Unit unit3 = Unit.INSTANCE;
                        ((fr2) dr2Var2).m3857f(null);
                        return unit3;
                    }
                    Activity activity = this.f8717b;
                    uu4Var.f17255a = dr2Var2;
                    uu4Var.f17256b = ut1Var;
                    uu4Var.f17257c = null;
                    uu4Var.f17260f = 3;
                    objM10432e = ut1Var.m10432e(activity, uu4Var);
                    if (objM10432e != vz1.getCOROUTINE_SUSPENDED()) {
                        objM10432e = Unit.INSTANCE;
                    }
                    if (objM10432e != coroutine_suspended) {
                        ut1Var3 = ut1Var;
                        dr2Var4 = dr2Var2;
                        uu4Var.f17255a = dr2Var4;
                        uu4Var.f17256b = null;
                        uu4Var.f17260f = 4;
                        if (ut1Var3.f17181o) {
                            ut1Var3.f17181o = false;
                            objM10434g = ut1Var3.m10434g(uu4Var);
                            if (objM10434g == vz1.getCOROUTINE_SUSPENDED()) {
                                objM10434g = Unit.INSTANCE;
                            }
                        } else {
                            objM10434g = Unit.INSTANCE;
                        }
                        if (objM10434g != coroutine_suspended) {
                            obj = dr2Var4;
                            Unit unit4 = Unit.INSTANCE;
                            ((fr2) obj).m3857f(null);
                            return Unit.INSTANCE;
                        }
                    }
                    dr2Var = fr2Var;
                    return coroutine_suspended;
                }
                dr2 dr2Var7 = (dr2) uu4Var.f17257c;
                num = (Integer) uu4Var.f17256b;
                ju4 ju4Var2 = (ju4) uu4Var.f17255a;
                AbstractC2425a.m6890b(obj2);
                dr2Var = dr2Var7;
                this = ju4Var2;
                dr2Var = fr2Var;
                synchronized (this.f8727l) {
                    ut1Var = this.f8724i;
                    i13 i13Var = this.f8723h;
                    if (this.f8728m || ut1Var == null || i13Var == null) {
                        ut1Var = null;
                    } else {
                        ut1Var.f17167a = i13Var;
                        i13Var.setBackgroundColor(0);
                    }
                }
                if (ut1Var == null) {
                    qd2.m9189d("No messageView found to update a with a new height.");
                    Unit unit5 = Unit.INSTANCE;
                    ((fr2) dr2Var).m3857f(null);
                    return unit5;
                }
                String str = "In app message, showing first one with height: " + num;
                try {
                    qd2 qd2Var = qd2.f14085a;
                    qd2.m9188c(gc2.DEBUG, str, null);
                    if (num != null) {
                        this.f8726k = num;
                        int iIntValue = num.intValue();
                        uu4Var.f17255a = this;
                        uu4Var.f17256b = dr2Var;
                        uu4Var.f17257c = ut1Var;
                        uu4Var.f17260f = 2;
                        try {
                            ut1Var.f17173g = iIntValue;
                            if (xd4.m11266h(new hu1(ut1Var, iIntValue, null), uu4Var) != coroutine_suspended) {
                                ju4Var = this;
                                dr2Var3 = dr2Var;
                                ut1Var2 = ut1Var;
                                ut1Var = ut1Var2;
                                this = ju4Var;
                                dr2Var2 = dr2Var3;
                                if (this.f8728m) {
                                    Unit unit6 = Unit.INSTANCE;
                                    ((fr2) dr2Var2).m3857f(null);
                                    return unit6;
                                }
                                Activity activity2 = this.f8717b;
                                uu4Var.f17255a = dr2Var2;
                                uu4Var.f17256b = ut1Var;
                                uu4Var.f17257c = null;
                                uu4Var.f17260f = 3;
                                objM10432e = ut1Var.m10432e(activity2, uu4Var);
                                if (objM10432e != vz1.getCOROUTINE_SUSPENDED()) {
                                    objM10432e = Unit.INSTANCE;
                                }
                                if (objM10432e != coroutine_suspended) {
                                    ut1Var3 = ut1Var;
                                    dr2Var4 = dr2Var2;
                                    uu4Var.f17255a = dr2Var4;
                                    uu4Var.f17256b = null;
                                    uu4Var.f17260f = 4;
                                    if (ut1Var3.f17181o) {
                                        ut1Var3.f17181o = false;
                                        objM10434g = ut1Var3.m10434g(uu4Var);
                                        if (objM10434g == vz1.getCOROUTINE_SUSPENDED()) {
                                            objM10434g = Unit.INSTANCE;
                                        }
                                    } else {
                                        objM10434g = Unit.INSTANCE;
                                    }
                                    if (objM10434g != coroutine_suspended) {
                                        obj = dr2Var4;
                                        Unit unit7 = Unit.INSTANCE;
                                        ((fr2) obj).m3857f(null);
                                        return Unit.INSTANCE;
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            th = th;
                            obj = dr2Var;
                            ((fr2) obj).m3857f(null);
                            throw th;
                        }
                    } else {
                        dr2Var2 = dr2Var;
                        if (this.f8728m) {
                            Unit unit8 = Unit.INSTANCE;
                            ((fr2) dr2Var2).m3857f(null);
                            return unit8;
                        }
                        Activity activity3 = this.f8717b;
                        uu4Var.f17255a = dr2Var2;
                        uu4Var.f17256b = ut1Var;
                        uu4Var.f17257c = null;
                        uu4Var.f17260f = 3;
                        objM10432e = ut1Var.m10432e(activity3, uu4Var);
                        if (objM10432e != vz1.getCOROUTINE_SUSPENDED()) {
                            objM10432e = Unit.INSTANCE;
                        }
                        if (objM10432e != coroutine_suspended) {
                            ut1Var3 = ut1Var;
                            dr2Var4 = dr2Var2;
                            uu4Var.f17255a = dr2Var4;
                            uu4Var.f17256b = null;
                            uu4Var.f17260f = 4;
                            if (ut1Var3.f17181o) {
                                ut1Var3.f17181o = false;
                                objM10434g = ut1Var3.m10434g(uu4Var);
                                if (objM10434g == vz1.getCOROUTINE_SUSPENDED()) {
                                    objM10434g = Unit.INSTANCE;
                                }
                            } else {
                                objM10434g = Unit.INSTANCE;
                            }
                            if (objM10434g != coroutine_suspended) {
                                obj = dr2Var4;
                                Unit unit9 = Unit.INSTANCE;
                                ((fr2) obj).m3857f(null);
                                return Unit.INSTANCE;
                            }
                        }
                    }
                    dr2Var = fr2Var;
                    return coroutine_suspended;
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            obj = num;
        }
    }

    @Override // p000.zj1
    public final void onActivityStopped(Activity activity) throws IOException {
        ut1 ut1Var;
        activity.getClass();
        String strM8760D0 = p74.m8760D0("\n            In app message activity stopped, cleaning views, currentActivityName: " + this.f8725j + "\n            activity: " + this.f8717b + "\n            messageView: " + this.f8724i + "\n            ");
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, strM8760D0, null);
        if (!nz1.m7903b(activity.getLocalClassName(), this.f8725j) || (ut1Var = this.f8724i) == null) {
            return;
        }
        ut1Var.m10436i();
    }

    /* JADX INFO: renamed from: ju4$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2384a {
        public /* synthetic */ C2384a(si0 si0Var) {
            this();
        }

        private C2384a() {
        }
    }
}
