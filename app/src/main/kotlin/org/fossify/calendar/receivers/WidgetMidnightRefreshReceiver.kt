package org.fossify.calendar.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import org.fossify.calendar.extensions.scheduleWidgetMidnightRefresh
import org.fossify.calendar.extensions.updateWidgets

/**
 * Redraws all widgets after midnight so they show the new day, then schedules the next refresh.
 */
class WidgetMidnightRefreshReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        context.updateWidgets()
        context.scheduleWidgetMidnightRefresh()
    }
}
