package okhttp3;

import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.connection.RealCall;
import p000.k15;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Dispatcher {

    /* JADX INFO: renamed from: a */
    public ThreadPoolExecutor f12009a;

    /* JADX INFO: renamed from: b */
    public final ArrayDeque f12010b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    public final ArrayDeque f12011c = new ArrayDeque();

    /* JADX INFO: renamed from: d */
    public final ArrayDeque f12012d = new ArrayDeque();

    /* JADX INFO: renamed from: a */
    public final synchronized ExecutorService m8196a() {
        ThreadPoolExecutor threadPoolExecutor;
        try {
            if (this.f12009a == null) {
                this.f12009a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new k15(_UtilJvmKt.f12195b + " Dispatcher", false));
            }
            threadPoolExecutor = this.f12009a;
            threadPoolExecutor.getClass();
        } catch (Throwable th) {
            throw th;
        }
        return threadPoolExecutor;
    }

    /* JADX INFO: renamed from: b */
    public final RealCall.AsyncCall m8197b(String str) {
        Iterator it = this.f12011c.iterator();
        it.getClass();
        while (it.hasNext()) {
            RealCall.AsyncCall asyncCall = (RealCall.AsyncCall) it.next();
            if (nz1.m7903b(RealCall.this.f12352b.f12120a.f12027d, str)) {
                return asyncCall;
            }
        }
        Iterator it2 = this.f12010b.iterator();
        it2.getClass();
        while (it2.hasNext()) {
            RealCall.AsyncCall asyncCall2 = (RealCall.AsyncCall) it2.next();
            if (nz1.m7903b(RealCall.this.f12352b.f12120a.f12027d, str)) {
                return asyncCall2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m8198c(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            Unit unit = Unit.INSTANCE;
        }
        m8200e();
    }

    /* JADX INFO: renamed from: d */
    public final void m8199d(RealCall.AsyncCall asyncCall) {
        asyncCall.f12363b.decrementAndGet();
        m8198c(this.f12011c, asyncCall);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    /* JADX WARN: Code duplicated, block: B:31:0x0093  */
    /* JADX WARN: Code duplicated, block: B:33:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public final void m8200e() {
        int i;
        int size;
        RealCall.AsyncCall asyncCall;
        int size2;
        RealCall.AsyncCall asyncCall2;
        TimeZone timeZone = _UtilJvmKt.f12194a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = this.f12010b.iterator();
                it.getClass();
                while (it.hasNext()) {
                    RealCall.AsyncCall asyncCall3 = (RealCall.AsyncCall) it.next();
                    if (this.f12011c.size() >= 64) {
                        break;
                    }
                    if (asyncCall3.f12363b.get() < 5) {
                        it.remove();
                        asyncCall3.f12363b.incrementAndGet();
                        arrayList.add(asyncCall3);
                        this.f12011c.add(asyncCall3);
                    }
                }
                synchronized (this) {
                    this.f12011c.size();
                    this.f12012d.size();
                }
                i = 0;
                if (!((ThreadPoolExecutor) m8196a()).isShutdown()) {
                    size2 = arrayList.size();
                    while (i < size2) {
                        asyncCall2 = (RealCall.AsyncCall) arrayList.get(i);
                        asyncCall2.f12363b.decrementAndGet();
                        synchronized (this) {
                            this.f12011c.remove(asyncCall2);
                        }
                        InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                        interruptedIOException.initCause(null);
                        RealCall realCall = RealCall.this;
                        realCall.m8384i(interruptedIOException);
                        asyncCall2.f12362a.onFailure(realCall, interruptedIOException);
                        i++;
                    }
                }
                size = arrayList.size();
                while (i < size) {
                    asyncCall = (RealCall.AsyncCall) arrayList.get(i);
                    ExecutorService executorServiceM8196a = m8196a();
                    asyncCall.getClass();
                    RealCall realCall2 = RealCall.this;
                    realCall2.f12351a.f12054a.getClass();
                    try {
                        try {
                            ((ThreadPoolExecutor) executorServiceM8196a).execute(asyncCall);
                        } catch (RejectedExecutionException e) {
                            InterruptedIOException interruptedIOException2 = new InterruptedIOException("executor rejected");
                            interruptedIOException2.initCause(e);
                            RealCall realCall3 = RealCall.this;
                            realCall3.m8384i(interruptedIOException2);
                            asyncCall.f12362a.onFailure(realCall3, interruptedIOException2);
                            realCall2.f12351a.f12054a.m8199d(asyncCall);
                        }
                        i++;
                    } catch (Throwable th) {
                        realCall2.f12351a.f12054a.m8199d(asyncCall);
                        throw th;
                    }
                }
                return;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Unit unit = Unit.INSTANCE;
        i = 0;
        if (!((ThreadPoolExecutor) m8196a()).isShutdown()) {
            size = arrayList.size();
            while (i < size) {
                asyncCall = (RealCall.AsyncCall) arrayList.get(i);
                ExecutorService executorServiceM8196a2 = m8196a();
                asyncCall.getClass();
                RealCall realCall4 = RealCall.this;
                realCall4.f12351a.f12054a.getClass();
                ((ThreadPoolExecutor) executorServiceM8196a2).execute(asyncCall);
                i++;
            }
            return;
        }
        size2 = arrayList.size();
        while (i < size2) {
            asyncCall2 = (RealCall.AsyncCall) arrayList.get(i);
            asyncCall2.f12363b.decrementAndGet();
            synchronized (this) {
                this.f12011c.remove(asyncCall2);
                InterruptedIOException interruptedIOException3 = new InterruptedIOException("executor rejected");
                interruptedIOException3.initCause(null);
                RealCall realCall5 = RealCall.this;
                realCall5.m8384i(interruptedIOException3);
                asyncCall2.f12362a.onFailure(realCall5, interruptedIOException3);
                i++;
            }
        }
    }
}
