package top.zibin.luban;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public interface InputStreamProvider {
    String getPath();

    InputStream open() throws IOException;
}
