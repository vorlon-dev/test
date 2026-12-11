package com.pichillilorenzo.flutter_inappwebview_android.types;

import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLCredentialContract;
import java.util.HashMap;
import java.util.Map;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class URLCredential {

    /* JADX INFO: renamed from: id */
    private Long f3139id;
    private String password;
    private Long protectionSpaceId;
    private String username;

    public URLCredential(Long l, String str, String str2, Long l2) {
        this.f3139id = l;
        this.username = str;
        this.password = str2;
        this.protectionSpaceId = l2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            URLCredential uRLCredential = (URLCredential) obj;
            String str = this.username;
            String str2 = uRLCredential.username;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            String str3 = this.password;
            String str4 = uRLCredential.password;
            if (str3 != null) {
                return str3.equals(str4);
            }
            if (str4 == null) {
                return true;
            }
        }
        return false;
    }

    public Long getId() {
        return this.f3139id;
    }

    public String getPassword() {
        return this.password;
    }

    public Long getProtectionSpaceId() {
        return this.protectionSpaceId;
    }

    public String getUsername() {
        return this.username;
    }

    public int hashCode() {
        String str = this.username;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.password;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public void setId(Long l) {
        this.f3139id = l;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setProtectionSpaceId(Long l) {
        this.protectionSpaceId = l;
    }

    public void setUsername(String str) {
        this.username = str;
    }

    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        map.put(URLCredentialContract.FeedEntry.COLUMN_NAME_USERNAME, this.username);
        map.put("password", this.password);
        map.put("certificates", null);
        map.put("persistence", null);
        return map;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("URLCredential{username='");
        sb.append(this.username);
        sb.append("', password='");
        return vc4.m10665r(sb, this.password, "'}");
    }

    public URLCredential(String str, String str2) {
        this.username = str;
        this.password = str2;
    }
}
