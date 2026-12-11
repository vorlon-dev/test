package p000;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class a46 {

    /* JADX INFO: renamed from: b */
    public static final a46 f83b = new a46();

    /* JADX INFO: renamed from: a */
    public final AtomicReference f84a = new AtomicReference(new x46(new wx4(26)));

    /* JADX INFO: renamed from: a */
    public final Object m169a(dc0 dc0Var, Class cls) throws GeneralSecurityException {
        x46 x46Var = (x46) this.f84a.get();
        x46Var.getClass();
        z46 z46Var = new z46(dc0Var.getClass(), cls);
        HashMap map = x46Var.f18714a;
        if (map.containsKey(z46Var)) {
            return ((v46) map.get(z46Var)).f17468c.mo1598b(dc0Var);
        }
        throw new GeneralSecurityException(n32.m7633i("No PrimitiveConstructor for ", String.valueOf(z46Var), " available, see https://developers.google.com/tink/faq/registration_errors"));
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m170b(eo5 eo5Var) {
        Object obj;
        wx4 wx4Var = new wx4((x46) this.f84a.get());
        HashMap map = (HashMap) wx4Var.f18596c;
        switch (eo5Var.f4512a) {
            case 0:
                obj = yk5.class;
                break;
            case 1:
                obj = bl5.class;
                break;
            case 2:
                obj = gl5.class;
                break;
            case 3:
                obj = fl5.class;
                break;
            case 4:
                obj = v66.class;
                break;
            default:
                obj = rm5.class;
                break;
        }
        if (map.containsKey(obj)) {
            eo5 eo5Var2 = (eo5) map.get(obj);
            if (!eo5Var2.equals(eo5Var) || !eo5Var.equals(eo5Var2)) {
                throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type".concat(String.valueOf(obj)));
            }
        } else {
            map.put(obj, eo5Var);
        }
        this.f84a.set(new x46(wx4Var));
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m171c(v46 v46Var) {
        wx4 wx4Var = new wx4((x46) this.f84a.get());
        wx4Var.m11114E(v46Var);
        this.f84a.set(new x46(wx4Var));
    }
}
