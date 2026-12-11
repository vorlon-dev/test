package p000;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rb3 extends ub3 {

    /* JADX INFO: renamed from: e */
    public final Method f14686e;

    /* JADX INFO: renamed from: f */
    public final Method f14687f;

    public rb3(Provider provider, Method method, Method method2) {
        super(provider);
        this.f14686e = method;
        this.f14687f = method2;
    }

    @Override // p000.ub3
    /* JADX INFO: renamed from: c */
    public final void mo9183c(SSLSocket sSLSocket, String str, List list) {
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rh3 rh3Var = (rh3) it.next();
            if (rh3Var != rh3.HTTP_1_0) {
                arrayList.add(rh3Var.f14760a);
            }
        }
        try {
            this.f14686e.invoke(sSLParameters, arrayList.toArray(new String[arrayList.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException e) {
            qg1.m9205m(e);
        } catch (InvocationTargetException e2) {
            qg1.m9205m(e2);
        }
    }

    @Override // p000.ub3
    /* JADX INFO: renamed from: d */
    public final String mo9184d(SSLSocket sSLSocket) {
        try {
            return (String) this.f14687f.invoke(sSLSocket, null);
        } catch (IllegalAccessException e) {
            qg1.m9205m(e);
            return null;
        } catch (InvocationTargetException e2) {
            qg1.m9205m(e2);
            return null;
        }
    }

    @Override // p000.ub3
    /* JADX INFO: renamed from: e */
    public final int mo9185e() {
        return 1;
    }
}
