package io.ktor.client.plugins.cookies;

import io.ktor.http.Cookie;
import io.ktor.http.Url;
import io.ktor.util.date.GMTDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2686q2;
import p000.dr2;
import p000.fr2;
import p000.h10;
import p000.j10;
import p000.kh0;
import p000.l91;
import p000.n91;
import p000.nz1;
import p000.o74;
import p000.si0;
import p000.vz1;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class AcceptAllCookiesStorage implements CookiesStorage {
    private final l91 clock;
    private final List<CookieWithTimestamp> container;
    private final dr2 mutex;
    private volatile /* synthetic */ long oldestCookie;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class CookieWithTimestamp {
        private final Cookie cookie;
        private final long createdAt;

        public CookieWithTimestamp(Cookie cookie, long j) {
            cookie.getClass();
            this.cookie = cookie;
            this.createdAt = j;
        }

        public static /* synthetic */ CookieWithTimestamp copy$default(CookieWithTimestamp cookieWithTimestamp, Cookie cookie, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                cookie = cookieWithTimestamp.cookie;
            }
            if ((i & 2) != 0) {
                j = cookieWithTimestamp.createdAt;
            }
            return cookieWithTimestamp.copy(cookie, j);
        }

        public final Cookie component1() {
            return this.cookie;
        }

        public final long component2() {
            return this.createdAt;
        }

        public final CookieWithTimestamp copy(Cookie cookie, long j) {
            cookie.getClass();
            return new CookieWithTimestamp(cookie, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CookieWithTimestamp)) {
                return false;
            }
            CookieWithTimestamp cookieWithTimestamp = (CookieWithTimestamp) obj;
            return nz1.m7903b(this.cookie, cookieWithTimestamp.cookie) && this.createdAt == cookieWithTimestamp.createdAt;
        }

        public final Cookie getCookie() {
            return this.cookie;
        }

        public final long getCreatedAt() {
            return this.createdAt;
        }

        public int hashCode() {
            return Long.hashCode(this.createdAt) + (this.cookie.hashCode() * 31);
        }

        public String toString() {
            return "CookieWithTimestamp(cookie=" + this.cookie + ", createdAt=" + this.createdAt + ')';
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$addCookie$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.cookies.AcceptAllCookiesStorage", m6770f = "AcceptAllCookiesStorage.kt", m6771l = {79}, m6772m = "addCookie")
    public static final class C18681 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C18681(Continuation<? super C18681> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AcceptAllCookiesStorage.this.addCookie(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$get$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.cookies.AcceptAllCookiesStorage", m6770f = "AcceptAllCookiesStorage.kt", m6771l = {79}, m6772m = "get")
    public static final class C18691 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C18691(Continuation<? super C18691> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AcceptAllCookiesStorage.this.get(null, this);
        }
    }

    public AcceptAllCookiesStorage(l91 l91Var) {
        l91Var.getClass();
        this.clock = l91Var;
        this.container = new ArrayList();
        this.oldestCookie = 0L;
        this.mutex = new fr2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addCookie$lambda$7$lambda$5(Cookie cookie, Url url, CookieWithTimestamp cookieWithTimestamp) {
        cookieWithTimestamp.getClass();
        Cookie cookieComponent1 = cookieWithTimestamp.component1();
        return nz1.m7903b(cookieComponent1.getName(), cookie.getName()) && CookiesStorageKt.matches(cookieComponent1, url);
    }

    private final void cleanup(final long j) {
        h10.m4375Q0(this.container, new n91() { // from class: io.ktor.client.plugins.cookies.b
            @Override // p000.n91
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AcceptAllCookiesStorage.cleanup$lambda$8(this.f7408a, j, (AcceptAllCookiesStorage.CookieWithTimestamp) obj));
            }
        });
        long jMin = Long.MAX_VALUE;
        for (CookieWithTimestamp cookieWithTimestamp : this.container) {
            Long lMaxAgeOrExpires = maxAgeOrExpires(cookieWithTimestamp.component1(), cookieWithTimestamp.component2());
            if (lMaxAgeOrExpires != null) {
                jMin = Math.min(jMin, lMaxAgeOrExpires.longValue());
            }
        }
        this.oldestCookie = jMin;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean cleanup$lambda$8(AcceptAllCookiesStorage acceptAllCookiesStorage, long j, CookieWithTimestamp cookieWithTimestamp) {
        cookieWithTimestamp.getClass();
        Long lMaxAgeOrExpires = acceptAllCookiesStorage.maxAgeOrExpires(cookieWithTimestamp.component1(), cookieWithTimestamp.component2());
        return lMaxAgeOrExpires != null && lMaxAgeOrExpires.longValue() < j;
    }

    private final Long maxAgeOrExpires(Cookie cookie, long j) {
        long timestamp;
        Integer maxAgeInt = cookie.getMaxAgeInt();
        if (maxAgeInt != null) {
            timestamp = (((long) maxAgeInt.intValue()) * 1000) + j;
        } else {
            GMTDate expires = cookie.getExpires();
            if (expires == null) {
                return null;
            }
            timestamp = expires.getTimestamp();
        }
        return Long.valueOf(timestamp);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cookies.CookiesStorage
    public Object addCookie(final Url url, final Cookie cookie, Continuation<? super Unit> continuation) {
        C18681 c18681;
        fr2 fr2Var;
        dr2 dr2Var;
        if (continuation instanceof C18681) {
            c18681 = (C18681) continuation;
            int i = c18681.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c18681.label = i - Integer.MIN_VALUE;
            } else {
                c18681 = new C18681(continuation);
            }
        } else {
            c18681 = new C18681(continuation);
        }
        Object obj = c18681.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c18681.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            if (o74.m7986g1(cookie.getName())) {
                return Unit.INSTANCE;
            }
            dr2 dr2Var2 = this.mutex;
            c18681.L$0 = url;
            c18681.L$1 = cookie;
            c18681.L$2 = dr2Var2;
            c18681.label = 1;
            fr2Var = (fr2) dr2Var2;
            if (fr2Var.m3855d(c18681) == coroutine_suspended) {
                dr2Var = fr2Var;
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dr2 dr2Var3 = (dr2) c18681.L$2;
            cookie = (Cookie) c18681.L$1;
            Url url2 = (Url) c18681.L$0;
            AbstractC2425a.m6890b(obj);
            dr2Var = dr2Var3;
            url = url2;
        }
        try {
            dr2Var = fr2Var;
            h10.m4375Q0(this.container, new n91() { // from class: io.ktor.client.plugins.cookies.a
                @Override // p000.n91
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(AcceptAllCookiesStorage.addCookie$lambda$7$lambda$5(cookie, url, (AcceptAllCookiesStorage.CookieWithTimestamp) obj2));
                }
            });
            long jLongValue = ((Number) this.clock.invoke()).longValue();
            this.container.add(new CookieWithTimestamp(CookiesStorageKt.fillDefaults(cookie, url), jLongValue));
            Long lMaxAgeOrExpires = maxAgeOrExpires(cookie, jLongValue);
            if (lMaxAgeOrExpires != null) {
                long jLongValue2 = lMaxAgeOrExpires.longValue();
                if (this.oldestCookie > jLongValue2) {
                    this.oldestCookie = jLongValue2;
                }
                Unit unit = Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        } finally {
            ((fr2) dr2Var).m3857f(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cookies.CookiesStorage
    public Object get(Url url, Continuation<? super List<Cookie>> continuation) {
        C18691 c18691;
        fr2 fr2Var;
        dr2 dr2Var;
        if (continuation instanceof C18691) {
            c18691 = (C18691) continuation;
            int i = c18691.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c18691.label = i - Integer.MIN_VALUE;
            } else {
                c18691 = new C18691(continuation);
            }
        } else {
            c18691 = new C18691(continuation);
        }
        Object obj = c18691.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c18691.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            dr2 dr2Var2 = this.mutex;
            c18691.L$0 = url;
            c18691.L$1 = dr2Var2;
            c18691.label = 1;
            fr2Var = (fr2) dr2Var2;
            if (fr2Var.m3855d(c18691) == coroutine_suspended) {
                dr2Var = fr2Var;
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dr2 dr2Var3 = (dr2) c18691.L$1;
            Url url2 = (Url) c18691.L$0;
            AbstractC2425a.m6890b(obj);
            dr2Var = dr2Var3;
            url = url2;
        }
        try {
            dr2Var = fr2Var;
            long jLongValue = ((Number) this.clock.invoke()).longValue();
            if (jLongValue >= this.oldestCookie) {
                cleanup(jLongValue);
            }
            List<CookieWithTimestamp> list = this.container;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (CookiesStorageKt.matches(((CookieWithTimestamp) obj2).getCookie(), url)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(j10.m6215t0(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((CookieWithTimestamp) it.next()).getCookie());
            }
            return arrayList2;
        } finally {
            ((fr2) dr2Var).m3857f(null);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AcceptAllCookiesStorage() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ AcceptAllCookiesStorage(l91 l91Var, int i, si0 si0Var) {
        this((i & 1) != 0 ? new C2686q2(0) : l91Var);
    }
}
