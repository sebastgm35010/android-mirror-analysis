package net.easyconn.carman.utils;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public class FrameRecordUtil {
    private static OutputStreamWriter costWriter;
    private static OutputStreamWriter frameWriter;

    public static void start() {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM_dd_HH_mm_ss", Locale.ENGLISH);
            FileOutputStream fileOutputStream = new FileOutputStream(new File(FileStorageManager.getH264Dir(), "帧率" + simpleDateFormat.format(new Date()) + ".csv"));
            Charset charset = StandardCharsets.UTF_8;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, charset);
            frameWriter = outputStreamWriter;
            write(outputStreamWriter, "时间(分：秒),帧率\n");
            OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream(new File(FileStorageManager.getH264Dir(), "耗时" + simpleDateFormat.format(new Date()) + ".csv")), charset);
            costWriter = outputStreamWriter2;
            write(outputStreamWriter2, "时间戳,帧,帧长度,接收下一帧耗时,编码耗时,等待系统更新数据耗时,流控耗时,本地总耗时");
        } catch (FileNotFoundException e7) {
            e7.printStackTrace();
        }
    }

    public static void stop() {
        try {
            OutputStreamWriter outputStreamWriter = frameWriter;
            if (outputStreamWriter != null) {
                outputStreamWriter.flush();
                frameWriter.close();
                frameWriter = null;
            }
        } catch (IOException e7) {
            L.e("FrameRecordUtil", e7);
        }
        try {
            OutputStreamWriter outputStreamWriter2 = costWriter;
            if (outputStreamWriter2 != null) {
                outputStreamWriter2.flush();
                costWriter.close();
                costWriter = null;
            }
        } catch (IOException e8) {
            L.e("FrameRecordUtil", e8);
        }
    }

    private static void write(OutputStreamWriter outputStreamWriter, String str) {
        if (outputStreamWriter != null) {
            try {
                outputStreamWriter.write(str + "\n");
                outputStreamWriter.flush();
            } catch (IOException e7) {
                e7.printStackTrace();
            }
        }
    }

    public static void writeCost(StringBuilder sb) {
        write(costWriter, sb.toString());
    }

    public static void writeFrame(StringBuilder sb) {
        write(frameWriter, sb.toString());
    }

    public static void writeCost(String str) {
        write(costWriter, str);
    }

    public static void writeFrame(String str) {
        write(frameWriter, str);
    }
}
