package io.ktor.http;

import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import p000.AbstractC2606oe;
import p000.h10;
import p000.j10;
import p000.mr0;
import p000.n91;
import p000.o74;
import p000.rd2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class URLBuilderKt {
    public static final int DEFAULT_PORT = 0;

    private static final void appendAbout(Appendable appendable, String str) throws IOException {
        appendable.append(ServerSentEventKt.COLON);
        appendable.append(str);
    }

    public static final URLBuilder appendEncodedPathSegments(URLBuilder uRLBuilder, List<String> list) {
        ArrayList arrayListM4372N0;
        uRLBuilder.getClass();
        list.getClass();
        boolean z = false;
        boolean z2 = uRLBuilder.getEncodedPathSegments().size() > 1 && ((CharSequence) h10.m4368J0(uRLBuilder.getEncodedPathSegments())).length() == 0 && !list.isEmpty();
        if (list.size() > 1 && ((CharSequence) h10.m4361C0(list)).length() == 0 && !uRLBuilder.getEncodedPathSegments().isEmpty()) {
            z = true;
        }
        if (z2 && z) {
            arrayListM4372N0 = h10.m4372N0(h10.m4395y0(list), h10.m4396z0(uRLBuilder.getEncodedPathSegments()));
        } else if (z2) {
            arrayListM4372N0 = h10.m4372N0(list, h10.m4396z0(uRLBuilder.getEncodedPathSegments()));
        } else if (z) {
            arrayListM4372N0 = h10.m4372N0(h10.m4395y0(list), uRLBuilder.getEncodedPathSegments());
        } else {
            arrayListM4372N0 = h10.m4372N0(list, uRLBuilder.getEncodedPathSegments());
        }
        uRLBuilder.setEncodedPathSegments(arrayListM4372N0);
        return uRLBuilder;
    }

    private static final void appendFile(Appendable appendable, String str, String str2) throws IOException {
        appendable.append("://");
        appendable.append(str);
        str2.getClass();
        if (str2.length() <= 0 || !AbstractC2606oe.m8105u(str2.charAt(0), '/', false)) {
            appendable.append('/');
        }
        appendable.append(str2);
    }

    private static final void appendMailto(Appendable appendable, String str, String str2) throws IOException {
        appendable.append(ServerSentEventKt.COLON);
        appendable.append(str);
        appendable.append(str2);
    }

    public static final URLBuilder appendPathSegments(URLBuilder uRLBuilder, List<String> list, boolean z) {
        uRLBuilder.getClass();
        list.getClass();
        if (!z) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                h10.m4392v0(o74.m8002w1((String) it.next(), new char[]{'/'}), arrayList);
            }
            list = arrayList;
        }
        ArrayList arrayList2 = new ArrayList(j10.m6215t0(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(CodecsKt.encodeURLPathPart((String) it2.next()));
        }
        appendEncodedPathSegments(uRLBuilder, arrayList2);
        return uRLBuilder;
    }

    public static /* synthetic */ URLBuilder appendPathSegments$default(URLBuilder uRLBuilder, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return appendPathSegments(uRLBuilder, (List<String>) list, z);
    }

    private static final void appendTel(Appendable appendable, String str) throws IOException {
        appendable.append(ServerSentEventKt.COLON);
        appendable.append(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final <A extends Appendable> A appendTo(URLBuilder uRLBuilder, A a) throws IOException {
        a.append(uRLBuilder.getProtocol().getName());
        String name = uRLBuilder.getProtocol().getName();
        switch (name.hashCode()) {
            case -1081572750:
                if (name.equals("mailto")) {
                    appendMailto(a, getEncodedUserAndPassword(uRLBuilder), uRLBuilder.getHost());
                    return a;
                }
                break;
            case 114715:
                if (name.equals("tel")) {
                    appendTel(a, uRLBuilder.getHost());
                    return a;
                }
                break;
            case 3143036:
                if (name.equals(Constants.FILE)) {
                    appendFile(a, uRLBuilder.getHost(), getEncodedPath(uRLBuilder));
                    return a;
                }
                break;
            case 92611469:
                if (name.equals("about")) {
                    appendAbout(a, uRLBuilder.getHost());
                    return a;
                }
                break;
        }
        a.append("://");
        a.append(getAuthority(uRLBuilder));
        URLUtilsKt.appendUrlFullPath(a, getEncodedPath(uRLBuilder), uRLBuilder.getEncodedParameters(), uRLBuilder.getTrailingQuery());
        if (uRLBuilder.getEncodedFragment().length() > 0) {
            a.append('#');
            a.append(uRLBuilder.getEncodedFragment());
        }
        return a;
    }

    public static final URLBuilder clone(URLBuilder uRLBuilder) {
        uRLBuilder.getClass();
        return URLUtilsKt.takeFrom(new URLBuilder(null, null, 0, null, null, null, null, null, false, 511, null), uRLBuilder);
    }

    public static final String getAuthority(URLBuilder uRLBuilder) {
        uRLBuilder.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(getEncodedUserAndPassword(uRLBuilder));
        sb.append(uRLBuilder.getHost());
        if (uRLBuilder.getPort() != 0 && uRLBuilder.getPort() != uRLBuilder.getProtocol().getDefaultPort()) {
            sb.append(ServerSentEventKt.COLON);
            sb.append(String.valueOf(uRLBuilder.getPort()));
        }
        return sb.toString();
    }

    public static final String getEncodedPath(URLBuilder uRLBuilder) {
        uRLBuilder.getClass();
        return joinPath(uRLBuilder.getEncodedPathSegments());
    }

    public static final String getEncodedUserAndPassword(URLBuilder uRLBuilder) {
        uRLBuilder.getClass();
        StringBuilder sb = new StringBuilder();
        URLUtilsKt.appendUserAndPassword(sb, uRLBuilder.getEncodedUser(), uRLBuilder.getEncodedPassword());
        return sb.toString();
    }

    private static final String joinPath(List<String> list) {
        if (list.isEmpty()) {
            return "";
        }
        if (list.size() == 1) {
            return ((CharSequence) h10.m4361C0(list)).length() == 0 ? "/" : (String) h10.m4361C0(list);
        }
        return h10.m4367I0(list, "/", null, null, null, 62);
    }

    public static final void path(URLBuilder uRLBuilder, String... strArr) {
        uRLBuilder.getClass();
        strArr.getClass();
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(CodecsKt.encodeURLPath$default(str, false, false, 3, null));
        }
        uRLBuilder.setEncodedPathSegments(arrayList);
    }

    public static final URLBuilder pathComponents(URLBuilder uRLBuilder, String... strArr) {
        uRLBuilder.getClass();
        strArr.getClass();
        return appendPathSegments$default(uRLBuilder, AbstractC2606oe.m8077c0(strArr), false, 2, (Object) null);
    }

    public static final void set(URLBuilder uRLBuilder, String str, String str2, Integer num, String str3, n91 n91Var) {
        uRLBuilder.getClass();
        n91Var.getClass();
        if (str != null) {
            uRLBuilder.setProtocol(URLProtocol.Companion.createOrDefault(str));
        }
        if (str2 != null) {
            uRLBuilder.setHost(str2);
        }
        if (num != null) {
            uRLBuilder.setPort(num.intValue());
        }
        if (str3 != null) {
            setEncodedPath(uRLBuilder, str3);
        }
        n91Var.invoke(uRLBuilder);
    }

    public static /* synthetic */ void set$default(URLBuilder uRLBuilder, String str, String str2, Integer num, String str3, n91 n91Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            n91Var = new rd2(26);
        }
        set(uRLBuilder, str, str2, num, str3, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit set$lambda$5(URLBuilder uRLBuilder) {
        uRLBuilder.getClass();
        return Unit.INSTANCE;
    }

    public static final void setEncodedPath(URLBuilder uRLBuilder, String str) {
        List<String> root_path;
        uRLBuilder.getClass();
        str.getClass();
        if (o74.m7986g1(str)) {
            root_path = mr0.f10746a;
        } else {
            root_path = str.equals("/") ? URLParserKt.getROOT_PATH() : new ArrayList(o74.m8002w1(str, new char[]{'/'}));
        }
        uRLBuilder.setEncodedPathSegments(root_path);
    }

    public static /* synthetic */ URLBuilder appendPathSegments$default(URLBuilder uRLBuilder, String[] strArr, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return appendPathSegments(uRLBuilder, strArr, z);
    }

    public static final URLBuilder pathComponents(URLBuilder uRLBuilder, List<String> list) {
        uRLBuilder.getClass();
        list.getClass();
        return appendPathSegments$default(uRLBuilder, (List) list, false, 2, (Object) null);
    }

    public static final URLBuilder appendPathSegments(URLBuilder uRLBuilder, String[] strArr, boolean z) {
        uRLBuilder.getClass();
        strArr.getClass();
        return appendPathSegments(uRLBuilder, (List<String>) AbstractC2606oe.m8077c0(strArr), z);
    }

    public static final URLBuilder appendEncodedPathSegments(URLBuilder uRLBuilder, String... strArr) {
        uRLBuilder.getClass();
        strArr.getClass();
        return appendEncodedPathSegments(uRLBuilder, (List<String>) AbstractC2606oe.m8077c0(strArr));
    }
}
