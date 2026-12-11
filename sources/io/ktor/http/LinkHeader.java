package io.ktor.http;

import io.ktor.sse.ServerSentEventKt;
import java.util.List;
import p000.AbstractC2606oe;
import p000.h10;
import p000.i10;
import p000.jd1;
import p000.o74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class LinkHeader extends HeaderValueWithParameters {

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Parameters {
        public static final String Anchor = "anchor";
        public static final String HrefLang = "hreflang";
        public static final Parameters INSTANCE = new Parameters();
        public static final String Media = "media";
        public static final String Rel = "rel";
        public static final String Rev = "Rev";
        public static final String Title = "title";
        public static final String Type = "type";

        private Parameters() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Rel {
        public static final String DnsPrefetch = "dns-prefetch";
        public static final Rel INSTANCE = new Rel();
        public static final String Next = "next";
        public static final String PreConnect = "preconnect";
        public static final String PreLoad = "preload";
        public static final String PreRender = "prerender";
        public static final String Prefetch = "prefetch";
        public static final String Stylesheet = "stylesheet";

        private Rel() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkHeader(String str, List<String> list, ContentType contentType) {
        this(str, (List<HeaderValueParam>) i10.m4763p0(new HeaderValueParam(Parameters.Rel, h10.m4367I0(list, ServerSentEventKt.SPACE, null, null, null, 62)), new HeaderValueParam("type", contentType.toString())));
        str.getClass();
        list.getClass();
        contentType.getClass();
    }

    public final String getUri() {
        return o74.m7996q1(o74.m7995p1(getContent(), "<"), ">");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkHeader(String str, String str2) {
        this(str, (List<HeaderValueParam>) jd1.m6413S(new HeaderValueParam(Parameters.Rel, str2)));
        str.getClass();
        str2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkHeader(String str, String... strArr) {
        this(str, (List<HeaderValueParam>) jd1.m6413S(new HeaderValueParam(Parameters.Rel, AbstractC2606oe.m8058M(strArr, ServerSentEventKt.SPACE, null, 62))));
        str.getClass();
        strArr.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkHeader(String str, List<HeaderValueParam> list) {
        super("<" + str + '>', list);
        str.getClass();
        list.getClass();
    }
}
