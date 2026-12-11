package p000;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class bd2 {

    /* JADX INFO: renamed from: a */
    public static volatile int f1455a;

    /* JADX INFO: renamed from: b */
    public static final hr2 f1456b = new hr2(1);

    /* JADX INFO: renamed from: c */
    public static final hr2 f1457c = new hr2(0);

    /* JADX INFO: renamed from: d */
    public static volatile hr2 f1458d;

    /* JADX INFO: renamed from: e */
    public static final String[] f1459e;

    static {
        String property;
        try {
            property = System.getProperty("slf4j.detectLoggerNameMismatch");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            property.equalsIgnoreCase("true");
        }
        f1459e = new String[]{"2.0"};
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m1413a() {
        ArrayList arrayList = new ArrayList();
        final ClassLoader classLoader = bd2.class.getClassLoader();
        String property = System.getProperty("slf4j.provider");
        hr2 hr2Var = null;
        if (property != null && !property.isEmpty()) {
            try {
                String str = "Attempting to load provider \"" + property + "\" specified via \"slf4j.provider\" system property";
                int i = bo3.f1652a;
                if (ba0.m1357C(2) >= ba0.m1357C(bo3.f1653b)) {
                    bo3.m1591b().println("SLF4J(I): ".concat(str));
                }
                hr2Var = (hr2) classLoader.loadClass(property).getConstructor(null).newInstance(null);
            } catch (ClassCastException e) {
                bo3.m1590a("Specified SLF4JServiceProvider (" + property + ") does not implement SLF4JServiceProvider interface", e);
            } catch (ClassNotFoundException e2) {
                e = e2;
                bo3.m1590a("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (IllegalAccessException e3) {
                e = e3;
                bo3.m1590a("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (InstantiationException e4) {
                e = e4;
                bo3.m1590a("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (NoSuchMethodException e5) {
                e = e5;
                bo3.m1590a("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (InvocationTargetException e6) {
                e = e6;
                bo3.m1590a("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            }
        }
        if (hr2Var != null) {
            arrayList.add(hr2Var);
            return arrayList;
        }
        Iterator it = (System.getSecurityManager() == null ? ServiceLoader.load(hr2.class, classLoader) : (ServiceLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: ad2
            @Override // java.security.PrivilegedAction
            public final Object run() {
                return ServiceLoader.load(hr2.class, classLoader);
            }
        })).iterator();
        while (it.hasNext()) {
            try {
                arrayList.add((hr2) it.next());
            } catch (ServiceConfigurationError e7) {
                bo3.m1591b().println("SLF4J(E): ".concat("A service provider failed to instantiate:\n" + e7.getMessage()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static yc2 m1414b(String str) {
        hr2 hr2Var;
        mm1 mm1Var;
        if (f1455a == 0) {
            synchronized (bd2.class) {
                try {
                    if (f1455a == 0) {
                        f1455a = 1;
                        m1415c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        int i = f1455a;
        if (i == 1) {
            hr2Var = f1456b;
        } else {
            if (i == 2) {
                C0522cg.m1953m("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also https://www.slf4j.org/codes.html#unsuccessfulInit");
                return null;
            }
            if (i == 3) {
                hr2Var = f1458d;
            } else {
                if (i != 4) {
                    C0522cg.m1953m("Unreachable code");
                    return null;
                }
                hr2Var = f1457c;
            }
        }
        switch (hr2Var.f6757a) {
            case 0:
                mm1Var = (sn5) hr2Var.f6758b;
                break;
            default:
                mm1Var = (fl0) hr2Var.f6758b;
                break;
        }
        return mm1Var.mo3661b(str);
    }

    /* JADX INFO: renamed from: c */
    public static final void m1415c() {
        try {
            ArrayList arrayListM1413a = m1413a();
            m1419g(arrayListM1413a);
            if (arrayListM1413a.isEmpty()) {
                f1455a = 4;
                bo3.m1592c("No SLF4J providers were found.");
                bo3.m1592c("Defaulting to no-operation (NOP) logger implementation");
                bo3.m1592c("See https://www.slf4j.org/codes.html#noProviders for further details.");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                try {
                    ClassLoader classLoader = bd2.class.getClassLoader();
                    Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources("org/slf4j/impl/StaticLoggerBinder.class") : classLoader.getResources("org/slf4j/impl/StaticLoggerBinder.class");
                    while (systemResources.hasMoreElements()) {
                        linkedHashSet.add(systemResources.nextElement());
                    }
                } catch (IOException e) {
                    bo3.m1590a("Error getting resources from path", e);
                }
                m1418f(linkedHashSet);
            } else {
                f1458d = (hr2) arrayListM1413a.get(0);
                f1458d.getClass();
                f1455a = 3;
                m1417e(arrayListM1413a);
            }
            m1416d();
            if (f1455a == 3) {
                try {
                    switch (f1458d.f6757a) {
                        case 0:
                            boolean z = false;
                            for (String str : f1459e) {
                                if ("2.0.99".startsWith(str)) {
                                    z = true;
                                }
                            }
                            if (z) {
                                return;
                            }
                            bo3.m1592c("The requested version 2.0.99 by your slf4j provider is not compatible with " + Arrays.asList(f1459e).toString());
                            bo3.m1592c("See https://www.slf4j.org/codes.html#version_mismatch for further details.");
                            return;
                        default:
                            throw new UnsupportedOperationException();
                    }
                } catch (Throwable th) {
                    bo3.m1590a("Unexpected problem occurred during version sanity check", th);
                }
            }
        } catch (Exception e2) {
            f1455a = 2;
            bo3.m1590a("Failed to instantiate SLF4J LoggerFactory", e2);
            qg1.m9203k("Unexpected initialization failure", e2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m1416d() {
        hr2 hr2Var = f1456b;
        synchronized (hr2Var) {
            try {
                ((fl0) hr2Var.f6758b).f5116a = true;
                fl0 fl0Var = (fl0) hr2Var.f6758b;
                fl0Var.getClass();
                for (q94 q94Var : new ArrayList(((ConcurrentHashMap) fl0Var.f5117b).values())) {
                    q94Var.f14003b = m1414b(q94Var.f14002a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        LinkedBlockingQueue linkedBlockingQueue = (LinkedBlockingQueue) ((fl0) f1456b.f6758b).f5118c;
        int size = linkedBlockingQueue.size();
        ArrayList<r94> arrayList = new ArrayList(128);
        int i = 0;
        while (linkedBlockingQueue.drainTo(arrayList, 128) != 0) {
            for (r94 r94Var : arrayList) {
                if (r94Var != null) {
                    q94 q94Var2 = r94Var.f14663b;
                    String str = q94Var2.f14002a;
                    if (q94Var2.f14003b == null) {
                        C0522cg.m1953m("Delegate logger cannot be null at this state.");
                        return;
                    } else if (!(q94Var2.f14003b instanceof gr2)) {
                        if (!q94Var2.m9174k()) {
                            bo3.m1592c(str);
                        } else if (q94Var2.mo9172i(r94Var.f14662a) && q94Var2.m9174k()) {
                            try {
                                q94Var2.f14005d.invoke(q94Var2.f14003b, r94Var);
                            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
                            }
                        }
                    }
                }
                int i2 = i + 1;
                if (i == 0) {
                    if (r94Var.f14663b.m9174k()) {
                        bo3.m1592c("A number (" + size + ") of logging calls during the initialization phase have been intercepted and are");
                        bo3.m1592c("now being replayed. These are subject to the filtering rules of the underlying logging system.");
                        bo3.m1592c("See also https://www.slf4j.org/codes.html#replay");
                    } else if (!(r94Var.f14663b.f14003b instanceof gr2)) {
                        bo3.m1592c("The following set of substitute loggers may have been accessed");
                        bo3.m1592c("during the initialization phase. Logging calls during this");
                        bo3.m1592c("phase were not honored. However, subsequent logging calls to these");
                        bo3.m1592c("loggers will work as normally expected.");
                        bo3.m1592c("See also https://www.slf4j.org/codes.html#substituteLogger");
                    }
                }
                i = i2;
            }
            arrayList.clear();
        }
        fl0 fl0Var2 = (fl0) f1456b.f6758b;
        ((ConcurrentHashMap) fl0Var2.f5117b).clear();
        ((LinkedBlockingQueue) fl0Var2.f5118c).clear();
    }

    /* JADX INFO: renamed from: e */
    public static void m1417e(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            C0522cg.m1953m("No providers were found which is impossible after successful initialization.");
            return;
        }
        if (arrayList.size() > 1) {
            String str = "Actual provider is of type [" + arrayList.get(0) + "]";
            int i = bo3.f1652a;
            if (ba0.m1357C(2) >= ba0.m1357C(bo3.f1653b)) {
                bo3.m1591b().println("SLF4J(I): ".concat(str));
                return;
            }
            return;
        }
        String str2 = "Connected with provider of type [" + ((hr2) arrayList.get(0)).getClass().getName() + "]";
        int i2 = bo3.f1652a;
        if (ba0.m1357C(1) >= ba0.m1357C(bo3.f1653b)) {
            bo3.m1591b().println("SLF4J(D): ".concat(str2));
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m1418f(LinkedHashSet linkedHashSet) {
        if (linkedHashSet.isEmpty()) {
            return;
        }
        bo3.m1592c("Class path contains SLF4J bindings targeting slf4j-api versions 1.7.x or earlier.");
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            bo3.m1592c("Ignoring binding found at [" + ((URL) it.next()) + "]");
        }
        bo3.m1592c("See https://www.slf4j.org/codes.html#ignoredBindings for an explanation.");
    }

    /* JADX INFO: renamed from: g */
    public static void m1419g(ArrayList arrayList) {
        if (arrayList.size() > 1) {
            bo3.m1592c("Class path contains multiple SLF4J providers.");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                bo3.m1592c("Found provider [" + ((hr2) it.next()) + "]");
            }
            bo3.m1592c("See https://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }
}
