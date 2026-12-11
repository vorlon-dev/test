package p000;

import java.security.GeneralSecurityException;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class om5 {

    /* JADX INFO: renamed from: a */
    public static final CopyOnWriteArrayList f12788a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a */
    public static j16 m8550a(String str) throws GeneralSecurityException {
        for (j16 j16Var : f12788a) {
            j16Var.getClass();
            if (str.toLowerCase(Locale.US).startsWith("android-keystore://")) {
                return j16Var;
            }
        }
        throw new GeneralSecurityException(n32.m7632h("No KMS client does support: ", str));
    }
}
