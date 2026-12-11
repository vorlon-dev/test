package p000;

import io.flutter.plugins.firebase.auth.Constants;
import java.util.Set;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mj4 implements e50, ew0, mb5 {

    /* JADX INFO: renamed from: a */
    public Object f10651a;

    /* JADX INFO: renamed from: b */
    public Object f10652b;

    /* JADX INFO: renamed from: c */
    public Object f10653c;

    /* JADX INFO: renamed from: d */
    public Object f10654d;

    /* JADX INFO: renamed from: e */
    public Object f10655e;

    /* JADX INFO: renamed from: f */
    public Object f10656f;

    /* JADX INFO: renamed from: v */
    public Object f10657v;

    public mj4(String str, kz0 kz0Var, gd0 gd0Var) {
        this.f10654d = new u11(this, false);
        this.f10655e = new u11(this, true);
        this.f10656f = new C2990x7(5);
        this.f10657v = new AtomicMarkableReference(null, false);
        this.f10653c = str;
        this.f10651a = new zk2(kz0Var);
        this.f10652b = gd0Var;
    }

    /* JADX INFO: renamed from: h */
    public static String m7513h(int i) {
        if (i == 1) {
            return "PASSWORD_RESET";
        }
        if (i == 4) {
            return "VERIFY_EMAIL";
        }
        if (i != 6) {
            return i != 7 ? "REQUEST_TYPE_UNSET_ENUM_VALUE" : "VERIFY_AND_CHANGE_EMAIL";
        }
        return "EMAIL_SIGNIN";
    }

    @Override // p000.e50
    /* JADX INFO: renamed from: a */
    public uh3 mo3308a(mj3 mj3Var) {
        if (((Set) this.f10655e).contains(mj3Var)) {
            return ((e50) this.f10657v).mo3308a(mj3Var);
        }
        a73.m206q(mj3Var, ">>.", "Attempting to request an undeclared dependency Provider<Set<");
        return null;
    }

    @Override // p000.e50
    /* JADX INFO: renamed from: b */
    public uh3 mo3309b(mj3 mj3Var) {
        if (((Set) this.f10652b).contains(mj3Var)) {
            return ((e50) this.f10657v).mo3309b(mj3Var);
        }
        a73.m206q(mj3Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override // p000.e50
    /* JADX INFO: renamed from: c */
    public Object mo3310c(mj3 mj3Var) {
        if (((Set) this.f10651a).contains(mj3Var)) {
            return ((e50) this.f10657v).mo3310c(mj3Var);
        }
        a73.m206q(mj3Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override // p000.e50
    /* JADX INFO: renamed from: d */
    public Set mo3311d(mj3 mj3Var) {
        if (((Set) this.f10654d).contains(mj3Var)) {
            return ((e50) this.f10657v).mo3311d(mj3Var);
        }
        a73.m206q(mj3Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override // p000.e50
    /* JADX INFO: renamed from: e */
    public uh3 mo3312e(Class cls) {
        return mo3309b(mj3.m7512a(cls));
    }

    @Override // p000.e50
    /* JADX INFO: renamed from: f */
    public mk0 mo3313f(mj3 mj3Var) {
        if (((Set) this.f10653c).contains(mj3Var)) {
            return ((e50) this.f10657v).mo3313f(mj3Var);
        }
        a73.m206q(mj3Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override // p000.e50
    /* JADX INFO: renamed from: g */
    public mk0 mo3314g(Class cls) {
        return mo3313f(mj3.m7512a(cls));
    }

    @Override // p000.th3
    public Object get() {
        return new a24((qz3) ((sh3) this.f10651a).get(), (ry3) ((sh3) this.f10652b).get(), (my3) ((sh3) this.f10653c).get(), (ue4) ((sh3) this.f10654d).get(), (vf0) ((sh3) this.f10655e).get(), (bg3) ((sh3) this.f10656f).get(), (fa0) ((sh3) this.f10657v).get());
    }

    @Override // p000.mb5
    /* JADX INFO: renamed from: zza */
    public String mo12156zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = (String) this.f10651a;
        str.getClass();
        int i = 1;
        switch (str) {
            case "PASSWORD_RESET":
                break;
            case "VERIFY_EMAIL":
                i = 4;
                break;
            case "VERIFY_AND_CHANGE_EMAIL":
                i = 7;
                break;
            case "EMAIL_SIGNIN":
                i = 6;
                break;
            default:
                i = 0;
                break;
        }
        jSONObject.put("requestType", i);
        String str2 = (String) this.f10652b;
        if (str2 != null) {
            jSONObject.put(Constants.EMAIL, str2);
        }
        String str3 = (String) this.f10653c;
        if (str3 != null) {
            jSONObject.put("newEmail", str3);
        }
        String str4 = (String) this.f10654d;
        if (str4 != null) {
            jSONObject.put(Constants.ID_TOKEN, str4);
        }
        C1508h5 c1508h5 = (C1508h5) this.f10655e;
        if (c1508h5 != null) {
            jSONObject.put("androidInstallApp", c1508h5.f6358e);
            jSONObject.put("canHandleCodeInApp", ((C1508h5) this.f10655e).f6360v);
            String str5 = ((C1508h5) this.f10655e).f6354a;
            if (str5 != null) {
                jSONObject.put("continueUrl", str5);
            }
            String str6 = ((C1508h5) this.f10655e).f6355b;
            if (str6 != null) {
                jSONObject.put("iosBundleId", str6);
            }
            String str7 = ((C1508h5) this.f10655e).f6356c;
            if (str7 != null) {
                jSONObject.put("iosAppStoreId", str7);
            }
            String str8 = ((C1508h5) this.f10655e).f6357d;
            if (str8 != null) {
                jSONObject.put("androidPackageName", str8);
            }
            String str9 = ((C1508h5) this.f10655e).f6359f;
            if (str9 != null) {
                jSONObject.put("androidMinimumVersion", str9);
            }
            String str10 = ((C1508h5) this.f10655e).f6363y;
            if (str10 != null) {
                jSONObject.put("dynamicLinkDomain", str10);
            }
            String str11 = ((C1508h5) this.f10655e).f6364z;
            if (str11 != null) {
                jSONObject.put("linkDomain", str11);
            }
        }
        String str12 = (String) this.f10656f;
        if (str12 != null) {
            jSONObject.put("tenantId", str12);
        }
        String str13 = (String) this.f10657v;
        if (str13 != null) {
            tx3.m10174L(jSONObject, "captchaResp", str13);
        } else {
            jSONObject.put("clientType", "CLIENT_TYPE_ANDROID");
        }
        return jSONObject.toString();
    }

    public mj4(int i) {
        this.f10651a = m7513h(i);
    }

    @Override // p000.e50
    public Object get(Class cls) {
        if (((Set) this.f10651a).contains(mj3.m7512a(cls))) {
            Object obj = ((e50) this.f10657v).get(cls);
            return !cls.equals(gi3.class) ? obj : new kp3((Set) this.f10656f, (gi3) obj);
        }
        a73.m206q(cls, ".", "Attempting to request an undeclared dependency ");
        return null;
    }
}
