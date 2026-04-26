package com.example.dz_8_andr.data;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;

public class StorageManager {

    public static void saveInternal(Context ctx, String text) {
        try {
            FileOutputStream fos = ctx.openFileOutput("result.txt", Context.MODE_PRIVATE);
            fos.write(text.getBytes());
            fos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void saveExternal(Context ctx, String text) {
        try {
            File file = new File(ctx.getExternalFilesDir(null), "result_ext.txt");
            FileOutputStream fos = new FileOutputStream(file, true);
            fos.write((text + "\n").getBytes());
            fos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}