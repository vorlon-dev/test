package okhttp3.internal.platform;

import android.content.Context;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.os.StrictMode;
import android.security.NetworkSecurityPolicy;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import okhttp3.OkHttpClient;
import okhttp3.internal.platform.android.AndroidCertificateChainCleaner;
import okhttp3.internal.platform.android.AndroidLog;
import okhttp3.internal.platform.android.AndroidSocketAdapter;
import okhttp3.internal.platform.android.BouncyCastleSocketAdapter;
import okhttp3.internal.platform.android.ConscryptSocketAdapter;
import okhttp3.internal.platform.android.DeferredSocketAdapter;
import okhttp3.internal.platform.android.SocketAdapter;
import okhttp3.internal.platform.android.StandardAndroidSocketAdapter;
import okhttp3.internal.tls.BasicCertificateChainCleaner;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.TrustRootIndex;
import p000.AbstractC2606oe;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidPlatform extends Platform implements ContextAwarePlatform {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: e */
    public static final boolean f12633e;

    /* JADX INFO: renamed from: c */
    public Context f12634c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f12635d;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class CustomTrustRootIndex implements TrustRootIndex {

        /* JADX INFO: renamed from: a */
        public final X509TrustManager f12636a;

        /* JADX INFO: renamed from: b */
        public final Method f12637b;

        public CustomTrustRootIndex(X509TrustManager x509TrustManager, Method method) {
            this.f12636a = x509TrustManager;
            this.f12637b = method;
        }

        @Override // okhttp3.internal.tls.TrustRootIndex
        /* JADX INFO: renamed from: a */
        public final X509Certificate mo8499a(X509Certificate x509Certificate) {
            try {
                Object objInvoke = this.f12637b.invoke(this.f12636a, x509Certificate);
                objInvoke.getClass();
                return ((TrustAnchor) objInvoke).getTrustedCert();
            } catch (IllegalAccessException e) {
                throw new AssertionError("unable to get issues and signature", e);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CustomTrustRootIndex)) {
                return false;
            }
            CustomTrustRootIndex customTrustRootIndex = (CustomTrustRootIndex) obj;
            return this.f12636a.equals(customTrustRootIndex.f12636a) && this.f12637b.equals(customTrustRootIndex.f12637b);
        }

        public final int hashCode() {
            return this.f12637b.hashCode() + (this.f12636a.hashCode() * 31);
        }

        public final String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.f12636a + ", findByIssuerAndSignatureMethod=" + this.f12637b + ')';
        }
    }

    static {
        Platform.Companion.getClass();
        f12633e = Build.VERSION.SDK_INT < 29;
    }

    public AndroidPlatform() {
        StandardAndroidSocketAdapter standardAndroidSocketAdapter;
        StandardAndroidSocketAdapter.Companion.getClass();
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketImpl"));
            Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketFactoryImpl"));
            Class.forName("com.android.org.conscrypt".concat(".SSLParametersImpl"));
            standardAndroidSocketAdapter = new StandardAndroidSocketAdapter(cls);
        } catch (Exception e) {
            CopyOnWriteArraySet copyOnWriteArraySet = AndroidLog.f12643a;
            AndroidLog.m8506a(OkHttpClient.class.getName(), 5, "unable to load android socket classes", e);
            standardAndroidSocketAdapter = null;
        }
        AndroidSocketAdapter.Companion.getClass();
        DeferredSocketAdapter deferredSocketAdapter = new DeferredSocketAdapter(AndroidSocketAdapter.f12646e);
        ConscryptSocketAdapter.Companion.getClass();
        DeferredSocketAdapter deferredSocketAdapter2 = new DeferredSocketAdapter(ConscryptSocketAdapter.f12653a);
        BouncyCastleSocketAdapter.Companion.getClass();
        ArrayList arrayListM8108x = AbstractC2606oe.m8108x(new SocketAdapter[]{standardAndroidSocketAdapter, deferredSocketAdapter, deferredSocketAdapter2, new DeferredSocketAdapter(BouncyCastleSocketAdapter.f12651a)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListM8108x) {
            if (((SocketAdapter) obj).isSupported()) {
                arrayList.add(obj);
            }
        }
        this.f12635d = arrayList;
    }

    @Override // okhttp3.internal.platform.ContextAwarePlatform
    /* JADX INFO: renamed from: a */
    public final Context mo8487a() {
        return this.f12634c;
    }

    @Override // okhttp3.internal.platform.ContextAwarePlatform
    /* JADX INFO: renamed from: b */
    public final void mo8488b(Context context) {
        this.f12634c = context;
    }

    @Override // okhttp3.internal.platform.Platform
    /* JADX INFO: renamed from: c */
    public final CertificateChainCleaner mo8489c(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        AndroidCertificateChainCleaner.Companion.getClass();
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        AndroidCertificateChainCleaner androidCertificateChainCleaner = x509TrustManagerExtensions != null ? new AndroidCertificateChainCleaner(x509TrustManager, x509TrustManagerExtensions) : null;
        return androidCertificateChainCleaner != null ? androidCertificateChainCleaner : new BasicCertificateChainCleaner(mo8490d(x509TrustManager));
    }

    @Override // okhttp3.internal.platform.Platform
    /* JADX INFO: renamed from: d */
    public final TrustRootIndex mo8490d(X509TrustManager x509TrustManager) {
        try {
            StrictMode.noteSlowCall("buildTrustRootIndex");
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new CustomTrustRootIndex(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.mo8490d(x509TrustManager);
        }
    }

    @Override // okhttp3.internal.platform.Platform
    /* JADX INFO: renamed from: e */
    public final void mo8491e(SSLSocket sSLSocket, String str, List list) {
        Object next;
        list.getClass();
        Iterator it = this.f12635d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((SocketAdapter) next).mo8502a(sSLSocket));
        SocketAdapter socketAdapter = (SocketAdapter) next;
        if (socketAdapter != null) {
            socketAdapter.mo8504c(sSLSocket, str, list);
        }
    }

    @Override // okhttp3.internal.platform.Platform
    /* JADX INFO: renamed from: f */
    public final void mo8497f(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        inetSocketAddress.getClass();
        try {
            socket.connect(inetSocketAddress, i);
        } catch (ClassCastException e) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e;
            }
            throw new IOException("Exception in connect", e);
        }
    }

    @Override // okhttp3.internal.platform.Platform
    /* JADX INFO: renamed from: g */
    public final String mo8492g(SSLSocket sSLSocket) {
        Object next;
        Iterator it = this.f12635d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((SocketAdapter) next).mo8502a(sSLSocket));
        SocketAdapter socketAdapter = (SocketAdapter) next;
        if (socketAdapter != null) {
            return socketAdapter.mo8503b(sSLSocket);
        }
        return null;
    }

    @Override // okhttp3.internal.platform.Platform
    /* JADX INFO: renamed from: i */
    public final boolean mo8494i(String str) {
        str.getClass();
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // okhttp3.internal.platform.Platform
    /* JADX INFO: renamed from: j */
    public final void mo8498j(String str, Throwable th, int i) {
        if (i == 5) {
            Log.w("OkHttp", str, th);
        } else {
            Log.i("OkHttp", str, th);
        }
    }

    @Override // okhttp3.internal.platform.Platform
    /* JADX INFO: renamed from: l */
    public final SSLContext mo8496l() {
        StrictMode.noteSlowCall("newSSLContext");
        return super.mo8496l();
    }
}
