package com.pichillilorenzo.flutter_inappwebview_android.types;

import android.net.http.SslCertificate;
import android.net.http.SslError;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import java.util.HashMap;
import java.util.Map;
import p000.ba0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class URLProtectionSpace {
    private String host;

    /* JADX INFO: renamed from: id */
    private Long f3140id;
    private int port;
    private String protocol;
    private String realm;
    private SslCertificate sslCertificate;
    private SslError sslError;

    public URLProtectionSpace(String str, String str2, String str3, int i, SslCertificate sslCertificate, SslError sslError) {
        this.host = str;
        this.protocol = str2;
        this.realm = str3;
        this.port = i;
        this.sslCertificate = sslCertificate;
        this.sslError = sslError;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            URLProtectionSpace uRLProtectionSpace = (URLProtectionSpace) obj;
            if (this.port != uRLProtectionSpace.port || !this.host.equals(uRLProtectionSpace.host) || !this.protocol.equals(uRLProtectionSpace.protocol)) {
                return false;
            }
            String str = this.realm;
            String str2 = uRLProtectionSpace.realm;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            SslCertificate sslCertificate = this.sslCertificate;
            SslCertificate sslCertificate2 = uRLProtectionSpace.sslCertificate;
            if (sslCertificate == null ? sslCertificate2 != null : !sslCertificate.equals(sslCertificate2)) {
                return false;
            }
            SslError sslError = this.sslError;
            SslError sslError2 = uRLProtectionSpace.sslError;
            if (sslError != null) {
                return sslError.equals(sslError2);
            }
            if (sslError2 == null) {
                return true;
            }
        }
        return false;
    }

    public String getHost() {
        return this.host;
    }

    public Long getId() {
        return this.f3140id;
    }

    public int getPort() {
        return this.port;
    }

    public String getProtocol() {
        return this.protocol;
    }

    public String getRealm() {
        return this.realm;
    }

    public SslCertificate getSslCertificate() {
        return this.sslCertificate;
    }

    public SslError getSslError() {
        return this.sslError;
    }

    public int hashCode() {
        int iM1367f = ba0.m1367f(this.host.hashCode() * 31, 31, this.protocol);
        String str = this.realm;
        int iHashCode = (((iM1367f + (str != null ? str.hashCode() : 0)) * 31) + this.port) * 31;
        SslCertificate sslCertificate = this.sslCertificate;
        int iHashCode2 = (iHashCode + (sslCertificate != null ? sslCertificate.hashCode() : 0)) * 31;
        SslError sslError = this.sslError;
        return iHashCode2 + (sslError != null ? sslError.hashCode() : 0);
    }

    public void setHost(String str) {
        this.host = str;
    }

    public void setId(Long l) {
        this.f3140id = l;
    }

    public void setPort(int i) {
        this.port = i;
    }

    public void setProtocol(String str) {
        this.protocol = str;
    }

    public void setRealm(String str) {
        this.realm = str;
    }

    public void setSslCertificate(SslCertificate sslCertificate) {
        this.sslCertificate = sslCertificate;
    }

    public void setSslError(SslError sslError) {
        this.sslError = sslError;
    }

    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        map.put(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, this.host);
        map.put(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PROTOCOL, this.protocol);
        map.put("realm", this.realm);
        map.put(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PORT, Integer.valueOf(this.port));
        map.put("sslCertificate", SslCertificateExt.toMap(this.sslCertificate));
        map.put("sslError", SslErrorExt.toMap(this.sslError));
        map.put("authenticationMethod", null);
        map.put("distinguishedNames", null);
        map.put("receivesCredentialSecurely", null);
        map.put("isProxy", null);
        map.put("proxyType", null);
        return map;
    }

    public String toString() {
        return "URLProtectionSpace{host='" + this.host + "', protocol='" + this.protocol + "', realm='" + this.realm + "', port=" + this.port + ", sslCertificate=" + this.sslCertificate + ", sslError=" + this.sslError + '}';
    }

    public URLProtectionSpace(Long l, String str, String str2, String str3, int i) {
        this.f3140id = l;
        this.host = str;
        this.protocol = str2;
        this.realm = str3;
        this.port = i;
    }
}
