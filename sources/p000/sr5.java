package p000;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sr5 {

    /* JADX INFO: renamed from: b */
    public static final AtomicReference f15661b = new AtomicReference();

    /* JADX INFO: renamed from: c */
    public static final AtomicReference f15662c = new AtomicReference();

    /* JADX INFO: renamed from: d */
    public static final AtomicReference f15663d = new AtomicReference();

    /* JADX INFO: renamed from: a */
    public final f55 f15664a;

    public sr5(f55 f55Var) {
        this.f15664a = f55Var;
    }

    /* JADX INFO: renamed from: g */
    public static final String m9899g(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        lh0.m7228k(atomicReference);
        lh0.m7223f(strArr.length == strArr2.length);
        for (int i = 0; i < strArr.length; i++) {
            if (Objects.equals(str, strArr[i])) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = (String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        str2 = strArr3[i];
                        if (str2 == null) {
                            str2 = strArr2[i] + "(" + strArr[i] + ")";
                            strArr3[i] = str2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public final String m9900a(String str) {
        if (str == null) {
            return null;
        }
        return !this.f15664a.m3555h() ? str : m9899g(str, tx3.f16557l, tx3.f16552g, f15661b);
    }

    /* JADX INFO: renamed from: b */
    public final String m9901b(String str) {
        if (str == null) {
            return null;
        }
        return !this.f15664a.m3555h() ? str : m9899g(str, ym4.f19846f, ym4.f19845e, f15662c);
    }

    /* JADX INFO: renamed from: c */
    public final String m9902c(String str) {
        if (str == null) {
            return null;
        }
        if (this.f15664a.m3555h()) {
            return str.startsWith("_exp_") ? n32.m7633i("experiment_id(", str, ")") : m9899g(str, oq4.f12859i, oq4.f12858h, f15663d);
        }
        return str;
    }

    /* JADX INFO: renamed from: d */
    public final String m9903d(rk5 rk5Var) {
        String string;
        f55 f55Var = this.f15664a;
        if (!f55Var.m3555h()) {
            return rk5Var.toString();
        }
        StringBuilder sb = new StringBuilder("origin=");
        sb.append(rk5Var.f14855c);
        sb.append(",name=");
        sb.append(m9900a(rk5Var.f14853a));
        sb.append(",params=");
        pk5 pk5Var = rk5Var.f14854b;
        if (pk5Var == null) {
            string = null;
        } else {
            string = !f55Var.m3555h() ? pk5Var.f13517a.toString() : m9904e(pk5Var.m8914l());
        }
        sb.append(string);
        return sb.toString();
    }

    /* JADX INFO: renamed from: e */
    public final String m9904e(Bundle bundle) {
        String strM9905f;
        if (bundle == null) {
            return null;
        }
        if (!this.f15664a.m3555h()) {
            return bundle.toString();
        }
        StringBuilder sbM1381t = ba0.m1381t("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sbM1381t.length() != 8) {
                sbM1381t.append(", ");
            }
            sbM1381t.append(m9901b(str));
            sbM1381t.append("=");
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                strM9905f = m9905f(new Object[]{obj});
            } else if (obj instanceof Object[]) {
                strM9905f = m9905f((Object[]) obj);
            } else {
                strM9905f = obj instanceof ArrayList ? m9905f(((ArrayList) obj).toArray()) : String.valueOf(obj);
            }
            sbM1381t.append(strM9905f);
        }
        sbM1381t.append("}]");
        return sbM1381t.toString();
    }

    /* JADX INFO: renamed from: f */
    public final String m9905f(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder sbM1381t = ba0.m1381t("[");
        for (Object obj : objArr) {
            String strM9904e = obj instanceof Bundle ? m9904e((Bundle) obj) : String.valueOf(obj);
            if (strM9904e != null) {
                if (sbM1381t.length() != 1) {
                    sbM1381t.append(", ");
                }
                sbM1381t.append(strM9904e);
            }
        }
        sbM1381t.append("]");
        return sbM1381t.toString();
    }
}
