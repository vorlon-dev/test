package p000;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ej1 implements jl1 {

    /* JADX INFO: renamed from: a */
    public final g60 f4435a;

    public ej1(g60 g60Var) {
        g60Var.getClass();
        this.f4435a = g60Var;
    }

    /* JADX INFO: renamed from: a */
    public final HttpURLConnection m3418a(String str) throws IOException {
        str.getClass();
        URLConnection uRLConnectionOpenConnection = new URL(((e60) this.f4435a.m10556a()).getApiUrl() + str).openConnection();
        uRLConnectionOpenConnection.getClass();
        return (HttpURLConnection) uRLConnectionOpenConnection;
    }
}
