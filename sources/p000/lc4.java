package p000;

import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class lc4 {

    /* JADX INFO: renamed from: d */
    public static final lc4 f9791d;

    /* JADX INFO: renamed from: a */
    public final HashMap f9792a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final lc4 f9793b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f9794c;

    static {
        String[] strArr = {"html", TtmlNode.TAG_HEAD, TtmlNode.TAG_BODY, "frameset", "script", "noscript", "style", "meta", "link", LinkHeader.Parameters.Title, "frame", "noframes", "section", "nav", "aside", "hgroup", "header", "footer", TtmlNode.TAG_P, "h1", "h2", "h3", "h4", "h5", "h6", "dialog", "search", "ul", "ol", "pre", TtmlNode.TAG_DIV, "blockquote", "hr", "address", "figure", "figcaption", "form", "fieldset", CmcdConfiguration.KEY_DEADLINE, "dt", "dd", "li", "table", "caption", "thead", "tfoot", "tbody", "colgroup", "col", "tr", "th", "td", "details", "menu", "plaintext", "template", "article", "main", TtmlNode.CENTER, "dir", "applet", "marquee", "listing", "#root"};
        String[] strArr2 = {"object", TtmlNode.RUBY_BASE, ContentType.Font.TYPE, TtmlNode.TAG_TT, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "b", "u", "big", "small", "em", "strong", "dfn", "code", "samp", "kbd", "var", "cite", "abbr", "time", "acronym", "mark", TtmlNode.ATTR_TTS_RUBY, "rt", "rp", "rtc", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "img", "wbr", "map", "q", "sub", "sup", "bdo", "iframe", "embed", TtmlNode.TAG_SPAN, "input", "select", "textarea", "label", "audio", "video", "canvas", "optgroup", "option", "legend", "datalist", "keygen", "output", "progress", "meter", "area", "param", "source", "track", "summary", "command", "device", "basefont", "bgsound", "menuitem", "data", "bdi", CmcdData.STREAMING_FORMAT_SS, "strike", "nobr", "ins", "del", "button", "picture", "slot", "rb"};
        String[] strArr3 = {LinkHeader.Parameters.Title, TtmlNode.TAG_P, "h1", "h2", "h3", "h4", "h5", "h6", "pre", "address", "li", "th", "td", "script", "style"};
        String[] strArr4 = {"meta", "link", TtmlNode.RUBY_BASE, "frame", "img", "br", "wbr", "embed", "hr", "input", "keygen", "col", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track"};
        String[] strArr5 = {"pre", "plaintext", LinkHeader.Parameters.Title, "textarea", "script"};
        String[] strArr6 = {LinkHeader.Parameters.Title, "textarea"};
        String[] strArr7 = vx5.f17945e;
        lc4 lc4Var = new lc4(null, null);
        final int i = 5;
        lc4Var.m7180c("http://www.w3.org/1999/xhtml", strArr, new Consumer() { // from class: kc4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ic4 ic4Var = (ic4) obj;
                switch (i) {
                    case 0:
                        ic4Var.m4902f(128);
                        break;
                    case 1:
                        ic4Var.m4902f(256);
                        break;
                    case 2:
                        ic4Var.m4902f(512);
                        break;
                    case 3:
                        ic4Var.m4902f(1024);
                        break;
                    case 4:
                        ic4Var.m4902f(4);
                        break;
                    case 5:
                        ic4Var.m4902f(4);
                        break;
                    case 6:
                        ic4Var.m4902f(0);
                        break;
                    case 7:
                        ic4Var.m4902f(4);
                        break;
                    case 8:
                        ic4Var.m4902f(0);
                        break;
                    case 9:
                        ic4Var.m4902f(256);
                        break;
                    case 10:
                        ic4Var.m4902f(0);
                        break;
                    case 11:
                        ic4Var.m4902f(8);
                        break;
                    case 12:
                        ic4Var.m4902f(2);
                        break;
                    default:
                        ic4Var.m4902f(64);
                        break;
                }
            }
        });
        final int i2 = 10;
        lc4Var.m7180c("http://www.w3.org/1999/xhtml", strArr2, new Consumer() { // from class: kc4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ic4 ic4Var = (ic4) obj;
                switch (i2) {
                    case 0:
                        ic4Var.m4902f(128);
                        break;
                    case 1:
                        ic4Var.m4902f(256);
                        break;
                    case 2:
                        ic4Var.m4902f(512);
                        break;
                    case 3:
                        ic4Var.m4902f(1024);
                        break;
                    case 4:
                        ic4Var.m4902f(4);
                        break;
                    case 5:
                        ic4Var.m4902f(4);
                        break;
                    case 6:
                        ic4Var.m4902f(0);
                        break;
                    case 7:
                        ic4Var.m4902f(4);
                        break;
                    case 8:
                        ic4Var.m4902f(0);
                        break;
                    case 9:
                        ic4Var.m4902f(256);
                        break;
                    case 10:
                        ic4Var.m4902f(0);
                        break;
                    case 11:
                        ic4Var.m4902f(8);
                        break;
                    case 12:
                        ic4Var.m4902f(2);
                        break;
                    default:
                        ic4Var.m4902f(64);
                        break;
                }
            }
        });
        final int i3 = 11;
        lc4Var.m7180c("http://www.w3.org/1999/xhtml", strArr3, new Consumer() { // from class: kc4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ic4 ic4Var = (ic4) obj;
                switch (i3) {
                    case 0:
                        ic4Var.m4902f(128);
                        break;
                    case 1:
                        ic4Var.m4902f(256);
                        break;
                    case 2:
                        ic4Var.m4902f(512);
                        break;
                    case 3:
                        ic4Var.m4902f(1024);
                        break;
                    case 4:
                        ic4Var.m4902f(4);
                        break;
                    case 5:
                        ic4Var.m4902f(4);
                        break;
                    case 6:
                        ic4Var.m4902f(0);
                        break;
                    case 7:
                        ic4Var.m4902f(4);
                        break;
                    case 8:
                        ic4Var.m4902f(0);
                        break;
                    case 9:
                        ic4Var.m4902f(256);
                        break;
                    case 10:
                        ic4Var.m4902f(0);
                        break;
                    case 11:
                        ic4Var.m4902f(8);
                        break;
                    case 12:
                        ic4Var.m4902f(2);
                        break;
                    default:
                        ic4Var.m4902f(64);
                        break;
                }
            }
        });
        final int i4 = 12;
        lc4Var.m7180c("http://www.w3.org/1999/xhtml", strArr4, new Consumer() { // from class: kc4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ic4 ic4Var = (ic4) obj;
                switch (i4) {
                    case 0:
                        ic4Var.m4902f(128);
                        break;
                    case 1:
                        ic4Var.m4902f(256);
                        break;
                    case 2:
                        ic4Var.m4902f(512);
                        break;
                    case 3:
                        ic4Var.m4902f(1024);
                        break;
                    case 4:
                        ic4Var.m4902f(4);
                        break;
                    case 5:
                        ic4Var.m4902f(4);
                        break;
                    case 6:
                        ic4Var.m4902f(0);
                        break;
                    case 7:
                        ic4Var.m4902f(4);
                        break;
                    case 8:
                        ic4Var.m4902f(0);
                        break;
                    case 9:
                        ic4Var.m4902f(256);
                        break;
                    case 10:
                        ic4Var.m4902f(0);
                        break;
                    case 11:
                        ic4Var.m4902f(8);
                        break;
                    case 12:
                        ic4Var.m4902f(2);
                        break;
                    default:
                        ic4Var.m4902f(64);
                        break;
                }
            }
        });
        final int i5 = 13;
        lc4Var.m7180c("http://www.w3.org/1999/xhtml", strArr5, new Consumer() { // from class: kc4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ic4 ic4Var = (ic4) obj;
                switch (i5) {
                    case 0:
                        ic4Var.m4902f(128);
                        break;
                    case 1:
                        ic4Var.m4902f(256);
                        break;
                    case 2:
                        ic4Var.m4902f(512);
                        break;
                    case 3:
                        ic4Var.m4902f(1024);
                        break;
                    case 4:
                        ic4Var.m4902f(4);
                        break;
                    case 5:
                        ic4Var.m4902f(4);
                        break;
                    case 6:
                        ic4Var.m4902f(0);
                        break;
                    case 7:
                        ic4Var.m4902f(4);
                        break;
                    case 8:
                        ic4Var.m4902f(0);
                        break;
                    case 9:
                        ic4Var.m4902f(256);
                        break;
                    case 10:
                        ic4Var.m4902f(0);
                        break;
                    case 11:
                        ic4Var.m4902f(8);
                        break;
                    case 12:
                        ic4Var.m4902f(2);
                        break;
                    default:
                        ic4Var.m4902f(64);
                        break;
                }
            }
        });
        final int i6 = 0;
        lc4Var.m7180c("http://www.w3.org/1999/xhtml", strArr6, new Consumer() { // from class: kc4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ic4 ic4Var = (ic4) obj;
                switch (i6) {
                    case 0:
                        ic4Var.m4902f(128);
                        break;
                    case 1:
                        ic4Var.m4902f(256);
                        break;
                    case 2:
                        ic4Var.m4902f(512);
                        break;
                    case 3:
                        ic4Var.m4902f(1024);
                        break;
                    case 4:
                        ic4Var.m4902f(4);
                        break;
                    case 5:
                        ic4Var.m4902f(4);
                        break;
                    case 6:
                        ic4Var.m4902f(0);
                        break;
                    case 7:
                        ic4Var.m4902f(4);
                        break;
                    case 8:
                        ic4Var.m4902f(0);
                        break;
                    case 9:
                        ic4Var.m4902f(256);
                        break;
                    case 10:
                        ic4Var.m4902f(0);
                        break;
                    case 11:
                        ic4Var.m4902f(8);
                        break;
                    case 12:
                        ic4Var.m4902f(2);
                        break;
                    default:
                        ic4Var.m4902f(64);
                        break;
                }
            }
        });
        final int i7 = 1;
        lc4Var.m7180c("http://www.w3.org/1999/xhtml", new String[]{"iframe", "noembed", "noframes", "script", "style", "xmp"}, new Consumer() { // from class: kc4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ic4 ic4Var = (ic4) obj;
                switch (i7) {
                    case 0:
                        ic4Var.m4902f(128);
                        break;
                    case 1:
                        ic4Var.m4902f(256);
                        break;
                    case 2:
                        ic4Var.m4902f(512);
                        break;
                    case 3:
                        ic4Var.m4902f(1024);
                        break;
                    case 4:
                        ic4Var.m4902f(4);
                        break;
                    case 5:
                        ic4Var.m4902f(4);
                        break;
                    case 6:
                        ic4Var.m4902f(0);
                        break;
                    case 7:
                        ic4Var.m4902f(4);
                        break;
                    case 8:
                        ic4Var.m4902f(0);
                        break;
                    case 9:
                        ic4Var.m4902f(256);
                        break;
                    case 10:
                        ic4Var.m4902f(0);
                        break;
                    case 11:
                        ic4Var.m4902f(8);
                        break;
                    case 12:
                        ic4Var.m4902f(2);
                        break;
                    default:
                        ic4Var.m4902f(64);
                        break;
                }
            }
        });
        final int i8 = 2;
        lc4Var.m7180c("http://www.w3.org/1999/xhtml", strArr7, new Consumer() { // from class: kc4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ic4 ic4Var = (ic4) obj;
                switch (i8) {
                    case 0:
                        ic4Var.m4902f(128);
                        break;
                    case 1:
                        ic4Var.m4902f(256);
                        break;
                    case 2:
                        ic4Var.m4902f(512);
                        break;
                    case 3:
                        ic4Var.m4902f(1024);
                        break;
                    case 4:
                        ic4Var.m4902f(4);
                        break;
                    case 5:
                        ic4Var.m4902f(4);
                        break;
                    case 6:
                        ic4Var.m4902f(0);
                        break;
                    case 7:
                        ic4Var.m4902f(4);
                        break;
                    case 8:
                        ic4Var.m4902f(0);
                        break;
                    case 9:
                        ic4Var.m4902f(256);
                        break;
                    case 10:
                        ic4Var.m4902f(0);
                        break;
                    case 11:
                        ic4Var.m4902f(8);
                        break;
                    case 12:
                        ic4Var.m4902f(2);
                        break;
                    default:
                        ic4Var.m4902f(64);
                        break;
                }
            }
        });
        final int i9 = 3;
        lc4Var.m7180c("http://www.w3.org/1999/xhtml", new String[]{"button", "input", "select", "textarea", "option", "output", "progress", "meter", "img", "picture", "audio", "video", "canvas", "object", "embed", "iframe"}, new Consumer() { // from class: kc4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ic4 ic4Var = (ic4) obj;
                switch (i9) {
                    case 0:
                        ic4Var.m4902f(128);
                        break;
                    case 1:
                        ic4Var.m4902f(256);
                        break;
                    case 2:
                        ic4Var.m4902f(512);
                        break;
                    case 3:
                        ic4Var.m4902f(1024);
                        break;
                    case 4:
                        ic4Var.m4902f(4);
                        break;
                    case 5:
                        ic4Var.m4902f(4);
                        break;
                    case 6:
                        ic4Var.m4902f(0);
                        break;
                    case 7:
                        ic4Var.m4902f(4);
                        break;
                    case 8:
                        ic4Var.m4902f(0);
                        break;
                    case 9:
                        ic4Var.m4902f(256);
                        break;
                    case 10:
                        ic4Var.m4902f(0);
                        break;
                    case 11:
                        ic4Var.m4902f(8);
                        break;
                    case 12:
                        ic4Var.m4902f(2);
                        break;
                    default:
                        ic4Var.m4902f(64);
                        break;
                }
            }
        });
        final int i10 = 4;
        lc4Var.m7180c("http://www.w3.org/1998/Math/MathML", new String[]{"math"}, new Consumer() { // from class: kc4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ic4 ic4Var = (ic4) obj;
                switch (i10) {
                    case 0:
                        ic4Var.m4902f(128);
                        break;
                    case 1:
                        ic4Var.m4902f(256);
                        break;
                    case 2:
                        ic4Var.m4902f(512);
                        break;
                    case 3:
                        ic4Var.m4902f(1024);
                        break;
                    case 4:
                        ic4Var.m4902f(4);
                        break;
                    case 5:
                        ic4Var.m4902f(4);
                        break;
                    case 6:
                        ic4Var.m4902f(0);
                        break;
                    case 7:
                        ic4Var.m4902f(4);
                        break;
                    case 8:
                        ic4Var.m4902f(0);
                        break;
                    case 9:
                        ic4Var.m4902f(256);
                        break;
                    case 10:
                        ic4Var.m4902f(0);
                        break;
                    case 11:
                        ic4Var.m4902f(8);
                        break;
                    case 12:
                        ic4Var.m4902f(2);
                        break;
                    default:
                        ic4Var.m4902f(64);
                        break;
                }
            }
        });
        final int i11 = 6;
        lc4Var.m7180c("http://www.w3.org/1998/Math/MathML", new String[]{"mi", "mo", "msup", "mn", "mtext"}, new Consumer() { // from class: kc4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ic4 ic4Var = (ic4) obj;
                switch (i11) {
                    case 0:
                        ic4Var.m4902f(128);
                        break;
                    case 1:
                        ic4Var.m4902f(256);
                        break;
                    case 2:
                        ic4Var.m4902f(512);
                        break;
                    case 3:
                        ic4Var.m4902f(1024);
                        break;
                    case 4:
                        ic4Var.m4902f(4);
                        break;
                    case 5:
                        ic4Var.m4902f(4);
                        break;
                    case 6:
                        ic4Var.m4902f(0);
                        break;
                    case 7:
                        ic4Var.m4902f(4);
                        break;
                    case 8:
                        ic4Var.m4902f(0);
                        break;
                    case 9:
                        ic4Var.m4902f(256);
                        break;
                    case 10:
                        ic4Var.m4902f(0);
                        break;
                    case 11:
                        ic4Var.m4902f(8);
                        break;
                    case 12:
                        ic4Var.m4902f(2);
                        break;
                    default:
                        ic4Var.m4902f(64);
                        break;
                }
            }
        });
        final int i12 = 7;
        lc4Var.m7180c("http://www.w3.org/2000/svg", new String[]{"svg", "femerge", "femergenode"}, new Consumer() { // from class: kc4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ic4 ic4Var = (ic4) obj;
                switch (i12) {
                    case 0:
                        ic4Var.m4902f(128);
                        break;
                    case 1:
                        ic4Var.m4902f(256);
                        break;
                    case 2:
                        ic4Var.m4902f(512);
                        break;
                    case 3:
                        ic4Var.m4902f(1024);
                        break;
                    case 4:
                        ic4Var.m4902f(4);
                        break;
                    case 5:
                        ic4Var.m4902f(4);
                        break;
                    case 6:
                        ic4Var.m4902f(0);
                        break;
                    case 7:
                        ic4Var.m4902f(4);
                        break;
                    case 8:
                        ic4Var.m4902f(0);
                        break;
                    case 9:
                        ic4Var.m4902f(256);
                        break;
                    case 10:
                        ic4Var.m4902f(0);
                        break;
                    case 11:
                        ic4Var.m4902f(8);
                        break;
                    case 12:
                        ic4Var.m4902f(2);
                        break;
                    default:
                        ic4Var.m4902f(64);
                        break;
                }
            }
        });
        final int i13 = 8;
        lc4Var.m7180c("http://www.w3.org/2000/svg", new String[]{"text"}, new Consumer() { // from class: kc4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ic4 ic4Var = (ic4) obj;
                switch (i13) {
                    case 0:
                        ic4Var.m4902f(128);
                        break;
                    case 1:
                        ic4Var.m4902f(256);
                        break;
                    case 2:
                        ic4Var.m4902f(512);
                        break;
                    case 3:
                        ic4Var.m4902f(1024);
                        break;
                    case 4:
                        ic4Var.m4902f(4);
                        break;
                    case 5:
                        ic4Var.m4902f(4);
                        break;
                    case 6:
                        ic4Var.m4902f(0);
                        break;
                    case 7:
                        ic4Var.m4902f(4);
                        break;
                    case 8:
                        ic4Var.m4902f(0);
                        break;
                    case 9:
                        ic4Var.m4902f(256);
                        break;
                    case 10:
                        ic4Var.m4902f(0);
                        break;
                    case 11:
                        ic4Var.m4902f(8);
                        break;
                    case 12:
                        ic4Var.m4902f(2);
                        break;
                    default:
                        ic4Var.m4902f(64);
                        break;
                }
            }
        });
        final int i14 = 9;
        lc4Var.m7180c("http://www.w3.org/2000/svg", new String[]{"script"}, new Consumer() { // from class: kc4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ic4 ic4Var = (ic4) obj;
                switch (i14) {
                    case 0:
                        ic4Var.m4902f(128);
                        break;
                    case 1:
                        ic4Var.m4902f(256);
                        break;
                    case 2:
                        ic4Var.m4902f(512);
                        break;
                    case 3:
                        ic4Var.m4902f(1024);
                        break;
                    case 4:
                        ic4Var.m4902f(4);
                        break;
                    case 5:
                        ic4Var.m4902f(4);
                        break;
                    case 6:
                        ic4Var.m4902f(0);
                        break;
                    case 7:
                        ic4Var.m4902f(4);
                        break;
                    case 8:
                        ic4Var.m4902f(0);
                        break;
                    case 9:
                        ic4Var.m4902f(256);
                        break;
                    case 10:
                        ic4Var.m4902f(0);
                        break;
                    case 11:
                        ic4Var.m4902f(8);
                        break;
                    case 12:
                        ic4Var.m4902f(2);
                        break;
                    default:
                        ic4Var.m4902f(64);
                        break;
                }
            }
        });
        f9791d = lc4Var;
    }

    public lc4(lc4 lc4Var, ArrayList arrayList) {
        this.f9793b = lc4Var;
        this.f9794c = arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final void m7178a(ic4 ic4Var) {
        ArrayList arrayList = this.f9794c;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Consumer) it.next()).accept(ic4Var);
            }
        }
        ((Map) this.f9792a.computeIfAbsent(ic4Var.f7129a, new ib0(7))).put(ic4Var.f7130b, ic4Var);
    }

    /* JADX INFO: renamed from: b */
    public final ic4 m7179b(String str, String str2) {
        ic4 ic4VarM7179b;
        ic4 ic4Var;
        oq4.m8563C(str);
        oq4.m8563C(str2);
        Map map = (Map) this.f9792a.get(str2);
        if (map != null && (ic4Var = (ic4) map.get(str)) != null) {
            return ic4Var;
        }
        lc4 lc4Var = this.f9793b;
        if (lc4Var == null || (ic4VarM7179b = lc4Var.m7179b(str, str2)) == null) {
            return null;
        }
        ic4 ic4VarClone = ic4VarM7179b.clone();
        m7178a(ic4VarClone);
        return ic4VarClone;
    }

    /* JADX INFO: renamed from: c */
    public final void m7180c(String str, String[] strArr, Consumer consumer) {
        for (String str2 : strArr) {
            ic4 ic4VarM7179b = m7179b(str2, str);
            if (ic4VarM7179b == null) {
                ic4VarM7179b = new ic4(str2, str2, str);
                ic4VarM7179b.f7132d = 0;
                ic4VarM7179b.m4902f(1);
                m7178a(ic4VarM7179b);
            }
            consumer.accept(ic4VarM7179b);
        }
    }

    /* JADX INFO: renamed from: d */
    public final ic4 m7181d(String str, String str2, String str3, boolean z) {
        oq4.m8563C(str);
        oq4.m8563C(str3);
        String strTrim = str.trim();
        oq4.m8561A(strTrim);
        ic4 ic4VarM7179b = m7179b(strTrim, str3);
        if (ic4VarM7179b != null) {
            return ic4VarM7179b;
        }
        if (str2 == null) {
            str2 = nz1.m7920z(strTrim);
        }
        if (!z) {
            strTrim = str2;
        }
        ic4 ic4VarM7179b2 = m7179b(str2, str3);
        if (ic4VarM7179b2 == null) {
            ic4 ic4Var = new ic4(strTrim, str2, str3);
            m7178a(ic4Var);
            return ic4Var;
        }
        if (!z || strTrim.equals(str2)) {
            return ic4VarM7179b2;
        }
        ic4 ic4VarClone = ic4VarM7179b2.clone();
        ic4VarClone.f7130b = strTrim;
        m7178a(ic4VarClone);
        return ic4VarClone;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lc4) {
            return Objects.equals(this.f9792a, ((lc4) obj).f9792a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f9792a);
    }
}
