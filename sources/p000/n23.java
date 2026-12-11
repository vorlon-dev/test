package p000;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class n23 extends o23 {

    /* JADX INFO: renamed from: d */
    public static final lx4 f10929d;

    /* JADX INFO: renamed from: e */
    public static final lx4 f10930e;

    /* JADX INFO: renamed from: f */
    public static final lx4 f10931f;

    /* JADX INFO: renamed from: g */
    public static final lx4 f10932g;

    /* JADX INFO: renamed from: h */
    public static final lx4 f10933h;

    /* JADX INFO: renamed from: i */
    public static final lx4 f10934i;

    /* JADX INFO: renamed from: j */
    public static final Method f10935j;

    /* JADX INFO: renamed from: k */
    public static final Method f10936k;

    /* JADX INFO: renamed from: l */
    public static final Method f10937l;

    /* JADX INFO: renamed from: m */
    public static final Method f10938m;

    /* JADX INFO: renamed from: n */
    public static final Method f10939n;

    /* JADX INFO: renamed from: o */
    public static final Method f10940o;

    /* JADX INFO: renamed from: p */
    public static final Constructor f10941p;

    static {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Method method6;
        Logger logger = o23.f11555b;
        Class cls = Boolean.TYPE;
        Constructor<?> constructor = null;
        f10929d = new lx4((Object) null, "setUseSessionTickets", new Class[]{cls}, 22);
        f10930e = new lx4((Object) null, "setHostname", new Class[]{String.class}, 22);
        f10931f = new lx4(byte[].class, "getAlpnSelectedProtocol", new Class[0], 22);
        f10932g = new lx4((Object) null, "setAlpnProtocols", new Class[]{byte[].class}, 22);
        f10933h = new lx4(byte[].class, "getNpnSelectedProtocol", new Class[0], 22);
        f10934i = new lx4((Object) null, "setNpnProtocols", new Class[]{byte[].class}, 22);
        try {
            method = SSLParameters.class.getMethod("setApplicationProtocols", String[].class);
            try {
                method2 = SSLParameters.class.getMethod("getApplicationProtocols", null);
                try {
                    method3 = SSLSocket.class.getMethod("getApplicationProtocol", null);
                    try {
                        Class<?> cls2 = Class.forName("android.net.ssl.SSLSockets");
                        method4 = cls2.getMethod("isSupportedSocket", SSLSocket.class);
                        try {
                            method5 = cls2.getMethod("setUseSessionTickets", SSLSocket.class, cls);
                        } catch (ClassNotFoundException e) {
                            e = e;
                            logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                            method5 = null;
                        } catch (NoSuchMethodException e2) {
                            e = e2;
                            logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                            method5 = null;
                        }
                    } catch (ClassNotFoundException e3) {
                        e = e3;
                        method4 = null;
                    } catch (NoSuchMethodException e4) {
                        e = e4;
                        method4 = null;
                    }
                } catch (ClassNotFoundException e5) {
                    e = e5;
                    method3 = null;
                    method4 = method3;
                    logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                    method5 = null;
                    f10937l = method;
                    f10938m = method2;
                    f10939n = method3;
                    f10935j = method4;
                    f10936k = method5;
                    method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                    try {
                        constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                    } catch (ClassNotFoundException e6) {
                        e = e6;
                        logger.log(Level.FINER, "Failed to find Android 7.0+ APIs", (Throwable) e);
                    } catch (NoSuchMethodException e7) {
                        e = e7;
                        logger.log(Level.FINER, "Failed to find Android 7.0+ APIs", (Throwable) e);
                    }
                    f10940o = method6;
                    f10941p = constructor;
                } catch (NoSuchMethodException e8) {
                    e = e8;
                    method3 = null;
                    method4 = method3;
                    logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                    method5 = null;
                    f10937l = method;
                    f10938m = method2;
                    f10939n = method3;
                    f10935j = method4;
                    f10936k = method5;
                    method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                    constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                    f10940o = method6;
                    f10941p = constructor;
                }
            } catch (ClassNotFoundException e9) {
                e = e9;
                method2 = null;
                method3 = method2;
                method4 = method3;
                logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                method5 = null;
                f10937l = method;
                f10938m = method2;
                f10939n = method3;
                f10935j = method4;
                f10936k = method5;
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                f10940o = method6;
                f10941p = constructor;
            } catch (NoSuchMethodException e10) {
                e = e10;
                method2 = null;
                method3 = method2;
                method4 = method3;
                logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                method5 = null;
                f10937l = method;
                f10938m = method2;
                f10939n = method3;
                f10935j = method4;
                f10936k = method5;
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                f10940o = method6;
                f10941p = constructor;
            }
        } catch (ClassNotFoundException e11) {
            e = e11;
            method = null;
            method2 = null;
        } catch (NoSuchMethodException e12) {
            e = e12;
            method = null;
            method2 = null;
        }
        f10937l = method;
        f10938m = method2;
        f10939n = method3;
        f10935j = method4;
        f10936k = method5;
        try {
            method6 = SSLParameters.class.getMethod("setServerNames", List.class);
            constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
        } catch (ClassNotFoundException e13) {
            e = e13;
            method6 = null;
        } catch (NoSuchMethodException e14) {
            e = e14;
            method6 = null;
        }
        f10940o = method6;
        f10941p = constructor;
    }

    @Override // p000.o23
    /* JADX INFO: renamed from: a */
    public final void mo7617a(SSLSocket sSLSocket, String str, List list) {
        Constructor constructor;
        Method method;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((rh3) it.next()).f14760a);
        }
        boolean z = false;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        if (str != null) {
            try {
                try {
                    if (o23.m7945c(str)) {
                        Method method2 = f10935j;
                        if (method2 == null || !((Boolean) method2.invoke(null, sSLSocket)).booleanValue()) {
                            f10929d.m7330H(sSLSocket, Boolean.TRUE);
                        } else {
                            f10936k.invoke(null, sSLSocket, Boolean.TRUE);
                        }
                        Method method3 = f10940o;
                        if (method3 == null || (constructor = f10941p) == null) {
                            f10930e.m7330H(sSLSocket, str);
                        } else {
                            method3.invoke(sSLParameters, Collections.singletonList(constructor.newInstance(str)));
                        }
                    }
                } catch (InvocationTargetException e) {
                    qg1.m9205m(e);
                    return;
                }
            } catch (IllegalAccessException e2) {
                qg1.m9205m(e2);
                return;
            } catch (InstantiationException e3) {
                qg1.m9205m(e3);
                return;
            }
        }
        Method method4 = f10939n;
        if (method4 != null) {
            try {
                method4.invoke(sSLSocket, null);
                f10937l.invoke(sSLParameters, strArr);
                z = true;
            } catch (InvocationTargetException e4) {
                if (!(e4.getTargetException() instanceof UnsupportedOperationException)) {
                    throw e4;
                }
                o23.f11555b.log(Level.FINER, "setApplicationProtocol unsupported, will try old methods");
            }
        }
        sSLSocket.setSSLParameters(sSLParameters);
        if (z && (method = f10938m) != null && Arrays.equals(strArr, (String[]) method.invoke(sSLSocket.getSSLParameters(), null))) {
            return;
        }
        Object[] objArr = {ub3.m10357b(list)};
        ub3 ub3Var = this.f11557a;
        if (ub3Var.mo9185e() == 1) {
            f10932g.m7331I(sSLSocket, objArr);
        }
        if (ub3Var.mo9185e() != 3) {
            f10934i.m7331I(sSLSocket, objArr);
        } else {
            gu0.m4315f("We can not do TLS handshake on this Android version, please install the Google Play Services Dynamic Security Provider to use TLS");
        }
    }

    @Override // p000.o23
    /* JADX INFO: renamed from: b */
    public final String mo7618b(SSLSocket sSLSocket) {
        Logger logger = o23.f11555b;
        Method method = f10939n;
        if (method != null) {
            try {
                return (String) method.invoke(sSLSocket, null);
            } catch (IllegalAccessException e) {
                qg1.m9205m(e);
                return null;
            } catch (InvocationTargetException e2) {
                if (!(e2.getTargetException() instanceof UnsupportedOperationException)) {
                    qg1.m9205m(e2);
                    return null;
                }
                logger.log(Level.FINER, "Socket unsupported for getApplicationProtocol, will try old methods");
            }
        }
        ub3 ub3Var = this.f11557a;
        if (ub3Var.mo9185e() == 1) {
            try {
                byte[] bArr = (byte[]) f10931f.m7331I(sSLSocket, new Object[0]);
                if (bArr != null) {
                    return new String(bArr, eq4.f4537b);
                }
            } catch (Exception e3) {
                logger.log(Level.FINE, "Failed calling getAlpnSelectedProtocol()", (Throwable) e3);
            }
        }
        if (ub3Var.mo9185e() != 3) {
            try {
                byte[] bArr2 = (byte[]) f10933h.m7331I(sSLSocket, new Object[0]);
                if (bArr2 != null) {
                    return new String(bArr2, eq4.f4537b);
                }
            } catch (Exception e4) {
                logger.log(Level.FINE, "Failed calling getNpnSelectedProtocol()", (Throwable) e4);
            }
        }
        return null;
    }

    @Override // p000.o23
    /* JADX INFO: renamed from: d */
    public final String mo7619d(SSLSocket sSLSocket, String str, List list) {
        String strMo7618b = mo7618b(sSLSocket);
        return strMo7618b == null ? super.mo7619d(sSLSocket, str, list) : strMo7618b;
    }
}
