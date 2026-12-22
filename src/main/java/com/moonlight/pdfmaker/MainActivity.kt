package com.moonlight.pdfmaker

import android.app.Activity
import android.os.Bundle
import android.graphics.pdf.PdfDocument
import android.widget.*
import android.graphics.Paint
import android.view.Gravity
import java.io.File
import java.io.FileOutputStream

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(20, 20, 20, 20)

        val title = TextView(this)
        title.text = "Moonlight PDF Maker"
        title.textSize = 24f
        layout.addView(title)

        val editor = EditText(this)
        editor.hint = "Write your document here..."
        editor.gravity = Gravity.TOP
        editor.minLines = 10
        layout.addView(editor)

        val button = Button(this)
        button.text = "Create A4 PDF"
        layout.addView(button)

        button.setOnClickListener {
            val pdf = PdfDocument()
            val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
            val page = pdf.startPage(pageInfo)
            val paint = Paint()
            paint.textSize = 14f

            var y = 50f
            editor.text.toString().lines().forEach {
                page.canvas.drawText(it, 40f, y, paint)
                y += 22f
            }

            pdf.finishPage(page)

            val file = File(getExternalFilesDir(null), "Moonlight.pdf")
            pdf.writeTo(FileOutputStream(file))
            pdf.close()

            Toast.makeText(
                this,
                "PDF saved: ${file.absolutePath}",
                Toast.LENGTH_LONG
            ).show()
        }

        setContentView(layout)
    }
}
