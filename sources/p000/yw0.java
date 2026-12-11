package p000;

import kotlin.AbstractC2425a;
import kotlinx.serialization.json.AbstractC2427b;
import kotlinx.serialization.json.C2428c;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yw0 {
    public static final C3063a Companion = new C3063a(null);

    /* JADX INFO: renamed from: a */
    public final dl1 f20068a;

    public yw0(dl1 dl1Var) {
        dl1Var.getClass();
        this.f20068a = dl1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m11797a(String str, String str2, String str3, z80 z80Var) {
        zw0 zw0Var;
        if (z80Var instanceof zw0) {
            zw0Var = (zw0) z80Var;
            int i = zw0Var.f20783c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zw0Var.f20783c = i - Integer.MIN_VALUE;
            } else {
                zw0Var = new zw0(this, z80Var);
            }
        } else {
            zw0Var = new zw0(this, z80Var);
        }
        Object objM1670a = zw0Var.f20781a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = zw0Var.f20783c;
        in3 in3VarM3231a = null;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM1670a);
            xl4.f19055a.getClass();
            str.getClass();
            String string = o74.m7974G1(str).toString();
            if (string.length() != 0) {
                for (int i3 = 0; i3 < string.length(); i3++) {
                    char cCharAt = string.charAt(i3);
                    if (cCharAt != '/' && cCharAt != '?' && cCharAt != '#') {
                    }
                }
                xl4.f19055a.getClass();
                str3.getClass();
                if (!xl4.f19056b.m9609b(str3)) {
                    hn3.C1537a c1537a = hn3.Companion;
                    jn3 jn3Var = jn3.INVALID_SDK_VERSION;
                    c1537a.getClass();
                    jn3Var.getClass();
                    return new hn3(false, null, jn3Var, null, null, null);
                }
                str2.getClass();
                String str4 = "apps/" + xl4.m11349a(o74.m7974G1(str).toString()) + "/sdk/features/" + xl4.m11349a(str2) + '/' + xl4.m11349a(str3);
                zw0Var.f20783c = 1;
                objM1670a = ((bx0) this.f20068a).m1670a(str4, zw0Var);
                if (objM1670a == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            hn3.C1537a c1537a2 = hn3.Companion;
            jn3 jn3Var2 = jn3.INVALID_APP_ID;
            c1537a2.getClass();
            jn3Var2.getClass();
            return new hn3(false, null, jn3Var2, null, null, null);
        }
        if (i2 != 1) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC2425a.m6890b(objM1670a);
        cx0 cx0Var = (cx0) objM1670a;
        String str5 = cx0Var.f3304b;
        int i4 = cx0Var.f3303a;
        if (i4 != 200 && i4 != 201 && i4 != 202 && i4 != 304) {
            hn3.C1537a c1537a3 = hn3.Companion;
            jn3 jn3Var3 = jn3.NON_SUCCESS_HTTP;
            Integer num = new Integer(i4);
            Companion.getClass();
            String strM11798a = C3063a.m11798a(str5);
            c1537a3.getClass();
            jn3Var3.getClass();
            return new hn3(false, null, jn3Var3, num, strM11798a, null);
        }
        if (str5 == null || o74.m7986g1(str5)) {
            hn3.C1537a c1537a4 = hn3.Companion;
            jn3 jn3Var4 = jn3.EMPTY_BODY;
            Integer num2 = new Integer(i4);
            Companion.getClass();
            String strM11798a2 = C3063a.m11798a(str5);
            c1537a4.getClass();
            jn3Var4.getClass();
            return new hn3(false, null, jn3Var4, num2, strM11798a2, null);
        }
        dx0.f3941a.getClass();
        try {
            z22 z22Var = dx0.f3942b;
            z22Var.getClass();
            AbstractC2427b abstractC2427b = (AbstractC2427b) z22Var.m3516a(v22.f17429a, str5);
            C2428c c2428c = abstractC2427b instanceof C2428c ? (C2428c) abstractC2427b : null;
            if (c2428c != null) {
                in3VarM3231a = dx0.m3231a(c2428c);
            }
        } catch (Throwable unused) {
        }
        in3 in3Var = in3VarM3231a;
        if (in3Var != null) {
            hn3.Companion.getClass();
            return new hn3(true, in3Var, null, null, null, null);
        }
        hn3.C1537a c1537a5 = hn3.Companion;
        jn3 jn3Var5 = jn3.INVALID_JSON;
        Integer num3 = new Integer(i4);
        Companion.getClass();
        String strM11798a3 = C3063a.m11798a(str5);
        c1537a5.getClass();
        jn3Var5.getClass();
        return new hn3(false, null, jn3Var5, num3, strM11798a3, null);
    }

    /* JADX INFO: renamed from: yw0$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3063a {
        public /* synthetic */ C3063a(si0 si0Var) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static String m11798a(String str) {
            if (str == null || str.length() == 0) {
                return "<empty>";
            }
            String strReplace = str.replace('\n', ' ');
            strReplace.getClass();
            String strReplace2 = strReplace.replace('\r', ' ');
            strReplace2.getClass();
            return strReplace2.length() <= 200 ? strReplace2 : o74.m7972E1(200, strReplace2).concat("…");
        }

        private C3063a() {
        }
    }
}
