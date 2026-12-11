package p000;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;

/* JADX INFO: renamed from: pl */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2664pl {

    /* JADX INFO: renamed from: a */
    public final long f13518a;

    public C2664pl(long j) {
        this.f13518a = j;
    }

    /* JADX INFO: renamed from: a */
    public static C2664pl m8915a(BufferedReader bufferedReader) throws IOException {
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        C2664pl c2664pl = new C2664pl(Long.parseLong(jsonReader.nextString()));
                        jsonReader.close();
                        return c2664pl;
                    }
                    C2664pl c2664pl2 = new C2664pl(jsonReader.nextLong());
                    jsonReader.close();
                    return c2664pl2;
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } catch (Throwable th) {
            jsonReader.close();
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof C2664pl) && this.f13518a == ((C2664pl) obj).f13518a;
    }

    public final int hashCode() {
        long j = this.f13518a;
        return ((int) ((j >>> 32) ^ j)) ^ 1000003;
    }

    public final String toString() {
        return n32.m7635k(new StringBuilder("LogResponse{nextRequestWaitMillis="), this.f13518a, "}");
    }
}
