package okhttp3.internal.platform.android;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
import okhttp3.internal.platform.AndroidPlatform;
import okhttp3.internal.platform.Platform;
import p000.C0522cg;
import p000.C2542my;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class AndroidSocketAdapter implements SocketAdapter {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: e */
    public static final AndroidSocketAdapter$Companion$factory$1 f12646e = new AndroidSocketAdapter$Companion$factory$1();

    /* JADX INFO: renamed from: a */
    public final Class f12647a;

    /* JADX INFO: renamed from: b */
    public final Method f12648b;

    /* JADX INFO: renamed from: c */
    public final Method f12649c;

    /* JADX INFO: renamed from: d */
    public final Method f12650d;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    public AndroidSocketAdapter(Class cls) throws NoSuchMethodException {
        this.f12647a = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        declaredMethod.getClass();
        this.f12648b = declaredMethod;
        cls.getMethod("setHostname", String.class);
        this.f12649c = cls.getMethod("getAlpnSelectedProtocol", null);
        this.f12650d = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    /* JADX INFO: renamed from: a */
    public final boolean mo8502a(SSLSocket sSLSocket) {
        return this.f12647a.isInstance(sSLSocket);
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    /* JADX INFO: renamed from: b */
    public final String mo8503b(SSLSocket sSLSocket) {
        if (this.f12647a.isInstance(sSLSocket)) {
            try {
                byte[] bArr = (byte[]) this.f12649c.invoke(sSLSocket, null);
                if (bArr != null) {
                    return new String(bArr, C2542my.f10865b);
                }
            } catch (IllegalAccessException e) {
                C0522cg.m1948h(e);
                return null;
            } catch (InvocationTargetException e2) {
                Throwable cause = e2.getCause();
                if (!(cause instanceof NullPointerException) || !nz1.m7903b(((NullPointerException) cause).getMessage(), "ssl == null")) {
                    C0522cg.m1948h(e2);
                    return null;
                }
            }
        }
        return null;
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    /* JADX INFO: renamed from: c */
    public final void mo8504c(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        if (this.f12647a.isInstance(sSLSocket)) {
            try {
                this.f12648b.invoke(sSLSocket, Boolean.TRUE);
                Method method = this.f12650d;
                Platform.Companion.getClass();
                method.invoke(sSLSocket, Platform.Companion.m8501b(list));
            } catch (IllegalAccessException e) {
                C0522cg.m1948h(e);
            } catch (InvocationTargetException e2) {
                C0522cg.m1948h(e2);
            }
        }
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final boolean isSupported() {
        AndroidPlatform.Companion.getClass();
        return AndroidPlatform.f12633e;
    }
}
