package com.rattil.app

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews

class AyahWidgetProvider : AppWidgetProvider() {

    companion object {
        const val ACTION_READ =
            "com.rattil.app.ACTION_READ_AYAH"

        private val ayahs = listOf(
            "إِنَّ مَعَ الْعُسْرِ يُسْرًا" to
                "سورة الشرح • آية 6",

            "فَاذْكُرُونِي أَذْكُرْكُمْ" to
                "سورة البقرة • آية 152",

            "وَهُوَ مَعَكُمْ أَيْنَ مَا كُنْتُمْ" to
                "سورة الحديد • آية 4",

            "إِنَّ اللَّهَ مَعَ الصَّابِرِينَ" to
                "سورة البقرة • آية 153",

            "وَقُلْ رَبِّ زِدْنِي عِلْمًا" to
                "سورة طه • آية 114"
        )

        private fun updateWidget(
            context: Context,
            manager: AppWidgetManager,
            widgetId: Int
        ) {
            val prefs = context.getSharedPreferences(
                "rattil_widget",
                Context.MODE_PRIVATE
            )

            val index = prefs.getInt("ayah_index", 0)
            val ayah = ayahs[index % ayahs.size]

            val views = RemoteViews(
                context.packageName,
                R.layout.ayah_widget
            )

            views.setTextViewText(
                R.id.ayahText,
                ayah.first
            )

            views.setTextViewText(
                R.id.ayahReference,
                ayah.second
            )

            val intent = Intent(
                context,
                AyahWidgetProvider::class.java
            ).apply {
                action = ACTION_READ
            }

            val pendingIntent = PendingIntent.getBroadcast(
                context,
                widgetId,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or
                    PendingIntent.FLAG_IMMUTABLE
            )

            views.setOnClickPendingIntent(
                R.id.readButton,
                pendingIntent
            )

            manager.updateAppWidget(widgetId, views)
        }
    }

    override fun onUpdate(
        context: Context,
        manager: AppWidgetManager,
        ids: IntArray
    ) {
        ids.forEach { id ->
            updateWidget(context, manager, id)
        }
    }

    override fun onReceive(
        context: Context,
        intent: Intent
    ) {
        super.onReceive(context, intent)

        if (intent.action == ACTION_READ) {

            val prefs = context.getSharedPreferences(
                "rattil_widget",
                Context.MODE_PRIVATE
            )

            val nextIndex =
                (prefs.getInt("ayah_index", 0) + 1) %
                    ayahs.size

            prefs.edit()
                .putInt("ayah_index", nextIndex)
                .apply()

            val manager =
                AppWidgetManager.getInstance(context)

            val ids = manager.getAppWidgetIds(
                android.content.ComponentName(
                    context,
                    AyahWidgetProvider::class.java
                )
            )

            ids.forEach { id ->
                updateWidget(context, manager, id)
            }
        }
    }
}
