package com.pichillilorenzo.flutter_inappwebview_android.types;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.HashMap;
import java.util.Map;
import p000.ba0;
import p000.n32;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class JavaScriptHandlerFunctionData {
    private String args;
    private boolean isMainFrame;
    private String origin;
    private String requestUrl;

    public JavaScriptHandlerFunctionData(String str, String str2, boolean z, String str3) {
        this.origin = str;
        this.requestUrl = str2;
        this.isMainFrame = z;
        this.args = str3;
    }

    public static JavaScriptHandlerFunctionData fromMap(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return new JavaScriptHandlerFunctionData((String) map.get(TtmlNode.ATTR_TTS_ORIGIN), (String) map.get("requestUrl"), ((Boolean) map.get("isMainFrame")).booleanValue(), (String) map.get("args"));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            JavaScriptHandlerFunctionData javaScriptHandlerFunctionData = (JavaScriptHandlerFunctionData) obj;
            if (this.isMainFrame == javaScriptHandlerFunctionData.isMainFrame && this.origin.equals(javaScriptHandlerFunctionData.origin) && this.requestUrl.equals(javaScriptHandlerFunctionData.requestUrl) && this.args.equals(javaScriptHandlerFunctionData.args)) {
                return true;
            }
        }
        return false;
    }

    public String getArgs() {
        return this.args;
    }

    public String getOrigin() {
        return this.origin;
    }

    public String getRequestUrl() {
        return this.requestUrl;
    }

    public int hashCode() {
        return this.args.hashCode() + n32.m7626b(ba0.m1367f(this.origin.hashCode() * 31, 31, this.requestUrl), 31, this.isMainFrame);
    }

    public boolean isMainFrame() {
        return this.isMainFrame;
    }

    public void setArgs(String str) {
        this.args = str;
    }

    public void setMainFrame(boolean z) {
        this.isMainFrame = z;
    }

    public void setOrigin(String str) {
        this.origin = str;
    }

    public void setRequestUrl(String str) {
        this.requestUrl = str;
    }

    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        map.put(TtmlNode.ATTR_TTS_ORIGIN, this.origin);
        map.put("requestUrl", this.requestUrl);
        map.put("isMainFrame", Boolean.valueOf(this.isMainFrame));
        map.put("args", this.args);
        return map;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("JavaScriptHandlerFunctionData{origin='");
        sb.append(this.origin);
        sb.append("', requestUrl='");
        sb.append(this.requestUrl);
        sb.append("', isMainFrame=");
        sb.append(this.isMainFrame);
        sb.append(", args='");
        return vc4.m10665r(sb, this.args, "'}");
    }
}
