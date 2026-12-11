package p000;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.security.Provider;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sb3 extends ub3 {

    /* JADX INFO: renamed from: e */
    public final Method f15327e;

    /* JADX INFO: renamed from: f */
    public final Method f15328f;

    /* JADX INFO: renamed from: g */
    public final Method f15329g;

    /* JADX INFO: renamed from: h */
    public final Class f15330h;

    /* JADX INFO: renamed from: i */
    public final Class f15331i;

    public sb3(Method method, Method method2, Method method3, Class cls, Class cls2, Provider provider) {
        super(provider);
        this.f15327e = method;
        this.f15328f = method2;
        this.f15329g = method3;
        this.f15330h = cls;
        this.f15331i = cls2;
    }

    @Override // p000.ub3
    /* JADX INFO: renamed from: a */
    public final void mo9803a(SSLSocket sSLSocket) {
        try {
            this.f15329g.invoke(null, sSLSocket);
        } catch (IllegalAccessException unused) {
            a73.m199j();
        } catch (InvocationTargetException e) {
            ub3.f16873b.log(Level.FINE, "Failed to remove SSLSocket from Jetty ALPN", (Throwable) e);
        }
    }

    @Override // p000.ub3
    /* JADX INFO: renamed from: c */
    public final void mo9183c(SSLSocket sSLSocket, String str, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            rh3 rh3Var = (rh3) list.get(i);
            if (rh3Var != rh3.HTTP_1_0) {
                arrayList.add(rh3Var.f14760a);
            }
        }
        try {
            this.f15327e.invoke(null, sSLSocket, Proxy.newProxyInstance(ub3.class.getClassLoader(), new Class[]{this.f15330h, this.f15331i}, new tb3(arrayList)));
        } catch (IllegalAccessException e) {
            C0522cg.m1948h(e);
        } catch (InvocationTargetException e2) {
            C0522cg.m1948h(e2);
        }
    }

    @Override // p000.ub3
    /* JADX INFO: renamed from: d */
    public final String mo9184d(SSLSocket sSLSocket) {
        try {
            tb3 tb3Var = (tb3) Proxy.getInvocationHandler(this.f15328f.invoke(null, sSLSocket));
            boolean z = tb3Var.f16018b;
            if (!z && tb3Var.f16019c == null) {
                ub3.f16873b.log(Level.INFO, "ALPN callback dropped: SPDY and HTTP/2 are disabled. Is alpn-boot on the boot class path?");
                return null;
            }
            if (z) {
                return null;
            }
            return tb3Var.f16019c;
        } catch (IllegalAccessException unused) {
            a73.m199j();
            return null;
        } catch (InvocationTargetException unused2) {
            a73.m199j();
            return null;
        }
    }

    @Override // p000.ub3
    /* JADX INFO: renamed from: e */
    public final int mo9185e() {
        return 1;
    }
}
