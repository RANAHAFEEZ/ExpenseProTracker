package com.example.myapplication.utils

import android.content.Context
import android.content.Intent
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import androidx.core.content.FileProvider
import com.example.myapplication.data.ExpenseEntity
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.*

object PDFUtils {
    fun generateAndSharePDF(context: Context, transactions: List<ExpenseEntity>) {
        val pdfDocument = PdfDocument()
        val paint = Paint()
        val titlePaint = Paint().apply {
            textSize = 20f
            isFakeBoldText = true
        }
        val headerPaint = Paint().apply {
            textSize = 14f
            isFakeBoldText = true
        }
        val bodyPaint = Paint().apply {
            textSize = 12f
        }

        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
        var page = pdfDocument.startPage(pageInfo)
        var canvas = page.canvas

        canvas.drawText("Expense Tracker Pro - Money Trail", 50f, 50f, titlePaint)
        
        val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        canvas.drawText("Report Generated: ${sdf.format(Date())}", 50f, 80f, bodyPaint)

        var y = 120f
        canvas.drawText("Date", 50f, y, headerPaint)
        canvas.drawText("Title", 150f, y, headerPaint)
        canvas.drawText("Type", 300f, y, headerPaint)
        canvas.drawText("Method", 400f, y, headerPaint)
        canvas.drawText("Amount", 500f, y, headerPaint)
        
        y += 30f
        paint.strokeWidth = 1f
        canvas.drawLine(50f, y - 10f, 550f, y - 10f, paint)

        transactions.forEach { trans ->
            if (y > 800) {
                pdfDocument.finishPage(page)
                page = pdfDocument.startPage(pageInfo)
                canvas = page.canvas
                y = 50f
            }

            val dateStr = SimpleDateFormat("dd/MM", Locale.getDefault()).format(Date(trans.date))
            canvas.drawText(dateStr, 50f, y, bodyPaint)
            canvas.drawText(trans.title, 150f, y, bodyPaint)
            canvas.drawText(trans.type, 300f, y, bodyPaint)
            canvas.drawText(trans.paymentMethod, 400f, y, bodyPaint)
            
            bodyPaint.color = if (trans.type == "INCOME") Color.GREEN else Color.RED
            canvas.drawText("${if (trans.type == "INCOME") "+" else "-"} ${trans.amount}", 500f, y, bodyPaint)
            bodyPaint.color = Color.BLACK
            
            y += 25f
        }

        pdfDocument.finishPage(page)

        val file = File(context.cacheDir, "MoneyTrailReport.pdf")
        try {
            pdfDocument.writeTo(FileOutputStream(file))
        } catch (e: Exception) {
            e.printStackTrace()
        }
        pdfDocument.close()

        shareFile(context, file)
    }

    private fun shareFile(context: Context, file: File) {
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.provider",
            file
        )
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "application/pdf"
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, "Share Money Trail Report"))
    }
}
