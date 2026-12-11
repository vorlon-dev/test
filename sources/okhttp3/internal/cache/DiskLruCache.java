package okhttp3.internal.cache;

import androidx.media3.extractor.metadata.icy.IcyHeaders;
import java.io.Closeable;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TimeZone;
import kotlin.Unit;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.Lockable;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.platform.Platform;
import p000.C0522cg;
import p000.C2771s;
import p000.C2802sp;
import p000.C2845ts;
import p000.a34;
import p000.ba0;
import p000.da3;
import p000.dc0;
import p000.gu0;
import p000.h44;
import p000.h61;
import p000.kl3;
import p000.ll3;
import p000.mz0;
import p000.nz1;
import p000.o74;
import p000.rm3;
import p000.v74;
import p000.vc4;
import p000.x34;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DiskLruCache implements Closeable, Flushable, Lockable {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: I */
    public static final rm3 f12214I = new rm3("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: J */
    public static final String f12215J = "CLEAN";

    /* JADX INFO: renamed from: K */
    public static final String f12216K = "DIRTY";

    /* JADX INFO: renamed from: L */
    public static final String f12217L = "REMOVE";

    /* JADX INFO: renamed from: M */
    public static final String f12218M = "READ";

    /* JADX INFO: renamed from: A */
    public boolean f12219A;

    /* JADX INFO: renamed from: B */
    public boolean f12220B;

    /* JADX INFO: renamed from: C */
    public boolean f12221C;

    /* JADX INFO: renamed from: D */
    public boolean f12222D;

    /* JADX INFO: renamed from: E */
    public boolean f12223E;

    /* JADX INFO: renamed from: F */
    public long f12224F;

    /* JADX INFO: renamed from: G */
    public final TaskQueue f12225G;

    /* JADX INFO: renamed from: H */
    public final DiskLruCache$cleanupTask$1 f12226H;

    /* JADX INFO: renamed from: a */
    public final da3 f12227a;

    /* JADX INFO: renamed from: b */
    public final DiskLruCache$fileSystem$1 f12228b;

    /* JADX INFO: renamed from: c */
    public final long f12229c;

    /* JADX INFO: renamed from: d */
    public final da3 f12230d;

    /* JADX INFO: renamed from: e */
    public final da3 f12231e;

    /* JADX INFO: renamed from: f */
    public final da3 f12232f;

    /* JADX INFO: renamed from: v */
    public long f12233v;

    /* JADX INFO: renamed from: w */
    public kl3 f12234w;

    /* JADX INFO: renamed from: x */
    public final LinkedHashMap f12235x;

    /* JADX INFO: renamed from: y */
    public int f12236y;

    /* JADX INFO: renamed from: z */
    public boolean f12237z;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class Editor {

        /* JADX INFO: renamed from: a */
        public final Entry f12238a;

        /* JADX INFO: renamed from: b */
        public final boolean[] f12239b;

        /* JADX INFO: renamed from: c */
        public boolean f12240c;

        public Editor(Entry entry) {
            boolean[] zArr;
            this.f12238a = entry;
            if (entry.f12246e) {
                zArr = null;
            } else {
                DiskLruCache.this.getClass();
                zArr = new boolean[2];
            }
            this.f12239b = zArr;
        }

        /* JADX INFO: renamed from: a */
        public final void m8301a() {
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache) {
                try {
                    if (this.f12240c) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (nz1.m7903b(this.f12238a.f12248g, this)) {
                        diskLruCache.m8297i(this, false);
                    }
                    this.f12240c = true;
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m8302b() {
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache) {
                try {
                    if (this.f12240c) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (nz1.m7903b(this.f12238a.f12248g, this)) {
                        diskLruCache.m8297i(this, true);
                    }
                    this.f12240c = true;
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m8303c() {
            Entry entry = this.f12238a;
            if (nz1.m7903b(entry.f12248g, this)) {
                DiskLruCache diskLruCache = DiskLruCache.this;
                if (diskLruCache.f12219A) {
                    diskLruCache.m8297i(this, false);
                } else {
                    entry.f12247f = true;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public final x34 m8304d(int i) {
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache) {
                try {
                    if (this.f12240c) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (!nz1.m7903b(this.f12238a.f12248g, this)) {
                        return new C2802sp();
                    }
                    if (!this.f12238a.f12246e) {
                        boolean[] zArr = this.f12239b;
                        zArr.getClass();
                        zArr[i] = true;
                    }
                    da3 da3Var = (da3) this.f12238a.f12245d.get(i);
                    try {
                        DiskLruCache$fileSystem$1 diskLruCache$fileSystem$1 = diskLruCache.f12228b;
                        diskLruCache$fileSystem$1.getClass();
                        da3Var.getClass();
                        return new FaultHidingSink(diskLruCache$fileSystem$1.mo3272U(da3Var), new C2845ts(6, diskLruCache, this));
                    } catch (FileNotFoundException unused) {
                        return new C2802sp();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class Entry {

        /* JADX INFO: renamed from: a */
        public final String f12242a;

        /* JADX INFO: renamed from: b */
        public final long[] f12243b;

        /* JADX INFO: renamed from: c */
        public final ArrayList f12244c;

        /* JADX INFO: renamed from: d */
        public final ArrayList f12245d;

        /* JADX INFO: renamed from: e */
        public boolean f12246e;

        /* JADX INFO: renamed from: f */
        public boolean f12247f;

        /* JADX INFO: renamed from: g */
        public Editor f12248g;

        /* JADX INFO: renamed from: h */
        public int f12249h;

        /* JADX INFO: renamed from: i */
        public long f12250i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ DiskLruCache f12251j;

        public Entry(DiskLruCache diskLruCache, String str) {
            str.getClass();
            this.f12251j = diskLruCache;
            this.f12242a = str;
            diskLruCache.getClass();
            this.f12243b = new long[2];
            this.f12244c = new ArrayList();
            this.f12245d = new ArrayList();
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < 2; i++) {
                sb.append(i);
                this.f12244c.add(this.f12251j.f12227a.m2946d(sb.toString()));
                sb.append(".tmp");
                this.f12245d.add(this.f12251j.f12227a.m2946d(sb.toString()));
                sb.setLength(length);
            }
        }

        /* JADX INFO: renamed from: a */
        public final Snapshot m8305a() {
            TimeZone timeZone = _UtilJvmKt.f12194a;
            if (!this.f12246e) {
                return null;
            }
            final DiskLruCache diskLruCache = this.f12251j;
            if (!diskLruCache.f12219A && (this.f12248g != null || this.f12247f)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            long[] jArr = (long[]) this.f12243b.clone();
            for (int i = 0; i < 2; i++) {
                try {
                    final h44 h44VarMo3273V = diskLruCache.f12228b.mo3273V((da3) this.f12244c.get(i));
                    if (!diskLruCache.f12219A) {
                        this.f12249h++;
                        h44VarMo3273V = new h61(h44VarMo3273V) { // from class: okhttp3.internal.cache.DiskLruCache$Entry$newSource$1

                            /* JADX INFO: renamed from: b */
                            public boolean f12252b;

                            @Override // p000.h61, java.io.Closeable, java.lang.AutoCloseable
                            public final void close() {
                                super.close();
                                if (this.f12252b) {
                                    return;
                                }
                                this.f12252b = true;
                                DiskLruCache diskLruCache2 = diskLruCache;
                                DiskLruCache.Entry entry = this;
                                synchronized (diskLruCache2) {
                                    try {
                                        int i2 = entry.f12249h - 1;
                                        entry.f12249h = i2;
                                        if (i2 == 0 && entry.f12247f) {
                                            diskLruCache2.m8294W(entry);
                                        }
                                        Unit unit = Unit.INSTANCE;
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                        };
                    }
                    arrayList.add(h44VarMo3273V);
                } catch (FileNotFoundException unused) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        _UtilCommonKt.m8257b((h44) it.next());
                    }
                    try {
                        diskLruCache.m8294W(this);
                        return null;
                    } catch (IOException unused2) {
                        return null;
                    }
                }
            }
            return new Snapshot(this.f12251j, this.f12242a, this.f12250i, arrayList, jArr);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class Snapshot implements Closeable {

        /* JADX INFO: renamed from: a */
        public final String f12255a;

        /* JADX INFO: renamed from: b */
        public final long f12256b;

        /* JADX INFO: renamed from: c */
        public final ArrayList f12257c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ DiskLruCache f12258d;

        public Snapshot(DiskLruCache diskLruCache, String str, long j, ArrayList arrayList, long[] jArr) {
            str.getClass();
            jArr.getClass();
            this.f12258d = diskLruCache;
            this.f12255a = str;
            this.f12256b = j;
            this.f12257c = arrayList;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            Iterator it = this.f12257c.iterator();
            while (it.hasNext()) {
                _UtilCommonKt.m8257b((h44) it.next());
            }
        }
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [okhttp3.internal.cache.DiskLruCache$cleanupTask$1] */
    public DiskLruCache(mz0 mz0Var, da3 da3Var, TaskRunner taskRunner) {
        mz0Var.getClass();
        taskRunner.getClass();
        this.f12227a = da3Var;
        this.f12228b = new DiskLruCache$fileSystem$1(mz0Var);
        this.f12229c = 52428800L;
        this.f12235x = new LinkedHashMap(0, 0.75f, true);
        this.f12225G = taskRunner.m8319d();
        final String strM10665r = vc4.m10665r(new StringBuilder(), _UtilJvmKt.f12195b, " Cache");
        this.f12226H = new Task(strM10665r) { // from class: okhttp3.internal.cache.DiskLruCache$cleanupTask$1
            @Override // okhttp3.internal.concurrent.Task
            /* JADX INFO: renamed from: a */
            public final long mo8306a() {
                DiskLruCache diskLruCache = this.f12259e;
                synchronized (diskLruCache) {
                    try {
                        if (!diskLruCache.f12220B || diskLruCache.f12221C) {
                            return -1L;
                        }
                        try {
                            diskLruCache.m8295X();
                        } catch (IOException unused) {
                            diskLruCache.f12222D = true;
                        }
                        try {
                            if (diskLruCache.m8288L()) {
                                diskLruCache.m8293V();
                                diskLruCache.f12236y = 0;
                            }
                        } catch (IOException unused2) {
                            diskLruCache.f12223E = true;
                            kl3 kl3Var = diskLruCache.f12234w;
                            if (kl3Var != null) {
                                _UtilCommonKt.m8257b(kl3Var);
                            }
                            diskLruCache.f12234w = new kl3(new C2802sp());
                        }
                        return -1L;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
        this.f12230d = da3Var.m2946d("journal");
        this.f12231e = da3Var.m2946d("journal.tmp");
        this.f12232f = da3Var.m2946d("journal.bkp");
    }

    /* JADX INFO: renamed from: Y */
    public static void m8287Y(String str) {
        if (f12214I.m9609b(str)) {
            return;
        }
        C0522cg.m1951k(ba0.m1371j('\"', "keys must match regex [a-z0-9_-]{1,120}: \"", str));
    }

    /* JADX INFO: renamed from: L */
    public final boolean m8288L() {
        int i = this.f12236y;
        return i >= 2000 && i >= this.f12235x.size();
    }

    /* JADX INFO: renamed from: Q */
    public final kl3 m8289Q() {
        DiskLruCache$fileSystem$1 diskLruCache$fileSystem$1 = this.f12228b;
        diskLruCache$fileSystem$1.getClass();
        da3 da3Var = this.f12230d;
        da3Var.getClass();
        return new kl3(new FaultHidingSink(diskLruCache$fileSystem$1.f12260b.mo3274b(da3Var), new C2771s(this, 6)));
    }

    /* JADX INFO: renamed from: S */
    public final void m8290S() {
        da3 da3Var = this.f12231e;
        DiskLruCache$fileSystem$1 diskLruCache$fileSystem$1 = this.f12228b;
        _UtilCommonKt.m8259d(diskLruCache$fileSystem$1, da3Var);
        Iterator it = this.f12235x.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            Entry entry = (Entry) next;
            int i = 0;
            if (entry.f12248g == null) {
                while (i < 2) {
                    this.f12233v += entry.f12243b[i];
                    i++;
                }
            } else {
                entry.f12248g = null;
                while (i < 2) {
                    _UtilCommonKt.m8259d(diskLruCache$fileSystem$1, (da3) entry.f12244c.get(i));
                    _UtilCommonKt.m8259d(diskLruCache$fileSystem$1, (da3) entry.f12245d.get(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m8291T() throws Throwable {
        h44 h44VarMo3273V = this.f12228b.mo3273V(this.f12230d);
        h44VarMo3273V.getClass();
        ll3 ll3Var = new ll3(h44VarMo3273V);
        try {
            String strMo1225j = ll3Var.mo1225j(Long.MAX_VALUE);
            String strMo1225j2 = ll3Var.mo1225j(Long.MAX_VALUE);
            String strMo1225j3 = ll3Var.mo1225j(Long.MAX_VALUE);
            String strMo1225j4 = ll3Var.mo1225j(Long.MAX_VALUE);
            String strMo1225j5 = ll3Var.mo1225j(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strMo1225j) || !IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(strMo1225j2) || !nz1.m7903b(String.valueOf(201105), strMo1225j3) || !nz1.m7903b(String.valueOf(2), strMo1225j4) || strMo1225j5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strMo1225j + ", " + strMo1225j2 + ", " + strMo1225j4 + ", " + strMo1225j5 + ']');
            }
            int i = 0;
            while (true) {
                try {
                    m8292U(ll3Var.mo1225j(Long.MAX_VALUE));
                    i++;
                } catch (EOFException unused) {
                    this.f12236y = i - this.f12235x.size();
                    if (ll3Var.mo1224e()) {
                        kl3 kl3Var = this.f12234w;
                        if (kl3Var != null) {
                            _UtilCommonKt.m8257b(kl3Var);
                        }
                        this.f12234w = m8289Q();
                    } else {
                        m8293V();
                    }
                    Unit unit = Unit.INSTANCE;
                    try {
                        ll3Var.close();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                ll3Var.close();
            } catch (Throwable th3) {
                dc0.m2966G(th, th3);
            }
        }
        if (th != null) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m8292U(String str) throws IOException {
        String strSubstring;
        int iM7983d1 = o74.m7983d1(str, ' ', 0, 6);
        if (iM7983d1 == -1) {
            gu0.m4318i("unexpected journal line: ".concat(str));
            return;
        }
        int i = iM7983d1 + 1;
        int iM7983d2 = o74.m7983d1(str, ' ', i, 4);
        LinkedHashMap linkedHashMap = this.f12235x;
        if (iM7983d2 == -1) {
            strSubstring = str.substring(i);
            String str2 = f12217L;
            if (iM7983d1 == str2.length() && v74.m10604R0(str, str2, false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iM7983d2);
        }
        Entry entry = (Entry) linkedHashMap.get(strSubstring);
        if (entry == null) {
            entry = new Entry(this, strSubstring);
            linkedHashMap.put(strSubstring, entry);
        }
        if (iM7983d2 != -1) {
            String str3 = f12215J;
            if (iM7983d1 == str3.length() && v74.m10604R0(str, str3, false)) {
                List listM8002w1 = o74.m8002w1(str.substring(iM7983d2 + 1), new char[]{' '});
                entry.f12246e = true;
                entry.f12248g = null;
                int size = listM8002w1.size();
                entry.f12251j.getClass();
                if (size != 2) {
                    a34.m137j(listM8002w1, "unexpected journal line: ");
                    return;
                }
                try {
                    int size2 = listM8002w1.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        entry.f12243b[i2] = Long.parseLong((String) listM8002w1.get(i2));
                    }
                    return;
                } catch (NumberFormatException unused) {
                    a34.m137j(listM8002w1, "unexpected journal line: ");
                    return;
                }
            }
        }
        if (iM7983d2 == -1) {
            String str4 = f12216K;
            if (iM7983d1 == str4.length() && v74.m10604R0(str, str4, false)) {
                entry.f12248g = new Editor(entry);
                return;
            }
        }
        if (iM7983d2 == -1) {
            String str5 = f12218M;
            if (iM7983d1 == str5.length() && v74.m10604R0(str, str5, false)) {
                return;
            }
        }
        gu0.m4318i("unexpected journal line: ".concat(str));
    }

    /* JADX INFO: renamed from: V */
    public final synchronized void m8293V() {
        Throwable th;
        try {
            kl3 kl3Var = this.f12234w;
            if (kl3Var != null) {
                kl3Var.close();
            }
            x34 x34VarMo3272U = this.f12228b.mo3272U(this.f12231e);
            x34VarMo3272U.getClass();
            kl3 kl3Var2 = new kl3(x34VarMo3272U);
            try {
                kl3Var2.mo6862m("libcore.io.DiskLruCache");
                kl3Var2.writeByte(10);
                kl3Var2.mo6862m(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                kl3Var2.writeByte(10);
                kl3Var2.mo6864y(201105L);
                kl3Var2.writeByte(10);
                kl3Var2.mo6864y(2L);
                kl3Var2.writeByte(10);
                kl3Var2.writeByte(10);
                for (Object obj : this.f12235x.values()) {
                    obj.getClass();
                    Entry entry = (Entry) obj;
                    if (entry.f12248g != null) {
                        kl3Var2.mo6862m(f12216K);
                        kl3Var2.writeByte(32);
                        kl3Var2.mo6862m(entry.f12242a);
                        kl3Var2.writeByte(10);
                    } else {
                        kl3Var2.mo6862m(f12215J);
                        kl3Var2.writeByte(32);
                        kl3Var2.mo6862m(entry.f12242a);
                        for (long j : entry.f12243b) {
                            kl3Var2.writeByte(32);
                            kl3Var2.mo6864y(j);
                        }
                        kl3Var2.writeByte(10);
                    }
                }
                Unit unit = Unit.INSTANCE;
                try {
                    kl3Var2.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    kl3Var2.close();
                } catch (Throwable th4) {
                    dc0.m2966G(th3, th4);
                }
                th = th3;
            }
            if (th != null) {
                throw th;
            }
            boolean zM7597z = this.f12228b.m7597z(this.f12230d);
            DiskLruCache$fileSystem$1 diskLruCache$fileSystem$1 = this.f12228b;
            if (zM7597z) {
                diskLruCache$fileSystem$1.mo3275i(this.f12230d, this.f12232f);
                this.f12228b.mo3275i(this.f12231e, this.f12230d);
                _UtilCommonKt.m8259d(this.f12228b, this.f12232f);
            } else {
                diskLruCache$fileSystem$1.mo3275i(this.f12231e, this.f12230d);
            }
            kl3 kl3Var3 = this.f12234w;
            if (kl3Var3 != null) {
                _UtilCommonKt.m8257b(kl3Var3);
            }
            this.f12234w = m8289Q();
            this.f12237z = false;
            this.f12223E = false;
        } catch (Throwable th5) {
            throw th5;
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m8294W(Entry entry) {
        kl3 kl3Var;
        String str = entry.f12242a;
        if (!this.f12219A) {
            if (entry.f12249h > 0 && (kl3Var = this.f12234w) != null) {
                kl3Var.mo6862m(f12216K);
                kl3Var.writeByte(32);
                kl3Var.mo6862m(str);
                kl3Var.writeByte(10);
                kl3Var.flush();
            }
            if (entry.f12249h > 0 || entry.f12248g != null) {
                entry.f12247f = true;
                return;
            }
        }
        Editor editor = entry.f12248g;
        if (editor != null) {
            editor.m8303c();
        }
        for (int i = 0; i < 2; i++) {
            _UtilCommonKt.m8259d(this.f12228b, (da3) entry.f12244c.get(i));
            long j = this.f12233v;
            long[] jArr = entry.f12243b;
            this.f12233v = j - jArr[i];
            jArr[i] = 0;
        }
        this.f12236y++;
        kl3 kl3Var2 = this.f12234w;
        if (kl3Var2 != null) {
            kl3Var2.mo6862m(f12217L);
            kl3Var2.writeByte(32);
            kl3Var2.mo6862m(str);
            kl3Var2.writeByte(10);
        }
        this.f12235x.remove(str);
        if (m8288L()) {
            this.f12225G.m8313d(this.f12226H, 0L);
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m8295X() {
        while (this.f12233v > this.f12229c) {
            for (Object obj : this.f12235x.values()) {
                obj.getClass();
                Entry entry = (Entry) obj;
                if (!entry.f12247f) {
                    m8294W(entry);
                }
            }
            return;
        }
        this.f12222D = false;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m8296b() {
        if (this.f12221C) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f12220B && !this.f12221C) {
                Collection collectionValues = this.f12235x.values();
                collectionValues.getClass();
                for (Entry entry : (Entry[]) collectionValues.toArray(new Entry[0])) {
                    entry.getClass();
                    Editor editor = entry.f12248g;
                    if (editor != null) {
                        editor.m8303c();
                    }
                }
                m8295X();
                kl3 kl3Var = this.f12234w;
                if (kl3Var != null) {
                    _UtilCommonKt.m8257b(kl3Var);
                }
                this.f12234w = null;
                this.f12221C = true;
                return;
            }
            this.f12221C = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.f12220B) {
            m8296b();
            m8295X();
            kl3 kl3Var = this.f12234w;
            kl3Var.getClass();
            kl3Var.flush();
        }
    }

    /* JADX INFO: renamed from: i */
    public final synchronized void m8297i(Editor editor, boolean z) {
        Entry entry = editor.f12238a;
        if (!nz1.m7903b(entry.f12248g, editor)) {
            throw new IllegalStateException("Check failed.");
        }
        if (z && !entry.f12246e) {
            for (int i = 0; i < 2; i++) {
                boolean[] zArr = editor.f12239b;
                zArr.getClass();
                if (!zArr[i]) {
                    editor.m8301a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!this.f12228b.m7597z((da3) entry.f12245d.get(i))) {
                    editor.m8301a();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            da3 da3Var = (da3) entry.f12245d.get(i2);
            if (!z || entry.f12247f) {
                _UtilCommonKt.m8259d(this.f12228b, da3Var);
            } else if (this.f12228b.m7597z(da3Var)) {
                da3 da3Var2 = (da3) entry.f12244c.get(i2);
                this.f12228b.mo3275i(da3Var, da3Var2);
                long j = entry.f12243b[i2];
                Long l = (Long) this.f12228b.m7596Q(da3Var2).f5615e;
                long jLongValue = l != null ? l.longValue() : 0L;
                entry.f12243b[i2] = jLongValue;
                this.f12233v = (this.f12233v - j) + jLongValue;
            }
        }
        entry.f12248g = null;
        if (entry.f12247f) {
            m8294W(entry);
            return;
        }
        this.f12236y++;
        kl3 kl3Var = this.f12234w;
        kl3Var.getClass();
        if (entry.f12246e || z) {
            entry.f12246e = true;
            kl3Var.mo6862m(f12215J);
            kl3Var.writeByte(32);
            kl3Var.mo6862m(entry.f12242a);
            for (long j2 : entry.f12243b) {
                kl3Var.writeByte(32);
                kl3Var.mo6864y(j2);
            }
            kl3Var.writeByte(10);
            if (z) {
                long j3 = this.f12224F;
                this.f12224F = 1 + j3;
                entry.f12250i = j3;
            }
        } else {
            this.f12235x.remove(entry.f12242a);
            kl3Var.mo6862m(f12217L);
            kl3Var.writeByte(32);
            kl3Var.mo6862m(entry.f12242a);
            kl3Var.writeByte(10);
        }
        kl3Var.flush();
        if (this.f12233v > this.f12229c || m8288L()) {
            this.f12225G.m8313d(this.f12226H, 0L);
        }
    }

    /* JADX INFO: renamed from: o */
    public final synchronized Editor m8298o(long j, String str) {
        str.getClass();
        m8300z();
        m8296b();
        m8287Y(str);
        Entry entry = (Entry) this.f12235x.get(str);
        if (j != -1 && (entry == null || entry.f12250i != j)) {
            return null;
        }
        if ((entry != null ? entry.f12248g : null) != null) {
            return null;
        }
        if (entry != null && entry.f12249h != 0) {
            return null;
        }
        if (!this.f12222D && !this.f12223E) {
            kl3 kl3Var = this.f12234w;
            kl3Var.getClass();
            kl3Var.mo6862m(f12216K);
            kl3Var.writeByte(32);
            kl3Var.mo6862m(str);
            kl3Var.writeByte(10);
            kl3Var.flush();
            if (this.f12237z) {
                return null;
            }
            if (entry == null) {
                entry = new Entry(this, str);
                this.f12235x.put(str, entry);
            }
            Editor editor = new Editor(entry);
            entry.f12248g = editor;
            return editor;
        }
        this.f12225G.m8313d(this.f12226H, 0L);
        return null;
    }

    /* JADX INFO: renamed from: p */
    public final synchronized Snapshot m8299p(String str) {
        str.getClass();
        m8300z();
        m8296b();
        m8287Y(str);
        Entry entry = (Entry) this.f12235x.get(str);
        if (entry == null) {
            return null;
        }
        Snapshot snapshotM8305a = entry.m8305a();
        if (snapshotM8305a == null) {
            return null;
        }
        this.f12236y++;
        kl3 kl3Var = this.f12234w;
        kl3Var.getClass();
        kl3Var.mo6862m(f12218M);
        kl3Var.writeByte(32);
        kl3Var.mo6862m(str);
        kl3Var.writeByte(10);
        if (m8288L()) {
            this.f12225G.m8313d(this.f12226H, 0L);
        }
        return snapshotM8305a;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x006e A[Catch: all -> 0x0033, TryCatch #4 {all -> 0x0033, blocks: (B:4:0x0003, B:8:0x000b, B:10:0x0015, B:13:0x0023, B:14:0x002d, B:17:0x0036, B:39:0x0074, B:41:0x0080, B:51:0x00c6, B:45:0x008b, B:47:0x00bf, B:49:0x00c3, B:50:0x00c5, B:38:0x006e, B:54:0x00cd, B:35:0x0068, B:19:0x0048, B:23:0x0054, B:46:0x00b5, B:32:0x0063), top: B:65:0x0003, inners: #0, #1, #2, #5 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00cd A[Catch: all -> 0x0033, TRY_ENTER, TryCatch #4 {all -> 0x0033, blocks: (B:4:0x0003, B:8:0x000b, B:10:0x0015, B:13:0x0023, B:14:0x002d, B:17:0x0036, B:39:0x0074, B:41:0x0080, B:51:0x00c6, B:45:0x008b, B:47:0x00bf, B:49:0x00c3, B:50:0x00c5, B:38:0x006e, B:54:0x00cd, B:35:0x0068, B:19:0x0048, B:23:0x0054, B:46:0x00b5, B:32:0x0063), top: B:65:0x0003, inners: #0, #1, #2, #5 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: z */
    public final synchronized void m8300z() {
        boolean z;
        try {
            TimeZone timeZone = _UtilJvmKt.f12194a;
            if (this.f12220B) {
                return;
            }
            if (this.f12228b.m7597z(this.f12232f)) {
                boolean zM7597z = this.f12228b.m7597z(this.f12230d);
                DiskLruCache$fileSystem$1 diskLruCache$fileSystem$1 = this.f12228b;
                da3 da3Var = this.f12232f;
                if (zM7597z) {
                    diskLruCache$fileSystem$1.getClass();
                    da3Var.getClass();
                    diskLruCache$fileSystem$1.mo3277p(da3Var);
                } else {
                    diskLruCache$fileSystem$1.mo3275i(da3Var, this.f12230d);
                }
            }
            DiskLruCache$fileSystem$1 diskLruCache$fileSystem$2 = this.f12228b;
            da3 da3Var2 = this.f12232f;
            byte[] bArr = _UtilCommonKt.f12192a;
            diskLruCache$fileSystem$2.getClass();
            da3Var2.getClass();
            x34 x34VarMo3272U = diskLruCache$fileSystem$2.mo3272U(da3Var2);
            try {
                try {
                    diskLruCache$fileSystem$2.f12260b.mo3277p(da3Var2);
                    if (x34VarMo3272U != null) {
                        try {
                            x34VarMo3272U.close();
                        } catch (Throwable unused) {
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if (x34VarMo3272U != null) {
                        try {
                            x34VarMo3272U.close();
                        } catch (Throwable th2) {
                            dc0.m2966G(th, th2);
                        }
                    }
                    th = th;
                    if (th != null) {
                        throw th;
                    }
                    diskLruCache$fileSystem$2.f12260b.mo3277p(da3Var2);
                    z = false;
                    this.f12219A = z;
                    if (this.f12228b.m7597z(this.f12230d)) {
                        try {
                            m8291T();
                            m8290S();
                            this.f12220B = true;
                            return;
                        } catch (IOException e) {
                            Platform.Companion.getClass();
                            Platform.f12639a.mo8498j("DiskLruCache " + this.f12227a + " is corrupt: " + e.getMessage() + ", removing", e, 5);
                            try {
                                close();
                                _UtilCommonKt.m8258c(this.f12228b, this.f12227a);
                                this.f12221C = false;
                                m8293V();
                                this.f12220B = true;
                            } catch (Throwable th3) {
                                this.f12221C = false;
                                throw th3;
                            }
                        }
                    }
                    m8293V();
                    this.f12220B = true;
                }
            } catch (IOException unused2) {
                Unit unit = Unit.INSTANCE;
                if (x34VarMo3272U != null) {
                    try {
                        x34VarMo3272U.close();
                    } catch (Throwable th4) {
                        th = th4;
                        if (th != null) {
                            throw th;
                        }
                        diskLruCache$fileSystem$2.f12260b.mo3277p(da3Var2);
                        z = false;
                        this.f12219A = z;
                        if (this.f12228b.m7597z(this.f12230d)) {
                            m8291T();
                            m8290S();
                            this.f12220B = true;
                            return;
                        }
                        m8293V();
                        this.f12220B = true;
                    }
                }
                th = null;
                if (th != null) {
                    throw th;
                }
                diskLruCache$fileSystem$2.f12260b.mo3277p(da3Var2);
                z = false;
            }
            this.f12219A = z;
            if (this.f12228b.m7597z(this.f12230d)) {
                m8291T();
                m8290S();
                this.f12220B = true;
                return;
            }
            m8293V();
            this.f12220B = true;
        } catch (Throwable th5) {
            throw th5;
        }
    }
}
