package io.ktor.http;

import java.util.List;
import p000.ba1;
import p000.h10;
import p000.i10;
import p000.mr0;
import p000.si0;
import p000.v74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class HeaderValueWithParameters {
    public static final Companion Companion = new Companion(null);
    private final String content;
    private final List<HeaderValueParam> parameters;

    public HeaderValueWithParameters(String str, List<HeaderValueParam> list) {
        str.getClass();
        list.getClass();
        this.content = str;
        this.parameters = list;
    }

    public final String getContent() {
        return this.content;
    }

    public final List<HeaderValueParam> getParameters() {
        return this.parameters;
    }

    public final String parameter(String str) {
        str.getClass();
        int iM4762o0 = i10.m4762o0(this.parameters);
        if (iM4762o0 < 0) {
            return null;
        }
        int i = 0;
        while (true) {
            HeaderValueParam headerValueParam = this.parameters.get(i);
            if (v74.m10599M0(headerValueParam.getName(), str, true)) {
                return headerValueParam.getValue();
            }
            if (i == iM4762o0) {
                return null;
            }
            i++;
        }
    }

    public String toString() {
        boolean zIsEmpty = this.parameters.isEmpty();
        String str = this.content;
        if (zIsEmpty) {
            return str;
        }
        int length = str.length();
        int i = 0;
        int length2 = 0;
        for (HeaderValueParam headerValueParam : this.parameters) {
            length2 += headerValueParam.getValue().length() + headerValueParam.getName().length() + 3;
        }
        StringBuilder sb = new StringBuilder(length + length2);
        sb.append(this.content);
        int iM4762o0 = i10.m4762o0(this.parameters);
        if (iM4762o0 >= 0) {
            while (true) {
                HeaderValueParam headerValueParam2 = this.parameters.get(i);
                sb.append("; ");
                sb.append(headerValueParam2.getName());
                sb.append("=");
                String value = headerValueParam2.getValue();
                if (HeaderValueWithParametersKt.needQuotes(value)) {
                    sb.append(HeaderValueWithParametersKt.quote(value));
                } else {
                    sb.append(value);
                }
                if (i == iM4762o0) {
                    break;
                }
                i++;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final <R> R parse(String str, ba1 ba1Var) {
            str.getClass();
            ba1Var.getClass();
            HeaderValue headerValue = (HeaderValue) h10.m4368J0(HttpHeaderValueParserKt.parseHeaderValue(str));
            return (R) ba1Var.invoke(headerValue.getValue(), headerValue.getParams());
        }

        private Companion() {
        }
    }

    public /* synthetic */ HeaderValueWithParameters(String str, List list, int i, si0 si0Var) {
        this(str, (i & 2) != 0 ? mr0.f10746a : list);
    }
}
