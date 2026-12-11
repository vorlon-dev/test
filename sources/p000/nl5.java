package p000;

import com.google.android.recaptcha.internal.zzce;
import com.google.android.recaptcha.internal.zznm;
import com.google.android.recaptcha.internal.zznn;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nl5 {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m7793a() throws zznm {
        throw new zznm("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m7794b(int i, int i2) {
        throw new IllegalArgumentException("Length too large: " + i + i2);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m7795c(int i, int i2, Throwable th) throws zzce {
        throw new zzce(i, i2, th);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m7796d(Object obj, int i, int i2, Object obj2) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(i);
        sb.append((Object) " parameters found ");
        sb.append(i2);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m7797e(String str) throws GeneralSecurityException {
        throw new GeneralSecurityException(str);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m7798f(String str) throws zznn {
        throw new zznn(str);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m7799g(String str) throws pa5 {
        throw new pa5(str);
    }
}
