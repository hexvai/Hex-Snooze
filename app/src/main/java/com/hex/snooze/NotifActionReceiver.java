package com.hex.snooze;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

public class NotifActionReceiver extends BroadcastReceiver {

    public static final String ACTION_EXTEND = "com.hex.snooze.EXTEND";
    public static final String ACTION_CANCEL = "com.hex.snooze.CANCEL";
    public static final String ACTION_TOGGLE = "com.hex.snooze.TOGGLE";

    @Override
    public void onReceive(Context context, Intent intent) {
        if (ACTION_EXTEND.equals(intent.getAction())) {
            TimerHelper.extend(context, 10);
        } else if (ACTION_CANCEL.equals(intent.getAction())) {
            TimerHelper.cancel(context);
        } else if (ACTION_TOGGLE.equals(intent.getAction())) {
            SharedPreferences p = context.getSharedPreferences("hex_bt", Context.MODE_PRIVATE);
            if (TimerHelper.triggerAt(context) > 0 || TimerHelper.isWaiting(context)) {
                TimerHelper.cancel(context);
            } else {
                TimerHelper.start(context,
                        p.getLong("sel_minutes", 30),
                        Targets.norm(p.getInt("sel_targets", Targets.BLUETOOTH)),
                        p.getString("custom_label", ""));
            }
        }
    }
}
