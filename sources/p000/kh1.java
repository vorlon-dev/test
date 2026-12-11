package p000;

import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kh1 {

    /* JADX INFO: renamed from: a */
    public y93 f9215a;

    /* JADX INFO: renamed from: b */
    public C2393jy f9216b;

    /* JADX INFO: renamed from: c */
    public gg4 f9217c;

    /* JADX INFO: renamed from: d */
    public un0 f9218d;

    /* JADX INFO: renamed from: e */
    public ArrayList f9219e;

    /* JADX INFO: renamed from: f */
    public String f9220f;

    /* JADX INFO: renamed from: g */
    public ag4 f9221g;

    /* JADX INFO: renamed from: h */
    public v93 f9222h;

    /* JADX INFO: renamed from: i */
    public lc4 f9223i;

    /* JADX INFO: renamed from: j */
    public xf4 f9224j;

    /* JADX INFO: renamed from: l */
    public ji1 f9226l;

    /* JADX INFO: renamed from: m */
    public ji1 f9227m;

    /* JADX INFO: renamed from: n */
    public boolean f9228n;

    /* JADX INFO: renamed from: o */
    public gq0 f9229o;

    /* JADX INFO: renamed from: p */
    public v51 f9230p;

    /* JADX INFO: renamed from: q */
    public ArrayList f9231q;

    /* JADX INFO: renamed from: r */
    public ArrayList f9232r;

    /* JADX INFO: renamed from: s */
    public ArrayList f9233s;

    /* JADX INFO: renamed from: t */
    public wf4 f9234t;

    /* JADX INFO: renamed from: u */
    public boolean f9235u;

    /* JADX INFO: renamed from: v */
    public boolean f9236v;

    /* JADX INFO: renamed from: x */
    public static final String[] f9212x = {"applet", "caption", "html", "marquee", "object", "table", "td", "template", "th"};

    /* JADX INFO: renamed from: y */
    public static final String[] f9213y = {"annotation-xml", "mi", "mn", "mo", "ms", "mtext"};

    /* JADX INFO: renamed from: z */
    public static final String[] f9214z = {"desc", "foreignobject", LinkHeader.Parameters.Title};

    /* JADX INFO: renamed from: A */
    public static final String[] f9201A = {"ol", "ul"};

    /* JADX INFO: renamed from: B */
    public static final String[] f9202B = {"button"};

    /* JADX INFO: renamed from: C */
    public static final String[] f9203C = {"html", "table"};

    /* JADX INFO: renamed from: D */
    public static final String[] f9204D = {"optgroup", "option"};

    /* JADX INFO: renamed from: E */
    public static final String[] f9205E = {"dd", "dt", "li", "optgroup", "option", TtmlNode.TAG_P, "rb", "rp", "rt", "rtc"};

    /* JADX INFO: renamed from: F */
    public static final String[] f9206F = {"caption", "colgroup", "dd", "dt", "li", "optgroup", "option", TtmlNode.TAG_P, "rb", "rp", "rt", "rtc", "tbody", "td", "tfoot", "th", "thead", "tr"};

    /* JADX INFO: renamed from: G */
    public static final String[] f9207G = {"address", "applet", "area", "article", "aside", TtmlNode.RUBY_BASE, "basefont", "bgsound", "blockquote", TtmlNode.TAG_BODY, "br", "button", "caption", TtmlNode.CENTER, "col", "colgroup", "dd", "details", "dir", TtmlNode.TAG_DIV, CmcdConfiguration.KEY_DEADLINE, "dt", "embed", "fieldset", "figcaption", "figure", "footer", "form", "frame", "frameset", "h1", "h2", "h3", "h4", "h5", "h6", TtmlNode.TAG_HEAD, "header", "hgroup", "hr", "html", "iframe", "img", "input", "keygen", "li", "link", "listing", "main", "marquee", "menu", "meta", "nav", "noembed", "noframes", "noscript", "object", "ol", TtmlNode.TAG_P, "param", "plaintext", "pre", "script", "search", "section", "select", "source", "style", "summary", "table", "tbody", "td", "template", "textarea", "tfoot", "th", "thead", LinkHeader.Parameters.Title, "tr", "track", "ul", "wbr", "xmp"};

    /* JADX INFO: renamed from: H */
    public static final String[] f9208H = {"annotation-xml", "mi", "mn", "mo", "ms", "mtext"};

    /* JADX INFO: renamed from: I */
    public static final String[] f9209I = {"mi", "mn", "mo", "ms", "mtext"};

    /* JADX INFO: renamed from: J */
    public static final String[] f9210J = {"desc", "foreignObject", LinkHeader.Parameters.Title};

    /* JADX INFO: renamed from: K */
    public static final String[] f9211K = {"button", "fieldset", "input", "keygen", "object", "output", "select", "textarea"};

    /* JADX INFO: renamed from: k */
    public final wf4 f9225k = new wf4(3, this);

    /* JADX INFO: renamed from: w */
    public final String[] f9237w = {null};

    /* JADX INFO: renamed from: B */
    public static boolean m6774B(gq0 gq0Var) {
        ic4 ic4Var = gq0Var.f6074d;
        String str = ic4Var.f7129a;
        String str2 = ic4Var.f7131c;
        str.getClass();
        switch (str) {
            case "http://www.w3.org/1999/xhtml":
                return j74.m6345d(str2, f9207G);
            case "http://www.w3.org/2000/svg":
                return j74.m6345d(str2, f9210J);
            case "http://www.w3.org/1998/Math/MathML":
                return j74.m6345d(str2, f9208H);
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: D */
    public static boolean m6775D(ArrayList arrayList, gq0 gq0Var) {
        int size = arrayList.size();
        int i = size - 1;
        int i2 = i >= 256 ? size - 257 : 0;
        while (i >= i2) {
            if (((gq0) arrayList.get(i)) == gq0Var) {
                return true;
            }
            i--;
        }
        return false;
    }

    /* JADX INFO: renamed from: A */
    public final void m6776A(xf4 xf4Var, boolean z, boolean z2) {
        v51 v51Var = (v51) m6798g(xf4Var, "http://www.w3.org/1999/xhtml", false);
        if (!z2 || !m6777C("template")) {
            this.f9230p = v51Var;
        }
        m6801j(v51Var);
        if (z) {
            return;
        }
        m6779F();
    }

    /* JADX INFO: renamed from: C */
    public final boolean m6777C(String str) {
        return m6806o(str) != null;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m6778E(String[] strArr) {
        for (int size = this.f9219e.size() - 1; size >= 0; size--) {
            if (!j74.m6345d(((gq0) this.f9219e.get(size)).f6074d.f7131c, strArr)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: F */
    public final gq0 m6779F() {
        return (gq0) this.f9219e.remove(this.f9219e.size() - 1);
    }

    /* JADX INFO: renamed from: G */
    public final void m6780G(String str) {
        for (int size = this.f9219e.size() - 1; size >= 0; size--) {
            ic4 ic4Var = m6779F().f6074d;
            if (ic4Var.f7131c.equals(str) && ic4Var.f7129a.equals("http://www.w3.org/1999/xhtml")) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m6781H() {
        if (this.f9232r.size() > 0) {
            ArrayList arrayList = this.f9232r;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0051  */
    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0078  */
    /* JADX WARN: Code duplicated, block: B:33:0x007e  */
    /* JADX WARN: Code duplicated, block: B:40:0x009f  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b1  */
    /* JADX INFO: renamed from: I */
    public final boolean m6782I(ag4 ag4Var) {
        boolean zM364c = true;
        if (!this.f9219e.isEmpty()) {
            gq0 gq0VarM6799h = m6799h();
            ic4 ic4Var = gq0VarM6799h.f6074d;
            String str = ic4Var.f7129a;
            if (!"http://www.w3.org/1999/xhtml".equals(str)) {
                String str2 = ic4Var.f7129a;
                if ("http://www.w3.org/1998/Math/MathML".equals(str2) && j74.m6345d(ic4Var.f7131c, f9209I)) {
                    if (ag4Var.m366e()) {
                        xf4 xf4Var = (xf4) ag4Var;
                        if ("mglyph".equals(xf4Var.f19645e) || "malignmark".equals(xf4Var.f19645e)) {
                            if (ag4Var.f299a != 5) {
                                if ("http://www.w3.org/1998/Math/MathML".equals(str)) {
                                    if (!"http://www.w3.org/1998/Math/MathML".equals(str2)) {
                                        if (!"http://www.w3.org/2000/svg".equals(str2)) {
                                        }
                                    } else if (!"http://www.w3.org/2000/svg".equals(str2)) {
                                    }
                                    zM364c = ag4Var.m364c();
                                } else {
                                    if (!"http://www.w3.org/1998/Math/MathML".equals(str2)) {
                                        if (!"http://www.w3.org/2000/svg".equals(str2)) {
                                        }
                                    } else if (!"http://www.w3.org/2000/svg".equals(str2)) {
                                    }
                                    zM364c = ag4Var.m364c();
                                }
                            }
                        }
                    } else if (ag4Var.f299a != 5) {
                        if ("http://www.w3.org/1998/Math/MathML".equals(str)) {
                            if (!"http://www.w3.org/1998/Math/MathML".equals(str2)) {
                                if (!"http://www.w3.org/2000/svg".equals(str2)) {
                                }
                            } else if (!"http://www.w3.org/2000/svg".equals(str2)) {
                            }
                            zM364c = ag4Var.m364c();
                        } else {
                            if (!"http://www.w3.org/1998/Math/MathML".equals(str2)) {
                                if (!"http://www.w3.org/2000/svg".equals(str2)) {
                                }
                            } else if (!"http://www.w3.org/2000/svg".equals(str2)) {
                            }
                            zM364c = ag4Var.m364c();
                        }
                    }
                } else if ("http://www.w3.org/1998/Math/MathML".equals(str) || !gq0VarM6799h.m11747o("annotation-xml") || !ag4Var.m366e() || !"svg".equals(((xf4) ag4Var).f19645e)) {
                    if (!"http://www.w3.org/1998/Math/MathML".equals(str2) && gq0VarM6799h.m11747o("annotation-xml")) {
                        String strM7920z = nz1.m7920z(gq0VarM6799h.mo6325c("encoding"));
                        if (strM7920z.equals("text/html") || strM7920z.equals("application/xhtml+xml")) {
                            if (!ag4Var.m366e()) {
                            }
                        } else if (!"http://www.w3.org/2000/svg".equals(str2)) {
                        }
                    } else if (!"http://www.w3.org/2000/svg".equals(str2) && j74.m6344c(ic4Var.f7130b, f9210J)) {
                        if (!ag4Var.m366e() && ag4Var.f299a != 5) {
                        }
                    }
                    zM364c = ag4Var.m364c();
                }
            }
        }
        return (zM364c ? this.f9226l : ji1.f8476M).mo383d(ag4Var, this);
    }

    /* JADX INFO: renamed from: J */
    public final boolean m6783J(String str) {
        ag4 ag4Var = this.f9221g;
        wf4 wf4Var = this.f9225k;
        if (ag4Var == wf4Var) {
            wf4 wf4Var2 = new wf4(3, this);
            wf4Var2.m11598j(str);
            return m6782I(wf4Var2);
        }
        wf4Var.mo367f();
        wf4Var.m11598j(str);
        return m6782I(wf4Var);
    }

    /* JADX INFO: renamed from: K */
    public final void m6784K(String str) {
        xf4 xf4Var = this.f9224j;
        if (this.f9221g == xf4Var) {
            xf4 xf4Var2 = new xf4(2, this);
            xf4Var2.m11598j(str);
            m6782I(xf4Var2);
        } else {
            xf4Var.mo367f();
            xf4Var.m11598j(str);
            m6782I(xf4Var);
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m6785L(ji1 ji1Var) {
        this.f9232r.add(ji1Var);
    }

    /* JADX INFO: renamed from: M */
    public final void m6786M() {
        gq0 gq0Var;
        if (this.f9219e.size() > 256) {
            return;
        }
        boolean z = true;
        if (this.f9231q.size() > 0) {
            ArrayList arrayList = this.f9231q;
            gq0Var = (gq0) arrayList.get(arrayList.size() - 1);
        } else {
            gq0Var = null;
        }
        if (gq0Var == null || m6775D(this.f9219e, gq0Var)) {
            return;
        }
        int size = this.f9231q.size();
        int i = size - 12;
        if (i < 0) {
            i = 0;
        }
        int i2 = size - 1;
        int i3 = i2;
        while (i3 != i) {
            i3--;
            gq0Var = (gq0) this.f9231q.get(i3);
            if (gq0Var == null || m6775D(this.f9219e, gq0Var)) {
                z = false;
                break;
            }
        }
        while (true) {
            if (!z) {
                i3++;
                gq0Var = (gq0) this.f9231q.get(i3);
            }
            oq4.m8563C(gq0Var);
            gq0 gq0Var2 = new gq0(this.f9223i.m7181d(gq0Var.mo1588r(), gq0Var.f6074d.f7131c, "http://www.w3.org/1999/xhtml", this.f9222h.f17547a), null, gq0Var.mo4254e().clone());
            m6801j(gq0Var2);
            this.f9231q.set(i3, gq0Var2);
            if (i3 == i2) {
                return;
            } else {
                z = false;
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m6787N(gq0 gq0Var) {
        for (int size = this.f9231q.size() - 1; size >= 0; size--) {
            if (((gq0) this.f9231q.get(size)) == gq0Var) {
                this.f9231q.remove(size);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m6788O(gq0 gq0Var) {
        for (int size = this.f9219e.size() - 1; size >= 0; size--) {
            if (((gq0) this.f9219e.get(size)) == gq0Var) {
                this.f9219e.remove(size);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m6789P() {
        if (!m6777C(TtmlNode.TAG_BODY)) {
            ArrayList arrayList = this.f9219e;
            un0 un0Var = this.f9218d;
            gq0 gq0VarM4250M = un0Var.m4250M();
            while (true) {
                if (gq0VarM4250M == null) {
                    gq0VarM4250M = un0Var.m4243E("html");
                    break;
                } else if (gq0VarM4250M.m11747o("html")) {
                    break;
                } else {
                    gq0VarM4250M = gq0VarM4250M.m11748p();
                }
            }
            gq0 gq0VarM4250M2 = gq0VarM4250M.m4250M();
            while (true) {
                if (gq0VarM4250M2 == null) {
                    gq0VarM4250M2 = gq0VarM4250M.m4243E(TtmlNode.TAG_BODY);
                    break;
                } else if (gq0VarM4250M2.m11747o(TtmlNode.TAG_BODY) || gq0VarM4250M2.m11747o("frameset")) {
                    break;
                } else {
                    gq0VarM4250M2 = gq0VarM4250M2.m11748p();
                }
            }
            arrayList.add(gq0VarM4250M2);
        }
        this.f9226l = ji1.f8484v;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0186 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:117:0x0187 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:131:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x014c A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:22:0x004d. Please report as an issue. */
    /* JADX INFO: renamed from: Q */
    public final boolean m6790Q() {
        ji1 ji1Var;
        int size = this.f9219e.size();
        int i = size - 1;
        int i2 = i >= 256 ? size - 257 : 0;
        ji1 ji1Var2 = this.f9226l;
        if (this.f9219e.size() == 0) {
            this.f9226l = ji1.f8484v;
        }
        boolean z = false;
        while (i >= i2) {
            gq0 gq0Var = (gq0) this.f9219e.get(i);
            if (i == i2) {
                z = true;
            }
            String str = gq0Var != null ? gq0Var.f6074d.f7131c : "";
            if ("http://www.w3.org/1999/xhtml".equals(gq0Var.f6074d.f7129a)) {
                str.getClass();
                switch (str) {
                    case "frameset":
                        this.f9226l = ji1.f8472I;
                        if (this.f9226l != ji1Var2) {
                            return true;
                        }
                        return false;
                    case "template":
                        if (this.f9232r.size() > 0) {
                            ArrayList arrayList = this.f9232r;
                            ji1Var = (ji1) arrayList.get(arrayList.size() - 1);
                        } else {
                            ji1Var = null;
                        }
                        if (ji1Var == null) {
                            throw new pq4("Bug: no template insertion mode on stack!");
                        }
                        this.f9226l = ji1Var;
                        if (this.f9226l != ji1Var2) {
                            return true;
                        }
                        return false;
                    case "select":
                        this.f9226l = ji1.f8468E;
                        if (this.f9226l != ji1Var2) {
                            return true;
                        }
                        return false;
                    case "colgroup":
                        this.f9226l = ji1.f8464A;
                        if (this.f9226l != ji1Var2) {
                            return true;
                        }
                        return false;
                    case "td":
                    case "th":
                        if (z) {
                            if (z) {
                                this.f9226l = ji1.f8484v;
                            }
                            break;
                        } else {
                            this.f9226l = ji1.f8467D;
                        }
                        if (this.f9226l != ji1Var2) {
                            return true;
                        }
                        return false;
                    case "tr":
                        this.f9226l = ji1.f8466C;
                        if (this.f9226l != ji1Var2) {
                            return true;
                        }
                        return false;
                    case "body":
                        this.f9226l = ji1.f8484v;
                        if (this.f9226l != ji1Var2) {
                            return true;
                        }
                        return false;
                    case "head":
                        if (z) {
                            if (z) {
                                this.f9226l = ji1.f8484v;
                            }
                            break;
                        } else {
                            this.f9226l = ji1.f8481d;
                        }
                        if (this.f9226l != ji1Var2) {
                            return true;
                        }
                        return false;
                    case "html":
                        this.f9226l = this.f9229o == null ? ji1.f8480c : ji1.f8483f;
                        if (this.f9226l != ji1Var2) {
                            return true;
                        }
                        return false;
                    case "table":
                        this.f9226l = ji1.f8486x;
                        if (this.f9226l != ji1Var2) {
                            return true;
                        }
                        return false;
                    case "tbody":
                    case "tfoot":
                    case "thead":
                        this.f9226l = ji1.f8465B;
                        if (this.f9226l != ji1Var2) {
                            return true;
                        }
                        return false;
                    case "caption":
                        this.f9226l = ji1.f8488z;
                        if (this.f9226l != ji1Var2) {
                            return true;
                        }
                        return false;
                    default:
                        if (z) {
                            this.f9226l = ji1.f8484v;
                            if (this.f9226l != ji1Var2) {
                                return true;
                            }
                            return false;
                        }
                        break;
                        break;
                }
            }
            i--;
        }
        if (this.f9226l != ji1Var2) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: R */
    public final ic4 m6791R(xf4 xf4Var) {
        return this.f9223i.m7181d(xf4Var.f19644d.m1568x(), xf4Var.f19645e, "http://www.w3.org/1999/xhtml", this.f9222h.f17547a);
    }

    /* JADX INFO: renamed from: a */
    public final gq0 m6792a(gq0 gq0Var) {
        if (!m6775D(this.f9219e, gq0Var)) {
            return null;
        }
        for (int size = this.f9219e.size() - 1; size > 0; size--) {
            if (((gq0) this.f9219e.get(size)) == gq0Var) {
                return (gq0) this.f9219e.get(size - 1);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m6793b(gq0 gq0Var) {
        int size = this.f9231q.size();
        int i = size - 13;
        int i2 = 0;
        if (i < 0) {
            i = 0;
        }
        for (int i3 = size - 1; i3 >= i; i3--) {
            gq0 gq0Var2 = (gq0) this.f9231q.get(i3);
            if (gq0Var2 == null) {
                return;
            }
            if (gq0Var.f6074d.f7131c.equals(gq0Var2.f6074d.f7131c) && gq0Var.mo4254e().equals(gq0Var2.mo4254e())) {
                i2++;
            }
            if (i2 == 3) {
                this.f9231q.remove(i3);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m6794c() {
        while (!this.f9231q.isEmpty()) {
            int size = this.f9231q.size();
            if ((size > 0 ? (gq0) this.f9231q.remove(size - 1) : null) == null) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m6795d(String... strArr) {
        for (int size = this.f9219e.size() - 1; size >= 0; size--) {
            gq0 gq0Var = (gq0) this.f9219e.get(size);
            if ("http://www.w3.org/1999/xhtml".equals(gq0Var.f6074d.f7129a) && (j74.m6344c(gq0Var.f6074d.f7131c, strArr) || gq0Var.m11747o("html"))) {
                return;
            }
            m6779F();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m6796e() {
        m6795d("table", "template");
    }

    /* JADX INFO: renamed from: f */
    public final void m6797f() {
        m6795d("tr", "template");
    }

    /* JADX INFO: renamed from: g */
    public final gq0 m6798g(xf4 xf4Var, String str, boolean z) {
        C2998xf c2998xf = xf4Var.f19647g;
        if (c2998xf != null && c2998xf.size() != 0) {
            int i = 0;
            if (!z && !this.f9222h.f17548b) {
                for (int i2 = 0; i2 < c2998xf.f18924a; i2++) {
                    String str2 = c2998xf.f18925b[i2];
                    if (!C2998xf.m11275l(str2)) {
                        c2998xf.f18925b[i2] = nz1.m7919y(str2);
                    }
                }
            }
            v93 v93Var = this.f9222h;
            if (c2998xf.f18924a != 0) {
                boolean z2 = v93Var.f17548b;
                int i3 = 0;
                while (i < c2998xf.f18924a) {
                    String str3 = c2998xf.f18925b[i];
                    i++;
                    int i4 = i;
                    while (i4 < c2998xf.f18924a) {
                        if ((z2 && str3.equals(c2998xf.f18925b[i4])) || (!z2 && str3.equalsIgnoreCase(c2998xf.f18925b[i4]))) {
                            i3++;
                            c2998xf.m11286n(i4);
                            i4--;
                        }
                        i4++;
                    }
                }
                i = i3;
            }
            if (i > 0) {
                m6803l("Dropped duplicate attribute(s) in tag [%s]", xf4Var.f19645e);
            }
        }
        ic4 ic4VarM7181d = this.f9223i.m7181d(xf4Var.f19644d.m1568x(), xf4Var.f19645e, str, (z ? v93.f17546d : this.f9222h).f17547a);
        return ic4VarM7181d.f7131c.equals("form") ? new v51(ic4VarM7181d, c2998xf) : new gq0(ic4VarM7181d, null, c2998xf);
    }

    /* JADX INFO: renamed from: h */
    public final gq0 m6799h() {
        int size = this.f9219e.size();
        return size > 0 ? (gq0) this.f9219e.get(size - 1) : this.f9218d;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m6800i(String str) {
        gq0 gq0VarM6799h;
        if (this.f9219e.size() == 0 || (gq0VarM6799h = m6799h()) == null) {
            return false;
        }
        ic4 ic4Var = gq0VarM6799h.f6074d;
        return ic4Var.f7131c.equals(str) && ic4Var.f7129a.equals("http://www.w3.org/1999/xhtml");
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:69:0x013d A[EDGE_INSN: B:87:0x013d->B:69:0x013d BREAK  A[LOOP:1: B:54:0x00fa->B:59:0x010a]] */
    /* JADX WARN: Code duplicated, block: B:71:0x0141  */
    /* JADX WARN: Code duplicated, block: B:73:0x0145  */
    /* JADX WARN: Code duplicated, block: B:75:0x0158  */
    /* JADX WARN: Code duplicated, block: B:77:0x0160  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public final void m6801j(gq0 gq0Var) {
        gq0 gq0VarM6792a;
        boolean z;
        gq0 gq0Var2;
        int iM11743C;
        yt2[] yt2VarArr;
        List listMo4259k;
        gq0 gq0VarMo4263x;
        yt2 yt2Var;
        gq0 gq0Var3;
        fq0 fq0Var;
        ic4 ic4Var = gq0Var.f6074d;
        int i = this.f9215a.f19488e;
        if (i != Integer.MAX_VALUE) {
            while (this.f9219e.size() >= i) {
                gq0 gq0VarM6779F = m6779F();
                if (gq0VarM6779F == this.f9229o) {
                    this.f9229o = null;
                }
                if (gq0VarM6779F == this.f9230p) {
                    this.f9230p = null;
                }
                m6787N(gq0VarM6779F);
                if (gq0VarM6779F.m11747o("template")) {
                    m6794c();
                    if (this.f9232r.size() > 0) {
                        m6781H();
                    }
                    m6790Q();
                }
            }
        }
        if (this.f9230p != null && ic4Var.f7129a.equals("http://www.w3.org/1999/xhtml") && j74.m6345d(ic4Var.f7131c, f9211K)) {
            this.f9230p.f17471y.add(gq0Var);
        }
        if (this.f9215a.f19485b.m10338a() && gq0Var.m11746m("xmlns") && !gq0Var.mo6325c("xmlns").equals(ic4Var.f7129a)) {
            m6803l("Invalid xmlns attribute [%s] on tag [%s]", gq0Var.mo6325c("xmlns"), ic4Var.f7130b);
        }
        if (this.f9236v && j74.m6345d(m6799h().f6074d.f7131c, u30.f16691B)) {
            gq0 gq0VarM6806o = m6806o("table");
            int i2 = 1;
            if (gq0VarM6806o != null) {
                gq0VarM6792a = gq0VarM6806o.f20004a;
                if (gq0VarM6792a != null) {
                    z = true;
                } else {
                    gq0VarM6792a = m6792a(gq0VarM6806o);
                }
                if (z) {
                    oq4.m8563C(gq0VarM6806o);
                    oq4.m8563C(gq0VarM6806o.f20004a);
                    if (gq0Var.f20004a == gq0VarM6806o.f20004a) {
                        gq0Var.m11752z();
                    }
                    gq0Var2 = gq0VarM6806o.f20004a;
                    iM11743C = gq0VarM6806o.m11743C();
                    yt2VarArr = new yt2[]{gq0Var};
                    gq0Var2.getClass();
                    listMo4259k = gq0Var2.mo4259k();
                    gq0VarMo4263x = yt2VarArr[0].mo4263x();
                    if (gq0VarMo4263x == null && gq0VarMo4263x.f6075e.size() == 1) {
                        List listMo4259k2 = gq0VarMo4263x.mo4259k();
                        int i3 = 1;
                        while (true) {
                            int i4 = i3 - 1;
                            if (i3 <= 0) {
                                int size = gq0VarMo4263x.f6075e.size();
                                int i5 = 0;
                                while (true) {
                                    fq0Var = gq0VarMo4263x.f6075e;
                                    if (i5 >= size) {
                                        break;
                                    }
                                    ((yt2) fq0Var.get(i5)).f20004a = null;
                                    i5++;
                                }
                                fq0Var.clear();
                                ((ArrayList) listMo4259k).addAll(iM11743C, Arrays.asList(yt2VarArr));
                                while (true) {
                                    int i6 = i2 - 1;
                                    if (i2 <= 0) {
                                        break;
                                    }
                                    yt2VarArr[i6].f20004a = gq0Var2;
                                    i2 = i6;
                                }
                                gq0Var2.f6075e.f5322a = false;
                            } else if (yt2VarArr[i4] != ((ArrayList) listMo4259k2).get(i4)) {
                                break;
                            } else {
                                i3 = i4;
                            }
                        }
                        yt2Var = yt2VarArr[0];
                        if (yt2Var != null) {
                            throw new pq4("Array must not contain any null objects");
                        }
                        gq0Var3 = yt2Var.f20004a;
                        if (gq0Var3 != null) {
                            gq0Var3.mo10581A(yt2Var);
                        }
                        yt2Var.f20004a = gq0Var2;
                        ((ArrayList) listMo4259k).addAll(iM11743C, Arrays.asList(yt2VarArr));
                        gq0Var2.f6075e.f5322a = false;
                    } else {
                        yt2Var = yt2VarArr[0];
                        if (yt2Var != null) {
                            throw new pq4("Array must not contain any null objects");
                        }
                        gq0Var3 = yt2Var.f20004a;
                        if (gq0Var3 != null) {
                            gq0Var3.mo10581A(yt2Var);
                        }
                        yt2Var.f20004a = gq0Var2;
                        ((ArrayList) listMo4259k).addAll(iM11743C, Arrays.asList(yt2VarArr));
                        gq0Var2.f6075e.f5322a = false;
                    }
                } else {
                    gq0VarM6792a.m4242D(gq0Var);
                }
            } else {
                gq0VarM6792a = (gq0) this.f9219e.get(0);
            }
            z = false;
            if (z) {
                oq4.m8563C(gq0VarM6806o);
                oq4.m8563C(gq0VarM6806o.f20004a);
                if (gq0Var.f20004a == gq0VarM6806o.f20004a) {
                    gq0Var.m11752z();
                }
                gq0Var2 = gq0VarM6806o.f20004a;
                iM11743C = gq0VarM6806o.m11743C();
                yt2VarArr = new yt2[]{gq0Var};
                gq0Var2.getClass();
                listMo4259k = gq0Var2.mo4259k();
                gq0VarMo4263x = yt2VarArr[0].mo4263x();
                if (gq0VarMo4263x == null) {
                    yt2Var = yt2VarArr[0];
                    if (yt2Var != null) {
                        throw new pq4("Array must not contain any null objects");
                    }
                    gq0Var3 = yt2Var.f20004a;
                    if (gq0Var3 != null) {
                        gq0Var3.mo10581A(yt2Var);
                    }
                    yt2Var.f20004a = gq0Var2;
                    ((ArrayList) listMo4259k).addAll(iM11743C, Arrays.asList(yt2VarArr));
                    gq0Var2.f6075e.f5322a = false;
                } else {
                    yt2Var = yt2VarArr[0];
                    if (yt2Var != null) {
                        throw new pq4("Array must not contain any null objects");
                    }
                    gq0Var3 = yt2Var.f20004a;
                    if (gq0Var3 != null) {
                        gq0Var3.mo10581A(yt2Var);
                    }
                    yt2Var.f20004a = gq0Var2;
                    ((ArrayList) listMo4259k).addAll(iM11743C, Arrays.asList(yt2VarArr));
                    gq0Var2.f6075e.f5322a = false;
                }
            } else {
                gq0VarM6792a.m4242D(gq0Var);
            }
        } else {
            m6799h().m4242D(gq0Var);
        }
        this.f9219e.add(gq0Var);
    }

    /* JADX INFO: renamed from: k */
    public final void m6802k(ji1 ji1Var) {
        if (this.f9215a.f19485b.m10338a()) {
            this.f9215a.f19485b.add(new tx1(this.f9216b, "Unexpected %s token [%s] when in state [%s]", new Object[]{this.f9221g.getClass().getSimpleName(), this.f9221g, ji1Var}));
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m6803l(String str, Object... objArr) {
        u93 u93Var = this.f9215a.f19485b;
        if (u93Var.m10338a()) {
            u93Var.add(new tx1(this.f9216b, str, objArr));
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m6804m(String str) {
        while (j74.m6345d(m6799h().f6074d.f7131c, f9205E)) {
            if (str != null && m6800i(str)) {
                return;
            } else {
                m6779F();
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m6805n(boolean z) {
        String[] strArr = z ? f9206F : f9205E;
        while ("http://www.w3.org/1999/xhtml".equals(m6799h().f6074d.f7129a) && j74.m6345d(m6799h().f6074d.f7131c, strArr)) {
            m6779F();
        }
    }

    /* JADX INFO: renamed from: o */
    public final gq0 m6806o(String str) {
        int size = this.f9219e.size();
        int i = size - 1;
        int i2 = i >= 256 ? size - 257 : 0;
        while (i >= i2) {
            gq0 gq0Var = (gq0) this.f9219e.get(i);
            ic4 ic4Var = gq0Var.f6074d;
            if (ic4Var.f7131c.equals(str) && ic4Var.f7129a.equals("http://www.w3.org/1999/xhtml")) {
                return gq0Var;
            }
            i--;
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m6807p(String str) {
        String[] strArr = this.f9237w;
        strArr[0] = str;
        return m6810s(strArr, f9212x, f9202B);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m6808q(String str) {
        String[] strArr = this.f9237w;
        strArr[0] = str;
        return m6810s(strArr, f9212x, null);
    }

    /* JADX INFO: renamed from: r */
    public final boolean m6809r(String str) {
        for (int size = this.f9219e.size() - 1; size >= 0; size--) {
            String str2 = ((gq0) this.f9219e.get(size)).f6074d.f7131c;
            if (str2.equals(str)) {
                return true;
            }
            if (!j74.m6345d(str2, f9204D)) {
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m6810s(String[] strArr, String[] strArr2, String[] strArr3) {
        for (int size = this.f9219e.size() - 1; size >= 0; size--) {
            ic4 ic4Var = ((gq0) this.f9219e.get(size)).f6074d;
            String str = ic4Var.f7131c;
            String str2 = ic4Var.f7129a;
            if (str2.equals("http://www.w3.org/1999/xhtml")) {
                if (j74.m6345d(str, strArr)) {
                    return true;
                }
                if (j74.m6345d(str, strArr2)) {
                    return false;
                }
                if (strArr3 != null && j74.m6345d(str, strArr3)) {
                    return false;
                }
            } else if (strArr2 != f9212x) {
                continue;
            } else {
                if (str2.equals("http://www.w3.org/1998/Math/MathML") && j74.m6345d(str, f9213y)) {
                    return false;
                }
                if (str2.equals("http://www.w3.org/2000/svg") && j74.m6345d(str, f9214z)) {
                    return false;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m6811t(String str) {
        String[] strArr = this.f9237w;
        strArr[0] = str;
        return m6810s(strArr, f9203C, null);
    }

    public final String toString() {
        return "TreeBuilder{currentToken=" + this.f9221g + ", state=" + this.f9226l + ", currentElement=" + m6799h() + '}';
    }

    /* JADX INFO: renamed from: u */
    public final void m6812u(sf4 sf4Var, boolean z) {
        bm0 bm0Var = sf4Var.f15422d;
        String strM1568x = bm0Var.m1568x();
        if (strM1568x.indexOf(0) != -1) {
            String strReplace = z ? strM1568x.replace((char) 0, (char) 65533) : strM1568x.replace(sf4.f15421e, "");
            bm0Var.m1565u();
            bm0Var.f1636b = strReplace;
        }
        m6813v(sf4Var, m6799h());
    }

    /* JADX INFO: renamed from: v */
    public final void m6813v(sf4 sf4Var, gq0 gq0Var) {
        yt2 sf0Var;
        String strM1568x = sf4Var.f15422d.m1568x();
        if (sf4Var instanceof rf4) {
            sf0Var = new C2435ku(strM1568x);
        } else {
            sf0Var = gq0Var.f6074d.m4899c(256) ? new sf0(strM1568x) : new wc4(strM1568x);
        }
        gq0Var.m4242D(sf0Var);
    }

    /* JADX INFO: renamed from: w */
    public final void m6814w(tf4 tf4Var) {
        m6799h().m4242D(new v10(tf4Var.f16073d.m1568x()));
    }

    /* JADX INFO: renamed from: x */
    public final gq0 m6815x(xf4 xf4Var) {
        gq0 gq0VarM6798g = m6798g(xf4Var, "http://www.w3.org/1999/xhtml", false);
        ic4 ic4Var = gq0VarM6798g.f6074d;
        m6801j(gq0VarM6798g);
        if (xf4Var.f19646f) {
            ic4Var.f7132d |= 32;
            if (!ic4Var.m4900d()) {
                if ((ic4Var.f7132d & 1) == 0 || !ic4Var.m4901e()) {
                    gg4 gg4Var = this.f9217c;
                    Object[] objArr = {ic4Var.f7131c};
                    u93 u93Var = gg4Var.f5878b;
                    if (u93Var.m10338a()) {
                        u93Var.add(new tx1(gg4Var.f5877a, "Tag [%s] cannot be self-closing; not a void tag", objArr));
                    }
                } else {
                    this.f9217c.m4173o(yi4.f19741a);
                    gg4 gg4Var2 = this.f9217c;
                    wf4 wf4Var = this.f9234t;
                    wf4Var.mo367f();
                    wf4Var.m11598j(ic4Var.f7130b);
                    gg4Var2.m4165g(wf4Var);
                }
            }
        }
        if (ic4Var.m4900d()) {
            m6779F();
        }
        return gq0VarM6798g;
    }

    /* JADX INFO: renamed from: y */
    public final gq0 m6816y(xf4 xf4Var) {
        gq0 gq0VarM6798g = m6798g(xf4Var, "http://www.w3.org/1999/xhtml", false);
        m6801j(gq0VarM6798g);
        m6779F();
        return gq0VarM6798g;
    }

    /* JADX INFO: renamed from: z */
    public final void m6817z(xf4 xf4Var, String str) {
        gq0 gq0VarM6798g = m6798g(xf4Var, str, true);
        m6801j(gq0VarM6798g);
        if (xf4Var.f19646f) {
            gq0VarM6798g.f6074d.f7132d |= 32;
            m6779F();
        }
    }
}
