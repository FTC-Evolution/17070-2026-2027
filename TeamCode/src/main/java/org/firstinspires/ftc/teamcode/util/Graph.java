package org.firstinspires.ftc.teamcode.util;

import android.util.Log;

// sends values to the live graph in vscode (FTC: Show Graph) through the robot log
// usage: Graph.send("Target RPM", target, "Actual RPM", rpm);
public class Graph {
    public static final String TAG = "FTCGraph";
    // 50 times a second is plenty for a graph and keeps the log from flooding
    private static final long MIN_INTERVAL_NS = 20_000_000;
    private static long lastSend = 0;

    public static void send(Object... namesAndValues) {
        long now = System.nanoTime();
        if (now - lastSend < MIN_INTERVAL_NS) {
            return;
        }
        lastSend = now;

        // t=12.345;Target RPM=2000.0;Actual RPM=1950.3
        StringBuilder line = new StringBuilder("t=").append(now / 1e9);
        for (int i = 0; i + 1 < namesAndValues.length; i += 2) {
            String name = String.valueOf(namesAndValues[i]).replace(';', ' ').replace('=', ' ');
            line.append(';').append(name).append('=').append(namesAndValues[i + 1]);
        }
        Log.i(TAG, line.toString());
    }
}
