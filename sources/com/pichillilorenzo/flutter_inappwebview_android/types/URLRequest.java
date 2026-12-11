package com.pichillilorenzo.flutter_inappwebview_android.types;

import androidx.media3.extractor.text.ttml.TtmlNode;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.flutter.plugins.urllauncher.WebViewActivity;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class URLRequest {
    private byte[] body;
    private Map<String, String> headers;
    private String method;
    private String url;

    public URLRequest(String str, String str2, byte[] bArr, Map<String, String> map) {
        this.url = str;
        this.method = str2;
        this.body = bArr;
        this.headers = map;
    }

    public static URLRequest fromMap(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        String str = (String) map.get(WebViewActivity.URL_EXTRA);
        if (str == null) {
            str = "about:blank";
        }
        return new URLRequest(str, (String) map.get(Constants.METHOD), (byte[]) map.get(TtmlNode.TAG_BODY), (Map) map.get("headers"));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            URLRequest uRLRequest = (URLRequest) obj;
            String str = this.url;
            String str2 = uRLRequest.url;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            String str3 = this.method;
            String str4 = uRLRequest.method;
            if (str3 == null ? str4 != null : !str3.equals(str4)) {
                return false;
            }
            if (!Arrays.equals(this.body, uRLRequest.body)) {
                return false;
            }
            Map<String, String> map = this.headers;
            Map<String, String> map2 = uRLRequest.headers;
            if (map != null) {
                return map.equals(map2);
            }
            if (map2 == null) {
                return true;
            }
        }
        return false;
    }

    public byte[] getBody() {
        return this.body;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public String getMethod() {
        return this.method;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.method;
        int iHashCode2 = (Arrays.hashCode(this.body) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31;
        Map<String, String> map = this.headers;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public void setBody(byte[] bArr) {
        this.body = bArr;
    }

    public void setHeaders(Map<String, String> map) {
        this.headers = map;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        map.put(WebViewActivity.URL_EXTRA, this.url);
        map.put(Constants.METHOD, this.method);
        map.put("headers", this.headers);
        map.put(TtmlNode.TAG_BODY, this.body);
        map.put("allowsCellularAccess", null);
        map.put("allowsConstrainedNetworkAccess", null);
        map.put("allowsExpensiveNetworkAccess", null);
        map.put("cachePolicy", null);
        map.put("httpShouldHandleCookies", null);
        map.put("httpShouldUsePipelining", null);
        map.put("networkServiceType", null);
        map.put("timeoutInterval", null);
        map.put("mainDocumentURL", null);
        map.put("assumesHTTP3Capable", null);
        map.put("attribution", null);
        return map;
    }

    public String toString() {
        return "URLRequest{url='" + this.url + "', method='" + this.method + "', body=" + Arrays.toString(this.body) + ", headers=" + this.headers + '}';
    }
}
