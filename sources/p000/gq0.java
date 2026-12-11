package p000;

import io.ktor.sse.ServerSentEventKt;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class gq0 extends yt2 implements Iterable {

    /* JADX INFO: renamed from: v */
    public static final List f6071v = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: w */
    public static final fq0 f6072w = new fq0(0);

    /* JADX INFO: renamed from: x */
    public static final String f6073x;

    /* JADX INFO: renamed from: d */
    public final ic4 f6074d;

    /* JADX INFO: renamed from: e */
    public fq0 f6075e;

    /* JADX INFO: renamed from: f */
    public C2998xf f6076f;

    static {
        Pattern.compile("\\s+");
        f6073x = "/".concat("baseUri");
    }

    public gq0(ic4 ic4Var, String str, C2998xf c2998xf) {
        oq4.m8563C(ic4Var);
        this.f6075e = f6072w;
        this.f6076f = c2998xf;
        this.f6074d = ic4Var;
        if (j74.m6347f(str)) {
            return;
        }
        oq4.m8563C(str);
        m4247J(str);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0023  */
    /* JADX INFO: renamed from: F */
    public static void m4241F(StringBuilder sb, wc4 wc4Var) {
        String strM6322D = wc4Var.m6322D();
        gq0 gq0Var = wc4Var.f20004a;
        if (gq0Var != null) {
            int i = 0;
            do {
                if ((gq0Var.f6074d.f7132d & 64) == 0) {
                    gq0Var = gq0Var.f20004a;
                    i++;
                    if (i >= 6) {
                        break;
                    }
                }
            } while (gq0Var != null);
            if (!(wc4Var instanceof C2435ku)) {
                j74.m6342a(sb, strM6322D, wc4.m10979G(sb));
                return;
            }
        } else if (!(wc4Var instanceof C2435ku)) {
            j74.m6342a(sb, strM6322D, wc4.m10979G(sb));
            return;
        }
        sb.append(strM6322D);
    }

    /* JADX INFO: renamed from: D */
    public final void m4242D(yt2 yt2Var) {
        oq4.m8563C(yt2Var);
        gq0 gq0Var = yt2Var.f20004a;
        if (gq0Var != null) {
            gq0Var.mo10581A(yt2Var);
        }
        yt2Var.f20004a = this;
        mo4259k();
        this.f6075e.add(yt2Var);
        yt2Var.f20005b = this.f6075e.size() - 1;
    }

    /* JADX INFO: renamed from: E */
    public final gq0 m4243E(String str) {
        String str2 = this.f6074d.f7129a;
        un0 un0VarM11750w = m11750w();
        y93 y93Var = un0VarM11750w != null ? un0VarM11750w.f17088z : new y93(new kh1());
        lc4 lc4VarM11540a = y93Var.m11540a();
        v93 v93Var = y93Var.f19486c;
        lc4VarM11540a.getClass();
        gq0 gq0Var = new gq0(lc4VarM11540a.m7181d(str, null, str2, v93Var.f17547a), mo4255f(), null);
        m4242D(gq0Var);
        return gq0Var;
    }

    /* JADX INFO: renamed from: G */
    public final List m4244G() {
        List list;
        Integer num;
        C2998xf c2998xf = this.f6076f;
        if (c2998xf != null && c2998xf.m11281h("/jsoup.userdata")) {
            Map mapM11287o = this.f6076f.m11287o();
            WeakReference weakReference = (WeakReference) mapM11287o.get("jsoup.childEls");
            if (weakReference != null && (list = (List) weakReference.get()) != null && (num = (Integer) mapM11287o.get("jsoup.childElsMod")) != null && num.intValue() == this.f6075e.m3836c()) {
                return list;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: H */
    public final List m4245H() {
        List listM4244G;
        if (this.f6075e.size() == 0) {
            return f6071v;
        }
        synchronized (this.f6075e) {
            try {
                listM4244G = m4244G();
                if (listM4244G == null) {
                    listM4244G = m4249L(gq0.class);
                    Map mapM11287o = mo4254e().m11287o();
                    mapM11287o.put("jsoup.childEls", new WeakReference(listM4244G));
                    mapM11287o.put("jsoup.childElsMod", Integer.valueOf(this.f6075e.m3836c()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return listM4244G;
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public gq0 mo4257i() {
        return (gq0) super.mo4257i();
    }

    /* JADX INFO: renamed from: J */
    public final void m4247J(String str) {
        mo4254e().m11285m(f6073x, str);
    }

    /* JADX INFO: renamed from: K */
    public final int m4248K() {
        gq0 gq0Var = this.f20004a;
        if (gq0Var == null) {
            return 0;
        }
        List listM4245H = gq0Var.m4245H();
        int size = listM4245H.size();
        for (int i = 0; i < size; i++) {
            if (listM4245H.get(i) == this) {
                return i;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: L */
    public final List m4249L(final Class cls) {
        return (List) this.f6075e.stream().filter(new Predicate() { // from class: eq0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return cls.isInstance((yt2) obj);
            }
        }).map(new d60(cls, 2)).collect(Collectors.collectingAndThen(Collectors.toList(), new ib0(3)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: M */
    public final gq0 m4250M() {
        int size = this.f6075e.size();
        for (int i = 0; i < size; i++) {
            yt2 yt2Var = (yt2) this.f6075e.get(i);
            if (yt2Var instanceof gq0) {
                return (gq0) yt2Var;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m4251N() {
        return (this.f6074d.f7132d & 4) != 0;
    }

    /* JADX INFO: renamed from: O */
    public void mo4252O(i15 i15Var, tn0 tn0Var) {
        if (this.f6075e.isEmpty()) {
            return;
        }
        i15 i15VarMo4796b = i15Var.mo4796b("</");
        int i = tn0Var.f16297f;
        ic4 ic4Var = this.f6074d;
        i15VarMo4796b.mo4796b(i == 2 ? C2871uf.m10378a(2, ic4Var.f7130b) : ic4Var.f7130b).mo4795a('>');
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: P */
    public final String m4253P() {
        StringBuilder sbM6343b = j74.m6343b();
        for (int i = 0; i < this.f6075e.size(); i++) {
            yt2 yt2Var = (yt2) this.f6075e.get(i);
            if (yt2Var instanceof wc4) {
                m4241F(sbM6343b, (wc4) yt2Var);
            } else if (yt2Var.m11747o("br") && !wc4.m10979G(sbM6343b)) {
                sbM6343b.append(ServerSentEventKt.SPACE);
            }
        }
        return j74.m6352k(sbM6343b).trim();
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: e */
    public final C2998xf mo4254e() {
        if (this.f6076f == null) {
            this.f6076f = new C2998xf();
        }
        return this.f6076f;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x001c A[RETURN] */
    @Override // p000.yt2
    /* JADX INFO: renamed from: f */
    public final String mo4255f() {
        String strM11279f;
        while (this != null) {
            C2998xf c2998xf = this.f6076f;
            if (c2998xf != null) {
                String str = f6073x;
                if (c2998xf.m11281h(str)) {
                    strM11279f = this.f6076f.m11279f(str);
                    if (strM11279f != null) {
                        return strM11279f;
                    }
                    return "";
                }
            }
            this = this.f20004a;
        }
        strM11279f = null;
        if (strM11279f != null) {
            return strM11279f;
        }
        return "";
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        jd1.m6423c0(this, gq0.class).forEach(consumer);
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: h */
    public final int mo4256h() {
        return this.f6075e.size();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new du2(this, gq0.class);
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: j */
    public final yt2 mo4258j(yt2 yt2Var) {
        gq0 gq0Var = (gq0) super.mo4258j(yt2Var);
        fq0 fq0Var = new fq0(this.f6075e.size());
        gq0Var.f6075e = fq0Var;
        fq0Var.addAll(this.f6075e);
        C2998xf c2998xf = this.f6076f;
        if (c2998xf != null) {
            C2998xf c2998xfM11278e = c2998xf.clone();
            gq0Var.f6076f = c2998xfM11278e;
            if (c2998xfM11278e.m11281h("/jsoup.userdata")) {
                c2998xfM11278e.m11287o().remove("jsoup.childEls");
            }
        }
        return gq0Var;
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: k */
    public final List mo4259k() {
        if (this.f6075e == f6072w) {
            this.f6075e = new fq0(4);
        }
        return this.f6075e;
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: n */
    public final boolean mo4260n() {
        return this.f6076f != null;
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: r */
    public String mo1588r() {
        return this.f6074d.f7130b;
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: s */
    public final String mo4261s() {
        Stream map = this.f6075e.stream().map(new ib0(2));
        String[] strArr = j74.f8247a;
        return (String) map.collect(Collector.of(new f74(""), new g74(), new h74(), new ib0(5), new Collector.Characteristics[0]));
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: t */
    public final String mo4262t() {
        return this.f6074d.f7131c;
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: v */
    public void mo1589v(i15 i15Var, tn0 tn0Var) {
        int i = tn0Var.f16297f;
        ic4 ic4Var = this.f6074d;
        String strM10378a = i == 2 ? C2871uf.m10378a(2, ic4Var.f7130b) : ic4Var.f7130b;
        i15Var.mo4795a('<').mo4796b(strM10378a);
        C2998xf c2998xf = this.f6076f;
        if (c2998xf != null) {
            c2998xf.m11282i(i15Var, tn0Var);
        }
        if (!this.f6075e.isEmpty()) {
            i15Var.mo4795a('>');
            return;
        }
        boolean z = i == 2 || !ic4Var.f7129a.equals("http://www.w3.org/1999/xhtml");
        if (z && (ic4Var.m4899c(32) || ((1 & ic4Var.f7132d) != 0 && (ic4Var.m4900d() || ic4Var.m4901e())))) {
            i15Var.mo4796b(" />");
        } else if (z || !ic4Var.m4900d()) {
            i15Var.mo4796b("></").mo4796b(strM10378a).mo4795a('>');
        } else {
            i15Var.mo4795a('>');
        }
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: x */
    public final gq0 mo4263x() {
        return this.f20004a;
    }
}
