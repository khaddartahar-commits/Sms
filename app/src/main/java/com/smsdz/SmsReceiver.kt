package com.smsdz

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony
import android.widget.Toast

class SmsReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Telephony.SMS_RECEIVED_ACTION) {
            val msgs = Telephony.Sms.Intents.getMessagesFromIntent(intent)
            for (msg in msgs) {
                Toast.makeText(
                    context,
                    "رسالة من ${msg.originatingAddress}: ${msg.messageBody}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}
